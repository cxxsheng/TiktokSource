package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375171Hrc;
import X.C2375201Hrf;
import X.C2375441Hs3;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.YearMonth;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.SignStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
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
public final class YearMonth implements InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<YearMonth>, Serializable {
    public static final C2374961HrH PARSER;
    public static final long serialVersionUID = 4183400860270640070L;
    public final int month;
    public final int year;

    public int getMonthValue() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    private Object writeReplace() {
        return new Ser((byte) 12, this);
    }

    public Month getMonth() {
        return Month.of(this.month);
    }

    public int hashCode() {
        return this.year ^ (this.month << 27);
    }

    public final long LIZIZ() {
        return ((this.year * 12) + this.month) - 1;
    }

    public LocalDate atEndOfMonth() {
        return LocalDate.of(this.year, this.month, lengthOfMonth());
    }

    public boolean isLeapYear() {
        return IsoChronology.INSTANCE.isLeapYear(this.year);
    }

    public int lengthOfMonth() {
        return getMonth().length(isLeapYear());
    }

    public int lengthOfYear() {
        if (isLeapYear()) {
            return 366;
        }
        return 365;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LJI(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD);
        dateTimeFormatterBuilder.LIZJ('-');
        dateTimeFormatterBuilder.LJIIIIZZ(ChronoField.MONTH_OF_YEAR, 2);
        PARSER = dateTimeFormatterBuilder.LJIIL();
    }

    public static YearMonth now() {
        return now(Clock.systemDefaultZone());
    }

    public String toString() {
        String str;
        int iAbs = Math.abs(this.year);
        StringBuilder sb = new StringBuilder(9);
        if (iAbs < 1000) {
            int i = this.year;
            if (i < 0) {
                sb.append(i - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i + 10000);
                sb.deleteCharAt(0);
            }
        } else {
            sb.append(this.year);
        }
        if (this.month < 10) {
            str = "-0";
        } else {
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        sb.append(str);
        sb.append(this.month);
        return sb.toString();
    }

    public static YearMonth parse(CharSequence charSequence) {
        return parse(charSequence, PARSER);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static YearMonth now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static YearMonth readExternal(DataInput dataInput) {
        return of(dataInput.readInt(), dataInput.readByte());
    }

    public LocalDate atDay(int i) {
        return LocalDate.of(this.year, this.month, i);
    }

    @Override // java.lang.Comparable
    public int compareTo(YearMonth yearMonth) {
        int i = this.year - yearMonth.year;
        if (i == 0) {
            return this.month - yearMonth.month;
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

    public boolean isAfter(YearMonth yearMonth) {
        if (compareTo(yearMonth) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(YearMonth yearMonth) {
        if (compareTo(yearMonth) < 0) {
            return true;
        }
        return false;
    }

    public boolean isValidDay(int i) {
        if (i >= 1 && i <= lengthOfMonth()) {
            return true;
        }
        return false;
    }

    public YearMonth withMonth(int i) {
        ChronoField.MONTH_OF_YEAR.checkValidValue(i);
        return LIZJ(this.year, i);
    }

    public YearMonth withYear(int i) {
        ChronoField.YEAR.checkValidValue(i);
        return LIZJ(i, this.month);
    }

    public void writeExternal(DataOutput dataOutput) {
        dataOutput.writeInt(this.year);
        dataOutput.writeByte(this.month);
    }

    public static YearMonth now(Clock clock) {
        LocalDate localDateNow = LocalDate.now(clock);
        return of(localDateNow.getYear(), localDateNow.getMonth());
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        if (C2375171Hrc.LIZLLL(interfaceC2375371Hrw).equals(IsoChronology.INSTANCE)) {
            return interfaceC2375371Hrw.with(ChronoField.PROLEPTIC_MONTH, LIZIZ());
        }
        throw new DateTimeException("Adjustment only supported on ISO date-time");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YearMonth)) {
            return false;
        }
        YearMonth yearMonth = (YearMonth) obj;
        if (this.year == yearMonth.year && this.month == yearMonth.month) {
            return true;
        }
        return false;
    }

    public YearMonth minusMonths(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMonths(Long.MAX_VALUE).plusMonths(1L);
        }
        return plusMonths(-j);
    }

    public YearMonth minusYears(long j) {
        if (j == Long.MIN_VALUE) {
            return plusYears(Long.MAX_VALUE).plusYears(1L);
        }
        return plusYears(-j);
    }

    public YearMonth plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (YearMonth) interfaceC2375381Hrx.addTo(this);
    }

    public YearMonth plusYears(long j) {
        if (j == 0) {
            return this;
        }
        return LIZJ(ChronoField.YEAR.checkValidIntValue(this.year + j), this.month);
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
            return (R) IsoChronology.INSTANCE;
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return (R) ChronoUnit.MONTHS;
        }
        return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        long j;
        if (interfaceC2375211Hrg == ChronoField.YEAR_OF_ERA) {
            if (getYear() <= 0) {
                j = 1000000000;
            } else {
                j = 999999999;
            }
            return ValueRange.of(1L, j);
        }
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375371Hrw
    public YearMonth with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return (YearMonth) interfaceC2375531HsC.adjustInto(this);
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.YEAR || interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR || interfaceC2375211Hrg == ChronoField.PROLEPTIC_MONTH || interfaceC2375211Hrg == ChronoField.YEAR_OF_ERA || interfaceC2375211Hrg == ChronoField.ERA) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public YearMonth minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (YearMonth) interfaceC2375381Hrx.subtractFrom(this);
    }

    public static YearMonth from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof YearMonth) {
            return (YearMonth) interfaceC2375081HrT;
        }
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        try {
            if (!IsoChronology.INSTANCE.equals(C2375171Hrc.LIZLLL(interfaceC2375081HrT))) {
                interfaceC2375081HrT = LocalDate.from(interfaceC2375081HrT);
            }
            return of(interfaceC2375081HrT.get(ChronoField.YEAR), interfaceC2375081HrT.get(ChronoField.MONTH_OF_YEAR));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain YearMonth from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        int i;
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i2 = C2375441Hs3.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            int i3 = 1;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                if (this.year < 1) {
                                    i3 = 0;
                                }
                                return i3;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unsupported field: ");
                            sb.append(interfaceC2375211Hrg);
                            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                        }
                        i = this.year;
                    } else {
                        int i4 = this.year;
                        if (i4 < 1) {
                            i4 = 1 - i4;
                        }
                        return i4;
                    }
                } else {
                    return LIZIZ();
                }
            } else {
                i = this.month;
            }
            return i;
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    @Override // X.InterfaceC2375371Hrw
    public boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            if (interfaceC2375501Hs9 == ChronoUnit.MONTHS || interfaceC2375501Hs9 == ChronoUnit.YEARS || interfaceC2375501Hs9 == ChronoUnit.DECADES || interfaceC2375501Hs9 == ChronoUnit.CENTURIES || interfaceC2375501Hs9 == ChronoUnit.MILLENNIA || interfaceC2375501Hs9 == ChronoUnit.ERAS) {
                return true;
            }
            return false;
        }
        if (interfaceC2375501Hs9 != null && interfaceC2375501Hs9.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public YearMonth plusMonths(long j) {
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
        return LIZJ(iCheckValidIntValue, ((int) j2) + 1);
    }

    public YearMonth(int i, int i2) {
        this.year = i;
        this.month = i2;
    }

    public static YearMonth of(int i, Month month) {
        Objects.requireNonNull(month, "month");
        return of(i, month.getValue());
    }

    public final YearMonth LIZJ(int i, int i2) {
        if (this.year == i && this.month == i2) {
            return this;
        }
        return new YearMonth(i, i2);
    }

    public static YearMonth of(int i, int i2) {
        ChronoField.YEAR.checkValidValue(i);
        ChronoField.MONTH_OF_YEAR.checkValidValue(i2);
        return new YearMonth(i, i2);
    }

    public static YearMonth parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (YearMonth) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1Hsa
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return YearMonth.from(interfaceC2375081HrT);
            }
        });
    }

    @Override // X.InterfaceC2375371Hrw
    public YearMonth minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        YearMonth yearMonthFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            long jLIZIZ = yearMonthFrom.LIZIZ() - LIZIZ();
            switch (C2375441Hs3.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return jLIZIZ;
                case 2:
                    return jLIZIZ / 12;
                case 3:
                    return jLIZIZ / 120;
                case 4:
                    return jLIZIZ / 1200;
                case 5:
                    return jLIZIZ / 12000;
                case 6:
                    ChronoField chronoField = ChronoField.ERA;
                    return yearMonthFrom.getLong(chronoField) - getLong(chronoField);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return interfaceC2375501Hs9.between(this, yearMonthFrom);
    }

    @Override // X.InterfaceC2375371Hrw
    public YearMonth with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            chronoField.checkValidValue(j);
            int i = C2375441Hs3.LIZ[chronoField.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                if (getLong(ChronoField.ERA) == j) {
                                    return this;
                                }
                                return withYear(1 - this.year);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unsupported field: ");
                            sb.append(interfaceC2375211Hrg);
                            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                        }
                        return withYear((int) j);
                    }
                    if (this.year < 1) {
                        j = 1 - j;
                    }
                    return withYear((int) j);
                }
                return plusMonths(j - LIZIZ());
            }
            return withMonth((int) j);
        }
        return (YearMonth) interfaceC2375211Hrg.adjustInto(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public YearMonth plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        long j4;
        boolean z4;
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            boolean z5 = false;
            switch (C2375441Hs3.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return plusMonths(j);
                case 2:
                    return plusYears(j);
                case 3:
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
                case 4:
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
                case 5:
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
                case 6:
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
        return (YearMonth) interfaceC2375501Hs9.addTo(this, j);
    }
}
