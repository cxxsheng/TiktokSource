package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375201Hrf;
import X.C2375661HsP;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import Y.AComparatorS100S0000000_52;
import bytedance.jvm.time.OffsetDateTime;
import bytedance.jvm.time.chrono.IsoChronology;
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
import java.util.Comparator;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class OffsetDateTime implements InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<OffsetDateTime>, Serializable {
    public static final long serialVersionUID = 2287754244819255394L;
    public final LocalDateTime dateTime;
    public final ZoneOffset offset;
    public static final OffsetDateTime MIN = LocalDateTime.MIN.atOffset(ZoneOffset.MAX);
    public static final OffsetDateTime MAX = LocalDateTime.MAX.atOffset(ZoneOffset.MIN);

    public ZoneOffset getOffset() {
        return this.offset;
    }

    public LocalDateTime toLocalDateTime() {
        return this.dateTime;
    }

    public static Comparator<OffsetDateTime> timeLineOrder() {
        return new AComparatorS100S0000000_52(1);
    }

    private Object writeReplace() {
        return new Ser((byte) 10, this);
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

    public LocalDate toLocalDate() {
        return this.dateTime.toLocalDate();
    }

    public LocalTime toLocalTime() {
        return this.dateTime.toLocalTime();
    }

    public int hashCode() {
        return this.dateTime.hashCode() ^ this.offset.hashCode();
    }

    public long toEpochSecond() {
        return this.dateTime.toEpochSecond(this.offset);
    }

    public Instant toInstant() {
        return this.dateTime.toInstant(this.offset);
    }

    public OffsetTime toOffsetTime() {
        return OffsetTime.of(this.dateTime.toLocalTime(), this.offset);
    }

    public ZonedDateTime toZonedDateTime() {
        return ZonedDateTime.of(this.dateTime, this.offset);
    }

    public static OffsetDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.dateTime.toString());
        sb.append(this.offset.toString());
        return StringBuilderCache.release(sb);
    }

    public static OffsetDateTime parse(CharSequence charSequence) {
        return parse(charSequence, C2374961HrH.LJIIJJI);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public OffsetDateTime withOffsetSameLocal(ZoneOffset zoneOffset) {
        return LIZJ(this.dateTime, zoneOffset);
    }

    public static OffsetDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static OffsetDateTime readExternal(ObjectInput objectInput) {
        return of(LocalDateTime.readExternal(objectInput), ZoneOffset.readExternal(objectInput));
    }

    public ZonedDateTime atZoneSameInstant(ZoneId zoneId) {
        return ZonedDateTime.ofInstant(this.dateTime, this.offset, zoneId);
    }

    public ZonedDateTime atZoneSimilarLocal(ZoneId zoneId) {
        return ZonedDateTime.ofLocal(this.dateTime, zoneId, this.offset);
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

    public OffsetDateTime plusDays(long j) {
        return LIZJ(this.dateTime.plusDays(j), this.offset);
    }

    public OffsetDateTime plusHours(long j) {
        return LIZJ(this.dateTime.plusHours(j), this.offset);
    }

    public OffsetDateTime plusMinutes(long j) {
        return LIZJ(this.dateTime.plusMinutes(j), this.offset);
    }

    public OffsetDateTime plusMonths(long j) {
        return LIZJ(this.dateTime.plusMonths(j), this.offset);
    }

    public OffsetDateTime plusNanos(long j) {
        return LIZJ(this.dateTime.plusNanos(j), this.offset);
    }

    public OffsetDateTime plusSeconds(long j) {
        return LIZJ(this.dateTime.plusSeconds(j), this.offset);
    }

    public OffsetDateTime plusWeeks(long j) {
        return LIZJ(this.dateTime.plusWeeks(j), this.offset);
    }

    public OffsetDateTime plusYears(long j) {
        return LIZJ(this.dateTime.plusYears(j), this.offset);
    }

    public OffsetDateTime truncatedTo(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return LIZJ(this.dateTime.truncatedTo(interfaceC2375501Hs9), this.offset);
    }

    public OffsetDateTime withDayOfMonth(int i) {
        return LIZJ(this.dateTime.withDayOfMonth(i), this.offset);
    }

    public OffsetDateTime withDayOfYear(int i) {
        return LIZJ(this.dateTime.withDayOfYear(i), this.offset);
    }

    public OffsetDateTime withHour(int i) {
        return LIZJ(this.dateTime.withHour(i), this.offset);
    }

    public OffsetDateTime withMinute(int i) {
        return LIZJ(this.dateTime.withMinute(i), this.offset);
    }

    public OffsetDateTime withMonth(int i) {
        return LIZJ(this.dateTime.withMonth(i), this.offset);
    }

    public OffsetDateTime withNano(int i) {
        return LIZJ(this.dateTime.withNano(i), this.offset);
    }

    public OffsetDateTime withSecond(int i) {
        return LIZJ(this.dateTime.withSecond(i), this.offset);
    }

    public OffsetDateTime withYear(int i) {
        return LIZJ(this.dateTime.withYear(i), this.offset);
    }

    public void writeExternal(ObjectOutput objectOutput) {
        this.dateTime.writeExternal(objectOutput);
        this.offset.writeExternal(objectOutput);
    }

    @Override // java.lang.Comparable
    public int compareTo(OffsetDateTime offsetDateTime) {
        int iLIZIZ = LIZIZ(this, offsetDateTime);
        if (iLIZIZ == 0) {
            return toLocalDateTime().compareTo((InterfaceC2375241Hrj<?>) offsetDateTime.toLocalDateTime());
        }
        return iLIZIZ;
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

    public OffsetDateTime minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return plusDays(Long.MAX_VALUE).plusDays(1L);
        }
        return plusDays(-j);
    }

    public OffsetDateTime minusHours(long j) {
        if (j == Long.MIN_VALUE) {
            return plusHours(Long.MAX_VALUE).plusHours(1L);
        }
        return plusHours(-j);
    }

    public OffsetDateTime minusMinutes(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMinutes(Long.MAX_VALUE).plusMinutes(1L);
        }
        return plusMinutes(-j);
    }

    public OffsetDateTime minusMonths(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMonths(Long.MAX_VALUE).plusMonths(1L);
        }
        return plusMonths(-j);
    }

    public OffsetDateTime minusNanos(long j) {
        if (j == Long.MIN_VALUE) {
            return plusNanos(Long.MAX_VALUE).plusNanos(1L);
        }
        return plusNanos(-j);
    }

    public OffsetDateTime minusSeconds(long j) {
        if (j == Long.MIN_VALUE) {
            return plusSeconds(Long.MAX_VALUE).plusSeconds(1L);
        }
        return plusSeconds(-j);
    }

    public OffsetDateTime minusWeeks(long j) {
        if (j == Long.MIN_VALUE) {
            return plusWeeks(Long.MAX_VALUE).plusWeeks(1L);
        }
        return plusWeeks(-j);
    }

    public OffsetDateTime minusYears(long j) {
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

    public static OffsetDateTime now(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        Instant instant = clock.instant();
        return ofInstant(instant, clock.getZone().getRules().getOffset(instant));
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.EPOCH_DAY, toLocalDate().toEpochDay()).with(ChronoField.NANO_OF_DAY, toLocalTime().toNanoOfDay()).with(ChronoField.OFFSET_SECONDS, getOffset().getTotalSeconds());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OffsetDateTime)) {
            return false;
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
        if (this.dateTime.equals(offsetDateTime.dateTime) && this.offset.equals(offsetDateTime.offset)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375661HsP.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return this.dateTime.get(interfaceC2375211Hrg);
                }
                return getOffset().getTotalSeconds();
            }
            throw new UnsupportedTemporalTypeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        }
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375661HsP.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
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

    public boolean isAfter(OffsetDateTime offsetDateTime) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = offsetDateTime.toEpochSecond();
        if (epochSecond <= epochSecond2) {
            if (epochSecond == epochSecond2 && toLocalTime().getNano() > offsetDateTime.toLocalTime().getNano()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean isBefore(OffsetDateTime offsetDateTime) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = offsetDateTime.toEpochSecond();
        if (epochSecond >= epochSecond2) {
            if (epochSecond == epochSecond2 && toLocalTime().getNano() < offsetDateTime.toLocalTime().getNano()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean isEqual(OffsetDateTime offsetDateTime) {
        if (toEpochSecond() == offsetDateTime.toEpochSecond() && toLocalTime().getNano() == offsetDateTime.toLocalTime().getNano()) {
            return true;
        }
        return false;
    }

    public OffsetDateTime minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (OffsetDateTime) interfaceC2375381Hrx.subtractFrom(this);
    }

    public OffsetDateTime plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (OffsetDateTime) interfaceC2375381Hrx.addTo(this);
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF != C2375101HrV.LIZLLL && interfaceC2374941HrF != C2375101HrV.LJ) {
            if (interfaceC2374941HrF == C2375101HrV.LIZ) {
                return null;
            }
            if (interfaceC2374941HrF == C2375101HrV.LJFF) {
                return (R) toLocalDate();
            }
            if (interfaceC2374941HrF == C2375101HrV.LJI) {
                return (R) toLocalTime();
            }
            if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
                return (R) IsoChronology.INSTANCE;
            }
            if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
                return (R) ChronoUnit.NANOS;
            }
            return interfaceC2374941HrF.LIZ(this);
        }
        return (R) getOffset();
    }

    public OffsetDateTime withOffsetSameInstant(ZoneOffset zoneOffset) {
        if (zoneOffset.equals(this.offset)) {
            return this;
        }
        return new OffsetDateTime(this.dateTime.plusSeconds(zoneOffset.getTotalSeconds() - this.offset.getTotalSeconds()), zoneOffset);
    }

    public static OffsetDateTime from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof OffsetDateTime) {
            return (OffsetDateTime) interfaceC2375081HrT;
        }
        try {
            ZoneOffset zoneOffsetFrom = ZoneOffset.from(interfaceC2375081HrT);
            LocalDate localDate = (LocalDate) interfaceC2375081HrT.query(C2375101HrV.LJFF);
            LocalTime localTime = (LocalTime) interfaceC2375081HrT.query(C2375101HrV.LJI);
            if (localDate != null && localTime != null) {
                return of(localDate, localTime, zoneOffsetFrom);
            }
            return ofInstant(Instant.from(interfaceC2375081HrT), zoneOffsetFrom);
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain OffsetDateTime from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetDateTime with(InterfaceC2375531HsC interfaceC2375531HsC) {
        if (!(interfaceC2375531HsC instanceof LocalDate) && !(interfaceC2375531HsC instanceof LocalTime) && !(interfaceC2375531HsC instanceof LocalDateTime)) {
            if (interfaceC2375531HsC instanceof Instant) {
                return ofInstant((Instant) interfaceC2375531HsC, this.offset);
            }
            if (interfaceC2375531HsC instanceof ZoneOffset) {
                return LIZJ(this.dateTime, (ZoneOffset) interfaceC2375531HsC);
            }
            if (interfaceC2375531HsC instanceof OffsetDateTime) {
                return (OffsetDateTime) interfaceC2375531HsC;
            }
            return (OffsetDateTime) interfaceC2375531HsC.adjustInto(this);
        }
        return LIZJ(this.dateTime.with(interfaceC2375531HsC), this.offset);
    }

    public static OffsetDateTime of(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return new OffsetDateTime(localDateTime, zoneOffset);
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.dateTime = localDateTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.offset = zoneOffset;
    }

    public static OffsetDateTime parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (OffsetDateTime) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsX
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return OffsetDateTime.from(interfaceC2375081HrT);
            }
        });
    }

    public final OffsetDateTime LIZJ(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        if (this.dateTime == localDateTime && this.offset.equals(zoneOffset)) {
            return this;
        }
        return new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetDateTime minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetDateTime plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            return LIZJ(this.dateTime.plus(j, interfaceC2375501Hs9), this.offset);
        }
        return (OffsetDateTime) interfaceC2375501Hs9.addTo(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        OffsetDateTime offsetDateTimeFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            return this.dateTime.until(offsetDateTimeFrom.withOffsetSameInstant(this.offset).dateTime, interfaceC2375501Hs9);
        }
        return interfaceC2375501Hs9.between(this, offsetDateTimeFrom);
    }

    public static int LIZIZ(OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2) {
        if (offsetDateTime.getOffset().equals(offsetDateTime2.getOffset())) {
            return offsetDateTime.toLocalDateTime().compareTo((InterfaceC2375241Hrj<?>) offsetDateTime2.toLocalDateTime());
        }
        int iCompare = Long.compare(offsetDateTime.toEpochSecond(), offsetDateTime2.toEpochSecond());
        if (iCompare == 0) {
            return offsetDateTime.toLocalTime().getNano() - offsetDateTime2.toLocalTime().getNano();
        }
        return iCompare;
    }

    public static OffsetDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset offset = zoneId.getRules().getOffset(instant);
        return new OffsetDateTime(LocalDateTime.ofEpochSecond(instant.getEpochSecond(), instant.getNano(), offset), offset);
    }

    @Override // X.InterfaceC2375371Hrw
    public OffsetDateTime with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            int i = C2375661HsP.LIZ[chronoField.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return LIZJ(this.dateTime.with(interfaceC2375211Hrg, j), this.offset);
                }
                return LIZJ(this.dateTime, ZoneOffset.ofTotalSeconds(chronoField.checkValidIntValue(j)));
            }
            return ofInstant(Instant.ofEpochSecond(j, getNano()), this.offset);
        }
        return (OffsetDateTime) interfaceC2375211Hrg.adjustInto(this, j);
    }

    public static OffsetDateTime of(LocalDate localDate, LocalTime localTime, ZoneOffset zoneOffset) {
        return new OffsetDateTime(LocalDateTime.of(localDate, localTime), zoneOffset);
    }

    public static OffsetDateTime of(int i, int i2, int i3, int i4, int i5, int i6, int i7, ZoneOffset zoneOffset) {
        return new OffsetDateTime(LocalDateTime.of(i, i2, i3, i4, i5, i6, i7), zoneOffset);
    }
}
