package bytedance.jvm.time.chrono;

import X.C2374961HrH;
import X.C2375201Hrf;
import X.C2375431Hs2;
import X.C2375521HsB;
import X.C2375541HsD;
import X.InterfaceC2374931HrE;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375281Hrn;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375401Hrz;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public abstract class ChronoLocalDateImpl<D extends InterfaceC2375221Hrh> implements InterfaceC2375221Hrh, InterfaceC2375371Hrw, InterfaceC2375531HsC, Serializable {
    public static final long serialVersionUID = 6282433883239719096L;

    @Override // X.InterfaceC2375531HsC
    public /* bridge */ /* synthetic */ InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return C2375541HsD.LIZ(this, interfaceC2375371Hrw);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZIZ(this, interfaceC2375221Hrh);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375221Hrh
    public abstract /* synthetic */ InterfaceC2375281Hrn getChronology();

    @Override // X.InterfaceC2375081HrT
    public abstract /* synthetic */ long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg);

    public /* bridge */ /* synthetic */ boolean isAfter(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZJ(this, interfaceC2375221Hrh);
    }

    public /* bridge */ /* synthetic */ boolean isBefore(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZLLL(this, interfaceC2375221Hrh);
    }

    public /* bridge */ /* synthetic */ boolean isEqual(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LJ(this, interfaceC2375221Hrh);
    }

    @Override // X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ boolean isLeapYear() {
        return C2375541HsD.LJFF(this);
    }

    @Override // X.InterfaceC2375221Hrh, X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375541HsD.LJI(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375371Hrw
    public /* bridge */ /* synthetic */ boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return C2375541HsD.LJII(this, interfaceC2375501Hs9);
    }

    public abstract /* synthetic */ int lengthOfMonth();

    public abstract D plusDays(long j);

    public abstract D plusMonths(long j);

    public abstract D plusYears(long j);

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ Object query(InterfaceC2374941HrF interfaceC2374941HrF) {
        return C2375541HsD.LJIIIIZZ(this, interfaceC2374941HrF);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    public abstract /* synthetic */ InterfaceC2375401Hrz until(InterfaceC2375221Hrh interfaceC2375221Hrh);

    @Override // X.InterfaceC2375221Hrh
    public long toEpochDay() {
        return getLong(ChronoField.EPOCH_DAY);
    }

    @Override // X.InterfaceC2375221Hrh
    public InterfaceC2374931HrE getEra() {
        return getChronology().eraOf(get(ChronoField.ERA));
    }

    public int lengthOfYear() {
        if (isLeapYear()) {
            return 366;
        }
        return 365;
    }

    @Override // X.InterfaceC2375221Hrh
    public int hashCode() {
        long epochDay = toEpochDay();
        return ((int) (epochDay ^ (epochDay >>> 32))) ^ getChronology().hashCode();
    }

    @Override // X.InterfaceC2375221Hrh
    public String toString() {
        String str;
        long j = getLong(ChronoField.YEAR_OF_ERA);
        long j2 = getLong(ChronoField.MONTH_OF_YEAR);
        long j3 = getLong(ChronoField.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(getChronology().toString());
        sb.append(" ");
        sb.append(getEra());
        sb.append(" ");
        sb.append(j);
        String str2 = "-0";
        if (j2 < 10) {
            str = "-0";
        } else {
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        sb.append(str);
        sb.append(j2);
        if (j3 >= 10) {
            str2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        sb.append(str2);
        sb.append(j3);
        return sb.toString();
    }

    @Override // X.InterfaceC2375221Hrh
    public InterfaceC2375241Hrj atTime(LocalTime localTime) {
        return ChronoLocalDateTimeImpl.of(this, localTime);
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    @Override // X.InterfaceC2375221Hrh
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC2375221Hrh) && compareTo((InterfaceC2375221Hrh) obj) == 0) {
            return true;
        }
        return false;
    }

    public D minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return (D) ((ChronoLocalDateImpl) plusDays(Long.MAX_VALUE)).plusDays(1L);
        }
        return (D) plusDays(-j);
    }

    public D minusMonths(long j) {
        if (j == Long.MIN_VALUE) {
            return (D) ((ChronoLocalDateImpl) plusMonths(Long.MAX_VALUE)).plusMonths(1L);
        }
        return (D) plusMonths(-j);
    }

    public D minusWeeks(long j) {
        if (j == Long.MIN_VALUE) {
            return (D) ((ChronoLocalDateImpl) plusWeeks(Long.MAX_VALUE)).plusWeeks(1L);
        }
        return (D) plusWeeks(-j);
    }

    public D minusYears(long j) {
        if (j == Long.MIN_VALUE) {
            return (D) ((ChronoLocalDateImpl) plusYears(Long.MAX_VALUE)).plusYears(1L);
        }
        return (D) plusYears(-j);
    }

    @Override // 
    /* renamed from: plus */
    public D mo116plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (D) ensureValid(getChronology(), interfaceC2375381Hrx.addTo(this));
    }

    @Override // X.InterfaceC2375371Hrw
    public D with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return (D) ensureValid(getChronology(), interfaceC2375531HsC.adjustInto(this));
    }

    public final long LIZIZ(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        if (getChronology().range(ChronoField.MONTH_OF_YEAR).getMaximum() == 12) {
            ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
            long j = getLong(chronoField) * 32;
            ChronoField chronoField2 = ChronoField.DAY_OF_MONTH;
            return (((interfaceC2375221Hrh.getLong(chronoField) * 32) + interfaceC2375221Hrh.get(chronoField2)) - (j + get(chronoField2))) / 32;
        }
        throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
    }

    @Override // 
    /* renamed from: minus */
    public D mo115minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (D) ensureValid(getChronology(), interfaceC2375381Hrx.subtractFrom(this));
    }

    public D plusWeeks(long j) {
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
        return (D) plusDays(j2);
    }

    @Override // X.InterfaceC2375371Hrw
    public D minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return (D) ensureValid(getChronology(), C2375521HsB.LIZ(this, j, interfaceC2375501Hs9));
    }

    public static <D extends InterfaceC2375221Hrh> D ensureValid(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2375371Hrw interfaceC2375371Hrw) {
        D d = (D) interfaceC2375371Hrw;
        if (interfaceC2375281Hrn.equals(d.getChronology())) {
            return d;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Chronology mismatch, expected: ");
        sb.append(interfaceC2375281Hrn.getId());
        sb.append(", actual: ");
        sb.append(d.getChronology().getId());
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375371Hrw
    public D with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (!(interfaceC2375211Hrg instanceof ChronoField)) {
            return (D) ensureValid(getChronology(), interfaceC2375211Hrg.adjustInto(this, j));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported field: ");
        sb.append(interfaceC2375211Hrg);
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375221Hrh, X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        Objects.requireNonNull(interfaceC2375371Hrw, "endExclusive");
        InterfaceC2375221Hrh interfaceC2375221HrhDate = getChronology().date(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            switch (C2375431Hs2.LIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return interfaceC2375221HrhDate.toEpochDay() - toEpochDay();
                case 2:
                    return (interfaceC2375221HrhDate.toEpochDay() - toEpochDay()) / 7;
                case 3:
                    return LIZIZ(interfaceC2375221HrhDate);
                case 4:
                    return LIZIZ(interfaceC2375221HrhDate) / 12;
                case 5:
                    return LIZIZ(interfaceC2375221HrhDate) / 120;
                case 6:
                    return LIZIZ(interfaceC2375221HrhDate) / 1200;
                case 7:
                    return LIZIZ(interfaceC2375221HrhDate) / 12000;
                case 8:
                    ChronoField chronoField = ChronoField.ERA;
                    return interfaceC2375221HrhDate.getLong(chronoField) - getLong(chronoField);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        Objects.requireNonNull(interfaceC2375501Hs9, "unit");
        return interfaceC2375501Hs9.between(this, interfaceC2375221HrhDate);
    }

    @Override // X.InterfaceC2375371Hrw
    public D plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        long j4;
        boolean z4;
        long j5;
        boolean z5;
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            boolean z6 = false;
            switch (C2375431Hs2.LIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return (D) plusDays(j);
                case 2:
                    long j6 = 7;
                    int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j6) + Long.numberOfLeadingZeros(~j6);
                    if (iNumberOfLeadingZeros > 65) {
                        j2 = j * j6;
                    } else {
                        if (iNumberOfLeadingZeros >= 64) {
                            if (j >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (j6 != Long.MIN_VALUE) {
                                z6 = true;
                            }
                            if (z6 | z) {
                                long j7 = j * j6;
                                if (j == 0 || j7 / j == j6) {
                                    j2 = j7;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return (D) plusDays(j2);
                case 3:
                    return (D) plusMonths(j);
                case 4:
                    return (D) plusYears(j);
                case 5:
                    long j8 = 10;
                    int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j8) + Long.numberOfLeadingZeros(~j8);
                    if (iNumberOfLeadingZeros2 > 65) {
                        j3 = j * j8;
                    } else {
                        if (iNumberOfLeadingZeros2 >= 64) {
                            if (j >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (j8 != Long.MIN_VALUE) {
                                z6 = true;
                            }
                            if (z6 | z2) {
                                long j9 = j * j8;
                                if (j == 0 || j9 / j == j8) {
                                    j3 = j9;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return (D) plusYears(j3);
                case 6:
                    long j10 = 100;
                    int iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j10);
                    if (iNumberOfLeadingZeros3 > 65) {
                        j4 = j * j10;
                    } else {
                        if (iNumberOfLeadingZeros3 >= 64) {
                            if (j >= 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j10 != Long.MIN_VALUE) {
                                z6 = true;
                            }
                            if (z6 | z3) {
                                long j11 = j * j10;
                                if (j == 0 || j11 / j == j10) {
                                    j4 = j11;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return (D) plusYears(j4);
                case 7:
                    long j12 = 1000;
                    int iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j12) + Long.numberOfLeadingZeros(~j12);
                    if (iNumberOfLeadingZeros4 > 65) {
                        j5 = j * j12;
                    } else {
                        if (iNumberOfLeadingZeros4 >= 64) {
                            if (j >= 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (j12 != Long.MIN_VALUE) {
                                z6 = true;
                            }
                            if (z6 | z4) {
                                long j13 = j * j12;
                                if (j == 0 || j13 / j == j12) {
                                    j5 = j13;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return (D) plusYears(j5);
                case 8:
                    ChronoField chronoField = ChronoField.ERA;
                    long j14 = getLong(chronoField);
                    long j15 = j14 + j;
                    if ((j ^ j14) < 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((j14 ^ j15) >= 0) {
                        z6 = true;
                    }
                    if (z5 | z6) {
                        return (D) with((InterfaceC2375211Hrg) chronoField, j15);
                    }
                    throw new ArithmeticException();
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return (D) ensureValid(getChronology(), interfaceC2375501Hs9.addTo(this, j));
    }
}
