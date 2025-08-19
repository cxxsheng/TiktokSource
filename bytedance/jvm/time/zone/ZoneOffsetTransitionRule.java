package bytedance.jvm.time.zone;

import X.C2375481Hs7;
import X.C2375671HsQ;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.DayOfWeek;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalDateTime;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.Month;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import com.heytap.mcssdk.constant.MessageConstant;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class ZoneOffsetTransitionRule implements Serializable {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final long serialVersionUID = 6889046316657758795L;
    public final byte dom;
    public final DayOfWeek dow;
    public final Month month;
    public final ZoneOffset offsetAfter;
    public final ZoneOffset offsetBefore;
    public final ZoneOffset standardOffset;
    public final LocalTime time;
    public final TimeDefinition timeDefinition;
    public final boolean timeEndOfDay;

    public int getDayOfMonthIndicator() {
        return this.dom;
    }

    public DayOfWeek getDayOfWeek() {
        return this.dow;
    }

    public LocalTime getLocalTime() {
        return this.time;
    }

    public Month getMonth() {
        return this.month;
    }

    public ZoneOffset getOffsetAfter() {
        return this.offsetAfter;
    }

    public ZoneOffset getOffsetBefore() {
        return this.offsetBefore;
    }

    public ZoneOffset getStandardOffset() {
        return this.standardOffset;
    }

    public TimeDefinition getTimeDefinition() {
        return this.timeDefinition;
    }

    public boolean isMidnightEndOfDay() {
        return this.timeEndOfDay;
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    public int hashCode() {
        int iOrdinal;
        int secondOfDay = ((this.time.toSecondOfDay() + (this.timeEndOfDay ? 1 : 0)) << 15) + (this.month.ordinal() << 11) + ((this.dom + 32) << 5);
        DayOfWeek dayOfWeek = this.dow;
        if (dayOfWeek == null) {
            iOrdinal = 7;
        } else {
            iOrdinal = dayOfWeek.ordinal();
        }
        return ((((secondOfDay + (iOrdinal << 2)) + this.timeDefinition.ordinal()) ^ this.standardOffset.hashCode()) ^ this.offsetBefore.hashCode()) ^ this.offsetAfter.hashCode();
    }

    public String toString() {
        String str;
        String string;
        StringBuilder sb = new StringBuilder("TransitionRule[");
        if (this.offsetBefore.compareTo(this.offsetAfter) > 0) {
            str = "Gap ";
        } else {
            str = "Overlap ";
        }
        sb.append(str);
        sb.append(this.offsetBefore);
        sb.append(" to ");
        sb.append(this.offsetAfter);
        sb.append(", ");
        DayOfWeek dayOfWeek = this.dow;
        if (dayOfWeek != null) {
            byte b = this.dom;
            if (b == -1) {
                sb.append(dayOfWeek.name());
                sb.append(" on or before last day of ");
                sb.append(this.month.name());
            } else if (b < 0) {
                sb.append(dayOfWeek.name());
                sb.append(" on or before last day minus ");
                sb.append((-this.dom) - 1);
                sb.append(" of ");
                sb.append(this.month.name());
            } else {
                sb.append(dayOfWeek.name());
                sb.append(" on or after ");
                sb.append(this.month.name());
                sb.append(' ');
                sb.append((int) this.dom);
            }
        } else {
            sb.append(this.month.name());
            sb.append(' ');
            sb.append((int) this.dom);
        }
        sb.append(" at ");
        if (this.timeEndOfDay) {
            string = "24:00";
        } else {
            string = this.time.toString();
        }
        sb.append(string);
        sb.append(" ");
        sb.append(this.timeDefinition);
        sb.append(", standard offset ");
        sb.append(this.standardOffset);
        sb.append(']');
        return sb.toString();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public ZoneOffsetTransition createTransition(int i) {
        LocalDate localDateOf;
        byte b = this.dom;
        if (b < 0) {
            Month month = this.month;
            localDateOf = LocalDate.of(i, month, month.length(IsoChronology.INSTANCE.isLeapYear(i)) + 1 + this.dom);
            DayOfWeek dayOfWeek = this.dow;
            if (dayOfWeek != null) {
                final int value = dayOfWeek.getValue();
                localDateOf = localDateOf.with(new InterfaceC2375531HsC() { // from class: X.1Hs5
                    @Override // X.InterfaceC2375531HsC
                    public final InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
                        int i2;
                        int i3 = value;
                        int i4 = interfaceC2375371Hrw.get(ChronoField.DAY_OF_WEEK);
                        if (i4 != i3) {
                            int i5 = i3 - i4;
                            if (i5 >= 0) {
                                i2 = 7 - i5;
                            } else {
                                i2 = -i5;
                            }
                            return interfaceC2375371Hrw.minus(i2, ChronoUnit.DAYS);
                        }
                        return interfaceC2375371Hrw;
                    }
                });
            }
        } else {
            localDateOf = LocalDate.of(i, this.month, b);
            DayOfWeek dayOfWeek2 = this.dow;
            if (dayOfWeek2 != null) {
                localDateOf = localDateOf.with((InterfaceC2375531HsC) new C2375481Hs7(dayOfWeek2.getValue()));
            }
        }
        if (this.timeEndOfDay) {
            localDateOf = localDateOf.plusDays(1L);
        }
        return new ZoneOffsetTransition(this.timeDefinition.createDateTime(LocalDateTime.of(localDateOf, this.time), this.standardOffset, this.offsetBefore), this.offsetBefore, this.offsetAfter);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ZoneOffsetTransitionRule)) {
            return false;
        }
        ZoneOffsetTransitionRule zoneOffsetTransitionRule = (ZoneOffsetTransitionRule) obj;
        if (this.month == zoneOffsetTransitionRule.month && this.dom == zoneOffsetTransitionRule.dom && this.dow == zoneOffsetTransitionRule.dow && this.timeDefinition == zoneOffsetTransitionRule.timeDefinition && this.time.equals(zoneOffsetTransitionRule.time) && this.timeEndOfDay == zoneOffsetTransitionRule.timeEndOfDay && this.standardOffset.equals(zoneOffsetTransitionRule.standardOffset) && this.offsetBefore.equals(zoneOffsetTransitionRule.offsetBefore) && this.offsetAfter.equals(zoneOffsetTransitionRule.offsetAfter)) {
            return true;
        }
        return false;
    }

    public static ZoneOffsetTransitionRule readExternal(DataInput dataInput) throws IOException {
        DayOfWeek dayOfWeekOf;
        LocalTime localTimeOf;
        int i;
        int totalSeconds;
        int totalSeconds2;
        boolean z;
        int i2 = dataInput.readInt();
        Month monthOf = Month.of(i2 >>> 28);
        int i3 = ((264241152 & i2) >>> 22) - 32;
        int i4 = (3670016 & i2) >>> 19;
        if (i4 == 0) {
            dayOfWeekOf = null;
        } else {
            dayOfWeekOf = DayOfWeek.of(i4);
        }
        int i5 = (507904 & i2) >>> 14;
        TimeDefinition timeDefinition = TimeDefinition.values()[(i2 & MessageConstant.CommandId.COMMAND_BASE) >>> 12];
        int i6 = (i2 & 4080) >>> 4;
        int i7 = (i2 & 12) >>> 2;
        int i8 = i2 & 3;
        if (i5 == 31) {
            localTimeOf = LocalTime.ofSecondOfDay(dataInput.readInt());
        } else {
            localTimeOf = LocalTime.of(i5 % 24, 0);
        }
        if (i6 == 255) {
            i = dataInput.readInt();
        } else {
            i = (i6 - 128) * 900;
        }
        ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(i);
        if (i7 == 3) {
            totalSeconds = dataInput.readInt();
        } else {
            totalSeconds = zoneOffsetOfTotalSeconds.getTotalSeconds() + (i7 * 1800);
        }
        ZoneOffset zoneOffsetOfTotalSeconds2 = ZoneOffset.ofTotalSeconds(totalSeconds);
        if (i8 == 3) {
            totalSeconds2 = dataInput.readInt();
        } else {
            totalSeconds2 = zoneOffsetOfTotalSeconds.getTotalSeconds() + (i8 * 1800);
        }
        ZoneOffset zoneOffsetOfTotalSeconds3 = ZoneOffset.ofTotalSeconds(totalSeconds2);
        if (i5 == 24) {
            z = true;
        } else {
            z = false;
        }
        return of(monthOf, i3, dayOfWeekOf, localTimeOf, z, timeDefinition, zoneOffsetOfTotalSeconds, zoneOffsetOfTotalSeconds2, zoneOffsetOfTotalSeconds3);
    }

    public void writeExternal(DataOutput dataOutput) {
        int secondOfDay;
        int hour;
        int i;
        int i2;
        int i3;
        int value;
        if (this.timeEndOfDay) {
            secondOfDay = 86400;
        } else {
            secondOfDay = this.time.toSecondOfDay();
        }
        int totalSeconds = this.standardOffset.getTotalSeconds();
        int totalSeconds2 = this.offsetBefore.getTotalSeconds() - totalSeconds;
        int totalSeconds3 = this.offsetAfter.getTotalSeconds() - totalSeconds;
        if (secondOfDay % 3600 == 0) {
            if (this.timeEndOfDay) {
                hour = 24;
            } else {
                hour = this.time.getHour();
            }
        } else {
            hour = 31;
        }
        if (totalSeconds % 900 == 0) {
            i = (totalSeconds / 900) + 128;
        } else {
            i = 255;
        }
        if (totalSeconds2 != 0 && totalSeconds2 != 1800 && totalSeconds2 != 3600) {
            i2 = 3;
        } else {
            i2 = totalSeconds2 / 1800;
        }
        if (totalSeconds3 != 0 && totalSeconds3 != 1800 && totalSeconds3 != 3600) {
            i3 = 3;
        } else {
            i3 = totalSeconds3 / 1800;
        }
        DayOfWeek dayOfWeek = this.dow;
        if (dayOfWeek == null) {
            value = 0;
        } else {
            value = dayOfWeek.getValue();
        }
        dataOutput.writeInt((this.month.getValue() << 28) + ((this.dom + 32) << 22) + (value << 19) + (hour << 14) + (this.timeDefinition.ordinal() << 12) + (i << 4) + (i2 << 2) + i3);
        if (hour == 31) {
            dataOutput.writeInt(secondOfDay);
        }
        if (i == 255) {
            dataOutput.writeInt(totalSeconds);
        }
        if (i2 == 3) {
            dataOutput.writeInt(this.offsetBefore.getTotalSeconds());
        }
        if (i3 == 3) {
            dataOutput.writeInt(this.offsetAfter.getTotalSeconds());
        }
    }

    public enum TimeDefinition {
        UTC,
        WALL,
        STANDARD;

        public LocalDateTime createDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
            int i = C2375671HsQ.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return localDateTime;
                }
                return localDateTime.plusSeconds(zoneOffset2.getTotalSeconds() - zoneOffset.getTotalSeconds());
            }
            return localDateTime.plusSeconds(zoneOffset2.getTotalSeconds() - ZoneOffset.UTC.getTotalSeconds());
        }
    }

    public ZoneOffsetTransitionRule(Month month, int i, DayOfWeek dayOfWeek, LocalTime localTime, boolean z, TimeDefinition timeDefinition, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.month = month;
        this.dom = (byte) i;
        this.dow = dayOfWeek;
        this.time = localTime;
        this.timeEndOfDay = z;
        this.timeDefinition = timeDefinition;
        this.standardOffset = zoneOffset;
        this.offsetBefore = zoneOffset2;
        this.offsetAfter = zoneOffset3;
    }

    public static ZoneOffsetTransitionRule of(Month month, int i, DayOfWeek dayOfWeek, LocalTime localTime, boolean z, TimeDefinition timeDefinition, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        Objects.requireNonNull(month, "month");
        Objects.requireNonNull(localTime, "time");
        Objects.requireNonNull(timeDefinition, "timeDefnition");
        Objects.requireNonNull(zoneOffset, "standardOffset");
        Objects.requireNonNull(zoneOffset2, "offsetBefore");
        Objects.requireNonNull(zoneOffset3, "offsetAfter");
        if (i >= -28 && i <= 31 && i != 0) {
            if (z && !localTime.equals(LocalTime.MIDNIGHT)) {
                throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
            }
            if (localTime.getNano() == 0) {
                return new ZoneOffsetTransitionRule(month, i, dayOfWeek, localTime, z, timeDefinition, zoneOffset, zoneOffset2, zoneOffset3);
            }
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
    }
}
