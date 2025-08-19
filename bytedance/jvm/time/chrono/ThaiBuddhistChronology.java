package bytedance.jvm.time.chrono;

import X.AbstractC2375471Hs6;
import X.C2375171Hrc;
import X.C2375641HsN;
import X.InterfaceC2374931HrE;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375231Hri;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375401Hrz;
import bytedance.jvm.time.Clock;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ValueRange;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class ThaiBuddhistChronology extends AbstractC2375471Hs6 implements Serializable {
    public static final HashMap<String, String[]> ERA_FULL_NAMES;
    public static final HashMap<String, String[]> ERA_NARROW_NAMES;
    public static final HashMap<String, String[]> ERA_SHORT_NAMES;
    public static final ThaiBuddhistChronology INSTANCE = new ThaiBuddhistChronology();
    public static final long serialVersionUID = 2775954514031616474L;

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public /* bridge */ /* synthetic */ long epochSecond(int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZ(this, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    public /* bridge */ /* synthetic */ long epochSecond(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZIZ(this, interfaceC2374931HrE, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getCalendarType() {
        return "buddhist";
    }

    public /* bridge */ /* synthetic */ String getDisplayName(TextStyle textStyle, Locale locale) {
        return C2375171Hrc.LIZJ(this, textStyle, locale);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getId() {
        return "ThaiBuddhist";
    }

    @Override // X.AbstractC2375471Hs6
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // X.InterfaceC2375281Hrn
    public List<InterfaceC2374931HrE> eras() {
        ThaiBuddhistEra[] thaiBuddhistEraArrValues = ThaiBuddhistEra.values();
        ArrayList arrayList = new ArrayList(thaiBuddhistEraArrValues.length);
        for (ThaiBuddhistEra thaiBuddhistEra : thaiBuddhistEraArrValues) {
            Objects.requireNonNull(thaiBuddhistEra);
            arrayList.add(thaiBuddhistEra);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static {
        HashMap<String, String[]> map = new HashMap<>();
        ERA_NARROW_NAMES = map;
        HashMap<String, String[]> map2 = new HashMap<>();
        ERA_SHORT_NAMES = map2;
        HashMap<String, String[]> map3 = new HashMap<>();
        ERA_FULL_NAMES = map3;
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // X.AbstractC2375471Hs6
    public ThaiBuddhistDate dateNow() {
        return dateNow(Clock.systemDefaultZone());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375241Hrj<ThaiBuddhistDate> localDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return super.localDateTime(interfaceC2375081HrT);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri<ThaiBuddhistDate> zonedDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return super.zonedDateTime(interfaceC2375081HrT);
    }

    @Override // X.InterfaceC2375281Hrn
    public ThaiBuddhistDate dateEpochDay(long j) {
        return new ThaiBuddhistDate(LocalDate.ofEpochDay(j));
    }

    @Override // X.InterfaceC2375281Hrn
    public ThaiBuddhistEra eraOf(int i) {
        return ThaiBuddhistEra.of(i);
    }

    @Override // X.InterfaceC2375281Hrn
    public boolean isLeapYear(long j) {
        return IsoChronology.INSTANCE.isLeapYear(j - 543);
    }

    public ThaiBuddhistDate dateNow(ZoneId zoneId) {
        return dateNow(Clock.system(zoneId));
    }

    @Override // X.InterfaceC2375281Hrn
    public ThaiBuddhistDate date(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof ThaiBuddhistDate) {
            return (ThaiBuddhistDate) interfaceC2375081HrT;
        }
        return new ThaiBuddhistDate(LocalDate.from(interfaceC2375081HrT));
    }

    @Override // X.InterfaceC2375281Hrn
    public ValueRange range(ChronoField chronoField) {
        int i = C2375641HsN.LIZ[chronoField.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return chronoField.range();
                }
                ValueRange valueRangeRange = ChronoField.YEAR.range();
                return ValueRange.of(valueRangeRange.getMinimum() + 543, valueRangeRange.getMaximum() + 543);
            }
            ValueRange valueRangeRange2 = ChronoField.YEAR.range();
            return ValueRange.of(1L, 1 + (-(valueRangeRange2.getMinimum() + 543)), valueRangeRange2.getMaximum() + 543);
        }
        ValueRange valueRangeRange3 = ChronoField.PROLEPTIC_MONTH.range();
        return ValueRange.of(valueRangeRange3.getMinimum() + 6516, valueRangeRange3.getMaximum() + 6516);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public ThaiBuddhistDate dateNow(Clock clock) {
        return date((InterfaceC2375081HrT) LocalDate.now(clock));
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public /* bridge */ /* synthetic */ InterfaceC2375221Hrh resolveDate(Map map, ResolverStyle resolverStyle) {
        return resolveDate((Map<InterfaceC2375211Hrg, Long>) map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public ThaiBuddhistDate resolveDate(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        return (ThaiBuddhistDate) super.resolveDate(map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri<ThaiBuddhistDate> zonedDateTime(Instant instant, ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofInstant(this, instant, zoneId);
    }

    @Override // X.InterfaceC2375281Hrn
    public ThaiBuddhistDate dateYearDay(int i, int i2) {
        return new ThaiBuddhistDate(LocalDate.ofYearDay(i - 543, i2));
    }

    @Override // X.InterfaceC2375281Hrn
    public int prolepticYear(InterfaceC2374931HrE interfaceC2374931HrE, int i) {
        if (interfaceC2374931HrE instanceof ThaiBuddhistEra) {
            if (interfaceC2374931HrE != ThaiBuddhistEra.BE) {
                return 1 - i;
            }
            return i;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    public InterfaceC2375401Hrz period(int i, int i2, int i3) {
        return new ChronoPeriodImpl(this, i, i2, i3);
    }

    @Override // X.InterfaceC2375281Hrn
    public ThaiBuddhistDate date(int i, int i2, int i3) {
        return new ThaiBuddhistDate(LocalDate.of(i - 543, i2, i3));
    }

    public ThaiBuddhistDate dateYearDay(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2) {
        return dateYearDay(prolepticYear(interfaceC2374931HrE, i), i2);
    }

    public ThaiBuddhistDate date(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3) {
        return date(prolepticYear(interfaceC2374931HrE, i), i2, i3);
    }
}
