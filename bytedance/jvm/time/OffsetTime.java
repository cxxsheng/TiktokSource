package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375201Hrf;
import X.C2375341Hrt;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.OffsetTime;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class OffsetTime implements InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<OffsetTime>, Serializable {
    public static final long serialVersionUID = 7264499704384272492L;
    public final ZoneOffset offset;
    public final LocalTime time;
    public static final OffsetTime MIN = LocalTime.MIN.atOffset(ZoneOffset.MAX);
    public static final OffsetTime MAX = LocalTime.MAX.atOffset(ZoneOffset.MIN);

    public ZoneOffset getOffset() {
        return this.offset;
    }

    public LocalTime toLocalTime() {
        return this.time;
    }

    private Object writeReplace() {
        return new Ser((byte) 9, this);
    }

    public int getHour() {
        return this.time.getHour();
    }

    public int getMinute() {
        return this.time.getMinute();
    }

    public int getNano() {
        return this.time.getNano();
    }

    public int getSecond() {
        return this.time.getSecond();
    }

    public int hashCode() {
        return this.time.hashCode() ^ this.offset.hashCode();
    }

    public static OffsetTime now() {
        return now(Clock.systemDefaultZone());
    }

    public final long LIZIZ() {
        return this.time.toNanoOfDay() - (this.offset.getTotalSeconds() * 1000000000);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.time.toString());
        sb.append(this.offset.toString());
        return StringBuilderCache.release(sb);
    }

    public static OffsetTime parse(CharSequence charSequence) {
        return parse(charSequence, C2374961HrH.LJIIIZ);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    public static OffsetTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static OffsetTime readExternal(ObjectInput objectInput) {
        return of(LocalTime.readExternal(objectInput), ZoneOffset.readExternal(objectInput));
    }

    public OffsetDateTime atDate(LocalDate localDate) {
        return OffsetDateTime.of(localDate, this.time, this.offset);
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    public boolean isAfter(OffsetTime offsetTime) {
        if (LIZIZ() > offsetTime.LIZIZ()) {
            return true;
        }
        return false;
    }

    public boolean isBefore(OffsetTime offsetTime) {
        if (LIZIZ() < offsetTime.LIZIZ()) {
            return true;
        }
        return false;
    }

    public boolean isEqual(OffsetTime offsetTime) {
        if (LIZIZ() == offsetTime.LIZIZ()) {
            return true;
        }
        return false;
    }

    public OffsetTime minusHours(long j) {
        return LIZJ(this.time.minusHours(j), this.offset);
    }

    public OffsetTime minusMinutes(long j) {
        return LIZJ(this.time.minusMinutes(j), this.offset);
    }

    public OffsetTime minusNanos(long j) {
        return LIZJ(this.time.minusNanos(j), this.offset);
    }

    public OffsetTime minusSeconds(long j) {
        return LIZJ(this.time.minusSeconds(j), this.offset);
    }

    public OffsetTime plusHours(long j) {
        return LIZJ(this.time.plusHours(j), this.offset);
    }

    public OffsetTime plusMinutes(long j) {
        return LIZJ(this.time.plusMinutes(j), this.offset);
    }

    public OffsetTime plusNanos(long j) {
        return LIZJ(this.time.plusNanos(j), this.offset);
    }

    public OffsetTime plusSeconds(long j) {
        return LIZJ(this.time.plusSeconds(j), this.offset);
    }

    public OffsetTime truncatedTo(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return LIZJ(this.time.truncatedTo(interfaceC2375501Hs9), this.offset);
    }

    public OffsetTime withHour(int i) {
        return LIZJ(this.time.withHour(i), this.offset);
    }

    public OffsetTime withMinute(int i) {
        return LIZJ(this.time.withMinute(i), this.offset);
    }

    public OffsetTime withNano(int i) {
        return LIZJ(this.time.withNano(i), this.offset);
    }

    public OffsetTime withSecond(int i) {
        return LIZJ(this.time.withSecond(i), this.offset);
    }

    public void writeExternal(ObjectOutput objectOutput) {
        this.time.writeExternal(objectOutput);
        this.offset.writeExternal(objectOutput);
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.NANO_OF_DAY, this.time.toNanoOfDay()).with(ChronoField.OFFSET_SECONDS, this.offset.getTotalSeconds());
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.OFFSET_SECONDS) {
                return this.offset.getTotalSeconds();
            }
            return this.time.getLong(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.getFrom(this);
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

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.OFFSET_SECONDS) {
                return interfaceC2375211Hrg.range();
            }
            return this.time.range(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    public long toEpochSecond(LocalDate localDate) {
        Objects.requireNonNull(localDate, "date");
        return ((localDate.toEpochDay() * 86400) + this.time.toSecondOfDay()) - this.offset.getTotalSeconds();
    }

    public OffsetTime withOffsetSameLocal(ZoneOffset zoneOffset) {
        if (zoneOffset != null && zoneOffset.equals(this.offset)) {
            return this;
        }
        return new OffsetTime(this.time, zoneOffset);
    }

    public static OffsetTime from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof OffsetTime) {
            return (OffsetTime) interfaceC2375081HrT;
        }
        try {
            return new OffsetTime(LocalTime.from(interfaceC2375081HrT), ZoneOffset.from(interfaceC2375081HrT));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain OffsetTime from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    public static OffsetTime now(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        Instant instant = clock.instant();
        return ofInstant(instant, clock.getZone().getRules().getOffset(instant));
    }

    @Override // java.lang.Comparable
    public int compareTo(OffsetTime offsetTime) {
        if (this.offset.equals(offsetTime.offset)) {
            return this.time.compareTo(offsetTime.time);
        }
        int iCompare = Long.compare(LIZIZ(), offsetTime.LIZIZ());
        if (iCompare == 0) {
            return this.time.compareTo(offsetTime.time);
        }
        return iCompare;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OffsetTime)) {
            return false;
        }
        OffsetTime offsetTime = (OffsetTime) obj;
        if (this.time.equals(offsetTime.time) && this.offset.equals(offsetTime.offset)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg.isTimeBased() || interfaceC2375211Hrg == ChronoField.OFFSET_SECONDS) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public OffsetTime minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (OffsetTime) interfaceC2375381Hrx.subtractFrom(this);
    }

    public OffsetTime plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (OffsetTime) interfaceC2375381Hrx.addTo(this);
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        boolean z;
        if (interfaceC2374941HrF != C2375101HrV.LIZLLL && interfaceC2374941HrF != C2375101HrV.LJ) {
            boolean z2 = true;
            if (interfaceC2374941HrF == C2375101HrV.LIZ) {
                z = true;
            } else {
                z = false;
            }
            if (interfaceC2374941HrF != C2375101HrV.LIZIZ) {
                z2 = false;
            }
            if (!(z | z2) && interfaceC2374941HrF != C2375101HrV.LJFF) {
                if (interfaceC2374941HrF == C2375101HrV.LJI) {
                    return (R) this.time;
                }
                if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
                    return (R) ChronoUnit.NANOS;
                }
                return interfaceC2374941HrF.LIZ(this);
            }
            return null;
        }
        return (R) this.offset;
    }

    public OffsetTime withOffsetSameInstant(ZoneOffset zoneOffset) {
        if (zoneOffset.equals(this.offset)) {
            return this;
        }
        return new OffsetTime(this.time.plusSeconds(zoneOffset.getTotalSeconds() - this.offset.getTotalSeconds()), zoneOffset);
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetTime with(InterfaceC2375531HsC interfaceC2375531HsC) {
        if (interfaceC2375531HsC instanceof LocalTime) {
            return LIZJ((LocalTime) interfaceC2375531HsC, this.offset);
        }
        if (interfaceC2375531HsC instanceof ZoneOffset) {
            return LIZJ(this.time, (ZoneOffset) interfaceC2375531HsC);
        }
        if (interfaceC2375531HsC instanceof OffsetTime) {
            return (OffsetTime) interfaceC2375531HsC;
        }
        return (OffsetTime) interfaceC2375531HsC.adjustInto(this);
    }

    public static OffsetTime of(LocalTime localTime, ZoneOffset zoneOffset) {
        return new OffsetTime(localTime, zoneOffset);
    }

    public OffsetTime(LocalTime localTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localTime, "time");
        this.time = localTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.offset = zoneOffset;
    }

    public static OffsetTime parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (OffsetTime) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsY
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return OffsetTime.from(interfaceC2375081HrT);
            }
        });
    }

    public final OffsetTime LIZJ(LocalTime localTime, ZoneOffset zoneOffset) {
        if (this.time == localTime && this.offset.equals(zoneOffset)) {
            return this;
        }
        return new OffsetTime(localTime, zoneOffset);
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetTime minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetTime plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            return LIZJ(this.time.plus(j, interfaceC2375501Hs9), this.offset);
        }
        return (OffsetTime) interfaceC2375501Hs9.addTo(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetTime with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.OFFSET_SECONDS) {
                return LIZJ(this.time, ZoneOffset.ofTotalSeconds(((ChronoField) interfaceC2375211Hrg).checkValidIntValue(j)));
            }
            return LIZJ(this.time.with(interfaceC2375211Hrg, j), this.offset);
        }
        return (OffsetTime) interfaceC2375211Hrg.adjustInto(this, j);
    }

    public static OffsetTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset offset = zoneId.getRules().getOffset(instant);
        long epochSecond = instant.getEpochSecond() + offset.getTotalSeconds();
        long j = 86400;
        long j2 = epochSecond % j;
        long j3 = 0;
        if (j2 != 0) {
            if ((((epochSecond ^ j) >> 63) | 1) <= 0) {
                j2 += j;
            }
            j3 = j2;
        }
        return new OffsetTime(LocalTime.ofNanoOfDay((((int) j3) * 1000000000) + instant.getNano()), offset);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        OffsetTime offsetTimeFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            long jLIZIZ = offsetTimeFrom.LIZIZ() - LIZIZ();
            switch (C2375341Hrt.LIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return jLIZIZ;
                case 2:
                    return jLIZIZ / 1000;
                case 3:
                    return jLIZIZ / 1000000;
                case 4:
                    return jLIZIZ / 1000000000;
                case 5:
                    return jLIZIZ / 60000000000L;
                case 6:
                    return jLIZIZ / 3600000000000L;
                case 7:
                    return jLIZIZ / 43200000000000L;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return interfaceC2375501Hs9.between(this, offsetTimeFrom);
    }

    public static OffsetTime of(int i, int i2, int i3, int i4, ZoneOffset zoneOffset) {
        return new OffsetTime(LocalTime.of(i, i2, i3, i4), zoneOffset);
    }
}
