package bytedance.jvm.time.chrono;

import X.C2374961HrH;
import X.C2375201Hrf;
import X.C2375541HsD;
import X.C2375561HsF;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375401Hrz;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.Clock;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class HijrahDate extends ChronoLocalDateImpl<HijrahDate> {
    public static final long serialVersionUID = -5207853542612002020L;
    public final transient HijrahChronology a;
    public final transient int b;
    public final transient int c;
    public final transient int d;

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375531HsC
    public /* bridge */ /* synthetic */ InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return C2375541HsD.LIZ(this, interfaceC2375371Hrw);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZIZ(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public /* bridge */ /* synthetic */ boolean isAfter(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZJ(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public /* bridge */ /* synthetic */ boolean isBefore(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZLLL(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public /* bridge */ /* synthetic */ boolean isEqual(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LJ(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh, X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375541HsD.LJI(this, interfaceC2375211Hrg);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public /* bridge */ /* synthetic */ boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return C2375541HsD.LJII(this, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ Object query(InterfaceC2374941HrF interfaceC2374941HrF) {
        return C2375541HsD.LJIIIIZZ(this, interfaceC2374941HrF);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public HijrahChronology getChronology() {
        return this.a;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public HijrahEra getEra() {
        return HijrahEra.AH;
    }

    private Object writeReplace() {
        return new Ser((byte) 6, this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public final int LIZLLL() {
        return this.a.getDayOfYear(this.b, this.c) + this.d;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public boolean isLeapYear() {
        return this.a.isLeapYear(this.b);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public int lengthOfMonth() {
        return this.a.getMonthLength(this.b, this.c);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public int lengthOfYear() {
        return this.a.getYearLength(this.b);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public long toEpochDay() {
        return this.a.getEpochDay(this.b, this.c, this.d);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public int hashCode() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        return (((i << 11) + (i2 << 6)) + i3) ^ (getChronology().getId().hashCode() ^ (i & (-2048)));
    }

    public static HijrahDate now() {
        return now(Clock.systemDefaultZone());
    }

    public final int LIZJ() {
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
        return ((int) j3) + 1;
    }

    public static HijrahDate from(InterfaceC2375081HrT interfaceC2375081HrT) {
        return HijrahChronology.INSTANCE.date(interfaceC2375081HrT);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public final InterfaceC2375241Hrj<HijrahDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    public static HijrahDate now(Clock clock) {
        return ofEpochDay(HijrahChronology.INSTANCE, LocalDate.now(clock).toEpochDay());
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return compareTo(interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate minusDays(long j) {
        return (HijrahDate) super.minusDays(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate minusMonths(long j) {
        return (HijrahDate) super.minusMonths(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate minusWeeks(long j) {
        return (HijrahDate) super.minusWeeks(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate minusYears(long j) {
        return (HijrahDate) super.minusYears(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate plusDays(long j) {
        return new HijrahDate(this.a, toEpochDay() + j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate plusWeeks(long j) {
        return (HijrahDate) super.plusWeeks(j);
    }

    public static HijrahDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static HijrahDate readExternal(ObjectInput objectInput) {
        return ((HijrahChronology) objectInput.readObject()).date(objectInput.readInt(), (int) objectInput.readByte(), (int) objectInput.readByte());
    }

    public HijrahDate withVariant(HijrahChronology hijrahChronology) {
        if (this.a == hijrahChronology) {
            return this;
        }
        int dayOfYear = hijrahChronology.getDayOfYear(this.b, this.c);
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        if (i3 <= dayOfYear) {
            dayOfYear = i3;
        }
        return of(hijrahChronology, i, i2, dayOfYear);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HijrahDate)) {
            return false;
        }
        HijrahDate hijrahDate = (HijrahDate) obj;
        if (this.b == hijrahDate.b && this.c == hijrahDate.c && this.d == hijrahDate.d && getChronology().equals(hijrahDate.getChronology())) {
            return true;
        }
        return false;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate plusYears(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = this.b + ((int) j);
        int i = (int) j2;
        if (j2 == i) {
            return LJ(i, this.c, this.d);
        }
        throw new ArithmeticException();
    }

    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(getChronology());
        objectOutput.writeInt(get(ChronoField.YEAR));
        objectOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        objectOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    /* renamed from: minus, reason: merged with bridge method [inline-methods] */
    public HijrahDate mo115minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (HijrahDate) super.mo115minus(interfaceC2375381Hrx);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    /* renamed from: plus, reason: merged with bridge method [inline-methods] */
    public HijrahDate mo116plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (HijrahDate) super.mo116plus(interfaceC2375381Hrx);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public HijrahDate plusMonths(long j) {
        long j2 = 0;
        if (j == 0) {
            return this;
        }
        long j3 = (this.b * 12) + (this.c - 1) + j;
        HijrahChronology hijrahChronology = this.a;
        long j4 = j3 / 12;
        if (j3 - (12 * j4) != 0 && (((j3 ^ 12) >> 63) | 1) < 0) {
            j4--;
        }
        int iCheckValidYear = hijrahChronology.checkValidYear(j4);
        long j5 = j3 % 12;
        if (j5 != 0) {
            if ((((j3 ^ 12) >> 63) | 1) <= 0) {
                j5 += 12;
            }
            j2 = j5;
        }
        return LJ(iCheckValidYear, ((int) j2) + 1, this.d);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (isSupported(interfaceC2375211Hrg)) {
                ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
                int i = C2375561HsF.LIZ[chronoField.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return getChronology().range(chronoField);
                        }
                        return ValueRange.of(1L, 5L);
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

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public InterfaceC2375401Hrz until(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        HijrahDate hijrahDateDate = getChronology().date((InterfaceC2375081HrT) interfaceC2375221Hrh);
        long j = ((hijrahDateDate.b - this.b) * 12) + (hijrahDateDate.c - this.c);
        int iLengthOfMonth = hijrahDateDate.d - this.d;
        if (j > 0) {
            if (iLengthOfMonth < 0) {
                j--;
                iLengthOfMonth = (int) (hijrahDateDate.toEpochDay() - plusMonths(j).toEpochDay());
            }
        } else if (j < 0 && iLengthOfMonth > 0) {
            j++;
            iLengthOfMonth -= hijrahDateDate.lengthOfMonth();
        }
        long j2 = j / 12;
        int i = (int) (j % 12);
        HijrahChronology chronology = getChronology();
        int i2 = (int) j2;
        if (j2 == i2) {
            return chronology.period(i2, i, iLengthOfMonth);
        }
        throw new ArithmeticException();
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public HijrahDate with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return (HijrahDate) super.with(interfaceC2375531HsC);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        int iLIZLLL;
        int iLIZLLL2;
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = 1;
            switch (C2375561HsF.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()]) {
                case 1:
                    iLIZLLL = this.d;
                    return iLIZLLL;
                case 2:
                    iLIZLLL = LIZLLL();
                    return iLIZLLL;
                case 3:
                    iLIZLLL2 = (this.d - 1) / 7;
                    iLIZLLL = iLIZLLL2 + 1;
                    return iLIZLLL;
                case 4:
                    iLIZLLL = LIZJ();
                    return iLIZLLL;
                case 5:
                    iLIZLLL2 = (this.d - 1) % 7;
                    iLIZLLL = iLIZLLL2 + 1;
                    return iLIZLLL;
                case 6:
                    iLIZLLL2 = (LIZLLL() - 1) % 7;
                    iLIZLLL = iLIZLLL2 + 1;
                    return iLIZLLL;
                case 7:
                    return toEpochDay();
                case 8:
                    iLIZLLL2 = (LIZLLL() - 1) / 7;
                    iLIZLLL = iLIZLLL2 + 1;
                    return iLIZLLL;
                case 9:
                    iLIZLLL = this.c;
                    return iLIZLLL;
                case 10:
                    return ((this.b * 12) + this.c) - 1;
                case 11:
                    iLIZLLL = this.b;
                    return iLIZLLL;
                case 12:
                    iLIZLLL = this.b;
                    return iLIZLLL;
                case 13:
                    if (this.b <= 1) {
                        i = 0;
                    }
                    return i;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    public static HijrahDate ofEpochDay(HijrahChronology hijrahChronology, long j) {
        return new HijrahDate(hijrahChronology, j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh, X.InterfaceC2375371Hrw
    public /* bridge */ /* synthetic */ long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return super.until(interfaceC2375371Hrw, interfaceC2375501Hs9);
    }

    public HijrahDate(HijrahChronology hijrahChronology, long j) {
        int[] hijrahDateInfo = hijrahChronology.getHijrahDateInfo((int) j);
        this.a = hijrahChronology;
        this.b = hijrahDateInfo[0];
        this.c = hijrahDateInfo[1];
        this.d = hijrahDateInfo[2];
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public HijrahDate minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return (HijrahDate) super.minus(j, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public HijrahDate plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return (HijrahDate) super.plus(j, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public HijrahDate with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            this.a.range(chronoField).checkValidValue(j, chronoField);
            int i = (int) j;
            switch (C2375561HsF.LIZ[chronoField.ordinal()]) {
                case 1:
                    return LJ(this.b, this.c, i);
                case 2:
                    return plusDays(Math.min(i, lengthOfYear()) - LIZLLL());
                case 3:
                    return plusDays((j - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
                case 4:
                    return plusDays(j - LIZJ());
                case 5:
                    return plusDays(j - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case 6:
                    return plusDays(j - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 7:
                    return new HijrahDate(this.a, j);
                case 8:
                    return plusDays((j - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
                case 9:
                    return LJ(this.b, i, this.d);
                case 10:
                    return plusMonths(j - (((this.b * 12) + this.c) - 1));
                case 11:
                    if (this.b < 1) {
                        i = 1 - i;
                    }
                    return LJ(i, this.c, this.d);
                case 12:
                    return LJ(i, this.c, this.d);
                case 13:
                    return LJ(1 - this.b, this.c, this.d);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return (HijrahDate) super.with(interfaceC2375211Hrg, j);
    }

    public static HijrahDate of(int i, int i2, int i3) {
        return HijrahChronology.INSTANCE.date(i, i2, i3);
    }

    public final HijrahDate LJ(int i, int i2, int i3) {
        int monthLength = this.a.getMonthLength(i, i2);
        if (i3 > monthLength) {
            i3 = monthLength;
        }
        return of(this.a, i, i2, i3);
    }

    public static HijrahDate of(HijrahChronology hijrahChronology, int i, int i2, int i3) {
        return new HijrahDate(hijrahChronology, i, i2, i3);
    }

    public HijrahDate(HijrahChronology hijrahChronology, int i, int i2, int i3) {
        hijrahChronology.getEpochDay(i, i2, i3);
        this.a = hijrahChronology;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
