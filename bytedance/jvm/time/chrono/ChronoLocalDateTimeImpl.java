package bytedance.jvm.time.chrono;

import X.C2374961HrH;
import X.C2375271Hrm;
import X.C2375331Hrs;
import X.C2375521HsB;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375231Hri;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375281Hrn;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class ChronoLocalDateTimeImpl<D extends InterfaceC2375221Hrh> implements InterfaceC2375241Hrj<D>, InterfaceC2375371Hrw, InterfaceC2375531HsC, Serializable {
    public static final long serialVersionUID = 4556003607393004514L;
    public final transient D a;
    public final transient LocalTime b;

    @Override // X.InterfaceC2375531HsC
    public /* bridge */ /* synthetic */ InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return C2375271Hrm.LIZ(this, interfaceC2375371Hrw);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC2375241Hrj
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375241Hrj interfaceC2375241Hrj) {
        return C2375271Hrm.LIZIZ(this, interfaceC2375241Hrj);
    }

    public /* bridge */ /* synthetic */ boolean isAfter(InterfaceC2375241Hrj interfaceC2375241Hrj) {
        return C2375271Hrm.LIZJ(this, interfaceC2375241Hrj);
    }

    public /* bridge */ /* synthetic */ boolean isBefore(InterfaceC2375241Hrj interfaceC2375241Hrj) {
        return C2375271Hrm.LIZLLL(this, interfaceC2375241Hrj);
    }

    public /* bridge */ /* synthetic */ boolean isEqual(InterfaceC2375241Hrj interfaceC2375241Hrj) {
        return C2375271Hrm.LJ(this, interfaceC2375241Hrj);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ Object query(InterfaceC2374941HrF interfaceC2374941HrF) {
        return C2375271Hrm.LJFF(this, interfaceC2374941HrF);
    }

    @Override // X.InterfaceC2375241Hrj
    public /* bridge */ /* synthetic */ long toEpochSecond(ZoneOffset zoneOffset) {
        return C2375271Hrm.LJI(this, zoneOffset);
    }

    @Override // X.InterfaceC2375241Hrj
    public D toLocalDate() {
        return this.a;
    }

    @Override // X.InterfaceC2375241Hrj
    public LocalTime toLocalTime() {
        return this.b;
    }

    private Object writeReplace() {
        return new Ser((byte) 2, this);
    }

    @Override // X.InterfaceC2375241Hrj
    public InterfaceC2375281Hrn getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // X.InterfaceC2375241Hrj
    public int hashCode() {
        return toLocalDate().hashCode() ^ toLocalTime().hashCode();
    }

    @Override // X.InterfaceC2375241Hrj
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toLocalDate().toString());
        sb.append('T');
        sb.append(toLocalTime().toString());
        return StringBuilderCache.release(sb);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.InterfaceC2375241Hrj
    public InterfaceC2375231Hri<D> atZone(ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofBest(this, zoneId, null);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375241Hrj<?> interfaceC2375241Hrj) {
        return compareTo((InterfaceC2375241Hrj) interfaceC2375241Hrj);
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    public ChronoLocalDateTimeImpl<D> plusSeconds(long j) {
        return LIZIZ(this.a, 0L, 0L, j, 0L);
    }

    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.a);
        objectOutput.writeObject(this.b);
    }

    public static InterfaceC2375241Hrj<?> readExternal(ObjectInput objectInput) {
        return ((InterfaceC2375221Hrh) objectInput.readObject()).atTime((LocalTime) objectInput.readObject());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC2375241Hrj) && compareTo((InterfaceC2375241Hrj) obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return this.b.getLong(interfaceC2375211Hrg);
            }
            return this.a.getLong(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    @Override // X.InterfaceC2375371Hrw
    public boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            if (interfaceC2375501Hs9 != ChronoUnit.FOREVER) {
                return true;
            }
            return false;
        }
        if (interfaceC2375501Hs9 != null && interfaceC2375501Hs9.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375241Hrj
    /* renamed from: minus, reason: merged with bridge method [inline-methods] */
    public InterfaceC2375241Hrj m117minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return ensureValid(getChronology(), interfaceC2375381Hrx.subtractFrom(this));
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return this.b.range(interfaceC2375211Hrg);
            }
            return this.a.range(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    public Instant toInstant(ZoneOffset zoneOffset) {
        return Instant.ofEpochSecond(toEpochSecond(zoneOffset), toLocalTime().getNano());
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return this.b.get(interfaceC2375211Hrg);
            }
            return this.a.get(interfaceC2375211Hrg);
        }
        return range(interfaceC2375211Hrg).checkValidIntValue(getLong(interfaceC2375211Hrg), interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            if (chronoField.isDateBased() || chronoField.isTimeBased()) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375241Hrj
    /* renamed from: plus, reason: merged with bridge method [inline-methods] */
    public InterfaceC2375241Hrj m118plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return ensureValid(getChronology(), interfaceC2375381Hrx.addTo(this));
    }

    @Override // X.InterfaceC2375371Hrw
    public ChronoLocalDateTimeImpl<D> with(InterfaceC2375531HsC interfaceC2375531HsC) {
        if (interfaceC2375531HsC instanceof InterfaceC2375221Hrh) {
            return LIZJ((InterfaceC2375371Hrw) interfaceC2375531HsC, this.b);
        }
        if (interfaceC2375531HsC instanceof LocalTime) {
            return LIZJ(this.a, (LocalTime) interfaceC2375531HsC);
        }
        if (interfaceC2375531HsC instanceof ChronoLocalDateTimeImpl) {
            return ensureValid(this.a.getChronology(), (ChronoLocalDateTimeImpl) interfaceC2375531HsC);
        }
        return ensureValid(this.a.getChronology(), interfaceC2375531HsC.adjustInto(this));
    }

    public static <R extends InterfaceC2375221Hrh> ChronoLocalDateTimeImpl<R> of(R r, LocalTime localTime) {
        return new ChronoLocalDateTimeImpl<>(r, localTime);
    }

    public ChronoLocalDateTimeImpl(D d, LocalTime localTime) {
        Objects.requireNonNull(d, "date");
        Objects.requireNonNull(localTime, "time");
        this.a = d;
        this.b = localTime;
    }

    public final ChronoLocalDateTimeImpl<D> LIZJ(InterfaceC2375371Hrw interfaceC2375371Hrw, LocalTime localTime) {
        D d = this.a;
        if (d == interfaceC2375371Hrw && this.b == localTime) {
            return this;
        }
        return new ChronoLocalDateTimeImpl<>(ChronoLocalDateImpl.ensureValid(d.getChronology(), interfaceC2375371Hrw), localTime);
    }

    public static <R extends InterfaceC2375221Hrh> ChronoLocalDateTimeImpl<R> ensureValid(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2375371Hrw interfaceC2375371Hrw) {
        ChronoLocalDateTimeImpl<R> chronoLocalDateTimeImpl = (ChronoLocalDateTimeImpl) interfaceC2375371Hrw;
        if (interfaceC2375281Hrn.equals(chronoLocalDateTimeImpl.getChronology())) {
            return chronoLocalDateTimeImpl;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Chronology mismatch, required: ");
        sb.append(interfaceC2375281Hrn.getId());
        sb.append(", actual: ");
        sb.append(chronoLocalDateTimeImpl.getChronology().getId());
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375371Hrw
    public InterfaceC2375241Hrj minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return ensureValid(getChronology(), C2375521HsB.LIZ(this, j, interfaceC2375501Hs9));
    }

    @Override // X.InterfaceC2375371Hrw
    public ChronoLocalDateTimeImpl<D> with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return LIZJ(this.a, this.b.with(interfaceC2375211Hrg, j));
            }
            return LIZJ(this.a.with(interfaceC2375211Hrg, j), this.b);
        }
        return ensureValid(this.a.getChronology(), interfaceC2375211Hrg.adjustInto(this, j));
    }

    @Override // X.InterfaceC2375371Hrw
    public ChronoLocalDateTimeImpl<D> plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            switch (C2375331Hrs.LIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return LIZIZ(this.a, 0L, 0L, 0L, j);
                case 2:
                    ChronoLocalDateTimeImpl<D> chronoLocalDateTimeImplLIZJ = LIZJ(this.a.plus(j / 86400000000L, ChronoUnit.DAYS), this.b);
                    return chronoLocalDateTimeImplLIZJ.LIZIZ(chronoLocalDateTimeImplLIZJ.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
                case 3:
                    ChronoLocalDateTimeImpl<D> chronoLocalDateTimeImplLIZJ2 = LIZJ(this.a.plus(j / 86400000, ChronoUnit.DAYS), this.b);
                    return chronoLocalDateTimeImplLIZJ2.LIZIZ(chronoLocalDateTimeImplLIZJ2.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j);
                case 5:
                    return LIZIZ(this.a, 0L, j, 0L, 0L);
                case 6:
                    return LIZIZ(this.a, j, 0L, 0L, 0L);
                case 7:
                    ChronoLocalDateTimeImpl<D> chronoLocalDateTimeImplLIZJ3 = LIZJ(this.a.plus(j / 256, ChronoUnit.DAYS), this.b);
                    return chronoLocalDateTimeImplLIZJ3.LIZIZ(chronoLocalDateTimeImplLIZJ3.a, (j % 256) * 12, 0L, 0L, 0L);
                default:
                    return LIZJ(this.a.plus(j, interfaceC2375501Hs9), this.b);
            }
        }
        return ensureValid(this.a.getChronology(), interfaceC2375501Hs9.addTo(this, j));
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x019f, code lost:
    
        if ((r6 / r4) != 86400000000L) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ce, code lost:
    
        if ((r6 / r4) != 86400000000000L) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
    
        if ((r6 / r4) != r2) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0104, code lost:
    
        if ((r6 / r4) != r2) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0140, code lost:
    
        if ((r6 / r4) != r2) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0170, code lost:
    
        if ((r6 / r4) != 86400000) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    @Override // X.InterfaceC2375371Hrw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long until(X.InterfaceC2375371Hrw r15, X.InterfaceC2375501Hs9 r16) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.chrono.ChronoLocalDateTimeImpl.until(X.1Hrw, X.1Hs9):long");
    }

    public final ChronoLocalDateTimeImpl<D> LIZIZ(D d, long j, long j2, long j3, long j4) {
        LocalTime localTimeOfNanoOfDay;
        long j5 = 0;
        if ((j | j2 | j3 | j4) == 0) {
            return LIZJ(d, this.b);
        }
        long j6 = (j4 / 86400000000000L) + (j3 / 86400) + (j2 / 1440) + (j / 24);
        long nanoOfDay = this.b.toNanoOfDay();
        long j7 = (j4 % 86400000000000L) + ((j3 % 86400) * 1000000000) + ((j2 % 1440) * 60000000000L) + ((j % 24) * 3600000000000L) + nanoOfDay;
        long j8 = j7 / 86400000000000L;
        if (j7 - (86400000000000L * j8) != 0 && (((j7 ^ 86400000000000L) >> 63) | 1) < 0) {
            j8--;
        }
        long j9 = j6 + j8;
        long j10 = j7 % 86400000000000L;
        if (j10 != 0) {
            if ((((j7 ^ 86400000000000L) >> 63) | 1) <= 0) {
                j10 += 86400000000000L;
            }
            j5 = j10;
        }
        if (j5 == nanoOfDay) {
            localTimeOfNanoOfDay = this.b;
        } else {
            localTimeOfNanoOfDay = LocalTime.ofNanoOfDay(j5);
        }
        return LIZJ(d.plus(j9, ChronoUnit.DAYS), localTimeOfNanoOfDay);
    }
}
