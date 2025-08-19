package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375201Hrf;
import X.C2375301Hrp;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class LocalTime implements InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<LocalTime>, Serializable {
    public static final LocalTime[] HOURS = new LocalTime[24];
    public static final LocalTime MAX;
    public static final LocalTime MIDNIGHT;
    public static final LocalTime MIN;
    public static final LocalTime NOON;
    public static final long serialVersionUID = 6414437269572265201L;
    public final byte hour;
    public final byte minute;
    public final int nano;
    public final byte second;

    public int getHour() {
        return this.hour;
    }

    public int getMinute() {
        return this.minute;
    }

    public int getNano() {
        return this.nano;
    }

    public int getSecond() {
        return this.second;
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    public int hashCode() {
        long nanoOfDay = toNanoOfDay();
        return (int) (nanoOfDay ^ (nanoOfDay >>> 32));
    }

    public int toSecondOfDay() {
        return (this.hour * 3600) + (this.minute * 60) + this.second;
    }

    public static LocalTime now() {
        return now(Clock.systemDefaultZone());
    }

    public long toNanoOfDay() {
        return (this.hour * 3600000000000L) + (this.minute * 60000000000L) + (this.second * 1000000000) + this.nano;
    }

    static {
        int i = 0;
        while (true) {
            LocalTime[] localTimeArr = HOURS;
            if (i < localTimeArr.length) {
                localTimeArr[i] = new LocalTime(i, 0, 0, 0);
                i++;
            } else {
                LocalTime localTime = localTimeArr[0];
                MIDNIGHT = localTime;
                NOON = localTimeArr[12];
                MIN = localTime;
                MAX = new LocalTime(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder(18);
        byte b = this.hour;
        byte b2 = this.minute;
        byte b3 = this.second;
        int i = this.nano;
        if (b < 10) {
            str = "0";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append((int) b);
        String str3 = ":0";
        if (b2 < 10) {
            str2 = ":0";
        } else {
            str2 = Constants.COLON_SEPARATOR;
        }
        sb.append(str2);
        sb.append((int) b2);
        if (b3 <= 0) {
            if (i > 0) {
            }
            return sb.toString();
        }
        if (b3 >= 10) {
            str3 = Constants.COLON_SEPARATOR;
        }
        sb.append(str3);
        sb.append((int) b3);
        if (i > 0) {
            sb.append('.');
            if (i % 1000000 == 0) {
                sb.append(Integer.toString((i / 1000000) + 1000).substring(1));
            } else if (i % 1000 == 0) {
                sb.append(Integer.toString((i / 1000) + 1000000).substring(1));
            } else {
                sb.append(Integer.toString(i + 1000000000).substring(1));
            }
        }
        return sb.toString();
    }

    public static LocalTime parse(CharSequence charSequence) {
        return parse(charSequence, C2374961HrH.LJIIIIZZ);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public LocalDateTime atDate(LocalDate localDate) {
        return LocalDateTime.of(localDate, this);
    }

    public OffsetTime atOffset(ZoneOffset zoneOffset) {
        return OffsetTime.of(this, zoneOffset);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    public static LocalTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.NANO_OF_DAY, toNanoOfDay());
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            return LIZJ(interfaceC2375211Hrg);
        }
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    public boolean isAfter(LocalTime localTime) {
        if (compareTo(localTime) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(LocalTime localTime) {
        if (compareTo(localTime) < 0) {
            return true;
        }
        return false;
    }

    public LocalTime minusHours(long j) {
        return plusHours(-(j % 24));
    }

    public LocalTime minusMinutes(long j) {
        return plusMinutes(-(j % 1440));
    }

    public LocalTime minusNanos(long j) {
        return plusNanos(-(j % 86400000000000L));
    }

    public LocalTime minusSeconds(long j) {
        return plusSeconds(-(j % 86400));
    }

    public static LocalTime ofSecondOfDay(long j) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j);
        int i = (int) (j / 3600);
        long j2 = j - (i * 3600);
        return LIZIZ(i, (int) (j2 / 60), (int) (j2 - (r2 * 60)), 0);
    }

    @Override // X.InterfaceC2375371Hrw
    public boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            return interfaceC2375501Hs9.isTimeBased();
        }
        if (interfaceC2375501Hs9 != null && interfaceC2375501Hs9.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public LocalTime plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (LocalTime) interfaceC2375381Hrx.addTo(this);
    }

    public LocalTime plusHours(long j) {
        if (j == 0) {
            return this;
        }
        return LIZIZ(((((int) (j % 24)) + this.hour) + 24) % 24, this.minute, this.second, this.nano);
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalTime with(InterfaceC2375531HsC interfaceC2375531HsC) {
        if (interfaceC2375531HsC instanceof LocalTime) {
            return (LocalTime) interfaceC2375531HsC;
        }
        return (LocalTime) interfaceC2375531HsC.adjustInto(this);
    }

    public LocalTime withHour(int i) {
        if (this.hour == i) {
            return this;
        }
        ChronoField.HOUR_OF_DAY.checkValidValue(i);
        return LIZIZ(i, this.minute, this.second, this.nano);
    }

    public LocalTime withMinute(int i) {
        if (this.minute == i) {
            return this;
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i);
        return LIZIZ(this.hour, i, this.second, this.nano);
    }

    public LocalTime withNano(int i) {
        if (this.nano == i) {
            return this;
        }
        ChronoField.NANO_OF_SECOND.checkValidValue(i);
        return LIZIZ(this.hour, this.minute, this.second, i);
    }

    public LocalTime withSecond(int i) {
        if (this.second == i) {
            return this;
        }
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i);
        return LIZIZ(this.hour, this.minute, i, this.nano);
    }

    public static LocalTime from(InterfaceC2375081HrT interfaceC2375081HrT) {
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        LocalTime localTime = (LocalTime) interfaceC2375081HrT.query(C2375101HrV.LJI);
        if (localTime != null) {
            return localTime;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to obtain LocalTime from TemporalAccessor: ");
        sb.append(interfaceC2375081HrT);
        sb.append(" of type ");
        sb.append(interfaceC2375081HrT.getClass().getName());
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    public static LocalTime now(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        return ofInstant(clock.instant(), clock.getZone());
    }

    public static LocalTime ofNanoOfDay(long j) {
        ChronoField.NANO_OF_DAY.checkValidValue(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (i * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (i2 * 60000000000L);
        int i3 = (int) (j3 / 1000000000);
        return LIZIZ(i, i2, i3, (int) (j3 - (i3 * 1000000000)));
    }

    public static LocalTime readExternal(DataInput dataInput) throws IOException {
        int i;
        int i2;
        int i3 = dataInput.readByte();
        int i4 = 0;
        if (i3 < 0) {
            i3 = ~i3;
            i = 0;
            i2 = 0;
        } else {
            byte b = dataInput.readByte();
            if (b < 0) {
                i4 = ~b;
                i2 = 0;
                i = 0;
            } else {
                i = dataInput.readByte();
                if (i < 0) {
                    i = ~i;
                } else {
                    i4 = dataInput.readInt();
                }
                i2 = i4;
                i4 = b;
            }
        }
        return of(i3, i4, i, i2);
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int iCompare = Integer.compare(this.hour, localTime.hour);
        if (iCompare == 0) {
            int iCompare2 = Integer.compare(this.minute, localTime.minute);
            if (iCompare2 == 0) {
                int iCompare3 = Integer.compare(this.second, localTime.second);
                if (iCompare3 == 0) {
                    return Integer.compare(this.nano, localTime.nano);
                }
                return iCompare3;
            }
            return iCompare2;
        }
        return iCompare;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalTime)) {
            return false;
        }
        LocalTime localTime = (LocalTime) obj;
        if (this.hour == localTime.hour && this.minute == localTime.minute && this.second == localTime.second && this.nano == localTime.nano) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.NANO_OF_DAY) {
                return toNanoOfDay();
            }
            if (interfaceC2375211Hrg == ChronoField.MICRO_OF_DAY) {
                return toNanoOfDay() / 1000;
            }
            return LIZJ(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            return interfaceC2375211Hrg.isTimeBased();
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public LocalTime minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (LocalTime) interfaceC2375381Hrx.subtractFrom(this);
    }

    public LocalTime plusMinutes(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.hour * 60) + this.minute;
        int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
        if (i == i2) {
            return this;
        }
        return LIZIZ(i2 / 60, i2 % 60, this.second, this.nano);
    }

    public LocalTime plusNanos(long j) {
        if (j == 0) {
            return this;
        }
        long nanoOfDay = toNanoOfDay();
        long j2 = (((j % 86400000000000L) + nanoOfDay) + 86400000000000L) % 86400000000000L;
        if (nanoOfDay == j2) {
            return this;
        }
        return LIZIZ((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
    }

    public LocalTime plusSeconds(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.hour * 3600) + (this.minute * 60) + this.second;
        int i2 = ((((int) (j % 86400)) + i) + 86400) % 86400;
        if (i == i2) {
            return this;
        }
        return LIZIZ(i2 / 3600, (i2 / 60) % 60, i2 % 60, this.nano);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZIZ || interfaceC2374941HrF == C2375101HrV.LIZ || interfaceC2374941HrF == C2375101HrV.LJ || interfaceC2374941HrF == C2375101HrV.LIZLLL) {
            return null;
        }
        if (interfaceC2374941HrF == C2375101HrV.LJI) {
            return this;
        }
        if (interfaceC2374941HrF == C2375101HrV.LJFF) {
            return null;
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return (R) ChronoUnit.NANOS;
        }
        return interfaceC2374941HrF.LIZ(this);
    }

    public LocalTime truncatedTo(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = interfaceC2375501Hs9.getDuration();
        if (duration.getSeconds() <= 86400) {
            long nanos = duration.toNanos();
            if (86400000000000L % nanos == 0) {
                return ofNanoOfDay((toNanoOfDay() / nanos) * nanos);
            }
            throw new UnsupportedTemporalTypeException("Unit must divide into a standard day without remainder");
        }
        throw new UnsupportedTemporalTypeException("Unit is too large to be used for truncation");
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        if (this.nano == 0) {
            if (this.second == 0) {
                if (this.minute == 0) {
                    dataOutput.writeByte(~this.hour);
                    return;
                } else {
                    dataOutput.writeByte(this.hour);
                    dataOutput.writeByte(~this.minute);
                    return;
                }
            }
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(~this.second);
            return;
        }
        dataOutput.writeByte(this.hour);
        dataOutput.writeByte(this.minute);
        dataOutput.writeByte(this.second);
        dataOutput.writeInt(this.nano);
    }

    public final int LIZJ(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        switch (C2375301Hrp.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()]) {
            case 1:
                return this.nano;
            case 2:
                throw new UnsupportedTemporalTypeException("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.nano / 1000;
            case 4:
                throw new UnsupportedTemporalTypeException("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.nano / 1000000;
            case 6:
                return (int) (toNanoOfDay() / 1000000);
            case 7:
                return this.second;
            case 8:
                return toSecondOfDay();
            case 9:
                return this.minute;
            case 10:
                return (this.hour * 60) + this.minute;
            case 11:
                return this.hour % 12;
            case 12:
                int i = this.hour % 12;
                if (i % 12 == 0) {
                    return 12;
                }
                return i;
            case 13:
                return this.hour;
            case 14:
                byte b = this.hour;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.hour / 12;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported field: ");
                sb.append(interfaceC2375211Hrg);
                throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
    }

    public static LocalTime parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (LocalTime) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsV
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return LocalTime.from(interfaceC2375081HrT);
            }
        });
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalTime minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    public long toEpochSecond(LocalDate localDate, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(zoneOffset, "offset");
        return ((localDate.toEpochDay() * 86400) + toSecondOfDay()) - zoneOffset.getTotalSeconds();
    }

    public static LocalTime of(int i, int i2) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i);
        if (i2 == 0) {
            return HOURS[i];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i2);
        return new LocalTime(i, i2, 0, 0);
    }

    public static LocalTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        long epochSecond = instant.getEpochSecond() + zoneId.getRules().getOffset(instant).getTotalSeconds();
        long j = 86400;
        long j2 = epochSecond % j;
        long j3 = 0;
        if (j2 != 0) {
            if ((((epochSecond ^ j) >> 63) | 1) <= 0) {
                j2 += j;
            }
            j3 = j2;
        }
        return ofNanoOfDay((((int) j3) * 1000000000) + instant.getNano());
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalTime plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            switch (C2375301Hrp.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return plusNanos(j);
                case 2:
                    return plusNanos((j % 86400000000L) * 1000);
                case 3:
                    return plusNanos((j % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j);
                case 5:
                    return plusMinutes(j);
                case 6:
                    return plusHours(j);
                case 7:
                    return plusHours((j % 2) * 12);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return (LocalTime) interfaceC2375501Hs9.addTo(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        LocalTime localTimeFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            long nanoOfDay = localTimeFrom.toNanoOfDay() - toNanoOfDay();
            switch (C2375301Hrp.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return nanoOfDay;
                case 2:
                    return nanoOfDay / 1000;
                case 3:
                    return nanoOfDay / 1000000;
                case 4:
                    return nanoOfDay / 1000000000;
                case 5:
                    return nanoOfDay / 60000000000L;
                case 6:
                    return nanoOfDay / 3600000000000L;
                case 7:
                    return nanoOfDay / 43200000000000L;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return interfaceC2375501Hs9.between(this, localTimeFrom);
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalTime with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            chronoField.checkValidValue(j);
            switch (C2375301Hrp.LIZ[chronoField.ordinal()]) {
                case 1:
                    return withNano((int) j);
                case 2:
                    return ofNanoOfDay(j);
                case 3:
                    return withNano(((int) j) * 1000);
                case 4:
                    return ofNanoOfDay(j * 1000);
                case 5:
                    return withNano(((int) j) * 1000000);
                case 6:
                    return ofNanoOfDay(j * 1000000);
                case 7:
                    return withSecond((int) j);
                case 8:
                    return plusSeconds(j - toSecondOfDay());
                case 9:
                    return withMinute((int) j);
                case 10:
                    return plusMinutes(j - ((this.hour * 60) + this.minute));
                case 11:
                    return plusHours(j - (this.hour % 12));
                case 12:
                    if (j == 12) {
                        j = 0;
                    }
                    return plusHours(j - (this.hour % 12));
                case 13:
                    return withHour((int) j);
                case 14:
                    if (j == 24) {
                        j = 0;
                    }
                    return withHour((int) j);
                case 15:
                    return plusHours((j - (this.hour / 12)) * 12);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return (LocalTime) interfaceC2375211Hrg.adjustInto(this, j);
    }

    public static LocalTime of(int i, int i2, int i3) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i);
        if ((i2 | i3) == 0) {
            return HOURS[i];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i2);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i3);
        return new LocalTime(i, i2, i3, 0);
    }

    public LocalTime(int i, int i2, int i3, int i4) {
        this.hour = (byte) i;
        this.minute = (byte) i2;
        this.second = (byte) i3;
        this.nano = i4;
    }

    public static LocalTime LIZIZ(int i, int i2, int i3, int i4) {
        if ((i2 | i3 | i4) == 0) {
            return HOURS[i];
        }
        return new LocalTime(i, i2, i3, i4);
    }

    public static LocalTime of(int i, int i2, int i3, int i4) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i);
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i2);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i3);
        ChronoField.NANO_OF_SECOND.checkValidValue(i4);
        return LIZIZ(i, i2, i3, i4);
    }
}
