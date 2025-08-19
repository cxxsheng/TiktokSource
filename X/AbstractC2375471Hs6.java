package X;

import bytedance.jvm.time.Clock;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.DayOfWeek;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.chrono.ChronoLocalDateTimeImpl;
import bytedance.jvm.time.chrono.ChronoZonedDateTimeImpl;
import bytedance.jvm.time.chrono.HijrahChronology;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.chrono.JapaneseChronology;
import bytedance.jvm.time.chrono.MinguoChronology;
import bytedance.jvm.time.chrono.Ser;
import bytedance.jvm.time.chrono.ThaiBuddhistChronology;
import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Hs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2375471Hs6 implements InterfaceC2375281Hrn {
    public static final ConcurrentHashMap<String, InterfaceC2375281Hrn> CHRONOS_BY_ID = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, InterfaceC2375281Hrn> CHRONOS_BY_TYPE = new ConcurrentHashMap<>();
    public static final Locale JAPANESE_CALENDAR_LOCALE = new Locale("ja", "JP", "JP");

    @Override // X.InterfaceC2375281Hrn
    public /* synthetic */ long epochSecond(int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZ(this, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    @Override // X.InterfaceC2375281Hrn
    public String toString() {
        return getId();
    }

    public Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    public InterfaceC2375221Hrh dateNow() {
        return dateNow(Clock.systemDefaultZone());
    }

    @Override // X.InterfaceC2375281Hrn
    public int hashCode() {
        return getClass().hashCode() ^ getId().hashCode();
    }

    public static Set<InterfaceC2375281Hrn> getAvailableChronologies() {
        LIZIZ();
        HashSet hashSet = new HashSet(CHRONOS_BY_ID.values());
        Iterator it = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(InterfaceC2375281Hrn.class).iterator();
        while (it.hasNext()) {
            hashSet.add(it.next());
        }
        return hashSet;
    }

    public static boolean LIZIZ() {
        if (CHRONOS_BY_ID.get("ISO") == null) {
            registerChrono(HijrahChronology.INSTANCE);
            registerChrono(JapaneseChronology.INSTANCE);
            registerChrono(MinguoChronology.INSTANCE);
            registerChrono(ThaiBuddhistChronology.INSTANCE);
            Iterator it = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(AbstractC2375471Hs6.class, null).iterator();
            while (it.hasNext()) {
                AbstractC2375471Hs6 abstractC2375471Hs6 = (AbstractC2375471Hs6) it.next();
                if (!abstractC2375471Hs6.getId().equals("ISO")) {
                    registerChrono(abstractC2375471Hs6);
                }
            }
            registerChrono(IsoChronology.INSTANCE);
            return true;
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(getId());
    }

    public static InterfaceC2375281Hrn readExternal(DataInput dataInput) {
        return of(dataInput.readUTF());
    }

    public static InterfaceC2375281Hrn registerChrono(InterfaceC2375281Hrn interfaceC2375281Hrn) {
        return registerChrono(interfaceC2375281Hrn, interfaceC2375281Hrn.getId());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(InterfaceC2375281Hrn interfaceC2375281Hrn) {
        return getId().compareTo(interfaceC2375281Hrn.getId());
    }

    @Override // X.InterfaceC2375281Hrn
    public InterfaceC2375221Hrh dateNow(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        return date(LocalDate.now(clock));
    }

    @Override // X.InterfaceC2375281Hrn
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AbstractC2375471Hs6) && compareTo((InterfaceC2375281Hrn) obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375281Hrn
    public InterfaceC2375241Hrj localDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        try {
            return date(interfaceC2375081HrT).atTime(LocalTime.from(interfaceC2375081HrT));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain ChronoLocalDateTime from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT.getClass());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    @Override // X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri zonedDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        try {
            ZoneId zoneIdFrom = ZoneId.from(interfaceC2375081HrT);
            try {
                return zonedDateTime(Instant.from(interfaceC2375081HrT), zoneIdFrom);
            } catch (DateTimeException unused) {
                return ChronoZonedDateTimeImpl.ofBest(ChronoLocalDateTimeImpl.ensureValid(this, localDateTime(interfaceC2375081HrT)), zoneIdFrom, null);
            }
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain ChronoZonedDateTime from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT.getClass());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    public static InterfaceC2375281Hrn of(String str) {
        Objects.requireNonNull(str, "id");
        do {
            InterfaceC2375281Hrn interfaceC2375281Hrn = CHRONOS_BY_ID.get(str);
            if (interfaceC2375281Hrn != null || (interfaceC2375281Hrn = CHRONOS_BY_TYPE.get(str)) != null) {
                return interfaceC2375281Hrn;
            }
        } while (LIZIZ());
        Iterator it = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(InterfaceC2375281Hrn.class).iterator();
        while (it.hasNext()) {
            InterfaceC2375281Hrn interfaceC2375281Hrn2 = (InterfaceC2375281Hrn) it.next();
            if (str.equals(interfaceC2375281Hrn2.getId()) || str.equals(interfaceC2375281Hrn2.getCalendarType())) {
                return interfaceC2375281Hrn2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown chronology: ");
        sb.append(str);
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0034 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC2375281Hrn ofLocale(java.util.Locale r4) {
        /*
            java.lang.String r0 = "locale"
            java.util.Objects.requireNonNull(r4, r0)
            java.lang.String r0 = "ca"
            java.lang.String r3 = r4.getUnicodeLocaleType(r0)
            if (r3 != 0) goto L17
            java.util.Locale r0 = X.AbstractC2375471Hs6.JAPANESE_CALENDAR_LOCALE
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L27
            java.lang.String r3 = "japanese"
        L17:
            java.lang.String r0 = "iso"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L27
            java.lang.String r0 = "iso8601"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L2a
        L27:
            bytedance.jvm.time.chrono.IsoChronology r0 = bytedance.jvm.time.chrono.IsoChronology.INSTANCE
            return r0
        L2a:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.1Hrn> r0 = X.AbstractC2375471Hs6.CHRONOS_BY_TYPE
            java.lang.Object r0 = r0.get(r3)
            X.1Hrn r0 = (X.InterfaceC2375281Hrn) r0
            if (r0 == 0) goto L35
            return r0
        L35:
            boolean r0 = LIZIZ()
            if (r0 != 0) goto L2a
            java.lang.Class<X.1Hrn> r0 = X.InterfaceC2375281Hrn.class
            java.util.ServiceLoader r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(r0)
            java.util.Iterator r2 = r0.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r1 = r2.next()
            X.1Hrn r1 = (X.InterfaceC2375281Hrn) r1
            java.lang.String r0 = r1.getCalendarType()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L45
            return r1
        L5c:
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unknown calendar system: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2375471Hs6.ofLocale(java.util.Locale):X.1Hrn");
    }

    @Override // X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri zonedDateTime(Instant instant, ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofInstant(this, instant, zoneId);
    }

    public static InterfaceC2375281Hrn registerChrono(InterfaceC2375281Hrn interfaceC2375281Hrn, String str) {
        String calendarType;
        InterfaceC2375281Hrn interfaceC2375281HrnPutIfAbsent = CHRONOS_BY_ID.putIfAbsent(str, interfaceC2375281Hrn);
        if (interfaceC2375281HrnPutIfAbsent == null && (calendarType = interfaceC2375281Hrn.getCalendarType()) != null) {
            CHRONOS_BY_TYPE.putIfAbsent(calendarType, interfaceC2375281Hrn);
        }
        return interfaceC2375281HrnPutIfAbsent;
    }

    public void resolveProlepticMonth(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        Long lRemove = map.remove(chronoField);
        if (lRemove != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField.checkValidValue(lRemove.longValue());
            }
            InterfaceC2375221Hrh interfaceC2375221HrhWith = dateNow().with((InterfaceC2375211Hrg) ChronoField.DAY_OF_MONTH, 1L).with((InterfaceC2375211Hrg) chronoField, lRemove.longValue());
            addFieldValue(map, ChronoField.MONTH_OF_YEAR, interfaceC2375221HrhWith.get(r2));
            addFieldValue(map, ChronoField.YEAR, interfaceC2375221HrhWith.get(r2));
        }
    }

    public InterfaceC2375221Hrh resolveYD(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        ChronoField chronoField = ChronoField.YEAR;
        int iCheckValidIntValue = range(chronoField).checkValidIntValue(map.remove(chronoField).longValue(), chronoField);
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jLongValue = map.remove(ChronoField.DAY_OF_YEAR).longValue();
            long j = jLongValue - 1;
            boolean z2 = false;
            if ((1 ^ jLongValue) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((jLongValue ^ j) >= 0) {
                z2 = true;
            }
            if (z | z2) {
                return dateYearDay(iCheckValidIntValue, 1).plus(j, (InterfaceC2375501Hs9) ChronoUnit.DAYS);
            }
            throw new ArithmeticException();
        }
        ChronoField chronoField2 = ChronoField.DAY_OF_YEAR;
        return dateYearDay(iCheckValidIntValue, range(chronoField2).checkValidIntValue(map.remove(chronoField2).longValue(), chronoField2));
    }

    @Override // X.InterfaceC2375281Hrn
    public InterfaceC2375221Hrh resolveDate(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        if (map.containsKey(chronoField)) {
            return dateEpochDay(map.remove(chronoField).longValue());
        }
        resolveProlepticMonth(map, resolverStyle);
        InterfaceC2375221Hrh interfaceC2375221HrhResolveYearOfEra = resolveYearOfEra(map, resolverStyle);
        if (interfaceC2375221HrhResolveYearOfEra != null) {
            return interfaceC2375221HrhResolveYearOfEra;
        }
        if (map.containsKey(ChronoField.YEAR)) {
            if (map.containsKey(ChronoField.MONTH_OF_YEAR)) {
                if (map.containsKey(ChronoField.DAY_OF_MONTH)) {
                    return resolveYMD(map, resolverStyle);
                }
                if (map.containsKey(ChronoField.ALIGNED_WEEK_OF_MONTH)) {
                    if (map.containsKey(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH)) {
                        return resolveYMAA(map, resolverStyle);
                    }
                    if (map.containsKey(ChronoField.DAY_OF_WEEK)) {
                        return resolveYMAD(map, resolverStyle);
                    }
                }
            }
            if (map.containsKey(ChronoField.DAY_OF_YEAR)) {
                return resolveYD(map, resolverStyle);
            }
            if (map.containsKey(ChronoField.ALIGNED_WEEK_OF_YEAR)) {
                if (map.containsKey(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR)) {
                    return resolveYAA(map, resolverStyle);
                }
                if (map.containsKey(ChronoField.DAY_OF_WEEK)) {
                    return resolveYAD(map, resolverStyle);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public InterfaceC2375221Hrh resolveYAA(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ChronoField chronoField = ChronoField.YEAR;
        int iCheckValidIntValue = range(chronoField).checkValidIntValue(map.remove(chronoField).longValue(), chronoField);
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jLongValue = map.remove(ChronoField.ALIGNED_WEEK_OF_YEAR).longValue();
            long j = jLongValue - 1;
            if ((1 ^ jLongValue) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((jLongValue ^ j) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 | z) {
                long jLongValue2 = map.remove(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR).longValue();
                long j2 = jLongValue2 - 1;
                if ((1 ^ jLongValue2) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((jLongValue2 ^ j2) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4 | z3) {
                    return dateYearDay(iCheckValidIntValue, 1).plus(j, (InterfaceC2375501Hs9) ChronoUnit.WEEKS).plus(j2, (InterfaceC2375501Hs9) ChronoUnit.DAYS);
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        ChronoField chronoField2 = ChronoField.ALIGNED_WEEK_OF_YEAR;
        int iCheckValidIntValue2 = range(chronoField2).checkValidIntValue(map.remove(chronoField2).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        InterfaceC2375221Hrh interfaceC2375221HrhPlus = dateYearDay(iCheckValidIntValue, 1).plus(((iCheckValidIntValue2 - 1) * 7) + (range(chronoField3).checkValidIntValue(map.remove(chronoField3).longValue(), chronoField3) - 1), (InterfaceC2375501Hs9) ChronoUnit.DAYS);
        if (resolverStyle == ResolverStyle.STRICT && interfaceC2375221HrhPlus.get(chronoField) != iCheckValidIntValue) {
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
        }
        return interfaceC2375221HrhPlus;
    }

    public InterfaceC2375221Hrh resolveYAD(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        boolean z2;
        boolean z3;
        ChronoField chronoField = ChronoField.YEAR;
        int iCheckValidIntValue = range(chronoField).checkValidIntValue(map.remove(chronoField).longValue(), chronoField);
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jLongValue = map.remove(ChronoField.ALIGNED_WEEK_OF_YEAR).longValue();
            long j = jLongValue - 1;
            boolean z4 = false;
            if ((jLongValue ^ 1) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((jLongValue ^ j) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 | z) {
                long jLongValue2 = map.remove(ChronoField.DAY_OF_WEEK).longValue();
                long j2 = jLongValue2 - 1;
                if ((1 ^ jLongValue2) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((jLongValue2 ^ j2) >= 0) {
                    z4 = true;
                }
                if (z3 | z4) {
                    return resolveAligned(dateYearDay(iCheckValidIntValue, 1), 0L, j, j2);
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        ChronoField chronoField2 = ChronoField.ALIGNED_WEEK_OF_YEAR;
        int iCheckValidIntValue2 = range(chronoField2).checkValidIntValue(map.remove(chronoField2).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.DAY_OF_WEEK;
        InterfaceC2375221Hrh interfaceC2375221HrhWith = dateYearDay(iCheckValidIntValue, 1).plus((iCheckValidIntValue2 - 1) * 7, (InterfaceC2375501Hs9) ChronoUnit.DAYS).with((InterfaceC2375531HsC) new C2375481Hs7(DayOfWeek.of(range(chronoField3).checkValidIntValue(map.remove(chronoField3).longValue(), chronoField3)).getValue()));
        if (resolverStyle == ResolverStyle.STRICT && interfaceC2375221HrhWith.get(chronoField) != iCheckValidIntValue) {
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
        }
        return interfaceC2375221HrhWith;
    }

    public InterfaceC2375221Hrh resolveYMD(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        boolean z2;
        boolean z3;
        ChronoField chronoField = ChronoField.YEAR;
        int iCheckValidIntValue = range(chronoField).checkValidIntValue(map.remove(chronoField).longValue(), chronoField);
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jLongValue = map.remove(ChronoField.MONTH_OF_YEAR).longValue();
            long j = jLongValue - 1;
            boolean z4 = false;
            if ((1 ^ jLongValue) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((jLongValue ^ j) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z | z2) {
                long jLongValue2 = map.remove(ChronoField.DAY_OF_MONTH).longValue();
                long j2 = jLongValue2 - 1;
                if ((1 ^ jLongValue2) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((jLongValue2 ^ j2) >= 0) {
                    z4 = true;
                }
                if (z3 | z4) {
                    return date(iCheckValidIntValue, 1, 1).plus(j, (InterfaceC2375501Hs9) ChronoUnit.MONTHS).plus(j2, (InterfaceC2375501Hs9) ChronoUnit.DAYS);
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iCheckValidIntValue2 = range(chronoField2).checkValidIntValue(map.remove(chronoField2).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        int iCheckValidIntValue3 = range(chronoField3).checkValidIntValue(map.remove(chronoField3).longValue(), chronoField3);
        if (resolverStyle == ResolverStyle.SMART) {
            try {
                return date(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3);
            } catch (DateTimeException unused) {
                return date(iCheckValidIntValue, iCheckValidIntValue2, 1).with((InterfaceC2375531HsC) new C2375291Hro());
            }
        }
        return date(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3);
    }

    public InterfaceC2375221Hrh resolveYearOfEra(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        int iCheckValidIntValue;
        ChronoField chronoField = ChronoField.YEAR_OF_ERA;
        Long lRemove = map.remove(chronoField);
        if (lRemove != null) {
            Long lRemove2 = map.remove(ChronoField.ERA);
            if (resolverStyle != ResolverStyle.LENIENT) {
                iCheckValidIntValue = range(chronoField).checkValidIntValue(lRemove.longValue(), chronoField);
            } else {
                long jLongValue = lRemove.longValue();
                iCheckValidIntValue = (int) jLongValue;
                if (jLongValue != iCheckValidIntValue) {
                    throw new ArithmeticException();
                }
            }
            if (lRemove2 != null) {
                addFieldValue(map, ChronoField.YEAR, prolepticYear(eraOf(range(r8).checkValidIntValue(lRemove2.longValue(), r8)), iCheckValidIntValue));
                return null;
            }
            ChronoField chronoField2 = ChronoField.YEAR;
            if (map.containsKey(chronoField2)) {
                addFieldValue(map, chronoField2, prolepticYear(dateYearDay(range(chronoField2).checkValidIntValue(map.get(chronoField2).longValue(), chronoField2), 1).getEra(), iCheckValidIntValue));
                return null;
            }
            if (resolverStyle == ResolverStyle.STRICT) {
                map.put(chronoField, lRemove);
                return null;
            }
            if (eras().isEmpty()) {
                addFieldValue(map, chronoField2, iCheckValidIntValue);
                return null;
            }
            addFieldValue(map, chronoField2, prolepticYear(r1.get(r1.size() - 1), iCheckValidIntValue));
            return null;
        }
        ChronoField chronoField3 = ChronoField.ERA;
        if (!map.containsKey(chronoField3)) {
            return null;
        }
        range(chronoField3).checkValidValue(map.get(chronoField3).longValue(), chronoField3);
        return null;
    }

    public InterfaceC2375221Hrh resolveYMAA(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChronoField chronoField = ChronoField.YEAR;
        int iCheckValidIntValue = range(chronoField).checkValidIntValue(map.remove(chronoField).longValue(), chronoField);
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jLongValue = map.remove(ChronoField.MONTH_OF_YEAR).longValue();
            long j = jLongValue - 1;
            boolean z6 = false;
            if ((1 ^ jLongValue) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((jLongValue ^ j) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z | z2) {
                long jLongValue2 = map.remove(ChronoField.ALIGNED_WEEK_OF_MONTH).longValue();
                long j2 = jLongValue2 - 1;
                if ((1 ^ jLongValue2) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((jLongValue2 ^ j2) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 | z4) {
                    long jLongValue3 = map.remove(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH).longValue();
                    long j3 = jLongValue3 - 1;
                    if ((1 ^ jLongValue3) >= 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((jLongValue3 ^ j3) >= 0) {
                        z6 = true;
                    }
                    if (z5 | z6) {
                        return date(iCheckValidIntValue, 1, 1).plus(j, (InterfaceC2375501Hs9) ChronoUnit.MONTHS).plus(j2, (InterfaceC2375501Hs9) ChronoUnit.WEEKS).plus(j3, (InterfaceC2375501Hs9) ChronoUnit.DAYS);
                    }
                    throw new ArithmeticException();
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iCheckValidIntValue2 = range(chronoField2).checkValidIntValue(map.remove(chronoField2).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.ALIGNED_WEEK_OF_MONTH;
        int iCheckValidIntValue3 = range(chronoField3).checkValidIntValue(map.remove(chronoField3).longValue(), chronoField3);
        ChronoField chronoField4 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH;
        InterfaceC2375221Hrh interfaceC2375221HrhPlus = date(iCheckValidIntValue, iCheckValidIntValue2, 1).plus(((iCheckValidIntValue3 - 1) * 7) + (range(chronoField4).checkValidIntValue(map.remove(chronoField4).longValue(), chronoField4) - 1), (InterfaceC2375501Hs9) ChronoUnit.DAYS);
        if (resolverStyle == ResolverStyle.STRICT && interfaceC2375221HrhPlus.get(chronoField2) != iCheckValidIntValue2) {
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
        }
        return interfaceC2375221HrhPlus;
    }

    public InterfaceC2375221Hrh resolveYMAD(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChronoField chronoField = ChronoField.YEAR;
        int iCheckValidIntValue = range(chronoField).checkValidIntValue(map.remove(chronoField).longValue(), chronoField);
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jLongValue = map.remove(ChronoField.MONTH_OF_YEAR).longValue();
            long j = jLongValue - 1;
            boolean z6 = false;
            if ((jLongValue ^ 1) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((jLongValue ^ j) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z | z2) {
                long jLongValue2 = map.remove(ChronoField.ALIGNED_WEEK_OF_MONTH).longValue();
                long j2 = jLongValue2 - 1;
                if ((jLongValue2 ^ 1) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((jLongValue2 ^ j2) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 | z4) {
                    long jLongValue3 = map.remove(ChronoField.DAY_OF_WEEK).longValue();
                    long j3 = jLongValue3 - 1;
                    if ((1 ^ jLongValue3) >= 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((jLongValue3 ^ j3) >= 0) {
                        z6 = true;
                    }
                    if (z5 | z6) {
                        return resolveAligned(date(iCheckValidIntValue, 1, 1), j, j2, j3);
                    }
                    throw new ArithmeticException();
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iCheckValidIntValue2 = range(chronoField2).checkValidIntValue(map.remove(chronoField2).longValue(), chronoField2);
        ChronoField chronoField3 = ChronoField.ALIGNED_WEEK_OF_MONTH;
        int iCheckValidIntValue3 = range(chronoField3).checkValidIntValue(map.remove(chronoField3).longValue(), chronoField3);
        ChronoField chronoField4 = ChronoField.DAY_OF_WEEK;
        InterfaceC2375221Hrh interfaceC2375221HrhWith = date(iCheckValidIntValue, iCheckValidIntValue2, 1).plus((iCheckValidIntValue3 - 1) * 7, (InterfaceC2375501Hs9) ChronoUnit.DAYS).with((InterfaceC2375531HsC) new C2375481Hs7(DayOfWeek.of(range(chronoField4).checkValidIntValue(map.remove(chronoField4).longValue(), chronoField4)).getValue()));
        if (resolverStyle == ResolverStyle.STRICT && interfaceC2375221HrhWith.get(chronoField2) != iCheckValidIntValue2) {
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
        }
        return interfaceC2375221HrhWith;
    }

    public void addFieldValue(Map<InterfaceC2375211Hrg, Long> map, ChronoField chronoField, long j) {
        Long l = map.get(chronoField);
        if (l != null && l.longValue() != j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Conflict found: ");
            sb.append(chronoField);
            sb.append(" ");
            sb.append(l);
            sb.append(" differs from ");
            sb.append(chronoField);
            sb.append(" ");
            sb.append(j);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
        map.put(chronoField, Long.valueOf(j));
    }

    public InterfaceC2375221Hrh resolveAligned(InterfaceC2375221Hrh interfaceC2375221Hrh, long j, long j2, long j3) {
        boolean z;
        long j4;
        long j5 = j3;
        InterfaceC2375221Hrh interfaceC2375221HrhPlus = interfaceC2375221Hrh.plus(j, (InterfaceC2375501Hs9) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        InterfaceC2375221Hrh interfaceC2375221HrhPlus2 = interfaceC2375221HrhPlus.plus(j2, (InterfaceC2375501Hs9) chronoUnit);
        if (j5 > 7) {
            long j6 = j5 - 1;
            interfaceC2375221HrhPlus2 = interfaceC2375221HrhPlus2.plus(j6 / 7, (InterfaceC2375501Hs9) chronoUnit);
            j4 = j6 % 7;
        } else {
            if (j5 < 1) {
                long j7 = j5 - 7;
                boolean z2 = true;
                if ((j5 ^ 7) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((j5 ^ j7) < 0) {
                    z2 = false;
                }
                if (z | z2) {
                    interfaceC2375221HrhPlus2 = interfaceC2375221HrhPlus2.plus(j7 / 7, (InterfaceC2375501Hs9) chronoUnit);
                    j4 = (j5 + 6) % 7;
                } else {
                    throw new ArithmeticException();
                }
            }
            return interfaceC2375221HrhPlus2.with((InterfaceC2375531HsC) new C2375481Hs7(DayOfWeek.of((int) j5).getValue()));
        }
        j5 = j4 + 1;
        return interfaceC2375221HrhPlus2.with((InterfaceC2375531HsC) new C2375481Hs7(DayOfWeek.of((int) j5).getValue()));
    }
}
