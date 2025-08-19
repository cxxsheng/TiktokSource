package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375171Hrc;
import X.C2375201Hrf;
import X.C2375651HsO;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.MonthDay;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class MonthDay implements InterfaceC2375081HrT, InterfaceC2375531HsC, Comparable<MonthDay>, Serializable {
    public static final C2374961HrH PARSER;
    public static final long serialVersionUID = -939150713474957432L;
    public final int day;
    public final int month;

    public int getDayOfMonth() {
        return this.day;
    }

    public int getMonthValue() {
        return this.month;
    }

    private Object writeReplace() {
        return new Ser((byte) 13, this);
    }

    public Month getMonth() {
        return Month.of(this.month);
    }

    public int hashCode() {
        return (this.month << 6) + this.day;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LIZLLL("--");
        dateTimeFormatterBuilder.LJIIIIZZ(ChronoField.MONTH_OF_YEAR, 2);
        dateTimeFormatterBuilder.LIZJ('-');
        dateTimeFormatterBuilder.LJIIIIZZ(ChronoField.DAY_OF_MONTH, 2);
        PARSER = dateTimeFormatterBuilder.LJIIL();
    }

    public static MonthDay now() {
        return now(Clock.systemDefaultZone());
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder(10);
        sb.append("--");
        if (this.month < 10) {
            str = "0";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(this.month);
        if (this.day < 10) {
            str2 = "-0";
        } else {
            str2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        sb.append(str2);
        sb.append(this.day);
        return sb.toString();
    }

    public static MonthDay parse(CharSequence charSequence) {
        return parse(charSequence, PARSER);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static MonthDay now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static MonthDay readExternal(DataInput dataInput) {
        return of(dataInput.readByte(), dataInput.readByte());
    }

    @Override // java.lang.Comparable
    public int compareTo(MonthDay monthDay) {
        int i = this.month - monthDay.month;
        if (i == 0) {
            return this.day - monthDay.day;
        }
        return i;
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return range(interfaceC2375211Hrg).checkValidIntValue(getLong(interfaceC2375211Hrg), interfaceC2375211Hrg);
    }

    public boolean isAfter(MonthDay monthDay) {
        if (compareTo(monthDay) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(MonthDay monthDay) {
        if (compareTo(monthDay) < 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
            return (R) IsoChronology.INSTANCE;
        }
        return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
    }

    public MonthDay withDayOfMonth(int i) {
        if (i == this.day) {
            return this;
        }
        return of(this.month, i);
    }

    public MonthDay withMonth(int i) {
        return with(Month.of(i));
    }

    public void writeExternal(DataOutput dataOutput) {
        dataOutput.writeByte(this.month);
        dataOutput.writeByte(this.day);
    }

    public static MonthDay now(Clock clock) {
        LocalDate localDateNow = LocalDate.now(clock);
        return of(localDateNow.getMonth(), localDateNow.getDayOfMonth());
    }

    public LocalDate atYear(int i) {
        int i2;
        int i3 = this.month;
        if (isValidYear(i)) {
            i2 = this.day;
        } else {
            i2 = 28;
        }
        return LocalDate.of(i, i3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MonthDay)) {
            return false;
        }
        MonthDay monthDay = (MonthDay) obj;
        if (this.month == monthDay.month && this.day == monthDay.day) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR || interfaceC2375211Hrg == ChronoField.DAY_OF_MONTH) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public boolean isValidYear(int i) {
        boolean z;
        if (this.day == 29 && this.month == 2 && !Year.isLeap(i)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        if (C2375171Hrc.LIZLLL(interfaceC2375371Hrw).equals(IsoChronology.INSTANCE)) {
            InterfaceC2375371Hrw interfaceC2375371HrwWith = interfaceC2375371Hrw.with(ChronoField.MONTH_OF_YEAR, this.month);
            ChronoField chronoField = ChronoField.DAY_OF_MONTH;
            return interfaceC2375371HrwWith.with(chronoField, Math.min(interfaceC2375371HrwWith.range(chronoField).getMaximum(), this.day));
        }
        throw new DateTimeException("Adjustment only supported on ISO date-time");
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        int i;
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i2 = C2375651HsO.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    i = this.month;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                }
            } else {
                i = this.day;
            }
            return i;
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR) {
            return interfaceC2375211Hrg.range();
        }
        if (interfaceC2375211Hrg == ChronoField.DAY_OF_MONTH) {
            return ValueRange.of(1L, getMonth().minLength(), getMonth().maxLength());
        }
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    public MonthDay with(Month month) {
        Objects.requireNonNull(month, "month");
        if (month.getValue() == this.month) {
            return this;
        }
        return new MonthDay(month.getValue(), Math.min(this.day, month.maxLength()));
    }

    public static MonthDay from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof MonthDay) {
            return (MonthDay) interfaceC2375081HrT;
        }
        try {
            if (!IsoChronology.INSTANCE.equals(C2375171Hrc.LIZLLL(interfaceC2375081HrT))) {
                interfaceC2375081HrT = LocalDate.from(interfaceC2375081HrT);
            }
            return of(interfaceC2375081HrT.get(ChronoField.MONTH_OF_YEAR), interfaceC2375081HrT.get(ChronoField.DAY_OF_MONTH));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain MonthDay from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    public MonthDay(int i, int i2) {
        this.month = i;
        this.day = i2;
    }

    public static MonthDay of(int i, int i2) {
        return of(Month.of(i), i2);
    }

    public static MonthDay parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (MonthDay) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsW
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return MonthDay.from(interfaceC2375081HrT);
            }
        });
    }

    public static MonthDay of(Month month, int i) {
        Objects.requireNonNull(month, "month");
        ChronoField.DAY_OF_MONTH.checkValidValue(i);
        if (i <= month.maxLength()) {
            return new MonthDay(month.getValue(), i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Illegal value for DayOfMonth field, value ");
        sb.append(i);
        sb.append(" is not valid for month ");
        sb.append(month.name());
        throw new DateTimeException(StringBuilderCache.release(sb));
    }
}
