package bytedance.jvm.time.chrono;

import X.AbstractC2375471Hs6;
import X.C2375171Hrc;
import X.C2375631HsM;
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
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class MinguoChronology extends AbstractC2375471Hs6 implements Serializable {
    public static final MinguoChronology INSTANCE = new MinguoChronology();
    public static final long serialVersionUID = 1039765215346859963L;

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public /* bridge */ /* synthetic */ long epochSecond(int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZ(this, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    public /* bridge */ /* synthetic */ long epochSecond(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        return C2375171Hrc.LIZIZ(this, interfaceC2374931HrE, i, i2, i3, i4, i5, i6, zoneOffset);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getCalendarType() {
        return "roc";
    }

    public /* bridge */ /* synthetic */ String getDisplayName(TextStyle textStyle, Locale locale) {
        return C2375171Hrc.LIZJ(this, textStyle, locale);
    }

    @Override // X.InterfaceC2375281Hrn
    public String getId() {
        return "Minguo";
    }

    @Override // X.AbstractC2375471Hs6
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // X.InterfaceC2375281Hrn
    public List<InterfaceC2374931HrE> eras() {
        MinguoEra[] minguoEraArrValues = MinguoEra.values();
        ArrayList arrayList = new ArrayList(minguoEraArrValues.length);
        for (MinguoEra minguoEra : minguoEraArrValues) {
            Objects.requireNonNull(minguoEra);
            arrayList.add(minguoEra);
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // X.AbstractC2375471Hs6
    public MinguoDate dateNow() {
        return dateNow(Clock.systemDefaultZone());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375241Hrj<MinguoDate> localDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return super.localDateTime(interfaceC2375081HrT);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri<MinguoDate> zonedDateTime(InterfaceC2375081HrT interfaceC2375081HrT) {
        return super.zonedDateTime(interfaceC2375081HrT);
    }

    @Override // X.InterfaceC2375281Hrn
    public MinguoDate dateEpochDay(long j) {
        return new MinguoDate(LocalDate.ofEpochDay(j));
    }

    @Override // X.InterfaceC2375281Hrn
    public MinguoEra eraOf(int i) {
        return MinguoEra.of(i);
    }

    @Override // X.InterfaceC2375281Hrn
    public boolean isLeapYear(long j) {
        return IsoChronology.INSTANCE.isLeapYear(j + 1911);
    }

    public MinguoDate dateNow(ZoneId zoneId) {
        return dateNow(Clock.system(zoneId));
    }

    @Override // X.InterfaceC2375281Hrn
    public MinguoDate date(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof MinguoDate) {
            return (MinguoDate) interfaceC2375081HrT;
        }
        return new MinguoDate(LocalDate.from(interfaceC2375081HrT));
    }

    @Override // X.InterfaceC2375281Hrn
    public ValueRange range(ChronoField chronoField) {
        int i = C2375631HsM.LIZ[chronoField.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return chronoField.range();
                }
                ValueRange valueRangeRange = ChronoField.YEAR.range();
                return ValueRange.of(valueRangeRange.getMinimum() - 1911, valueRangeRange.getMaximum() - 1911);
            }
            ValueRange valueRangeRange2 = ChronoField.YEAR.range();
            return ValueRange.of(1L, valueRangeRange2.getMaximum() - 1911, (-valueRangeRange2.getMinimum()) + 1 + 1911);
        }
        ValueRange valueRangeRange3 = ChronoField.PROLEPTIC_MONTH.range();
        return ValueRange.of(valueRangeRange3.getMinimum() - 22932, valueRangeRange3.getMaximum() - 22932);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public MinguoDate dateNow(Clock clock) {
        return date((InterfaceC2375081HrT) LocalDate.now(clock));
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public /* bridge */ /* synthetic */ InterfaceC2375221Hrh resolveDate(Map map, ResolverStyle resolverStyle) {
        return resolveDate((Map<InterfaceC2375211Hrg, Long>) map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public MinguoDate resolveDate(Map<InterfaceC2375211Hrg, Long> map, ResolverStyle resolverStyle) {
        return (MinguoDate) super.resolveDate(map, resolverStyle);
    }

    @Override // X.AbstractC2375471Hs6, X.InterfaceC2375281Hrn
    public InterfaceC2375231Hri<MinguoDate> zonedDateTime(Instant instant, ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofInstant(this, instant, zoneId);
    }

    @Override // X.InterfaceC2375281Hrn
    public MinguoDate dateYearDay(int i, int i2) {
        return new MinguoDate(LocalDate.ofYearDay(i + 1911, i2));
    }

    @Override // X.InterfaceC2375281Hrn
    public int prolepticYear(InterfaceC2374931HrE interfaceC2374931HrE, int i) {
        if (interfaceC2374931HrE instanceof MinguoEra) {
            if (interfaceC2374931HrE != MinguoEra.ROC) {
                return 1 - i;
            }
            return i;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    public InterfaceC2375401Hrz period(int i, int i2, int i3) {
        return new ChronoPeriodImpl(this, i, i2, i3);
    }

    @Override // X.InterfaceC2375281Hrn
    public MinguoDate date(int i, int i2, int i3) {
        return new MinguoDate(LocalDate.of(i + 1911, i2, i3));
    }

    public MinguoDate dateYearDay(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2) {
        return dateYearDay(prolepticYear(interfaceC2374931HrE, i), i2);
    }

    public MinguoDate date(InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3) {
        return date(prolepticYear(interfaceC2374931HrE, i), i2, i3);
    }
}
