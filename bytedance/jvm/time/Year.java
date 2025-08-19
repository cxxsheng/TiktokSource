package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375171Hrc;
import X.C2375201Hrf;
import X.C2375451Hs4;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.Year;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.SignStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class Year implements InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<Year>, Serializable {
    public static final C2374961HrH PARSER;
    public static final long serialVersionUID = -23038383694477807L;
    public final int year;

    public int getValue() {
        return this.year;
    }

    public int hashCode() {
        return this.year;
    }

    private Object writeReplace() {
        return new Ser((byte) 11, this);
    }

    public boolean isLeap() {
        return isLeap(this.year);
    }

    public String toString() {
        return Integer.toString(this.year);
    }

    public int length() {
        if (isLeap()) {
            return 366;
        }
        return 365;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LJI(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD);
        PARSER = dateTimeFormatterBuilder.LJIIL();
    }

    public static Year now() {
        return now(Clock.systemDefaultZone());
    }

    public Year(int i) {
        this.year = i;
    }

    public static Year parse(CharSequence charSequence) {
        return parse(charSequence, PARSER);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public LocalDate atDay(int i) {
        return LocalDate.ofYearDay(this.year, i);
    }

    public YearMonth atMonth(int i) {
        return YearMonth.of(this.year, i);
    }

    public LocalDate atMonthDay(MonthDay monthDay) {
        return monthDay.atYear(this.year);
    }

    public void writeExternal(DataOutput dataOutput) {
        dataOutput.writeInt(this.year);
    }

    public static Year now(Clock clock) {
        return of(LocalDate.now(clock).getYear());
    }

    public static Year of(int i) {
        ChronoField.YEAR.checkValidValue(i);
        return new Year(i);
    }

    public static Year readExternal(DataInput dataInput) {
        return of(dataInput.readInt());
    }

    public YearMonth atMonth(Month month) {
        return YearMonth.of(this.year, month);
    }

    @Override // java.lang.Comparable
    public int compareTo(Year year) {
        return this.year - year.year;
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return range(interfaceC2375211Hrg).checkValidIntValue(getLong(interfaceC2375211Hrg), interfaceC2375211Hrg);
    }

    public boolean isAfter(Year year) {
        if (this.year > year.year) {
            return true;
        }
        return false;
    }

    public boolean isBefore(Year year) {
        if (this.year < year.year) {
            return true;
        }
        return false;
    }

    public boolean isValidMonthDay(MonthDay monthDay) {
        if (monthDay != null && monthDay.isValidYear(this.year)) {
            return true;
        }
        return false;
    }

    public static boolean isLeap(long j) {
        if ((3 & j) == 0) {
            if (j % 100 != 0 || j % 400 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Year now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        if (C2375171Hrc.LIZLLL(interfaceC2375371Hrw).equals(IsoChronology.INSTANCE)) {
            return interfaceC2375371Hrw.with(ChronoField.YEAR, this.year);
        }
        throw new DateTimeException("Adjustment only supported on ISO date-time");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Year) && this.year == ((Year) obj).year) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.YEAR || interfaceC2375211Hrg == ChronoField.YEAR_OF_ERA || interfaceC2375211Hrg == ChronoField.ERA) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public Year minusYears(long j) {
        if (j == Long.MIN_VALUE) {
            return plusYears(Long.MAX_VALUE).plusYears(1L);
        }
        return plusYears(-j);
    }

    public Year plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (Year) interfaceC2375381Hrx.addTo(this);
    }

    public Year plusYears(long j) {
        if (j == 0) {
            return this;
        }
        return of(ChronoField.YEAR.checkValidIntValue(this.year + j));
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
            return (R) IsoChronology.INSTANCE;
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return (R) ChronoUnit.YEARS;
        }
        return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        long j;
        if (interfaceC2375211Hrg == ChronoField.YEAR_OF_ERA) {
            if (this.year <= 0) {
                j = 1000000000;
            } else {
                j = 999999999;
            }
            return ValueRange.of(1L, j);
        }
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375371Hrw
    public Year with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return (Year) interfaceC2375531HsC.adjustInto(this);
    }

    @Override // X.InterfaceC2375371Hrw
    public boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            if (interfaceC2375501Hs9 == ChronoUnit.YEARS || interfaceC2375501Hs9 == ChronoUnit.DECADES || interfaceC2375501Hs9 == ChronoUnit.CENTURIES || interfaceC2375501Hs9 == ChronoUnit.MILLENNIA || interfaceC2375501Hs9 == ChronoUnit.ERAS) {
                return true;
            }
            return false;
        }
        if (interfaceC2375501Hs9 != null && interfaceC2375501Hs9.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public Year minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (Year) interfaceC2375381Hrx.subtractFrom(this);
    }

    public static Year from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof Year) {
            return (Year) interfaceC2375081HrT;
        }
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        try {
            if (!IsoChronology.INSTANCE.equals(C2375171Hrc.LIZLLL(interfaceC2375081HrT))) {
                interfaceC2375081HrT = LocalDate.from(interfaceC2375081HrT);
            }
            return of(interfaceC2375081HrT.get(ChronoField.YEAR));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain Year from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375451Hs4.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (this.year < 1) {
                            i2 = 0;
                        }
                        return i2;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                }
                return this.year;
            }
            int i3 = this.year;
            if (i3 < 1) {
                i3 = 1 - i3;
            }
            return i3;
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    public static Year parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (Year) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsZ
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return Year.from(interfaceC2375081HrT);
            }
        });
    }

    @Override // X.InterfaceC2375371Hrw
    public Year minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        Year yearFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            long j = yearFrom.year - this.year;
            int i = C2375451Hs4.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                ChronoField chronoField = ChronoField.ERA;
                                return yearFrom.getLong(chronoField) - getLong(chronoField);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unsupported unit: ");
                            sb.append(interfaceC2375501Hs9);
                            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                        }
                        return j / 1000;
                    }
                    return j / 100;
                }
                return j / 10;
            }
            return j;
        }
        return interfaceC2375501Hs9.between(this, yearFrom);
    }

    @Override // X.InterfaceC2375371Hrw
    public Year with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            chronoField.checkValidValue(j);
            int i = C2375451Hs4.LIZ[chronoField.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (getLong(ChronoField.ERA) == j) {
                            return this;
                        }
                        return of(1 - this.year);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                }
                return of((int) j);
            }
            if (this.year < 1) {
                j = 1 - j;
            }
            return of((int) j);
        }
        return (Year) interfaceC2375211Hrg.adjustInto(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public Year plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        long j4;
        boolean z4;
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            int i = C2375451Hs4.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()];
            boolean z5 = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                ChronoField chronoField = ChronoField.ERA;
                                long j5 = getLong(chronoField);
                                long j6 = j5 + j;
                                if ((j ^ j5) < 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if ((j5 ^ j6) < 0) {
                                    z5 = false;
                                }
                                if (z4 | z5) {
                                    return with((InterfaceC2375211Hrg) chronoField, j6);
                                }
                                throw new ArithmeticException();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unsupported unit: ");
                            sb.append(interfaceC2375501Hs9);
                            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                        }
                        long j7 = 1000;
                        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j7) + Long.numberOfLeadingZeros(~j7);
                        if (iNumberOfLeadingZeros > 65) {
                            j4 = j * j7;
                        } else {
                            if (iNumberOfLeadingZeros >= 64) {
                                if (j >= 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j7 == Long.MIN_VALUE) {
                                    z5 = false;
                                }
                                if (z5 | z3) {
                                    long j8 = j * j7;
                                    if (j == 0 || j8 / j == j7) {
                                        j4 = j8;
                                    }
                                }
                            }
                            throw new ArithmeticException();
                        }
                        return plusYears(j4);
                    }
                    long j9 = 100;
                    int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j9) + Long.numberOfLeadingZeros(~j9);
                    if (iNumberOfLeadingZeros2 > 65) {
                        j3 = j * j9;
                    } else {
                        if (iNumberOfLeadingZeros2 >= 64) {
                            if (j >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (j9 == Long.MIN_VALUE) {
                                z5 = false;
                            }
                            if (z5 | z2) {
                                long j10 = j * j9;
                                if (j == 0 || j10 / j == j9) {
                                    j3 = j10;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusYears(j3);
                }
                long j11 = 10;
                int iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j11);
                if (iNumberOfLeadingZeros3 > 65) {
                    j2 = j * j11;
                } else {
                    if (iNumberOfLeadingZeros3 >= 64) {
                        if (j >= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j11 == Long.MIN_VALUE) {
                            z5 = false;
                        }
                        if (z5 | z) {
                            long j12 = j * j11;
                            if (j == 0 || j12 / j == j11) {
                                j2 = j12;
                            }
                        }
                    }
                    throw new ArithmeticException();
                }
                return plusYears(j2);
            }
            return plusYears(j);
        }
        return (Year) interfaceC2375501Hs9.addTo(this, j);
    }
}
