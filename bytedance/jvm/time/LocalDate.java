package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375201Hrf;
import X.C2375411Hs0;
import X.C2375541HsD;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.chrono.IsoEra;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import bytedance.jvm.time.zone.ZoneOffsetTransition;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.function.LongFunction;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/* loaded from: classes49.dex */
public final class LocalDate implements InterfaceC2375371Hrw, InterfaceC2375531HsC, InterfaceC2375221Hrh, Serializable {
    public static final long serialVersionUID = 2942565459149668126L;
    public final short day;
    public final short month;
    public final int year;
    public static final LocalDate MIN = of(-999999999, 1, 1);
    public static final LocalDate MAX = of(999999999, 12, 31);
    public static final LocalDate EPOCH = of(1970, 1, 1);

    @Override // X.InterfaceC2375221Hrh
    public IsoChronology getChronology() {
        return IsoChronology.INSTANCE;
    }

    public int getDayOfMonth() {
        return this.day;
    }

    public int getMonthValue() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    public LocalDateTime atStartOfDay() {
        return LocalDateTime.of(this, LocalTime.MIDNIGHT);
    }

    public Month getMonth() {
        return Month.of(this.month);
    }

    public final long LIZLLL() {
        return ((this.year * 12) + this.month) - 1;
    }

    @Override // X.InterfaceC2375221Hrh
    public IsoEra getEra() {
        if (getYear() >= 1) {
            return IsoEra.CE;
        }
        return IsoEra.BCE;
    }

    @Override // X.InterfaceC2375221Hrh
    public int hashCode() {
        int i = this.year;
        return (((i << 11) + (this.month << 6)) + this.day) ^ (i & (-2048));
    }

    @Override // X.InterfaceC2375221Hrh
    public boolean isLeapYear() {
        return IsoChronology.INSTANCE.isLeapYear(this.year);
    }

    public int lengthOfYear() {
        if (isLeapYear()) {
            return 366;
        }
        return 365;
    }

    public static LocalDate now() {
        return now(Clock.systemDefaultZone());
    }

    public int getDayOfYear() {
        return (getMonth().firstDayOfYear(isLeapYear()) + this.day) - 1;
    }

    public DayOfWeek getDayOfWeek() {
        long epochDay = toEpochDay() + 3;
        long j = 7;
        long j2 = epochDay % j;
        long j3 = 0;
        if (j2 != 0) {
            if ((((epochDay ^ j) >> 63) | 1) <= 0) {
                j2 += j;
            }
            j3 = j2;
        }
        return DayOfWeek.of(((int) j3) + 1);
    }

    public int lengthOfMonth() {
        short s = this.month;
        if (s != 2) {
            if (s != 4 && s != 6 && s != 9 && s != 11) {
                return 31;
            }
            return 30;
        }
        if (isLeapYear()) {
            return 29;
        }
        return 28;
    }

    @Override // X.InterfaceC2375221Hrh
    public long toEpochDay() {
        long j;
        long j2 = this.year;
        long j3 = this.month;
        long j4 = (365 * j2) + 0;
        if (j2 >= 0) {
            j = j4 + (((3 + j2) / 4) - ((99 + j2) / 100)) + ((j2 + 399) / 400);
        } else {
            j = j4 - (((j2 / (-4)) - (j2 / (-100))) + (j2 / (-400)));
        }
        long j5 = j + (((367 * j3) - 362) / 12) + (this.day - 1);
        if (j3 > 2) {
            j5--;
            if (!isLeapYear()) {
                j5--;
            }
        }
        return j5 - 719528;
    }

    @Override // X.InterfaceC2375221Hrh
    public String toString() {
        String str;
        int i = this.year;
        short s = this.month;
        short s2 = this.day;
        int iAbs = Math.abs(i);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs < 1000) {
            if (i < 0) {
                sb.append(i - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i + 10000);
                sb.deleteCharAt(0);
            }
        } else {
            if (i > 9999) {
                sb.append('+');
            }
            sb.append(i);
        }
        String str2 = "-0";
        if (s < 10) {
            str = "-0";
        } else {
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        sb.append(str);
        sb.append((int) s);
        if (s2 >= 10) {
            str2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        sb.append(str2);
        sb.append((int) s2);
        return sb.toString();
    }

    public static LocalDate parse(CharSequence charSequence) {
        return parse(charSequence, C2374961HrH.LJII);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return C2375541HsD.LIZ(this, interfaceC2375371Hrw);
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375541HsD.LJI(this, interfaceC2375211Hrg);
    }

    public static LocalDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    @Override // X.InterfaceC2375221Hrh
    public LocalDateTime atTime(LocalTime localTime) {
        return LocalDateTime.of(this, localTime);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        if (interfaceC2375221Hrh instanceof LocalDate) {
            return compareTo0((LocalDate) interfaceC2375221Hrh);
        }
        return C2375541HsD.LIZIZ(this, interfaceC2375221Hrh);
    }

    public long daysUntil(LocalDate localDate) {
        return localDate.toEpochDay() - toEpochDay();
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

    @Override // X.InterfaceC2375371Hrw
    public boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return C2375541HsD.LJII(this, interfaceC2375501Hs9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LJFF) {
            return this;
        }
        return (R) C2375541HsD.LJIIIIZZ(this, interfaceC2374941HrF);
    }

    public LocalDate withDayOfMonth(int i) {
        if (this.day == i) {
            return this;
        }
        return of(this.year, this.month, i);
    }

    public LocalDate withDayOfYear(int i) {
        if (getDayOfYear() == i) {
            return this;
        }
        return ofYearDay(this.year, i);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.year);
        dataOutput.writeByte(this.month);
        dataOutput.writeByte(this.day);
    }

    public static LocalDate readExternal(DataInput dataInput) {
        return of(dataInput.readInt(), dataInput.readByte(), dataInput.readByte());
    }

    public final long LJ(LocalDate localDate) {
        return (((localDate.LIZLLL() * 32) + localDate.getDayOfMonth()) - ((LIZLLL() * 32) + getDayOfMonth())) / 32;
    }

    public OffsetDateTime atTime(OffsetTime offsetTime) {
        return OffsetDateTime.of(LocalDateTime.of(this, offsetTime.toLocalTime()), offsetTime.getOffset());
    }

    public int compareTo0(LocalDate localDate) {
        int i = this.year - localDate.year;
        if (i == 0) {
            int i2 = this.month - localDate.month;
            if (i2 == 0) {
                return this.day - localDate.day;
            }
            return i2;
        }
        return i;
    }

    @Override // X.InterfaceC2375221Hrh
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof LocalDate) && compareTo0((LocalDate) obj) == 0) {
            return true;
        }
        return false;
    }

    public boolean isAfter(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        if (interfaceC2375221Hrh instanceof LocalDate) {
            if (compareTo0((LocalDate) interfaceC2375221Hrh) > 0) {
                return true;
            }
            return false;
        }
        return C2375541HsD.LIZJ(this, interfaceC2375221Hrh);
    }

    public boolean isBefore(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        if (interfaceC2375221Hrh instanceof LocalDate) {
            if (compareTo0((LocalDate) interfaceC2375221Hrh) < 0) {
                return true;
            }
            return false;
        }
        return C2375541HsD.LIZLLL(this, interfaceC2375221Hrh);
    }

    public boolean isEqual(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        if (interfaceC2375221Hrh instanceof LocalDate) {
            if (compareTo0((LocalDate) interfaceC2375221Hrh) == 0) {
                return true;
            }
            return false;
        }
        return C2375541HsD.LJ(this, interfaceC2375221Hrh);
    }

    public LocalDate minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return plusDays(Long.MAX_VALUE).plusDays(1L);
        }
        return plusDays(-j);
    }

    public LocalDate minusMonths(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMonths(Long.MAX_VALUE).plusMonths(1L);
        }
        return plusMonths(-j);
    }

    public LocalDate minusWeeks(long j) {
        if (j == Long.MIN_VALUE) {
            return plusWeeks(Long.MAX_VALUE).plusWeeks(1L);
        }
        return plusWeeks(-j);
    }

    public LocalDate minusYears(long j) {
        if (j == Long.MIN_VALUE) {
            return plusYears(Long.MAX_VALUE).plusYears(1L);
        }
        return plusYears(-j);
    }

    public LocalDate plusYears(long j) {
        if (j == 0) {
            return this;
        }
        return LJFF(ChronoField.YEAR.checkValidIntValue(this.year + j), this.month, this.day);
    }

    public LocalDate withMonth(int i) {
        if (this.month == i) {
            return this;
        }
        ChronoField.MONTH_OF_YEAR.checkValidValue(i);
        return LJFF(this.year, i, this.day);
    }

    public LocalDate withYear(int i) {
        if (this.year == i) {
            return this;
        }
        ChronoField.YEAR.checkValidValue(i);
        return LJFF(i, this.month, this.day);
    }

    public static LocalDate from(InterfaceC2375081HrT interfaceC2375081HrT) {
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        LocalDate localDate = (LocalDate) interfaceC2375081HrT.query(C2375101HrV.LJFF);
        if (localDate != null) {
            return localDate;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to obtain LocalDate from TemporalAccessor: ");
        sb.append(interfaceC2375081HrT);
        sb.append(" of type ");
        sb.append(interfaceC2375081HrT.getClass().getName());
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    public static LocalDate now(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        return ofInstant(clock.instant(), clock.getZone());
    }

    public ZonedDateTime atStartOfDay(ZoneId zoneId) {
        ZoneOffsetTransition transition;
        Objects.requireNonNull(zoneId, "zone");
        LocalDateTime localDateTimeAtTime = atTime(LocalTime.MIDNIGHT);
        if (!(zoneId instanceof ZoneOffset) && (transition = zoneId.getRules().getTransition(localDateTimeAtTime)) != null && transition.isGap()) {
            localDateTimeAtTime = transition.getDateTimeAfter();
        }
        return ZonedDateTime.of(localDateTimeAtTime, zoneId);
    }

    public Stream<LocalDate> datesUntil(LocalDate localDate) {
        long epochDay = localDate.toEpochDay();
        long epochDay2 = toEpochDay();
        if (epochDay >= epochDay2) {
            return LongStream.range(epochDay2, epochDay).mapToObj(new LongFunction() { // from class: X.1Hsc
                @Override // java.util.function.LongFunction
                public final Object apply(long j) {
                    return LocalDate.ofEpochDay(j);
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(localDate);
        sb.append(" < ");
        sb.append(this);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.EPOCH_DAY) {
                return toEpochDay();
            }
            if (interfaceC2375211Hrg == ChronoField.PROLEPTIC_MONTH) {
                return LIZLLL();
            }
            return LIZJ(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    public static LocalDate ofEpochDay(long j) {
        long j2;
        ChronoField.EPOCH_DAY.checkValidValue(j);
        long j3 = (j + 719528) - 60;
        if (j3 < 0) {
            long j4 = ((j3 + 1) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((((j5 * 365) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((((365 * j5) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        return new LocalDate(ChronoField.YEAR.checkValidIntValue(j5 + j2 + (i2 / 10)), ((i2 + 2) % 12) + 1, (i - (((i2 * 306) + 5) / 10)) + 1);
    }

    @Override // X.InterfaceC2375221Hrh
    /* renamed from: plus, reason: merged with bridge method [inline-methods] */
    public LocalDate m93plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        if (interfaceC2375381Hrx instanceof Period) {
            return plusMonths(((Period) interfaceC2375381Hrx).toTotalMonths()).plusDays(r4.getDays());
        }
        Objects.requireNonNull(interfaceC2375381Hrx, "amountToAdd");
        return (LocalDate) interfaceC2375381Hrx.addTo(this);
    }

    public LocalDate plusMonths(long j) {
        long j2 = 0;
        if (j == 0) {
            return this;
        }
        long j3 = (this.year * 12) + (this.month - 1) + j;
        ChronoField chronoField = ChronoField.YEAR;
        long j4 = 12;
        long j5 = j3 / j4;
        if (j3 - (j4 * j5) != 0 && (((j3 ^ j4) >> 63) | 1) < 0) {
            j5--;
        }
        int iCheckValidIntValue = chronoField.checkValidIntValue(j5);
        long j6 = j3 % j4;
        if (j6 != 0) {
            if ((((j3 ^ j4) >> 63) | 1) <= 0) {
                j6 += j4;
            }
            j2 = j6;
        }
        return LJFF(iCheckValidIntValue, ((int) j2) + 1, this.day);
    }

    public LocalDate plusWeeks(long j) {
        boolean z;
        long j2;
        long j3 = 7;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3);
        if (iNumberOfLeadingZeros > 65) {
            j2 = j * j3;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                boolean z2 = true;
                if (j >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j3 == Long.MIN_VALUE) {
                    z2 = false;
                }
                if (z2 | z) {
                    long j4 = j * j3;
                    if (j == 0 || j4 / j == j3) {
                        j2 = j4;
                    }
                }
            }
            throw new ArithmeticException();
        }
        return plusDays(j2);
    }

    public Period until(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        LocalDate localDateFrom = from(interfaceC2375221Hrh);
        long jLIZLLL = localDateFrom.LIZLLL() - LIZLLL();
        int iLengthOfMonth = localDateFrom.day - this.day;
        if (jLIZLLL > 0) {
            if (iLengthOfMonth < 0) {
                jLIZLLL--;
                iLengthOfMonth = (int) (localDateFrom.toEpochDay() - plusMonths(jLIZLLL).toEpochDay());
            }
        } else if (jLIZLLL < 0 && iLengthOfMonth > 0) {
            jLIZLLL++;
            iLengthOfMonth -= localDateFrom.lengthOfMonth();
        }
        long j = jLIZLLL / 12;
        int i = (int) (jLIZLLL % 12);
        int i2 = (int) j;
        if (j == i2) {
            return Period.of(i2, i, iLengthOfMonth);
        }
        throw new ArithmeticException();
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDate with(InterfaceC2375531HsC interfaceC2375531HsC) {
        if (interfaceC2375531HsC instanceof LocalDate) {
            return (LocalDate) interfaceC2375531HsC;
        }
        return (LocalDate) interfaceC2375531HsC.adjustInto(this);
    }

    public final int LIZJ(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        switch (C2375411Hs0.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()]) {
            case 1:
                return this.day;
            case 2:
                return getDayOfYear();
            case 3:
                return ((this.day - 1) / 7) + 1;
            case 4:
                int i = this.year;
                if (i < 1) {
                    return 1 - i;
                }
                return i;
            case 5:
                return getDayOfWeek().getValue();
            case 6:
                return ((this.day - 1) % 7) + 1;
            case 7:
                return ((getDayOfYear() - 1) % 7) + 1;
            case 8:
                throw new UnsupportedTemporalTypeException("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((getDayOfYear() - 1) / 7) + 1;
            case 10:
                return this.month;
            case 11:
                throw new UnsupportedTemporalTypeException("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.year;
            case 13:
                if (this.year >= 1) {
                    return 1;
                }
                return 0;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported field: ");
                sb.append(interfaceC2375211Hrg);
                throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
    }

    /* renamed from: minus, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public LocalDate m91minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        if (interfaceC2375381Hrx instanceof Period) {
            return minusMonths(((Period) interfaceC2375381Hrx).toTotalMonths()).minusDays(r4.getDays());
        }
        Objects.requireNonNull(interfaceC2375381Hrx, "amountToSubtract");
        return (LocalDate) interfaceC2375381Hrx.subtractFrom(this);
    }

    public LocalDate plusDays(long j) {
        boolean z;
        if (j == 0) {
            return this;
        }
        long j2 = this.day + j;
        boolean z2 = true;
        if (j2 > 0) {
            if (j2 <= 28) {
                return new LocalDate(this.year, this.month, (int) j2);
            }
            if (j2 <= 59) {
                long jLengthOfMonth = lengthOfMonth();
                if (j2 <= jLengthOfMonth) {
                    return new LocalDate(this.year, this.month, (int) j2);
                }
                short s = this.month;
                if (s < 12) {
                    return new LocalDate(this.year, s + 1, (int) (j2 - jLengthOfMonth));
                }
                ChronoField.YEAR.checkValidValue(this.year + 1);
                return new LocalDate(this.year + 1, 1, (int) (j2 - jLengthOfMonth));
            }
        }
        long epochDay = toEpochDay();
        long j3 = epochDay + j;
        if ((j ^ epochDay) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((epochDay ^ j3) < 0) {
            z2 = false;
        }
        if (z | z2) {
            return ofEpochDay(j3);
        }
        throw new ArithmeticException();
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        long j;
        long j2;
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            if (chronoField.isDateBased()) {
                int i = C2375411Hs0.LIZ[chronoField.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return interfaceC2375211Hrg.range();
                            }
                            if (getYear() <= 0) {
                                j2 = 1000000000;
                            } else {
                                j2 = 999999999;
                            }
                            return ValueRange.of(1L, j2);
                        }
                        if (getMonth() == Month.FEBRUARY && !isLeapYear()) {
                            j = 4;
                        } else {
                            j = 5;
                        }
                        return ValueRange.of(1L, j);
                    }
                    return ValueRange.of(1L, lengthOfYear());
                }
                return ValueRange.of(1L, lengthOfMonth());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported field: ");
            sb.append(interfaceC2375211Hrg);
            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    public static LocalDate parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (LocalDate) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsT
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return LocalDate.from(interfaceC2375081HrT);
            }
        });
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDate minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    public long toEpochSecond(LocalTime localTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localTime, "time");
        Objects.requireNonNull(zoneOffset, "offset");
        return ((toEpochDay() * 86400) + localTime.toSecondOfDay()) - zoneOffset.getTotalSeconds();
    }

    public static LocalDate ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        long epochSecond = instant.getEpochSecond() + zoneId.getRules().getOffset(instant).getTotalSeconds();
        long j = 86400;
        long j2 = epochSecond / j;
        if (epochSecond - (j * j2) != 0 && (((j ^ epochSecond) >> 63) | 1) < 0) {
            j2--;
        }
        return ofEpochDay(j2);
    }

    public static LocalDate ofYearDay(int i, int i2) {
        long j = i;
        ChronoField.YEAR.checkValidValue(j);
        ChronoField.DAY_OF_YEAR.checkValidValue(i2);
        boolean zIsLeapYear = IsoChronology.INSTANCE.isLeapYear(j);
        if (i2 == 366 && !zIsLeapYear) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid date 'DayOfYear 366' as '");
            sb.append(i);
            sb.append("' is not a leap year");
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
        Month monthOf = Month.of(((i2 - 1) / 31) + 1);
        if (i2 > (monthOf.firstDayOfYear(zIsLeapYear) + monthOf.length(zIsLeapYear)) - 1) {
            monthOf = monthOf.plus(1L);
        }
        return new LocalDate(i, monthOf.getValue(), (i2 - monthOf.firstDayOfYear(zIsLeapYear)) + 1);
    }

    public LocalDateTime atTime(int i, int i2) {
        return atTime(LocalTime.of(i, i2));
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        LocalDate localDateFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            switch (C2375411Hs0.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return daysUntil(localDateFrom);
                case 2:
                    return daysUntil(localDateFrom) / 7;
                case 3:
                    return LJ(localDateFrom);
                case 4:
                    return LJ(localDateFrom) / 12;
                case 5:
                    return LJ(localDateFrom) / 120;
                case 6:
                    return LJ(localDateFrom) / 1200;
                case 7:
                    return LJ(localDateFrom) / 12000;
                case 8:
                    ChronoField chronoField = ChronoField.ERA;
                    return localDateFrom.getLong(chronoField) - getLong(chronoField);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return interfaceC2375501Hs9.between(this, localDateFrom);
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDate with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            chronoField.checkValidValue(j);
            switch (C2375411Hs0.LIZ[chronoField.ordinal()]) {
                case 1:
                    return withDayOfMonth((int) j);
                case 2:
                    return withDayOfYear((int) j);
                case 3:
                    return plusWeeks(j - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH));
                case 4:
                    if (this.year < 1) {
                        j = 1 - j;
                    }
                    return withYear((int) j);
                case 5:
                    return plusDays(j - getDayOfWeek().getValue());
                case 6:
                    return plusDays(j - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case 7:
                    return plusDays(j - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return ofEpochDay(j);
                case 9:
                    return plusWeeks(j - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR));
                case 10:
                    return withMonth((int) j);
                case 11:
                    return plusMonths(j - LIZLLL());
                case 12:
                    return withYear((int) j);
                case 13:
                    if (getLong(ChronoField.ERA) == j) {
                        return this;
                    }
                    return withYear(1 - this.year);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return (LocalDate) interfaceC2375211Hrg.adjustInto(this, j);
    }

    public Stream<LocalDate> datesUntil(LocalDate localDate, Period period) {
        int i;
        boolean z;
        long jLIZLLL;
        long jLIZLLL2;
        String str;
        if (!period.isZero()) {
            long epochDay = localDate.toEpochDay();
            final long epochDay2 = toEpochDay();
            long j = epochDay - epochDay2;
            final long totalMonths = period.toTotalMonths();
            final long days = period.getDays();
            if (totalMonths >= 0 ? totalMonths <= 0 || days >= 0 : days <= 0) {
                if (j == 0) {
                    return Stream.empty();
                }
                if (totalMonths <= 0 && days <= 0) {
                    i = -1;
                } else {
                    i = 1;
                }
                boolean z2 = false;
                if (i < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j < 0) {
                    z2 = true;
                }
                if (z ^ z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(localDate);
                    if (i < 0) {
                        str = " > ";
                    } else {
                        str = " < ";
                    }
                    sb.append(str);
                    sb.append(this);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                if (totalMonths == 0) {
                    return LongStream.rangeClosed(0L, (j - i) / days).mapToObj(new LongFunction() { // from class: X.1HsR
                        @Override // java.util.function.LongFunction
                        public final Object apply(long j2) {
                            long j3 = epochDay2;
                            long j4 = days;
                            LocalDate localDate2 = LocalDate.MIN;
                            Long.signum(j2);
                            return LocalDate.ofEpochDay(j3 + (j2 * j4));
                        }
                    });
                }
                long j2 = ((j * 1600) / ((48699 * totalMonths) + (1600 * days))) + 1;
                long j3 = totalMonths * j2;
                long j4 = days * j2;
                if (totalMonths > 0) {
                    jLIZLLL = MAX.LIZLLL();
                    jLIZLLL2 = LIZLLL();
                } else {
                    jLIZLLL = LIZLLL();
                    jLIZLLL2 = MIN.LIZLLL();
                }
                long j5 = jLIZLLL - jLIZLLL2;
                long j6 = i;
                if (j3 * j6 > j5 || (plusMonths(j3).toEpochDay() + j4) * j6 >= epochDay * j6) {
                    j2--;
                    long j7 = j3 - totalMonths;
                    long j8 = j4 - days;
                    if (j7 * j6 > j5 || (plusMonths(j7).toEpochDay() + j8) * j6 >= epochDay * j6) {
                        j2--;
                    }
                }
                return LongStream.rangeClosed(0L, j2).mapToObj(new LongFunction() { // from class: X.1HsS
                    @Override // java.util.function.LongFunction
                    public final Object apply(long j9) {
                        LocalDate localDate2 = this.LIZ;
                        long j10 = totalMonths;
                        long j11 = days;
                        LocalDate localDate3 = LocalDate.MIN;
                        return localDate2.plusMonths(j10 * j9).plusDays(j11 * j9);
                    }
                });
            }
            throw new IllegalArgumentException("period months and days are of opposite sign");
        }
        throw new IllegalArgumentException("step is zero");
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDate plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        long j4;
        boolean z4;
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            boolean z5 = false;
            switch (C2375411Hs0.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return plusDays(j);
                case 2:
                    return plusWeeks(j);
                case 3:
                    return plusMonths(j);
                case 4:
                    return plusYears(j);
                case 5:
                    long j5 = 10;
                    int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j5) + Long.numberOfLeadingZeros(~j5);
                    if (iNumberOfLeadingZeros > 65) {
                        j2 = j * j5;
                    } else {
                        if (iNumberOfLeadingZeros >= 64) {
                            if (j >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (j5 != Long.MIN_VALUE) {
                                z5 = true;
                            }
                            if (z5 | z) {
                                long j6 = j * j5;
                                if (j == 0 || j6 / j == j5) {
                                    j2 = j6;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusYears(j2);
                case 6:
                    long j7 = 100;
                    int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j7) + Long.numberOfLeadingZeros(~j7);
                    if (iNumberOfLeadingZeros2 > 65) {
                        j3 = j * j7;
                    } else {
                        if (iNumberOfLeadingZeros2 >= 64) {
                            if (j >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (j7 != Long.MIN_VALUE) {
                                z5 = true;
                            }
                            if (z5 | z2) {
                                long j8 = j * j7;
                                if (j == 0 || j8 / j == j7) {
                                    j3 = j8;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusYears(j3);
                case 7:
                    long j9 = 1000;
                    int iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j9) + Long.numberOfLeadingZeros(~j9);
                    if (iNumberOfLeadingZeros3 > 65) {
                        j4 = j * j9;
                    } else {
                        if (iNumberOfLeadingZeros3 >= 64) {
                            if (j >= 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j9 != Long.MIN_VALUE) {
                                z5 = true;
                            }
                            if (z5 | z3) {
                                long j10 = j * j9;
                                if (j == 0 || j10 / j == j9) {
                                    j4 = j10;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusYears(j4);
                case 8:
                    ChronoField chronoField = ChronoField.ERA;
                    long j11 = getLong(chronoField);
                    long j12 = j11 + j;
                    if ((j ^ j11) < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((j11 ^ j12) >= 0) {
                        z5 = true;
                    }
                    if (z4 | z5) {
                        return with((InterfaceC2375211Hrg) chronoField, j12);
                    }
                    throw new ArithmeticException();
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return (LocalDate) interfaceC2375501Hs9.addTo(this, j);
    }

    public LocalDate(int i, int i2, int i3) {
        this.year = i;
        this.month = (short) i2;
        this.day = (short) i3;
    }

    public static LocalDate of(int i, int i2, int i3) {
        ChronoField.YEAR.checkValidValue(i);
        ChronoField.MONTH_OF_YEAR.checkValidValue(i2);
        ChronoField.DAY_OF_MONTH.checkValidValue(i3);
        return LIZIZ(i, i2, i3);
    }

    public static LocalDate LJFF(int i, int i2, int i3) {
        int i4;
        if (i2 != 2) {
            if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
                i3 = Math.min(i3, 30);
            }
        } else {
            if (IsoChronology.INSTANCE.isLeapYear(i)) {
                i4 = 29;
            } else {
                i4 = 28;
            }
            i3 = Math.min(i3, i4);
        }
        return new LocalDate(i, i2, i3);
    }

    public static LocalDate of(int i, Month month, int i2) {
        ChronoField.YEAR.checkValidValue(i);
        Objects.requireNonNull(month, "month");
        ChronoField.DAY_OF_MONTH.checkValidValue(i2);
        return LIZIZ(i, month.getValue(), i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0019, code lost:
    
        if (r6 > r0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static bytedance.jvm.time.LocalDate LIZIZ(int r4, int r5, int r6) {
        /*
            r0 = 28
            if (r6 <= r0) goto L72
            r0 = 2
            r3 = 29
            if (r5 == r0) goto L3b
            r0 = 4
            if (r5 == r0) goto L38
            r0 = 6
            if (r5 == r0) goto L38
            r0 = 9
            if (r5 == r0) goto L38
            r0 = 11
            if (r5 == r0) goto L38
            r0 = 31
        L19:
            if (r6 <= r0) goto L72
        L1b:
            if (r6 != r3) goto L47
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Invalid date 'February 29' as '"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "' is not a leap year"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L38:
            r0 = 30
            goto L19
        L3b:
            bytedance.jvm.time.chrono.IsoChronology r2 = bytedance.jvm.time.chrono.IsoChronology.INSTANCE
            long r0 = (long) r4
            boolean r0 = r2.isLeapYear(r0)
            if (r0 == 0) goto L1b
            r0 = 29
            goto L19
        L47:
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Invalid date '"
            r1.append(r0)
            bytedance.jvm.time.Month r0 = bytedance.jvm.time.Month.of(r5)
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = "'"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L72:
            bytedance.jvm.time.LocalDate r0 = new bytedance.jvm.time.LocalDate
            r0.<init>(r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.LocalDate.LIZIZ(int, int, int):bytedance.jvm.time.LocalDate");
    }

    public LocalDateTime atTime(int i, int i2, int i3) {
        return atTime(LocalTime.of(i, i2, i3));
    }

    public LocalDateTime atTime(int i, int i2, int i3, int i4) {
        return atTime(LocalTime.of(i, i2, i3, i4));
    }
}
