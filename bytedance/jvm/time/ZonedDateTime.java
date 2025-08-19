package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375191Hre;
import X.C2375251Hrk;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375231Hri;
import X.InterfaceC2375281Hrn;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.ZonedDateTime;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import bytedance.jvm.time.zone.ZoneOffsetTransition;
import bytedance.jvm.time.zone.ZoneRules;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class ZonedDateTime implements InterfaceC2375371Hrw, InterfaceC2375231Hri<LocalDate>, Serializable {
    public static final long serialVersionUID = -6260982410461394882L;
    public final LocalDateTime dateTime;
    public final ZoneOffset offset;
    public final ZoneId zone;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC2375231Hri
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375231Hri interfaceC2375231Hri) {
        return C2375251Hrk.LIZ(this, interfaceC2375231Hri);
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

    @Override // X.InterfaceC2375231Hri
    public /* bridge */ /* synthetic */ long toEpochSecond() {
        return C2375251Hrk.LJI(this);
    }

    @Override // X.InterfaceC2375231Hri
    public ZoneOffset getOffset() {
        return this.offset;
    }

    @Override // X.InterfaceC2375231Hri
    public ZoneId getZone() {
        return this.zone;
    }

    @Override // X.InterfaceC2375231Hri
    public LocalDateTime toLocalDateTime() {
        return this.dateTime;
    }

    private Object writeReplace() {
        return new Ser((byte) 6, this);
    }

    public int getDayOfMonth() {
        return this.dateTime.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.dateTime.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.dateTime.getDayOfYear();
    }

    public int getHour() {
        return this.dateTime.getHour();
    }

    public int getMinute() {
        return this.dateTime.getMinute();
    }

    public Month getMonth() {
        return this.dateTime.getMonth();
    }

    public int getMonthValue() {
        return this.dateTime.getMonthValue();
    }

    public int getNano() {
        return this.dateTime.getNano();
    }

    public int getSecond() {
        return this.dateTime.getSecond();
    }

    public int getYear() {
        return this.dateTime.getYear();
    }

    @Override // X.InterfaceC2375231Hri
    public LocalTime toLocalTime() {
        return this.dateTime.toLocalTime();
    }

    @Override // X.InterfaceC2375231Hri
    public InterfaceC2375281Hrn getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // X.InterfaceC2375231Hri
    public LocalDate toLocalDate() {
        return this.dateTime.toLocalDate();
    }

    public OffsetDateTime toOffsetDateTime() {
        return OffsetDateTime.of(this.dateTime, this.offset);
    }

    public static ZonedDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public int hashCode() {
        return (this.dateTime.hashCode() ^ this.offset.hashCode()) ^ Integer.rotateLeft(this.zone.hashCode(), 3);
    }

    public Instant toInstant() {
        return Instant.ofEpochSecond(toEpochSecond(), toLocalTime().getNano());
    }

    public ZonedDateTime withFixedOffsetZone() {
        if (this.zone.equals(this.offset)) {
            return this;
        }
        LocalDateTime localDateTime = this.dateTime;
        ZoneOffset zoneOffset = this.offset;
        return new ZonedDateTime(localDateTime, zoneOffset, zoneOffset);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.dateTime.toString());
        sb.append(this.offset.toString());
        String strRelease = StringBuilderCache.release(sb);
        if (this.offset != this.zone) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append('[');
            sb2.append(this.zone.toString());
            sb2.append(']');
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public ZonedDateTime withEarlierOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(this.dateTime);
        if (transition != null && transition.isOverlap()) {
            ZoneOffset offsetBefore = transition.getOffsetBefore();
            if (!offsetBefore.equals(this.offset)) {
                return new ZonedDateTime(this.dateTime, offsetBefore, this.zone);
            }
        }
        return this;
    }

    public ZonedDateTime withLaterOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(toLocalDateTime());
        if (transition != null) {
            ZoneOffset offsetAfter = transition.getOffsetAfter();
            if (!offsetAfter.equals(this.offset)) {
                return new ZonedDateTime(this.dateTime, offsetAfter, this.zone);
            }
        }
        return this;
    }

    public static ZonedDateTime parse(CharSequence charSequence) {
        return parse(charSequence, C2374961HrH.LJIIL);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static ZonedDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public final ZonedDateTime LIZJ(LocalDateTime localDateTime) {
        return ofLocal(localDateTime, this.zone, this.offset);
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

    public ZonedDateTime plusDays(long j) {
        return LIZJ(this.dateTime.plusDays(j));
    }

    public ZonedDateTime plusHours(long j) {
        return ofInstant(this.dateTime.plusHours(j), this.offset, this.zone);
    }

    public ZonedDateTime plusMinutes(long j) {
        return ofInstant(this.dateTime.plusMinutes(j), this.offset, this.zone);
    }

    public ZonedDateTime plusMonths(long j) {
        return LIZJ(this.dateTime.plusMonths(j));
    }

    public ZonedDateTime plusNanos(long j) {
        return ofInstant(this.dateTime.plusNanos(j), this.offset, this.zone);
    }

    public ZonedDateTime plusSeconds(long j) {
        return ofInstant(this.dateTime.plusSeconds(j), this.offset, this.zone);
    }

    public ZonedDateTime plusWeeks(long j) {
        return LIZJ(this.dateTime.plusWeeks(j));
    }

    public ZonedDateTime plusYears(long j) {
        return LIZJ(this.dateTime.plusYears(j));
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LJFF) {
            return (R) toLocalDate();
        }
        return (R) C2375251Hrk.LJFF(this, interfaceC2374941HrF);
    }

    public ZonedDateTime truncatedTo(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return LIZJ(this.dateTime.truncatedTo(interfaceC2375501Hs9));
    }

    public ZonedDateTime withDayOfMonth(int i) {
        return LIZJ(this.dateTime.withDayOfMonth(i));
    }

    public ZonedDateTime withDayOfYear(int i) {
        return LIZJ(this.dateTime.withDayOfYear(i));
    }

    public ZonedDateTime withHour(int i) {
        return LIZJ(this.dateTime.withHour(i));
    }

    public ZonedDateTime withMinute(int i) {
        return LIZJ(this.dateTime.withMinute(i));
    }

    public ZonedDateTime withMonth(int i) {
        return LIZJ(this.dateTime.withMonth(i));
    }

    public ZonedDateTime withNano(int i) {
        return LIZJ(this.dateTime.withNano(i));
    }

    public ZonedDateTime withSecond(int i) {
        return LIZJ(this.dateTime.withSecond(i));
    }

    public ZonedDateTime withYear(int i) {
        return LIZJ(this.dateTime.withYear(i));
    }

    public void writeExternal(DataOutput dataOutput) {
        this.dateTime.writeExternal(dataOutput);
        this.offset.writeExternal(dataOutput);
        this.zone.write(dataOutput);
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

    public ZonedDateTime minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return plusDays(Long.MAX_VALUE).plusDays(1L);
        }
        return plusDays(-j);
    }

    public ZonedDateTime minusHours(long j) {
        if (j == Long.MIN_VALUE) {
            return plusHours(Long.MAX_VALUE).plusHours(1L);
        }
        return plusHours(-j);
    }

    public ZonedDateTime minusMinutes(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMinutes(Long.MAX_VALUE).plusMinutes(1L);
        }
        return plusMinutes(-j);
    }

    public ZonedDateTime minusMonths(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMonths(Long.MAX_VALUE).plusMonths(1L);
        }
        return plusMonths(-j);
    }

    public ZonedDateTime minusNanos(long j) {
        if (j == Long.MIN_VALUE) {
            return plusNanos(Long.MAX_VALUE).plusNanos(1L);
        }
        return plusNanos(-j);
    }

    public ZonedDateTime minusSeconds(long j) {
        if (j == Long.MIN_VALUE) {
            return plusSeconds(Long.MAX_VALUE).plusSeconds(1L);
        }
        return plusSeconds(-j);
    }

    public ZonedDateTime minusWeeks(long j) {
        if (j == Long.MIN_VALUE) {
            return plusWeeks(Long.MAX_VALUE).plusWeeks(1L);
        }
        return plusWeeks(-j);
    }

    public ZonedDateTime minusYears(long j) {
        if (j == Long.MIN_VALUE) {
            return plusYears(Long.MAX_VALUE).plusYears(1L);
        }
        return plusYears(-j);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg != ChronoField.INSTANT_SECONDS && interfaceC2375211Hrg != ChronoField.OFFSET_SECONDS) {
                return this.dateTime.range(interfaceC2375211Hrg);
            }
            return interfaceC2375211Hrg.range();
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    @Override // X.InterfaceC2375231Hri
    public ZonedDateTime withZoneSameLocal(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.zone.equals(zoneId)) {
            return this;
        }
        return ofLocal(this.dateTime, zoneId, this.offset);
    }

    public static ZonedDateTime now(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        return ofInstant(clock.instant(), clock.getZone());
    }

    public static ZonedDateTime readExternal(ObjectInput objectInput) throws IOException {
        LocalDateTime external = LocalDateTime.readExternal(objectInput);
        ZoneOffset external2 = ZoneOffset.readExternal(objectInput);
        ZoneId zoneId = (ZoneId) Ser.read(objectInput);
        Objects.requireNonNull(external, "localDateTime");
        Objects.requireNonNull(external2, "offset");
        Objects.requireNonNull(zoneId, "zone");
        if ((zoneId instanceof ZoneOffset) && !external2.equals(zoneId)) {
            throw new IllegalArgumentException("ZoneId must match ZoneOffset");
        }
        return new ZonedDateTime(external, external2, zoneId);
    }

    public final ZonedDateTime LIZLLL(ZoneOffset zoneOffset) {
        if (!zoneOffset.equals(this.offset) && this.zone.getRules().isValidOffset(this.dateTime, zoneOffset)) {
            return new ZonedDateTime(this.dateTime, zoneOffset, this.zone);
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedDateTime)) {
            return false;
        }
        ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
        if (this.dateTime.equals(zonedDateTime.dateTime) && this.offset.equals(zonedDateTime.offset) && this.zone.equals(zonedDateTime.zone)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375191Hre.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return this.dateTime.get(interfaceC2375211Hrg);
                }
                return getOffset().getTotalSeconds();
            }
            throw new UnsupportedTemporalTypeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        }
        return C2375251Hrk.LIZIZ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375191Hre.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return this.dateTime.getLong(interfaceC2375211Hrg);
                }
                return getOffset().getTotalSeconds();
            }
            return toEpochSecond();
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    @Override // X.InterfaceC2375231Hri
    public ZonedDateTime withZoneSameInstant(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.zone.equals(zoneId)) {
            return this;
        }
        return LIZIZ(this.dateTime.toEpochSecond(this.offset), this.dateTime.getNano(), zoneId);
    }

    public static ZonedDateTime from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof ZonedDateTime) {
            return (ZonedDateTime) interfaceC2375081HrT;
        }
        try {
            ZoneId zoneIdFrom = ZoneId.from(interfaceC2375081HrT);
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            if (interfaceC2375081HrT.isSupported(chronoField)) {
                return LIZIZ(interfaceC2375081HrT.getLong(chronoField), interfaceC2375081HrT.get(ChronoField.NANO_OF_SECOND), zoneIdFrom);
            }
            return of(LocalDate.from(interfaceC2375081HrT), LocalTime.from(interfaceC2375081HrT), zoneIdFrom);
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain ZonedDateTime from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    @Override // X.InterfaceC2375231Hri
    /* renamed from: plus, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime m112plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        if (interfaceC2375381Hrx instanceof Period) {
            return LIZJ(this.dateTime.m118plus(interfaceC2375381Hrx));
        }
        Objects.requireNonNull(interfaceC2375381Hrx, "amountToAdd");
        return (ZonedDateTime) interfaceC2375381Hrx.addTo(this);
    }

    @Override // X.InterfaceC2375231Hri
    /* renamed from: minus, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime m111minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        if (interfaceC2375381Hrx instanceof Period) {
            return LIZJ(this.dateTime.m117minus(interfaceC2375381Hrx));
        }
        Objects.requireNonNull(interfaceC2375381Hrx, "amountToSubtract");
        return (ZonedDateTime) interfaceC2375381Hrx.subtractFrom(this);
    }

    @Override // X.InterfaceC2375371Hrw
    public ZonedDateTime with(InterfaceC2375531HsC interfaceC2375531HsC) {
        if (interfaceC2375531HsC instanceof LocalDate) {
            return LIZJ(LocalDateTime.of((LocalDate) interfaceC2375531HsC, this.dateTime.toLocalTime()));
        }
        if (interfaceC2375531HsC instanceof LocalTime) {
            return LIZJ(LocalDateTime.of(this.dateTime.toLocalDate(), (LocalTime) interfaceC2375531HsC));
        }
        if (interfaceC2375531HsC instanceof LocalDateTime) {
            return LIZJ((LocalDateTime) interfaceC2375531HsC);
        }
        if (interfaceC2375531HsC instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) interfaceC2375531HsC;
            return ofLocal(offsetDateTime.toLocalDateTime(), this.zone, offsetDateTime.getOffset());
        }
        if (interfaceC2375531HsC instanceof Instant) {
            Instant instant = (Instant) interfaceC2375531HsC;
            return LIZIZ(instant.getEpochSecond(), instant.getNano(), this.zone);
        }
        if (interfaceC2375531HsC instanceof ZoneOffset) {
            return LIZLLL((ZoneOffset) interfaceC2375531HsC);
        }
        return (ZonedDateTime) interfaceC2375531HsC.adjustInto(this);
    }

    public static ZonedDateTime of(LocalDateTime localDateTime, ZoneId zoneId) {
        return ofLocal(localDateTime, zoneId, null);
    }

    public static ZonedDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return LIZIZ(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    public static ZonedDateTime parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (ZonedDateTime) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1Hsb
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return ZonedDateTime.from(interfaceC2375081HrT);
            }
        });
    }

    @Override // X.InterfaceC2375371Hrw
    public ZonedDateTime minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        ZonedDateTime zonedDateTimeFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            ZonedDateTime zonedDateTimeWithZoneSameInstant = zonedDateTimeFrom.withZoneSameInstant(this.zone);
            if (interfaceC2375501Hs9.isDateBased()) {
                return this.dateTime.until(zonedDateTimeWithZoneSameInstant.dateTime, interfaceC2375501Hs9);
            }
            return toOffsetDateTime().until(zonedDateTimeWithZoneSameInstant.toOffsetDateTime(), interfaceC2375501Hs9);
        }
        return interfaceC2375501Hs9.between(this, zonedDateTimeFrom);
    }

    @Override // X.InterfaceC2375371Hrw
    public ZonedDateTime with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            int i = C2375191Hre.LIZ[chronoField.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return LIZJ(this.dateTime.with(interfaceC2375211Hrg, j));
                }
                return LIZLLL(ZoneOffset.ofTotalSeconds(chronoField.checkValidIntValue(j)));
            }
            return LIZIZ(j, getNano(), this.zone);
        }
        return (ZonedDateTime) interfaceC2375211Hrg.adjustInto(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public ZonedDateTime plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            if (interfaceC2375501Hs9.isDateBased()) {
                return LIZJ(this.dateTime.plus(j, interfaceC2375501Hs9));
            }
            return ofInstant(this.dateTime.plus(j, interfaceC2375501Hs9), this.offset, this.zone);
        }
        return (ZonedDateTime) interfaceC2375501Hs9.addTo(this, j);
    }

    public ZonedDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        this.dateTime = localDateTime;
        this.offset = zoneOffset;
        this.zone = zoneId;
    }

    public static ZonedDateTime LIZIZ(long j, int i, ZoneId zoneId) {
        ZoneOffset offset = zoneId.getRules().getOffset(Instant.ofEpochSecond(j, i));
        return new ZonedDateTime(LocalDateTime.ofEpochSecond(j, i, offset), offset, zoneId);
    }

    public static ZonedDateTime of(LocalDate localDate, LocalTime localTime, ZoneId zoneId) {
        return of(LocalDateTime.of(localDate, localTime), zoneId);
    }

    public static ZonedDateTime ofInstant(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneOffset, "offset");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId.getRules().isValidOffset(localDateTime, zoneOffset)) {
            return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
        }
        return LIZIZ(localDateTime.toEpochSecond(zoneOffset), localDateTime.getNano(), zoneId);
    }

    public static ZonedDateTime ofLocal(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, (ZoneOffset) zoneId, zoneId);
        }
        ZoneRules rules = zoneId.getRules();
        List<ZoneOffset> validOffsets = rules.getValidOffsets(localDateTime);
        if (validOffsets.size() == 1) {
            zoneOffset = validOffsets.get(0);
        } else if (validOffsets.size() == 0) {
            ZoneOffsetTransition transition = rules.getTransition(localDateTime);
            localDateTime = localDateTime.plusSeconds(transition.getDuration().getSeconds());
            zoneOffset = transition.getOffsetAfter();
        } else if (zoneOffset == null || !validOffsets.contains(zoneOffset)) {
            zoneOffset = validOffsets.get(0);
            Objects.requireNonNull(zoneOffset, "offset");
        }
        return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
    }

    public static ZonedDateTime ofStrict(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneOffset, "offset");
        Objects.requireNonNull(zoneId, "zone");
        ZoneRules rules = zoneId.getRules();
        if (!rules.isValidOffset(localDateTime, zoneOffset)) {
            ZoneOffsetTransition transition = rules.getTransition(localDateTime);
            if (transition != null && transition.isGap()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocalDateTime '");
                sb.append(localDateTime);
                sb.append("' does not exist in zone '");
                sb.append(zoneId);
                sb.append("' due to a gap in the local time-line, typically caused by daylight savings");
                throw new DateTimeException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ZoneOffset '");
            sb2.append(zoneOffset);
            sb2.append("' is not valid for LocalDateTime '");
            sb2.append(localDateTime);
            sb2.append("' in zone '");
            sb2.append(zoneId);
            sb2.append("'");
            throw new DateTimeException(StringBuilderCache.release(sb2));
        }
        return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
    }

    public static ZonedDateTime of(int i, int i2, int i3, int i4, int i5, int i6, int i7, ZoneId zoneId) {
        return ofLocal(LocalDateTime.of(i, i2, i3, i4, i5, i6, i7), zoneId, null);
    }
}
