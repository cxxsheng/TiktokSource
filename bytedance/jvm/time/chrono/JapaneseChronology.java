package bytedance.jvm.time.chrono;

import X.AbstractC2375471Hs6;
import X.C2375171Hrc;
import X.C2375591HsI;
import X.InterfaceC2374931HrE;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375231Hri;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375401Hrz;
import bytedance.jvm.time.Clock;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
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
public final class JapaneseChronology extends AbstractC2375471Hs6 implements Serializable {
    public static final JapaneseChronology INSTANCE = new JapaneseChronology();
    public static final long serialVersionUID = 459996390165777884L;

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public /* bridge */ /* synthetic */ long epochSecond(int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZ(this, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    public /* bridge */ /* synthetic */ long epochSecond(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZIZ(this, interfaceC2374931HrE, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getCalendarType() {
        return "japanese";
    }

    public /* bridge */ /* synthetic */ String getDisplayName(TextStyle textStyle, Locale locale) {
        return C2375171Hrc.LIZJ(this, textStyle, locale);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getId() {
        return "Japanese";
    }

    @Override // X.AbstractC2375471Hs6
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // X.InterfaceC2375281Hrn
    public List<InterfaceC2374931HrE> eras() {
        JapaneseEra[] japaneseEraArrValues = JapaneseEra.values();
        ArrayList arrayList = new ArrayList(japaneseEraArrValues.length);
        for (JapaneseEra japaneseEra : japaneseEraArrValues) {
            Objects.requireNonNull(japaneseEra);
            arrayList.add(japaneseEra);
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // X.AbstractC2375471Hs6
    public JapaneseDate dateNow() {
        return dateNow(Clock.systemDefaultZone());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.InterfaceC2375281Hrn
    public boolean isLeapYear(long j) {
        return IsoChronology.INSTANCE.isLeapYear(j);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375241Hrj<JapaneseDate> localDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return super.localDateTime(interfaceC2375081HrT);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri<JapaneseDate> zonedDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return super.zonedDateTime(interfaceC2375081HrT);
    }

    @Override // X.InterfaceC2375281Hrn
    public JapaneseDate dateEpochDay(long j) {
        return new JapaneseDate(LocalDate.ofEpochDay(j));
    }

    @Override // X.InterfaceC2375281Hrn
    public JapaneseEra eraOf(int i) {
        return JapaneseEra.of(i);
    }

    @Override // X.InterfaceC2375281Hrn
    public JapaneseDate date(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof JapaneseDate) {
            return (JapaneseDate) interfaceC2375081HrT;
        }
        return new JapaneseDate(LocalDate.from(interfaceC2375081HrT));
    }

    public JapaneseDate dateNow(ZoneId zoneId) {
        return dateNow(Clock.system(zoneId));
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public JapaneseDate dateNow(Clock clock) {
        return date((InterfaceC2375081HrT) LocalDate.now(clock));
    }

    @Override // X.InterfaceC2375281Hrn
    public ValueRange range(ChronoField chronoField) {
        switch (C2375591HsI.LIZ[chronoField.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported field: ");
                sb.append(chronoField);
                throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            case 5:
                return ValueRange.of(1L, JapaneseEra.shortestYearsOfEra(), 999999999 - JapaneseEra.getCurrentEra().getSince().getYear());
            case 6:
                return ValueRange.of(1L, JapaneseEra.shortestDaysOfYear(), ChronoField.DAY_OF_YEAR.range().getMaximum());
            case 7:
                return ValueRange.of(JapaneseDate.MEIJI_6_ISODATE.getYear(), 999999999L);
            case 8:
                return ValueRange.of(JapaneseEra.MEIJI.getValue(), JapaneseEra.getCurrentEra().getValue());
            default:
                return chronoField.range();
        }
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public /* bridge */ /* synthetic */ InterfaceC2375221Hrh resolveDate(Map map, ResolverStyle resolverStyle) {
        return resolveDate((Map<InterfaceC2375211Hrg, Long>) map, resolverStyle);
    }

    @Override // X.InterfaceC2375281Hrn
    public JapaneseDate dateYearDay(int i, int i2) {
        return new JapaneseDate(LocalDate.ofYearDay(i, i2));
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public JapaneseDate resolveDate(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        return (JapaneseDate) super.resolveDate(map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri<JapaneseDate> zonedDateTime(Instant instant, ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofInstant(this, instant, zoneId);
    }

    @Override // X.InterfaceC2375281Hrn
    public int prolepticYear(InterfaceC2374931HrE interfaceC2374931HrE, int i) {
        if (interfaceC2374931HrE instanceof JapaneseEra) {
            JapaneseEra japaneseEra = (JapaneseEra) interfaceC2374931HrE;
            int year = (japaneseEra.getSince().getYear() + i) - 1;
            if (i == 1) {
                return year;
            }
            if (year >= -999999999 && year <= 999999999 && year >= japaneseEra.getSince().getYear() && interfaceC2374931HrE == JapaneseEra.from(LocalDate.of(year, 1, 1))) {
                return year;
            }
            throw new DateTimeException("Invalid yearOfEra value");
        }
        throw new ClassCastException("Era must be JapaneseEra");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    @Override // X.AbstractC2375471Hs6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC2375221Hrh resolveYearOfEra(java.util.Map<X.InterfaceC2375211Hrg, java.lang.Long> r18, bytedance.jvm.time.format.ResolverStyle r19) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.chrono.JapaneseChronology.resolveYearOfEra(java.util.Map, bytedance.jvm.time.format.ResolverStyle):X.1Hrh");
    }

    public JapaneseDate dateYearDay(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2) {
        return JapaneseDate.ofYearDay((JapaneseEra) interfaceC2374931HrE, i, i2);
    }

    public InterfaceC2375401Hrz period(int i, int i2, int i3) {
        return new ChronoPeriodImpl(this, i, i2, i3);
    }

    @Override // X.InterfaceC2375281Hrn
    public JapaneseDate date(int i, int i2, int i3) {
        return new JapaneseDate(LocalDate.of(i, i2, i3));
    }

    public JapaneseDate date(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3) {
        if (interfaceC2374931HrE instanceof JapaneseEra) {
            return JapaneseDate.of((JapaneseEra) interfaceC2374931HrE, i, i2, i3);
        }
        throw new ClassCastException("Era must be JapaneseEra");
    }
}
