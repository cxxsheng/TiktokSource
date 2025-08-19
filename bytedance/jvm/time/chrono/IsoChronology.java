package bytedance.jvm.time.chrono;

import X.AbstractC2375471Hs6;
import X.C2375171Hrc;
import X.InterfaceC2374931HrE;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import bytedance.jvm.time.Clock;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalDateTime;
import bytedance.jvm.time.Month;
import bytedance.jvm.time.Period;
import bytedance.jvm.time.Year;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.ZonedDateTime;
import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class IsoChronology extends AbstractC2375471Hs6 implements Serializable {
    public static final IsoChronology INSTANCE = new IsoChronology();
    public static final long serialVersionUID = -1440403870442975015L;

    public /* bridge */ /* synthetic */ long epochSecond(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZIZ(this, interfaceC2374931HrE, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getCalendarType() {
        return "iso8601";
    }

    public /* bridge */ /* synthetic */ String getDisplayName(TextStyle textStyle, Locale locale) {
        return C2375171Hrc.LIZJ(this, textStyle, locale);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getId() {
        return "ISO";
    }

    @Override // X.AbstractC2375471Hs6
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // X.InterfaceC2375281Hrn
    public List<InterfaceC2374931HrE> eras() {
        IsoEra[] isoEraArrValues = IsoEra.values();
        ArrayList arrayList = new ArrayList(isoEraArrValues.length);
        for (IsoEra isoEra : isoEraArrValues) {
            Objects.requireNonNull(isoEra);
            arrayList.add(isoEra);
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // X.AbstractC2375471Hs6
    public LocalDate dateNow() {
        return dateNow(Clock.systemDefaultZone());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.InterfaceC2375281Hrn
    public ValueRange range(ChronoField chronoField) {
        return chronoField.range();
    }

    @Override // X.InterfaceC2375281Hrn
    public LocalDate dateEpochDay(long j) {
        return LocalDate.ofEpochDay(j);
    }

    @Override // X.InterfaceC2375281Hrn
    public IsoEra eraOf(int i) {
        return IsoEra.of(i);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public LocalDateTime localDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return LocalDateTime.from(interfaceC2375081HrT);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public LocalDate dateNow(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        return date((InterfaceC2375081HrT) LocalDate.now(clock));
    }

    @Override // X.InterfaceC2375281Hrn
    public boolean isLeapYear(long j) {
        if ((3 & j) == 0) {
            if (j % 100 != 0 || j % 400 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public ZonedDateTime zonedDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return ZonedDateTime.from(interfaceC2375081HrT);
    }

    @Override // X.InterfaceC2375281Hrn
    public LocalDate date(InterfaceC2375081HrT interfaceC2375081HrT) {
        return LocalDate.from(interfaceC2375081HrT);
    }

    public LocalDate dateNow(ZoneId zoneId) {
        return dateNow(Clock.system(zoneId));
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public /* bridge */ /* synthetic */ InterfaceC2375221Hrh resolveDate(Map map, ResolverStyle resolverStyle) {
        return resolveDate((Map<InterfaceC2375211Hrg, Long>) map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6
    public /* bridge */ /* synthetic */ InterfaceC2375221Hrh resolveYMD(Map map, ResolverStyle resolverStyle) {
        return resolveYMD((Map<InterfaceC2375211Hrg, Long>) map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6
    public /* bridge */ /* synthetic */ InterfaceC2375221Hrh resolveYearOfEra(Map map, ResolverStyle resolverStyle) {
        return resolveYearOfEra((Map<InterfaceC2375211Hrg, Long>) map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public LocalDate resolveDate(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        return (LocalDate) super.resolveDate(map, resolverStyle);
    }

    @Override // X.InterfaceC2375281Hrn
    public LocalDate dateYearDay(int i, int i2) {
        return LocalDate.ofYearDay(i, i2);
    }

    @Override // X.InterfaceC2375281Hrn
    public int prolepticYear(InterfaceC2374931HrE interfaceC2374931HrE, int i) {
        if (interfaceC2374931HrE instanceof IsoEra) {
            if (interfaceC2374931HrE != IsoEra.CE) {
                return 1 - i;
            }
            return i;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public ZonedDateTime zonedDateTime(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.ofInstant(instant, zoneId);
    }

    @Override // X.AbstractC2375471Hs6
    public void resolveProlepticMonth(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        Long lRemove = map.remove(chronoField);
        if (lRemove != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField.checkValidValue(lRemove.longValue());
            }
            ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
            long jLongValue = lRemove.longValue();
            long j = 12;
            long j2 = jLongValue % j;
            if (j2 == 0) {
                j2 = 0;
            } else if ((((jLongValue ^ j) >> 63) | 1) <= 0) {
                j2 += j;
            }
            addFieldValue(map, chronoField2, ((int) j2) + 1);
            ChronoField chronoField3 = ChronoField.YEAR;
            long jLongValue2 = lRemove.longValue();
            long j3 = jLongValue2 / j;
            if (jLongValue2 - (j * j3) != 0 && (((jLongValue2 ^ j) >> 63) | 1) < 0) {
                j3--;
            }
            addFieldValue(map, chronoField3, j3);
        }
    }

    @Override // X.AbstractC2375471Hs6
    public LocalDate resolveYMD(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        boolean z2;
        boolean z3;
        ChronoField chronoField = ChronoField.YEAR;
        int iCheckValidIntValue = chronoField.checkValidIntValue(map.remove(chronoField).longValue());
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
                    return LocalDate.of(iCheckValidIntValue, 1, 1).plusMonths(j).plusDays(j2);
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iCheckValidIntValue2 = chronoField2.checkValidIntValue(map.remove(chronoField2).longValue());
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        int iCheckValidIntValue3 = chronoField3.checkValidIntValue(map.remove(chronoField3).longValue());
        if (resolverStyle == ResolverStyle.SMART) {
            if (iCheckValidIntValue2 != 4 && iCheckValidIntValue2 != 6 && iCheckValidIntValue2 != 9 && iCheckValidIntValue2 != 11) {
                if (iCheckValidIntValue2 == 2) {
                    iCheckValidIntValue3 = Math.min(iCheckValidIntValue3, Month.FEBRUARY.length(Year.isLeap(iCheckValidIntValue)));
                }
            } else {
                iCheckValidIntValue3 = Math.min(iCheckValidIntValue3, 30);
            }
        }
        return LocalDate.of(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3);
    }

    @Override // X.AbstractC2375471Hs6
    public LocalDate resolveYearOfEra(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        boolean z;
        long jLongValue;
        boolean z2;
        boolean z3;
        ChronoField chronoField = ChronoField.YEAR_OF_ERA;
        Long lRemove = map.remove(chronoField);
        if (lRemove != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField.checkValidValue(lRemove.longValue());
            }
            Long lRemove2 = map.remove(ChronoField.ERA);
            boolean z4 = false;
            if (lRemove2 == null) {
                ChronoField chronoField2 = ChronoField.YEAR;
                Long l = map.get(chronoField2);
                if (resolverStyle == ResolverStyle.STRICT) {
                    if (l != null) {
                        long jLongValue2 = l.longValue();
                        long jLongValue3 = lRemove.longValue();
                        if (jLongValue2 <= 0) {
                            long j = 1 - jLongValue3;
                            if ((jLongValue3 ^ 1) >= 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((1 ^ j) >= 0) {
                                z4 = true;
                            }
                            if (z3 | z4) {
                                jLongValue3 = j;
                            } else {
                                throw new ArithmeticException();
                            }
                        }
                        addFieldValue(map, chronoField2, jLongValue3);
                        return null;
                    }
                    map.put(chronoField, lRemove);
                    return null;
                }
                if (l != null && l.longValue() <= 0) {
                    long jLongValue4 = lRemove.longValue();
                    jLongValue = 1 - jLongValue4;
                    if ((jLongValue4 ^ 1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((1 ^ jLongValue) >= 0) {
                        z4 = true;
                    }
                    if (!(z2 | z4)) {
                        throw new ArithmeticException();
                    }
                } else {
                    jLongValue = lRemove.longValue();
                }
                addFieldValue(map, chronoField2, jLongValue);
                return null;
            }
            if (lRemove2.longValue() == 1) {
                addFieldValue(map, ChronoField.YEAR, lRemove.longValue());
                return null;
            }
            if (lRemove2.longValue() == 0) {
                ChronoField chronoField3 = ChronoField.YEAR;
                long jLongValue5 = lRemove.longValue();
                long j2 = 1 - jLongValue5;
                if ((jLongValue5 ^ 1) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((1 ^ j2) >= 0) {
                    z4 = true;
                }
                if (z | z4) {
                    addFieldValue(map, chronoField3, j2);
                    return null;
                }
                throw new ArithmeticException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid value for era: ");
            sb.append(lRemove2);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
        ChronoField chronoField4 = ChronoField.ERA;
        if (!map.containsKey(chronoField4)) {
            return null;
        }
        chronoField4.checkValidValue(map.get(chronoField4).longValue());
        return null;
    }

    @Override // X.InterfaceC2375281Hrn
    public LocalDate date(int i, int i2, int i3) {
        return LocalDate.of(i, i2, i3);
    }

    public Period period(int i, int i2, int i3) {
        return Period.of(i, i2, i3);
    }

    public LocalDate dateYearDay(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2) {
        return dateYearDay(prolepticYear(interfaceC2374931HrE, i), i2);
    }

    public LocalDate date(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3) {
        return date(prolepticYear(interfaceC2374931HrE, i), i2, i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r23 > r0) goto L16;
     */
    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long epochSecond(int r21, int r22, int r23, int r24, int r25, int r26, bytedance.jvm.time.ZoneOffset r27) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.chrono.IsoChronology.epochSecond(int, int, int, int, int, int, bytedance.jvm.time.ZoneOffset):long");
    }
}
