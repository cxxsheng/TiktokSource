package bytedance.jvm.time.chrono;

import X.C2374961HrH;
import X.C2375201Hrf;
import X.C2375541HsD;
import X.C2375581HsH;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375241Hrj;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375401Hrz;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.Clock;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.Period;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class JapaneseDate extends ChronoLocalDateImpl<JapaneseDate> {
    public static final LocalDate MEIJI_6_ISODATE = LocalDate.of(1873, 1, 1);
    public static final long serialVersionUID = -305327627230580483L;
    public final transient LocalDate a;
    public final transient JapaneseEra b;
    public final transient int c;

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375531HsC
    public /* bridge */ /* synthetic */ InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return C2375541HsD.LIZ(this, interfaceC2375371Hrw);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZIZ(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public /* bridge */ /* synthetic */ boolean isAfter(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZJ(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public /* bridge */ /* synthetic */ boolean isBefore(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LIZLLL(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public /* bridge */ /* synthetic */ boolean isEqual(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return C2375541HsD.LJ(this, interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ boolean isLeapYear() {
        return C2375541HsD.LJFF(this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public /* bridge */ /* synthetic */ boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return C2375541HsD.LJII(this, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ Object query(InterfaceC2374941HrF interfaceC2374941HrF) {
        return C2375541HsD.LJIIIIZZ(this, interfaceC2374941HrF);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public JapaneseChronology getChronology() {
        return JapaneseChronology.INSTANCE;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public JapaneseEra getEra() {
        return this.b;
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public int lengthOfMonth() {
        return this.a.lengthOfMonth();
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public long toEpochDay() {
        return this.a.toEpochDay();
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public int hashCode() {
        return getChronology().getId().hashCode() ^ this.a.hashCode();
    }

    public static JapaneseDate now() {
        return now(Clock.systemDefaultZone());
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public int lengthOfYear() {
        int iLengthOfYear;
        JapaneseEra next = this.b.next();
        if (next != null && next.getSince().getYear() == this.a.getYear()) {
            iLengthOfYear = next.getSince().getDayOfYear() - 1;
        } else {
            iLengthOfYear = this.a.lengthOfYear();
        }
        if (this.c == 1) {
            return iLengthOfYear - (this.b.getSince().getDayOfYear() - 1);
        }
        return iLengthOfYear;
    }

    public static JapaneseDate from(InterfaceC2375081HrT interfaceC2375081HrT) {
        return JapaneseChronology.INSTANCE.date(interfaceC2375081HrT);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public final InterfaceC2375241Hrj<JapaneseDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    public static JapaneseDate now(Clock clock) {
        return new JapaneseDate(LocalDate.now(clock));
    }

    public final JapaneseDate LIZJ(LocalDate localDate) {
        if (localDate.equals(this.a)) {
            return this;
        }
        return new JapaneseDate(localDate);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return compareTo(interfaceC2375221Hrh);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public String format(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        return c2374961HrH.LIZ(this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate minusDays(long j) {
        return (JapaneseDate) super.minusDays(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate minusMonths(long j) {
        return (JapaneseDate) super.minusMonths(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate minusWeeks(long j) {
        return (JapaneseDate) super.minusWeeks(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate minusYears(long j) {
        return (JapaneseDate) super.minusYears(j);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate plusDays(long j) {
        return LIZJ(this.a.plusDays(j));
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate plusMonths(long j) {
        return LIZJ(this.a.plusMonths(j));
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate plusWeeks(long j) {
        return LIZJ(this.a.plusWeeks(j));
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public JapaneseDate plusYears(long j) {
        return LIZJ(this.a.plusYears(j));
    }

    public static JapaneseDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static JapaneseDate readExternal(DataInput dataInput) throws IOException {
        return JapaneseChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JapaneseDate) {
            return this.a.equals(((JapaneseDate) obj).a);
        }
        return false;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    public InterfaceC2375401Hrz until(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        Period periodUntil = this.a.until(interfaceC2375221Hrh);
        return getChronology().period(periodUntil.getYears(), periodUntil.getMonths(), periodUntil.getDays());
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    public JapaneseDate(LocalDate localDate) {
        if (!localDate.isBefore(MEIJI_6_ISODATE)) {
            JapaneseEra japaneseEraFrom = JapaneseEra.from(localDate);
            this.b = japaneseEraFrom;
            this.c = (localDate.getYear() - japaneseEraFrom.getSince().getYear()) + 1;
            this.a = localDate;
            return;
        }
        throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh, X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH || interfaceC2375211Hrg == ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR || interfaceC2375211Hrg == ChronoField.ALIGNED_WEEK_OF_MONTH || interfaceC2375211Hrg == ChronoField.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (interfaceC2375211Hrg instanceof ChronoField) {
            return interfaceC2375211Hrg.isDateBased();
        }
        if (interfaceC2375211Hrg == null || !interfaceC2375211Hrg.isSupportedBy(this)) {
            return false;
        }
        return true;
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            switch (C2375581HsH.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()]) {
                case 2:
                    if (this.c == 1) {
                        return (this.a.getDayOfYear() - this.b.getSince().getDayOfYear()) + 1;
                    }
                    return this.a.getDayOfYear();
                case 3:
                    return this.c;
                case 4:
                case 5:
                case 6:
                case 7:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported field: ");
                    sb.append(interfaceC2375211Hrg);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                case 8:
                    return this.b.getValue();
                default:
                    return this.a.getLong(interfaceC2375211Hrg);
            }
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    /* renamed from: minus */
    public JapaneseDate mo115minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (JapaneseDate) super.mo115minus(interfaceC2375381Hrx);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl
    /* renamed from: plus */
    public JapaneseDate mo116plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (JapaneseDate) super.mo116plus(interfaceC2375381Hrx);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public JapaneseDate with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return (JapaneseDate) super.with(interfaceC2375531HsC);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (isSupported(interfaceC2375211Hrg)) {
                ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
                int i = C2375581HsH.LIZ[chronoField.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return getChronology().range(chronoField);
                        }
                        int year = this.b.getSince().getYear();
                        if (this.b.next() != null) {
                            return ValueRange.of(1L, (r0.getSince().getYear() - year) + 1);
                        }
                        return ValueRange.of(1L, 999999999 - year);
                    }
                    return ValueRange.of(1L, lengthOfYear());
                }
                return ValueRange.of(1L, lengthOfMonth());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported field: ");
            sb.append(interfaceC2375211Hrg);
            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
        return interfaceC2375211Hrg.rangeRefinedBy(this);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375221Hrh, X.InterfaceC2375371Hrw
    public /* bridge */ /* synthetic */ long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return super.until(interfaceC2375371Hrw, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public JapaneseDate minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return (JapaneseDate) super.minus(j, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public JapaneseDate plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return (JapaneseDate) super.plus(j, interfaceC2375501Hs9);
    }

    @Override // bytedance.jvm.time.chrono.ChronoLocalDateImpl, X.InterfaceC2375371Hrw
    public JapaneseDate with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            if (getLong(chronoField) == j) {
                return this;
            }
            int[] iArr = C2375581HsH.LIZ;
            int i = iArr[chronoField.ordinal()];
            if (i == 3 || i == 8 || i == 9) {
                int iCheckValidIntValue = getChronology().range(chronoField).checkValidIntValue(j, chronoField);
                int i2 = iArr[chronoField.ordinal()];
                if (i2 != 3) {
                    if (i2 != 8) {
                        if (i2 == 9) {
                            return LIZJ(this.a.withYear(iCheckValidIntValue));
                        }
                    } else {
                        return LIZJ(this.a.withYear(JapaneseChronology.INSTANCE.prolepticYear(JapaneseEra.of(iCheckValidIntValue), this.c)));
                    }
                } else {
                    return LIZJ(this.a.withYear(JapaneseChronology.INSTANCE.prolepticYear(getEra(), iCheckValidIntValue)));
                }
            }
            return LIZJ(this.a.with(interfaceC2375211Hrg, j));
        }
        return (JapaneseDate) super.with(interfaceC2375211Hrg, j);
    }

    public static JapaneseDate of(int i, int i2, int i3) {
        return new JapaneseDate(LocalDate.of(i, i2, i3));
    }

    public JapaneseDate(JapaneseEra japaneseEra, int i, LocalDate localDate) {
        if (!localDate.isBefore(MEIJI_6_ISODATE)) {
            this.b = japaneseEra;
            this.c = i;
            this.a = localDate;
            return;
        }
        throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
    }

    public static JapaneseDate ofYearDay(JapaneseEra japaneseEra, int i, int i2) {
        LocalDate localDateOfYearDay;
        Objects.requireNonNull(japaneseEra, "era");
        if (i == 1) {
            localDateOfYearDay = LocalDate.ofYearDay(japaneseEra.getSince().getYear(), (japaneseEra.getSince().getDayOfYear() + i2) - 1);
        } else {
            localDateOfYearDay = LocalDate.ofYearDay((japaneseEra.getSince().getYear() + i) - 1, i2);
        }
        if (!localDateOfYearDay.isBefore(japaneseEra.getSince()) && japaneseEra == JapaneseEra.from(localDateOfYearDay)) {
            return new JapaneseDate(japaneseEra, i, localDateOfYearDay);
        }
        throw new DateTimeException("Invalid parameters");
    }

    public static JapaneseDate of(JapaneseEra japaneseEra, int i, int i2, int i3) {
        Objects.requireNonNull(japaneseEra, "era");
        LocalDate localDateOf = LocalDate.of((japaneseEra.getSince().getYear() + i) - 1, i2, i3);
        if (!localDateOf.isBefore(japaneseEra.getSince()) && japaneseEra == JapaneseEra.from(localDateOf)) {
            return new JapaneseDate(japaneseEra, i, localDateOf);
        }
        throw new DateTimeException("year, month, and day not valid for Era");
    }
}
