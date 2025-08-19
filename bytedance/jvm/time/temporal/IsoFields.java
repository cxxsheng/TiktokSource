package bytedance.jvm.time.temporal;

import X.C2375171Hrc;
import X.C2375421Hs1;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375501Hs9;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.DayOfWeek;
import bytedance.jvm.time.Duration;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.ResolverStyle;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class IsoFields {
    public static final InterfaceC2375211Hrg LIZ;
    public static final InterfaceC2375211Hrg LIZIZ;
    public static final InterfaceC2375211Hrg LIZJ;
    public static final InterfaceC2375501Hs9 LIZLLL;
    public static final InterfaceC2375501Hs9 LJ;

    public enum Unit implements InterfaceC2375501Hs9 {
        WEEK_BASED_YEARS("WeekBasedYears", Duration.ofSeconds(31556952)),
        QUARTER_YEARS("QuarterYears", Duration.ofSeconds(7889238));

        public final Duration duration;
        public final String name;

        @Override // X.InterfaceC2375501Hs9
        public boolean isDateBased() {
            return true;
        }

        @Override // X.InterfaceC2375501Hs9
        public boolean isDurationEstimated() {
            return true;
        }

        @Override // X.InterfaceC2375501Hs9
        public boolean isTimeBased() {
            return false;
        }

        @Override // X.InterfaceC2375501Hs9
        public Duration getDuration() {
            return this.duration;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }

        @Override // X.InterfaceC2375501Hs9
        public boolean isSupportedBy(InterfaceC2375371Hrw interfaceC2375371Hrw) {
            if (interfaceC2375371Hrw.isSupported(ChronoField.EPOCH_DAY) && IsoFields.LIZ(interfaceC2375371Hrw)) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2375501Hs9
        public <R extends InterfaceC2375371Hrw> R addTo(R r, long j) {
            boolean z;
            int i = C2375421Hs1.LIZ[ordinal()];
            boolean z2 = true;
            if (i != 1) {
                if (i == 2) {
                    return (R) r.plus(j / 4, ChronoUnit.YEARS).plus((j % 4) * 3, ChronoUnit.MONTHS);
                }
                throw new IllegalStateException("Unreachable");
            }
            InterfaceC2375211Hrg interfaceC2375211Hrg = IsoFields.LIZJ;
            long j2 = r.get(interfaceC2375211Hrg);
            long j3 = j2 + j;
            if ((j ^ j2) < 0) {
                z = true;
            } else {
                z = false;
            }
            if ((j2 ^ j3) < 0) {
                z2 = false;
            }
            if (z | z2) {
                return (R) r.with(interfaceC2375211Hrg, j3);
            }
            throw new ArithmeticException();
        }

        @Override // X.InterfaceC2375501Hs9
        public long between(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375371Hrw interfaceC2375371Hrw2) {
            boolean z;
            if (interfaceC2375371Hrw.getClass() != interfaceC2375371Hrw2.getClass()) {
                return interfaceC2375371Hrw.until(interfaceC2375371Hrw2, this);
            }
            int i = C2375421Hs1.LIZ[ordinal()];
            boolean z2 = true;
            if (i != 1) {
                if (i == 2) {
                    return interfaceC2375371Hrw.until(interfaceC2375371Hrw2, ChronoUnit.MONTHS) / 3;
                }
                throw new IllegalStateException("Unreachable");
            }
            InterfaceC2375211Hrg interfaceC2375211Hrg = IsoFields.LIZJ;
            long j = interfaceC2375371Hrw2.getLong(interfaceC2375211Hrg);
            long j2 = interfaceC2375371Hrw.getLong(interfaceC2375211Hrg);
            long j3 = j - j2;
            if ((j2 ^ j) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((j ^ j3) < 0) {
                z2 = false;
            }
            if (z | z2) {
                return j3;
            }
            throw new ArithmeticException();
        }

        Unit(String str, Duration duration) {
            this.name = str;
            this.duration = duration;
        }
    }

    static {
        Field field = Field.DAY_OF_QUARTER;
        LIZ = Field.QUARTER_OF_YEAR;
        LIZIZ = Field.WEEK_OF_WEEK_BASED_YEAR;
        LIZJ = Field.WEEK_BASED_YEAR;
        LIZLLL = Unit.WEEK_BASED_YEARS;
        LJ = Unit.QUARTER_YEARS;
    }

    public enum Field implements InterfaceC2375211Hrg {
        DAY_OF_QUARTER { // from class: bytedance.jvm.time.temporal.IsoFields.Field.1
            @Override // java.lang.Enum, X.InterfaceC2375211Hrg
            public String toString() {
                return "DayOfQuarter";
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getBaseUnit() {
                return ChronoUnit.DAYS;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getRangeUnit() {
                return IsoFields.LJ;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange range() {
                return ValueRange.of(1L, 90L, 92L);
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public String getDisplayName(Locale locale) {
                Objects.requireNonNull(locale, "locale");
                return toString();
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public long getFrom(InterfaceC2375081HrT interfaceC2375081HrT) {
                int i;
                if (isSupportedBy(interfaceC2375081HrT)) {
                    int i2 = interfaceC2375081HrT.get(ChronoField.DAY_OF_YEAR);
                    int i3 = interfaceC2375081HrT.get(ChronoField.MONTH_OF_YEAR);
                    long j = interfaceC2375081HrT.getLong(ChronoField.YEAR);
                    int[] iArr = Field.QUARTER_DAYS;
                    int i4 = (i3 - 1) / 3;
                    if (IsoChronology.INSTANCE.isLeapYear(j)) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    return i2 - iArr[i4 + i];
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public boolean isSupportedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (interfaceC2375081HrT.isSupported(ChronoField.DAY_OF_YEAR) && interfaceC2375081HrT.isSupported(ChronoField.MONTH_OF_YEAR) && interfaceC2375081HrT.isSupported(ChronoField.YEAR) && IsoFields.LIZ(interfaceC2375081HrT)) {
                    return true;
                }
                return false;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange rangeRefinedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (isSupportedBy(interfaceC2375081HrT)) {
                    long j = interfaceC2375081HrT.getLong(Field.QUARTER_OF_YEAR);
                    if (j == 1) {
                        if (IsoChronology.INSTANCE.isLeapYear(interfaceC2375081HrT.getLong(ChronoField.YEAR))) {
                            return ValueRange.of(1L, 91L);
                        }
                        return ValueRange.of(1L, 90L);
                    }
                    if (j == 2) {
                        return ValueRange.of(1L, 91L);
                    }
                    if (j != 3 && j != 4) {
                        return range();
                    }
                    return ValueRange.of(1L, 92L);
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public <R extends InterfaceC2375371Hrw> R adjustInto(R r, long j) {
                long from = getFrom(r);
                range().checkValidValue(j, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return (R) r.with(chronoField, r.getLong(chronoField) + (j - from));
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public /* bridge */ /* synthetic */ InterfaceC2375081HrT resolve(Map map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
                return resolve((Map<InterfaceC2375211Hrg, Long>) map, interfaceC2375081HrT, resolverStyle);
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public InterfaceC2375221Hrh resolve(Map<InterfaceC2375211Hrg, Long> map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
                LocalDate localDateOf;
                long j;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                long j2;
                boolean z5;
                ChronoField chronoField = ChronoField.YEAR;
                Long l = map.get(chronoField);
                InterfaceC2375211Hrg interfaceC2375211Hrg = Field.QUARTER_OF_YEAR;
                Long l2 = map.get(interfaceC2375211Hrg);
                if (l != null && l2 != null) {
                    int iCheckValidIntValue = chronoField.checkValidIntValue(l.longValue());
                    long jLongValue = map.get(Field.DAY_OF_QUARTER).longValue();
                    Field.ensureIso(interfaceC2375081HrT);
                    boolean z6 = true;
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        LocalDate localDateOf2 = LocalDate.of(iCheckValidIntValue, 1, 1);
                        long jLongValue2 = l2.longValue();
                        long j3 = jLongValue2 - 1;
                        if ((1 ^ jLongValue2) >= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ((jLongValue2 ^ j3) >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z | z2) {
                            long j4 = 3;
                            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j4) + Long.numberOfLeadingZeros(~j4);
                            if (iNumberOfLeadingZeros > 65) {
                                j2 = j3 * j4;
                            } else {
                                if (iNumberOfLeadingZeros >= 64) {
                                    if (j3 >= 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (j4 != Long.MIN_VALUE) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z3 | z4) {
                                        long j5 = j3 * j4;
                                        if (j3 == 0 || j5 / j3 == j4) {
                                            j2 = j5;
                                        }
                                    }
                                }
                                throw new ArithmeticException();
                            }
                            localDateOf = localDateOf2.plusMonths(j2);
                            j = jLongValue - 1;
                            if ((1 ^ jLongValue) >= 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if ((jLongValue ^ j) < 0) {
                                z6 = false;
                            }
                            if (!(z5 | z6)) {
                                throw new ArithmeticException();
                            }
                        } else {
                            throw new ArithmeticException();
                        }
                    } else {
                        localDateOf = LocalDate.of(iCheckValidIntValue, ((interfaceC2375211Hrg.range().checkValidIntValue(l2.longValue(), interfaceC2375211Hrg) - 1) * 3) + 1, 1);
                        if (jLongValue < 1 || jLongValue > 90) {
                            if (resolverStyle == ResolverStyle.STRICT) {
                                rangeRefinedBy(localDateOf).checkValidValue(jLongValue, this);
                            } else {
                                range().checkValidValue(jLongValue, this);
                            }
                        }
                        j = jLongValue - 1;
                    }
                    map.remove(this);
                    map.remove(chronoField);
                    map.remove(interfaceC2375211Hrg);
                    return localDateOf.plusDays(j);
                }
                return null;
            }
        },
        QUARTER_OF_YEAR { // from class: bytedance.jvm.time.temporal.IsoFields.Field.2
            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public /* bridge */ /* synthetic */ InterfaceC2375081HrT resolve(Map map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
                return null;
            }

            @Override // java.lang.Enum, X.InterfaceC2375211Hrg
            public String toString() {
                return "QuarterOfYear";
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getBaseUnit() {
                return IsoFields.LJ;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getRangeUnit() {
                return ChronoUnit.YEARS;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange range() {
                return ValueRange.of(1L, 4L);
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public String getDisplayName(Locale locale) {
                Objects.requireNonNull(locale, "locale");
                return toString();
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public long getFrom(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (isSupportedBy(interfaceC2375081HrT)) {
                    return (interfaceC2375081HrT.getLong(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: QuarterOfYear");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public boolean isSupportedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (interfaceC2375081HrT.isSupported(ChronoField.MONTH_OF_YEAR) && IsoFields.LIZ(interfaceC2375081HrT)) {
                    return true;
                }
                return false;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange rangeRefinedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (isSupportedBy(interfaceC2375081HrT)) {
                    return super.rangeRefinedBy(interfaceC2375081HrT);
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: QuarterOfYear");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public <R extends InterfaceC2375371Hrw> R adjustInto(R r, long j) {
                long from = getFrom(r);
                range().checkValidValue(j, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return (R) r.with(chronoField, r.getLong(chronoField) + ((j - from) * 3));
            }
        },
        WEEK_OF_WEEK_BASED_YEAR { // from class: bytedance.jvm.time.temporal.IsoFields.Field.3
            @Override // java.lang.Enum, X.InterfaceC2375211Hrg
            public String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getBaseUnit() {
                return ChronoUnit.WEEKS;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getRangeUnit() {
                return IsoFields.LIZLLL;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange range() {
                return ValueRange.of(1L, 52L, 53L);
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public String getDisplayName(Locale locale) {
                Objects.requireNonNull(locale, "locale");
                return "Week";
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public long getFrom(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (isSupportedBy(interfaceC2375081HrT)) {
                    return Field.getWeek(LocalDate.from(interfaceC2375081HrT));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public boolean isSupportedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (interfaceC2375081HrT.isSupported(ChronoField.EPOCH_DAY) && IsoFields.LIZ(interfaceC2375081HrT)) {
                    return true;
                }
                return false;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange rangeRefinedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (isSupportedBy(interfaceC2375081HrT)) {
                    return Field.getWeekRange(LocalDate.from(interfaceC2375081HrT));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public <R extends InterfaceC2375371Hrw> R adjustInto(R r, long j) {
                boolean z;
                range().checkValidValue(j, this);
                long from = getFrom(r);
                long j2 = j - from;
                boolean z2 = true;
                if ((from ^ j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((j ^ j2) < 0) {
                    z2 = false;
                }
                if (z | z2) {
                    return (R) r.plus(j2, ChronoUnit.WEEKS);
                }
                throw new ArithmeticException();
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public /* bridge */ /* synthetic */ InterfaceC2375081HrT resolve(Map map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
                return resolve((Map<InterfaceC2375211Hrg, Long>) map, interfaceC2375081HrT, resolverStyle);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00d7  */
            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public X.InterfaceC2375221Hrh resolve(java.util.Map<X.InterfaceC2375211Hrg, java.lang.Long> r23, X.InterfaceC2375081HrT r24, bytedance.jvm.time.format.ResolverStyle r25) {
                /*
                    Method dump skipped, instructions count: 229
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.temporal.IsoFields.Field.AnonymousClass3.resolve(java.util.Map, X.1HrT, bytedance.jvm.time.format.ResolverStyle):X.1Hrh");
            }
        },
        WEEK_BASED_YEAR { // from class: bytedance.jvm.time.temporal.IsoFields.Field.4
            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public /* bridge */ /* synthetic */ InterfaceC2375081HrT resolve(Map map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
                return null;
            }

            @Override // java.lang.Enum, X.InterfaceC2375211Hrg
            public String toString() {
                return "WeekBasedYear";
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getBaseUnit() {
                return IsoFields.LIZLLL;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public InterfaceC2375501Hs9 getRangeUnit() {
                return ChronoUnit.FOREVER;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange range() {
                return ChronoField.YEAR.range();
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field
            public String getDisplayName(Locale locale) {
                Objects.requireNonNull(locale, "locale");
                return toString();
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public long getFrom(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (isSupportedBy(interfaceC2375081HrT)) {
                    return Field.getWeekBasedYear(LocalDate.from(interfaceC2375081HrT));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public boolean isSupportedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (interfaceC2375081HrT.isSupported(ChronoField.EPOCH_DAY) && IsoFields.LIZ(interfaceC2375081HrT)) {
                    return true;
                }
                return false;
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public ValueRange rangeRefinedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
                if (isSupportedBy(interfaceC2375081HrT)) {
                    return super.rangeRefinedBy(interfaceC2375081HrT);
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }

            @Override // bytedance.jvm.time.temporal.IsoFields.Field, X.InterfaceC2375211Hrg
            public <R extends InterfaceC2375371Hrw> R adjustInto(R r, long j) {
                if (isSupportedBy(r)) {
                    int iCheckValidIntValue = range().checkValidIntValue(j, Field.WEEK_BASED_YEAR);
                    LocalDate localDateFrom = LocalDate.from(r);
                    int i = localDateFrom.get(ChronoField.DAY_OF_WEEK);
                    int week = Field.getWeek(localDateFrom);
                    if (week == 53 && Field.getWeekRange(iCheckValidIntValue) == 52) {
                        week = 52;
                    }
                    return (R) r.with(LocalDate.of(iCheckValidIntValue, 1, 4).plusDays((i - r2.get(r5)) + ((week - 1) * 7)));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }
        };

        public static final int[] QUARTER_DAYS = {0, 90, 181, 273, 0, 91, 182, 274};

        Field() {
            throw null;
        }

        @Override // X.InterfaceC2375211Hrg
        public abstract /* synthetic */ <R extends InterfaceC2375371Hrw> R adjustInto(R r, long j);

        public abstract /* synthetic */ InterfaceC2375501Hs9 getBaseUnit();

        @Override // X.InterfaceC2375211Hrg
        public abstract /* synthetic */ long getFrom(InterfaceC2375081HrT interfaceC2375081HrT);

        public abstract /* synthetic */ InterfaceC2375501Hs9 getRangeUnit();

        @Override // X.InterfaceC2375211Hrg
        public boolean isDateBased() {
            return true;
        }

        @Override // X.InterfaceC2375211Hrg
        public abstract /* synthetic */ boolean isSupportedBy(InterfaceC2375081HrT interfaceC2375081HrT);

        @Override // X.InterfaceC2375211Hrg
        public boolean isTimeBased() {
            return false;
        }

        @Override // X.InterfaceC2375211Hrg
        public abstract /* synthetic */ ValueRange range();

        @Override // X.InterfaceC2375211Hrg
        public /* bridge */ /* synthetic */ InterfaceC2375081HrT resolve(Map map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
            return null;
        }

        @Override // X.InterfaceC2375211Hrg
        public ValueRange rangeRefinedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
            return range();
        }

        public static void ensureIso(InterfaceC2375081HrT interfaceC2375081HrT) {
            if (IsoFields.LIZ(interfaceC2375081HrT)) {
            } else {
                throw new DateTimeException("Resolve requires IsoChronology");
            }
        }

        public static ValueRange getWeekRange(LocalDate localDate) {
            return ValueRange.of(1L, getWeekRange(getWeekBasedYear(localDate)));
        }

        public String getDisplayName(Locale locale) {
            Objects.requireNonNull(locale, "locale");
            return toString();
        }

        public static int getWeekBasedYear(LocalDate localDate) {
            int year = localDate.getYear();
            int dayOfYear = localDate.getDayOfYear();
            if (dayOfYear <= 3) {
                if (dayOfYear - localDate.getDayOfWeek().ordinal() < -2) {
                    return year - 1;
                }
                return year;
            }
            if (dayOfYear < 363) {
                return year;
            }
            if (((dayOfYear - 363) - (localDate.isLeapYear() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() < 0) {
                return year;
            }
            return year + 1;
        }

        public static int getWeekRange(int i) {
            LocalDate localDateOf = LocalDate.of(i, 1, 1);
            if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
                if (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.isLeapYear()) {
                    return 53;
                }
                return 52;
            }
            return 53;
        }

        public static int getWeek(LocalDate localDate) {
            int iOrdinal = localDate.getDayOfWeek().ordinal();
            int dayOfYear = localDate.getDayOfYear() - 1;
            int i = (3 - iOrdinal) + dayOfYear;
            int i2 = (i - ((i / 7) * 7)) - 3;
            if (i2 < -3) {
                i2 += 7;
            }
            if (dayOfYear < i2) {
                return (int) getWeekRange(localDate.withDayOfYear(180).minusYears(1L)).getMaximum();
            }
            int i3 = ((dayOfYear - i2) / 7) + 1;
            if (i3 == 53 && i2 != -3 && (i2 != -2 || !localDate.isLeapYear())) {
                return 1;
            }
            return i3;
        }

        Field(C2375421Hs1 c2375421Hs1) {
        }
    }

    public static boolean LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
        return C2375171Hrc.LIZLLL(interfaceC2375081HrT).equals(IsoChronology.INSTANCE);
    }
}
