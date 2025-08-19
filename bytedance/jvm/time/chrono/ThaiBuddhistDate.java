package bytedance.jvm.time.chrono;

import X.C2374961HrH;
import X.C2375201Hrf;
import X.C2375541HsD;
import X.C2375611HsK;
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
import bytedance.jvm.time.Period;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class ThaiBuddhistDate extends ChronoLocalDateImpl<ThaiBuddhistDate> {
    public static final long serialVersionUID = -8722293800195731463L;
    public final transient LocalDate a;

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

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ boolean isLeapYear() {
        return C2375541HsD.LJFF(this);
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
    public ThaiBuddhistChronology getChronology() {
        return ThaiBuddhistChronology.INSTANCE;
    }

    private Object writeReplace() {
        return new Ser((byte) 8, this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public int lengthOfMonth() {
        return this.a.lengthOfMonth();
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public long toEpochDay() {
        return this.a.toEpochDay();
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public final int LIZJ() {
        return this.a.getYear() + 543;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public ThaiBuddhistEra getEra() {
        if (LIZJ() >= 1) {
            return ThaiBuddhistEra.BE;
        }
        return ThaiBuddhistEra.BEFORE_BE;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public int lengthOfYear() {
        if (isLeapYear()) {
            return 366;
        }
        return 365;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public int hashCode() {
        return getChronology().getId().hashCode() ^ this.a.hashCode();
    }

    public static ThaiBuddhistDate now() {
        return now(Clock.systemDefaultZone());
    }

    public static ThaiBuddhistDate from(InterfaceC2375081HrT interfaceC2375081HrT) {
        return ThaiBuddhistChronology.INSTANCE.date(interfaceC2375081HrT);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public final InterfaceC2375241Hrj<ThaiBuddhistDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    public ThaiBuddhistDate(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.a = localDate;
    }

    public static ThaiBuddhistDate now(Clock clock) {
        return new ThaiBuddhistDate(LocalDate.now(clock));
    }

    public final ThaiBuddhistDate LIZLLL(LocalDate localDate) {
        if (localDate.equals(this.a)) {
            return this;
        }
        return new ThaiBuddhistDate(localDate);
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
    public ThaiBuddhistDate minusDays(long j) {
        return (ThaiBuddhistDate) super.minusDays(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public ThaiBuddhistDate minusMonths(long j) {
        return (ThaiBuddhistDate) super.minusMonths(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public ThaiBuddhistDate minusWeeks(long j) {
        return (ThaiBuddhistDate) super.minusWeeks(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public ThaiBuddhistDate minusYears(long j) {
        return (ThaiBuddhistDate) super.minusYears(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public ThaiBuddhistDate plusDays(long j) {
        return LIZLLL(this.a.plusDays(j));
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public ThaiBuddhistDate plusMonths(long j) {
        return LIZLLL(this.a.plusMonths(j));
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public ThaiBuddhistDate plusWeeks(long j) {
        return (ThaiBuddhistDate) super.plusWeeks(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public ThaiBuddhistDate plusYears(long j) {
        return LIZLLL(this.a.plusYears(j));
    }

    public static ThaiBuddhistDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static ThaiBuddhistDate readExternal(DataInput dataInput) throws IOException {
        return ThaiBuddhistChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ThaiBuddhistDate) {
            return this.a.equals(((ThaiBuddhistDate) obj).a);
        }
        return false;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public InterfaceC2375401Hrz until(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        Period periodUntil = this.a.until(interfaceC2375221Hrh);
        return getChronology().period(periodUntil.getYears(), periodUntil.getMonths(), periodUntil.getDays());
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375611HsK.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            int i2 = 1;
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            return this.a.getLong(interfaceC2375211Hrg);
                        }
                        if (LIZJ() < 1) {
                            i2 = 0;
                        }
                        return i2;
                    }
                    return LIZJ();
                }
                return ((LIZJ() * 12) + this.a.getMonthValue()) - 1;
            }
            int iLIZJ = LIZJ();
            if (iLIZJ < 1) {
                iLIZJ = 1 - iLIZJ;
            }
            return iLIZJ;
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    /* renamed from: minus */
    public ThaiBuddhistDate mo115minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (ThaiBuddhistDate) super.mo115minus(interfaceC2375381Hrx);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    /* renamed from: plus */
    public ThaiBuddhistDate mo116plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (ThaiBuddhistDate) super.mo116plus(interfaceC2375381Hrx);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        long maximum;
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (isSupported(interfaceC2375211Hrg)) {
                ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
                int i = C2375611HsK.LIZ[chronoField.ordinal()];
                if (i != 1 && i != 2 && i != 3) {
                    if (i != 4) {
                        return getChronology().range(chronoField);
                    }
                    ValueRange valueRangeRange = ChronoField.YEAR.range();
                    if (LIZJ() <= 0) {
                        maximum = (-(valueRangeRange.getMinimum() + 543)) + 1;
                    } else {
                        maximum = 543 + valueRangeRange.getMaximum();
                    }
                    return ValueRange.of(1L, maximum);
                }
                return this.a.range(interfaceC2375211Hrg);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported field: ");
            sb.append(interfaceC2375211Hrg);
            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public ThaiBuddhistDate with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return (ThaiBuddhistDate) super.with(interfaceC2375531HsC);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh, X.InterfaceC2375371Hrw
    public /* bridge */ /* synthetic */ long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return super.until(interfaceC2375371Hrw, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public ThaiBuddhistDate minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return (ThaiBuddhistDate) super.minus(j, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public ThaiBuddhistDate plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return (ThaiBuddhistDate) super.plus(j, interfaceC2375501Hs9);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bytedance.jvm.time.chrono.ThaiBuddhistDate with(X.InterfaceC2375211Hrg r9, long r10) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof bytedance.jvm.time.temporal.ChronoField
            if (r0 == 0) goto La0
            r6 = r9
            bytedance.jvm.time.temporal.ChronoField r6 = (bytedance.jvm.time.temporal.ChronoField) r6
            long r1 = r8.getLong(r6)
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 != 0) goto L10
            return r8
        L10:
            int[] r7 = X.C2375611HsK.LIZ
            int r0 = r6.ordinal()
            r2 = r7[r0]
            r5 = 7
            r4 = 6
            r1 = 4
            if (r2 == r1) goto L2f
            r0 = 5
            if (r2 == r0) goto L5a
            if (r2 == r4) goto L2f
            if (r2 == r5) goto L2f
        L24:
            bytedance.jvm.time.LocalDate r0 = r8.a
            bytedance.jvm.time.LocalDate r0 = r0.with(r9, r10)
            bytedance.jvm.time.chrono.ThaiBuddhistDate r0 = r8.LIZLLL(r0)
            return r0
        L2f:
            bytedance.jvm.time.chrono.ThaiBuddhistChronology r0 = r8.getChronology()
            bytedance.jvm.time.temporal.ValueRange r0 = r0.range(r6)
            int r3 = r0.checkValidIntValue(r10, r6)
            int r0 = r6.ordinal()
            r0 = r7[r0]
            r2 = 1
            if (r0 == r1) goto L8b
            if (r0 == r4) goto L7e
            if (r0 != r5) goto L24
            bytedance.jvm.time.LocalDate r1 = r8.a
            int r0 = r8.LIZJ()
            int r2 = r2 - r0
            int r0 = r2 + (-543)
            bytedance.jvm.time.LocalDate r0 = r1.withYear(r0)
            bytedance.jvm.time.chrono.ThaiBuddhistDate r0 = r8.LIZLLL(r0)
            return r0
        L5a:
            bytedance.jvm.time.chrono.ThaiBuddhistChronology r0 = r8.getChronology()
            bytedance.jvm.time.temporal.ValueRange r0 = r0.range(r6)
            r0.checkValidValue(r10, r6)
            int r0 = r8.LIZJ()
            long r2 = (long) r0
            r0 = 12
            long r2 = r2 * r0
            bytedance.jvm.time.LocalDate r0 = r8.a
            int r0 = r0.getMonthValue()
            long r0 = (long) r0
            long r2 = r2 + r0
            r0 = 1
            long r2 = r2 - r0
            long r10 = r10 - r2
            bytedance.jvm.time.chrono.ThaiBuddhistDate r0 = r8.plusMonths(r10)
            return r0
        L7e:
            bytedance.jvm.time.LocalDate r1 = r8.a
            int r0 = r3 + (-543)
            bytedance.jvm.time.LocalDate r0 = r1.withYear(r0)
            bytedance.jvm.time.chrono.ThaiBuddhistDate r0 = r8.LIZLLL(r0)
            return r0
        L8b:
            bytedance.jvm.time.LocalDate r1 = r8.a
            int r0 = r8.LIZJ()
            if (r0 >= r2) goto L95
            int r3 = 1 - r3
        L95:
            int r0 = r3 + (-543)
            bytedance.jvm.time.LocalDate r0 = r1.withYear(r0)
            bytedance.jvm.time.chrono.ThaiBuddhistDate r0 = r8.LIZLLL(r0)
            return r0
        La0:
            X.1Hrh r0 = super.with(r9, r10)
            bytedance.jvm.time.chrono.ThaiBuddhistDate r0 = (bytedance.jvm.time.chrono.ThaiBuddhistDate) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.chrono.ThaiBuddhistDate.with(X.1Hrg, long):bytedance.jvm.time.chrono.ThaiBuddhistDate");
    }

    public static ThaiBuddhistDate of(int i, int i2, int i3) {
        return new ThaiBuddhistDate(LocalDate.of(i - 543, i2, i3));
    }
}
