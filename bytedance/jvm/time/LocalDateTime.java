package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375201Hrf;
import X.C2375271Hrm;
import X.C2375321Hrr;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375281Hrn;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.LocalDateTime;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class LocalDateTime implements InterfaceC2375371Hrw, InterfaceC2375531HsC, InterfaceC2375241Hrj<LocalDate>, Serializable {
    public static final long serialVersionUID = 6207766400415563566L;
    public final LocalDate date;
    public final LocalTime time;
    public static final LocalDateTime MIN = of(LocalDate.MIN, LocalTime.MIN);
    public static final LocalDateTime MAX = of(LocalDate.MAX, LocalTime.MAX);

    @Override // X.InterfaceC2375241Hrj
    public /* bridge */ /* synthetic */ long toEpochSecond(ZoneOffset zoneOffset) {
        return C2375271Hrm.LJI(this, zoneOffset);
    }

    @Override // X.InterfaceC2375241Hrj
    public LocalDate toLocalDate() {
        return this.date;
    }

    @Override // X.InterfaceC2375241Hrj
    public LocalTime toLocalTime() {
        return this.time;
    }

    private Object writeReplace() {
        return new Ser((byte) 5, this);
    }

    public int getDayOfMonth() {
        return this.date.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.date.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.date.getDayOfYear();
    }

    public int getHour() {
        return this.time.getHour();
    }

    public int getMinute() {
        return this.time.getMinute();
    }

    public Month getMonth() {
        return this.date.getMonth();
    }

    public int getMonthValue() {
        return this.date.getMonthValue();
    }

    public int getNano() {
        return this.time.getNano();
    }

    public int getSecond() {
        return this.time.getSecond();
    }

    public int getYear() {
        return this.date.getYear();
    }

    @Override // X.InterfaceC2375241Hrj
    public InterfaceC2375281Hrn getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // X.InterfaceC2375241Hrj
    public int hashCode() {
        return this.date.hashCode() ^ this.time.hashCode();
    }

    public static LocalDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    @Override // X.InterfaceC2375241Hrj
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.date.toString());
        sb.append('T');
        sb.append(this.time.toString());
        return StringBuilderCache.release(sb);
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        return parse(charSequence, C2374961HrH.LJIIJ);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return C2375271Hrm.LIZ(this, interfaceC2375371Hrw);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.of(this, zoneOffset);
    }

    public static LocalDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static LocalDateTime readExternal(DataInput dataInput) {
        return of(LocalDate.readExternal(dataInput), LocalTime.readExternal(dataInput));
    }

    @Override // X.InterfaceC2375241Hrj
    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.of(this, zoneId);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(InterfaceC2375241Hrj<?> interfaceC2375241Hrj) {
        if (interfaceC2375241Hrj instanceof LocalDateTime) {
            return LIZIZ((LocalDateTime) interfaceC2375241Hrj);
        }
        return C2375271Hrm.LIZIZ(this, interfaceC2375241Hrj);
    }

    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    public LocalDateTime minusHours(long j) {
        return LIZJ(this.date, j, 0L, 0L, 0L, -1);
    }

    public LocalDateTime minusMinutes(long j) {
        return LIZJ(this.date, 0L, j, 0L, 0L, -1);
    }

    public LocalDateTime minusNanos(long j) {
        return LIZJ(this.date, 0L, 0L, 0L, j, -1);
    }

    public LocalDateTime minusSeconds(long j) {
        return LIZJ(this.date, 0L, 0L, j, 0L, -1);
    }

    public LocalDateTime plusDays(long j) {
        return LIZLLL(this.date.plusDays(j), this.time);
    }

    public LocalDateTime plusHours(long j) {
        return LIZJ(this.date, j, 0L, 0L, 0L, 1);
    }

    public LocalDateTime plusMinutes(long j) {
        return LIZJ(this.date, 0L, j, 0L, 0L, 1);
    }

    public LocalDateTime plusMonths(long j) {
        return LIZLLL(this.date.plusMonths(j), this.time);
    }

    public LocalDateTime plusNanos(long j) {
        return LIZJ(this.date, 0L, 0L, 0L, j, 1);
    }

    public LocalDateTime plusSeconds(long j) {
        return LIZJ(this.date, 0L, 0L, j, 0L, 1);
    }

    public LocalDateTime plusWeeks(long j) {
        return LIZLLL(this.date.plusWeeks(j), this.time);
    }

    public LocalDateTime plusYears(long j) {
        return LIZLLL(this.date.plusYears(j), this.time);
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LJFF) {
            return (R) this.date;
        }
        return (R) C2375271Hrm.LJFF(this, interfaceC2374941HrF);
    }

    public LocalDateTime truncatedTo(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return LIZLLL(this.date, this.time.truncatedTo(interfaceC2375501Hs9));
    }

    public LocalDateTime withDayOfMonth(int i) {
        return LIZLLL(this.date.withDayOfMonth(i), this.time);
    }

    public LocalDateTime withDayOfYear(int i) {
        return LIZLLL(this.date.withDayOfYear(i), this.time);
    }

    public LocalDateTime withHour(int i) {
        return LIZLLL(this.date, this.time.withHour(i));
    }

    public LocalDateTime withMinute(int i) {
        return LIZLLL(this.date, this.time.withMinute(i));
    }

    public LocalDateTime withMonth(int i) {
        return LIZLLL(this.date.withMonth(i), this.time);
    }

    public LocalDateTime withNano(int i) {
        return LIZLLL(this.date, this.time.withNano(i));
    }

    public LocalDateTime withSecond(int i) {
        return LIZLLL(this.date, this.time.withSecond(i));
    }

    public LocalDateTime withYear(int i) {
        return LIZLLL(this.date.withYear(i), this.time);
    }

    public void writeExternal(DataOutput dataOutput) {
        this.date.writeExternal(dataOutput);
        this.time.writeExternal(dataOutput);
    }

    public final int LIZIZ(LocalDateTime localDateTime) {
        int iCompareTo0 = this.date.compareTo0(localDateTime.toLocalDate());
        if (iCompareTo0 == 0) {
            return this.time.compareTo(localDateTime.toLocalTime());
        }
        return iCompareTo0;
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return this.time.get(interfaceC2375211Hrg);
            }
            return this.date.get(interfaceC2375211Hrg);
        }
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return this.time.getLong(interfaceC2375211Hrg);
            }
            return this.date.getLong(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    public boolean isAfter(InterfaceC2375241Hrj<?> interfaceC2375241Hrj) {
        if (interfaceC2375241Hrj instanceof LocalDateTime) {
            if (LIZIZ((LocalDateTime) interfaceC2375241Hrj) > 0) {
                return true;
            }
            return false;
        }
        return C2375271Hrm.LIZJ(this, interfaceC2375241Hrj);
    }

    public boolean isBefore(InterfaceC2375241Hrj<?> interfaceC2375241Hrj) {
        if (interfaceC2375241Hrj instanceof LocalDateTime) {
            if (LIZIZ((LocalDateTime) interfaceC2375241Hrj) < 0) {
                return true;
            }
            return false;
        }
        return C2375271Hrm.LIZLLL(this, interfaceC2375241Hrj);
    }

    public boolean isEqual(InterfaceC2375241Hrj<?> interfaceC2375241Hrj) {
        if (interfaceC2375241Hrj instanceof LocalDateTime) {
            if (LIZIZ((LocalDateTime) interfaceC2375241Hrj) == 0) {
                return true;
            }
            return false;
        }
        return C2375271Hrm.LJ(this, interfaceC2375241Hrj);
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

    public LocalDateTime minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return plusDays(Long.MAX_VALUE).plusDays(1L);
        }
        return plusDays(-j);
    }

    public LocalDateTime minusMonths(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMonths(Long.MAX_VALUE).plusMonths(1L);
        }
        return plusMonths(-j);
    }

    public LocalDateTime minusWeeks(long j) {
        if (j == Long.MIN_VALUE) {
            return plusWeeks(Long.MAX_VALUE).plusWeeks(1L);
        }
        return plusWeeks(-j);
    }

    public LocalDateTime minusYears(long j) {
        if (j == Long.MIN_VALUE) {
            return plusYears(Long.MAX_VALUE).plusYears(1L);
        }
        return plusYears(-j);
    }

    @Override // X.InterfaceC2375241Hrj
    /* renamed from: plus, reason: merged with bridge method [inline-methods] */
    public LocalDateTime m96plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        if (interfaceC2375381Hrx instanceof Period) {
            return LIZLLL(this.date.m93plus(interfaceC2375381Hrx), this.time);
        }
        Objects.requireNonNull(interfaceC2375381Hrx, "amountToAdd");
        return (LocalDateTime) interfaceC2375381Hrx.addTo(this);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return this.time.range(interfaceC2375211Hrg);
            }
            return this.date.range(interfaceC2375211Hrg);
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    public Instant toInstant(ZoneOffset zoneOffset) {
        return Instant.ofEpochSecond(toEpochSecond(zoneOffset), toLocalTime().getNano());
    }

    public static LocalDateTime now(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        Instant instant = clock.instant();
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), clock.getZone().getRules().getOffset(instant));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalDateTime)) {
            return false;
        }
        LocalDateTime localDateTime = (LocalDateTime) obj;
        if (this.date.equals(localDateTime.date) && this.time.equals(localDateTime.time)) {
            return true;
        }
        return false;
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
    /* renamed from: minus, reason: merged with bridge method [inline-methods] */
    public LocalDateTime m95minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        if (interfaceC2375381Hrx instanceof Period) {
            return LIZLLL(this.date.m91minus(interfaceC2375381Hrx), this.time);
        }
        Objects.requireNonNull(interfaceC2375381Hrx, "amountToSubtract");
        return (LocalDateTime) interfaceC2375381Hrx.subtractFrom(this);
    }

    public static LocalDateTime from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof LocalDateTime) {
            return (LocalDateTime) interfaceC2375081HrT;
        }
        if (interfaceC2375081HrT instanceof ZonedDateTime) {
            return ((ZonedDateTime) interfaceC2375081HrT).toLocalDateTime();
        }
        if (interfaceC2375081HrT instanceof OffsetDateTime) {
            return ((OffsetDateTime) interfaceC2375081HrT).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.from(interfaceC2375081HrT), LocalTime.from(interfaceC2375081HrT));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain LocalDateTime from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDateTime with(InterfaceC2375531HsC interfaceC2375531HsC) {
        if (interfaceC2375531HsC instanceof LocalDate) {
            return LIZLLL((LocalDate) interfaceC2375531HsC, this.time);
        }
        if (interfaceC2375531HsC instanceof LocalTime) {
            return LIZLLL(this.date, (LocalTime) interfaceC2375531HsC);
        }
        if (interfaceC2375531HsC instanceof LocalDateTime) {
            return (LocalDateTime) interfaceC2375531HsC;
        }
        return (LocalDateTime) interfaceC2375531HsC.adjustInto(this);
    }

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.date = localDate;
        this.time = localTime;
    }

    public static LocalDateTime of(LocalDate localDate, LocalTime localTime) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    public final LocalDateTime LIZLLL(LocalDate localDate, LocalTime localTime) {
        if (this.date == localDate && this.time == localTime) {
            return this;
        }
        return new LocalDateTime(localDate, localTime);
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), zoneId.getRules().getOffset(instant));
    }

    public static LocalDateTime parse(CharSequence charSequence, C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return (LocalDateTime) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsU
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return LocalDateTime.from(interfaceC2375081HrT);
            }
        });
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDateTime minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDateTime with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (((ChronoField) interfaceC2375211Hrg).isTimeBased()) {
                return LIZLLL(this.date, this.time.with(interfaceC2375211Hrg, j));
            }
            return LIZLLL(this.date.with(interfaceC2375211Hrg, j), this.time);
        }
        return (LocalDateTime) interfaceC2375211Hrg.adjustInto(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public LocalDateTime plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            switch (C2375321Hrr.LIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return plusNanos(j);
                case 2:
                    return plusDays(j / 86400000000L).plusNanos((j % 86400000000L) * 1000);
                case 3:
                    return plusDays(j / 86400000).plusNanos((j % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j);
                case 5:
                    return plusMinutes(j);
                case 6:
                    return plusHours(j);
                case 7:
                    return plusDays(j / 256).plusHours((j % 256) * 12);
                default:
                    return LIZLLL(this.date.plus(j, interfaceC2375501Hs9), this.time);
            }
        }
        return (LocalDateTime) interfaceC2375501Hs9.addTo(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        long j;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        LocalDateTime localDateTimeFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            if (interfaceC2375501Hs9.isTimeBased()) {
                long jDaysUntil = this.date.daysUntil(localDateTimeFrom.date);
                if (jDaysUntil == 0) {
                    return this.time.until(localDateTimeFrom.time, interfaceC2375501Hs9);
                }
                long nanoOfDay = localDateTimeFrom.time.toNanoOfDay() - this.time.toNanoOfDay();
                if (jDaysUntil > 0) {
                    j = jDaysUntil - 1;
                    j2 = nanoOfDay + 86400000000000L;
                } else {
                    j = jDaysUntil + 1;
                    j2 = nanoOfDay - 86400000000000L;
                }
                switch (C2375321Hrr.LIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                    case 1:
                        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(86400000000000L) + Long.numberOfLeadingZeros(-86400000000001L);
                        if (iNumberOfLeadingZeros > 65) {
                            j *= 86400000000000L;
                            break;
                        } else {
                            if (iNumberOfLeadingZeros >= 64) {
                                long j3 = j * 86400000000000L;
                                if (j == 0 || j3 / j == 86400000000000L) {
                                    j = j3;
                                    break;
                                }
                            }
                            throw new ArithmeticException();
                        }
                    case 2:
                        int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(86400000000L) + Long.numberOfLeadingZeros(-86400000001L);
                        if (iNumberOfLeadingZeros2 > 65) {
                            j *= 86400000000L;
                        } else {
                            if (iNumberOfLeadingZeros2 >= 64) {
                                long j4 = j * 86400000000L;
                                if (j == 0 || j4 / j == 86400000000L) {
                                    j = j4;
                                }
                            }
                            throw new ArithmeticException();
                        }
                        j2 /= 1000;
                        break;
                    case 3:
                        int iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(86400000L) + Long.numberOfLeadingZeros(-86400001L);
                        if (iNumberOfLeadingZeros3 > 65) {
                            j *= 86400000;
                        } else {
                            if (iNumberOfLeadingZeros3 >= 64) {
                                long j5 = j * 86400000;
                                if (j == 0 || j5 / j == 86400000) {
                                    j = j5;
                                }
                            }
                            throw new ArithmeticException();
                        }
                        j2 /= 1000000;
                        break;
                    case 4:
                        long j6 = 86400;
                        int iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j6) + Long.numberOfLeadingZeros(~j6);
                        if (iNumberOfLeadingZeros4 > 65) {
                            j *= j6;
                        } else {
                            if (iNumberOfLeadingZeros4 >= 64) {
                                if (j >= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (j6 != Long.MIN_VALUE) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2 | z) {
                                    long j7 = j * j6;
                                    if (j == 0 || j7 / j == j6) {
                                        j = j7;
                                    }
                                }
                            }
                            throw new ArithmeticException();
                        }
                        j2 /= 1000000000;
                        break;
                    case 5:
                        long j8 = 1440;
                        int iNumberOfLeadingZeros5 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j8) + Long.numberOfLeadingZeros(~j8);
                        if (iNumberOfLeadingZeros5 > 65) {
                            j *= j8;
                        } else {
                            if (iNumberOfLeadingZeros5 >= 64) {
                                if (j >= 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (j8 != Long.MIN_VALUE) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4 | z3) {
                                    long j9 = j * j8;
                                    if (j == 0 || j9 / j == j8) {
                                        j = j9;
                                    }
                                }
                            }
                            throw new ArithmeticException();
                        }
                        j2 /= 60000000000L;
                        break;
                    case 6:
                        long j10 = 24;
                        int iNumberOfLeadingZeros6 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j10);
                        if (iNumberOfLeadingZeros6 > 65) {
                            j *= j10;
                        } else {
                            if (iNumberOfLeadingZeros6 >= 64) {
                                if (j >= 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (j10 != Long.MIN_VALUE) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6 | z5) {
                                    long j11 = j * j10;
                                    if (j == 0 || j11 / j == j10) {
                                        j = j11;
                                    }
                                }
                            }
                            throw new ArithmeticException();
                        }
                        j2 /= 3600000000000L;
                        break;
                    case 7:
                        long j12 = 2;
                        int iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j12) + Long.numberOfLeadingZeros(~j12);
                        if (iNumberOfLeadingZeros7 > 65) {
                            j *= j12;
                        } else {
                            if (iNumberOfLeadingZeros7 >= 64) {
                                if (j >= 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (j12 != Long.MIN_VALUE) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8 | z7) {
                                    long j13 = j * j12;
                                    if (j == 0 || j13 / j == j12) {
                                        j = j13;
                                    }
                                }
                            }
                            throw new ArithmeticException();
                        }
                        j2 /= 43200000000000L;
                        break;
                }
                long j14 = j + j2;
                if ((j2 ^ j) < 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((j ^ j14) >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z9 | z10) {
                    return j14;
                }
                throw new ArithmeticException();
            }
            LocalDate localDatePlusDays = localDateTimeFrom.date;
            if (localDatePlusDays.isAfter(this.date) && localDateTimeFrom.time.isBefore(this.time)) {
                localDatePlusDays = localDatePlusDays.minusDays(1L);
            } else if (localDatePlusDays.isBefore(this.date) && localDateTimeFrom.time.isAfter(this.time)) {
                localDatePlusDays = localDatePlusDays.plusDays(1L);
            }
            return this.date.until(localDatePlusDays, interfaceC2375501Hs9);
        }
        return interfaceC2375501Hs9.between(this, localDateTimeFrom);
    }

    public static LocalDateTime ofEpochSecond(long j, int i, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j2 = i;
        ChronoField.NANO_OF_SECOND.checkValidValue(j2);
        long totalSeconds = j + zoneOffset.getTotalSeconds();
        long j3 = 86400;
        long j4 = totalSeconds / j3;
        long j5 = 0;
        if (totalSeconds - (j3 * j4) != 0 && (((totalSeconds ^ j3) >> 63) | 1) < 0) {
            j4--;
        }
        long j6 = totalSeconds % j3;
        if (j6 != 0) {
            if ((((totalSeconds ^ j3) >> 63) | 1) <= 0) {
                j6 += j3;
            }
            j5 = j6;
        }
        return new LocalDateTime(LocalDate.ofEpochDay(j4), LocalTime.ofNanoOfDay((((int) j5) * 1000000000) + j2));
    }

    public static LocalDateTime of(int i, Month month, int i2, int i3, int i4) {
        return new LocalDateTime(LocalDate.of(i, month, i2), LocalTime.of(i3, i4));
    }

    public static LocalDateTime of(int i, int i2, int i3, int i4, int i5) {
        return new LocalDateTime(LocalDate.of(i, i2, i3), LocalTime.of(i4, i5));
    }

    public static LocalDateTime of(int i, int i2, int i3, int i4, int i5, int i6) {
        return new LocalDateTime(LocalDate.of(i, i2, i3), LocalTime.of(i4, i5, i6));
    }

    public static LocalDateTime of(int i, Month month, int i2, int i3, int i4, int i5) {
        return new LocalDateTime(LocalDate.of(i, month, i2), LocalTime.of(i3, i4, i5));
    }

    public final LocalDateTime LIZJ(LocalDate localDate, long j, long j2, long j3, long j4, int i) {
        LocalTime localTimeOfNanoOfDay;
        long j5 = 0;
        if ((j | j2 | j3 | j4) == 0) {
            return LIZLLL(localDate, this.time);
        }
        long j6 = i;
        long j7 = ((j4 / 86400000000000L) + (j3 / 86400) + (j2 / 1440) + (j / 24)) * j6;
        long nanoOfDay = this.time.toNanoOfDay();
        long j8 = (((j4 % 86400000000000L) + ((j3 % 86400) * 1000000000) + ((j2 % 1440) * 60000000000L) + ((j % 24) * 3600000000000L)) * j6) + nanoOfDay;
        long j9 = j8 / 86400000000000L;
        if (j8 - (86400000000000L * j9) != 0 && (((j8 ^ 86400000000000L) >> 63) | 1) < 0) {
            j9--;
        }
        long j10 = j7 + j9;
        long j11 = j8 % 86400000000000L;
        if (j11 != 0) {
            if ((((j8 ^ 86400000000000L) >> 63) | 1) <= 0) {
                j11 += 86400000000000L;
            }
            j5 = j11;
        }
        if (j5 == nanoOfDay) {
            localTimeOfNanoOfDay = this.time;
        } else {
            localTimeOfNanoOfDay = LocalTime.ofNanoOfDay(j5);
        }
        return LIZLLL(localDate.plusDays(j10), localTimeOfNanoOfDay);
    }

    public static LocalDateTime of(int i, Month month, int i2, int i3, int i4, int i5, int i6) {
        return new LocalDateTime(LocalDate.of(i, month, i2), LocalTime.of(i3, i4, i5, i6));
    }

    public static LocalDateTime of(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new LocalDateTime(LocalDate.of(i, i2, i3), LocalTime.of(i4, i5, i6, i7));
    }
}
