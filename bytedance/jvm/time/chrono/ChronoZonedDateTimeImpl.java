package bytedance.jvm.time.chrono;

import X.C2374961HrH;
import X.C2375251Hrk;
import X.C2375261Hrl;
import X.C2375491Hs8;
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
import bytedance.jvm.time.LocalDateTime;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.ValueRange;
import bytedance.jvm.time.zone.ZoneOffsetTransition;
import bytedance.jvm.time.zone.ZoneRules;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class ChronoZonedDateTimeImpl<D extends InterfaceC2375221Hrh> implements InterfaceC2375231Hri<D>, Serializable {
    public static final long serialVersionUID = -5261813987200935591L;
    public final transient ChronoLocalDateTimeImpl<D> a;
    public final transient ZoneOffset b;
    public final transient ZoneId c;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC2375231Hri
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375231Hri interfaceC2375231Hri) {
        return C2375251Hrk.LIZ(this, interfaceC2375231Hri);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375251Hrk.LIZIZ(this, interfaceC2375211Hrg);
    }

    public /* bridge */ /* synthetic */ boolean isAfter(InterfaceC2375231Hri interfaceC2375231Hri) {
        return C2375251Hrk.LIZJ(this, interfaceC2375231Hri);
    }

    public /* bridge */ /* synthetic */ boolean isBefore(InterfaceC2375231Hri interfaceC2375231Hri) {
        return C2375251Hrk.LIZLLL(this, interfaceC2375231Hri);
    }

    public /* bridge */ /* synthetic */ boolean isEqual(InterfaceC2375231Hri interfaceC2375231Hri) {
        return C2375251Hrk.LJ(this, interfaceC2375231Hri);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ Object query(InterfaceC2374941HrF interfaceC2374941HrF) {
        return C2375251Hrk.LJFF(this, interfaceC2374941HrF);
    }

    @Override // X.InterfaceC2375231Hri
    public /* bridge */ /* synthetic */ long toEpochSecond() {
        return C2375251Hrk.LJI(this);
    }

    @Override // X.InterfaceC2375231Hri
    public ZoneOffset getOffset() {
        return this.b;
    }

    @Override // X.InterfaceC2375231Hri
    public ZoneId getZone() {
        return this.c;
    }

    @Override // X.InterfaceC2375231Hri
    public InterfaceC2375241Hrj<D> toLocalDateTime() {
        return this.a;
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    @Override // X.InterfaceC2375231Hri
    public InterfaceC2375281Hrn getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // X.InterfaceC2375231Hri
    public InterfaceC2375221Hrh toLocalDate() {
        return toLocalDateTime().toLocalDate();
    }

    @Override // X.InterfaceC2375231Hri
    public LocalTime toLocalTime() {
        return toLocalDateTime().toLocalTime();
    }

    public int hashCode() {
        return (toLocalDateTime().hashCode() ^ getOffset().hashCode()) ^ Integer.rotateLeft(getZone().hashCode(), 3);
    }

    public Instant toInstant() {
        return Instant.ofEpochSecond(toEpochSecond(), toLocalTime().getNano());
    }

    public InterfaceC2375231Hri<D> withEarlierOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(LocalDateTime.from(this));
        if (transition != null && transition.isOverlap()) {
            ZoneOffset offsetBefore = transition.getOffsetBefore();
            if (!offsetBefore.equals(this.b)) {
                return new ChronoZonedDateTimeImpl(this.a, this.c, offsetBefore);
            }
        }
        return this;
    }

    public InterfaceC2375231Hri<D> withLaterOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(LocalDateTime.from(this));
        if (transition != null) {
            ZoneOffset offsetAfter = transition.getOffsetAfter();
            if (!offsetAfter.equals(getOffset())) {
                return new ChronoZonedDateTimeImpl(this.a, this.c, offsetAfter);
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toLocalDateTime().toString());
        sb.append(getOffset().toString());
        String strRelease = StringBuilderCache.release(sb);
        if (getOffset() != getZone()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('[');
            sb2.append(getZone().toString());
            sb2.append(']');
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375231Hri<?> interfaceC2375231Hri) {
        return compareTo((InterfaceC2375231Hri) interfaceC2375231Hri);
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (!(interfaceC2375211Hrg instanceof ChronoField)) {
            if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2375231Hri
    public InterfaceC2375231Hri<D> withZoneSameLocal(ZoneId zoneId) {
        return ofBest(this.a, zoneId, this.b);
    }

    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.a);
        objectOutput.writeObject(this.b);
        objectOutput.writeObject(this.c);
    }

    public static InterfaceC2375231Hri<?> readExternal(ObjectInput objectInput) {
        InterfaceC2375241Hrj interfaceC2375241Hrj = (InterfaceC2375241Hrj) objectInput.readObject();
        ZoneId zoneId = (ZoneId) objectInput.readObject();
        return interfaceC2375241Hrj.atZone(zoneId).withZoneSameLocal((ZoneId) objectInput.readObject());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC2375231Hri) && compareTo((InterfaceC2375231Hri) obj) == 0) {
            return true;
        }
        return false;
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

    @Override // X.InterfaceC2375231Hri
    /* renamed from: minus, reason: merged with bridge method [inline-methods] */
    public InterfaceC2375231Hri m119minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return ensureValid(getChronology(), interfaceC2375381Hrx.subtractFrom(this));
    }

    @Override // X.InterfaceC2375231Hri
    /* renamed from: plus, reason: merged with bridge method [inline-methods] */
    public InterfaceC2375231Hri m120plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return ensureValid(getChronology(), interfaceC2375381Hrx.addTo(this));
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg != ChronoField.INSTANT_SECONDS && interfaceC2375211Hrg != ChronoField.OFFSET_SECONDS) {
                return toLocalDateTime().range(interfaceC2375211Hrg);
            }
            return interfaceC2375211Hrg.range();
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    @Override // X.InterfaceC2375371Hrw
    public InterfaceC2375231Hri with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return ensureValid(getChronology(), interfaceC2375531HsC.adjustInto(this));
    }

    @Override // X.InterfaceC2375231Hri
    public InterfaceC2375231Hri<D> withZoneSameInstant(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.c.equals(zoneId)) {
            return this;
        }
        return ofInstant(getChronology(), this.a.toInstant(this.b), zoneId);
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375261Hrl.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return toLocalDateTime().getLong(interfaceC2375211Hrg);
                }
                return getOffset().getTotalSeconds();
            }
            return toEpochSecond();
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    public static <R extends InterfaceC2375221Hrh> ChronoZonedDateTimeImpl<R> ensureValid(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2375371Hrw interfaceC2375371Hrw) {
        ChronoZonedDateTimeImpl<R> chronoZonedDateTimeImpl = (ChronoZonedDateTimeImpl) interfaceC2375371Hrw;
        if (interfaceC2375281Hrn.equals(chronoZonedDateTimeImpl.getChronology())) {
            return chronoZonedDateTimeImpl;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Chronology mismatch, required: ");
        sb.append(interfaceC2375281Hrn.getId());
        sb.append(", actual: ");
        sb.append(chronoZonedDateTimeImpl.getChronology().getId());
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375371Hrw
    public InterfaceC2375231Hri minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return ensureValid(getChronology(), C2375521HsB.LIZ(this, j, interfaceC2375501Hs9));
    }

    @Override // X.InterfaceC2375371Hrw
    public InterfaceC2375231Hri<D> plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            return with((InterfaceC2375531HsC) this.a.plus(j, interfaceC2375501Hs9));
        }
        return ensureValid(getChronology(), interfaceC2375501Hs9.addTo(this, j));
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        Objects.requireNonNull(interfaceC2375371Hrw, "endExclusive");
        InterfaceC2375231Hri<? extends InterfaceC2375221Hrh> interfaceC2375231HriZonedDateTime = getChronology().zonedDateTime(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            return this.a.until(interfaceC2375231HriZonedDateTime.withZoneSameInstant(this.b).toLocalDateTime(), interfaceC2375501Hs9);
        }
        Objects.requireNonNull(interfaceC2375501Hs9, "unit");
        return interfaceC2375501Hs9.between(this, interfaceC2375231HriZonedDateTime);
    }

    @Override // X.InterfaceC2375371Hrw
    public InterfaceC2375231Hri<D> with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            int i = C2375491Hs8.LIZ[chronoField.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return ofBest(this.a.with(interfaceC2375211Hrg, j), this.c, this.b);
                }
                return ofInstant(getChronology(), this.a.toInstant(ZoneOffset.ofTotalSeconds(chronoField.checkValidIntValue(j))), this.c);
            }
            return plus(j - toEpochSecond(), (InterfaceC2375501Hs9) ChronoUnit.SECONDS);
        }
        return ensureValid(getChronology(), interfaceC2375211Hrg.adjustInto(this, j));
    }

    public ChronoZonedDateTimeImpl(ChronoLocalDateTimeImpl chronoLocalDateTimeImpl, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(chronoLocalDateTimeImpl, "dateTime");
        this.a = chronoLocalDateTimeImpl;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.c = zoneId;
    }

    public static ChronoZonedDateTimeImpl<?> ofInstant(InterfaceC2375281Hrn interfaceC2375281Hrn, Instant instant, ZoneId zoneId) {
        ZoneOffset offset = zoneId.getRules().getOffset(instant);
        Objects.requireNonNull(offset, "offset");
        return new ChronoZonedDateTimeImpl<>((ChronoLocalDateTimeImpl) interfaceC2375281Hrn.localDateTime(LocalDateTime.ofEpochSecond(instant.getEpochSecond(), instant.getNano(), offset)), zoneId, offset);
    }

    public static <R extends InterfaceC2375221Hrh> InterfaceC2375231Hri<R> ofBest(ChronoLocalDateTimeImpl<R> chronoLocalDateTimeImpl, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(chronoLocalDateTimeImpl, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ChronoZonedDateTimeImpl(chronoLocalDateTimeImpl, zoneId, (ZoneOffset) zoneId);
        }
        ZoneRules rules = zoneId.getRules();
        LocalDateTime localDateTimeFrom = LocalDateTime.from(chronoLocalDateTimeImpl);
        List<ZoneOffset> validOffsets = rules.getValidOffsets(localDateTimeFrom);
        if (validOffsets.size() == 1) {
            zoneOffset = validOffsets.get(0);
        } else if (validOffsets.size() == 0) {
            ZoneOffsetTransition transition = rules.getTransition(localDateTimeFrom);
            chronoLocalDateTimeImpl = chronoLocalDateTimeImpl.plusSeconds(transition.getDuration().getSeconds());
            zoneOffset = transition.getOffsetAfter();
        } else if (zoneOffset == null || !validOffsets.contains(zoneOffset)) {
            zoneOffset = validOffsets.get(0);
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new ChronoZonedDateTimeImpl(chronoLocalDateTimeImpl, zoneId, zoneOffset);
    }
}
