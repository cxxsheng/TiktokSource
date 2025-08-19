package bytedance.jvm.time.temporal;

import X.C2375171Hrc;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375281Hrn;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375501Hs9;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.format.ResolverStyle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class JulianFields {
    public static final InterfaceC2375211Hrg LIZ;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'JULIAN_DAY' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Field implements InterfaceC2375211Hrg {
        public static final /* synthetic */ Field[] $VALUES;
        public static final Field JULIAN_DAY;
        public static final Field MODIFIED_JULIAN_DAY;
        public static final Field RATA_DIE;
        public static final long serialVersionUID = -7501623920830201812L;
        public final transient String a;
        public final transient InterfaceC2375501Hs9 b;
        public final transient InterfaceC2375501Hs9 c;
        public final transient ValueRange d;
        public final transient long e;

        @Override // X.InterfaceC2375211Hrg
        public boolean isDateBased() {
            return true;
        }

        @Override // X.InterfaceC2375211Hrg
        public boolean isTimeBased() {
            return false;
        }

        public InterfaceC2375501Hs9 getBaseUnit() {
            return this.b;
        }

        public InterfaceC2375501Hs9 getRangeUnit() {
            return this.c;
        }

        @Override // X.InterfaceC2375211Hrg
        public ValueRange range() {
            return this.d;
        }

        @Override // java.lang.Enum, X.InterfaceC2375211Hrg
        public String toString() {
            return this.a;
        }

        public static Field[] values() {
            return (Field[]) $VALUES.clone();
        }

        static {
            ChronoUnit chronoUnit = ChronoUnit.DAYS;
            ChronoUnit chronoUnit2 = ChronoUnit.FOREVER;
            Field field = new Field("JULIAN_DAY", 0, "JulianDay", chronoUnit, chronoUnit2, 2440588L);
            JULIAN_DAY = field;
            Field field2 = new Field("MODIFIED_JULIAN_DAY", 1, "ModifiedJulianDay", chronoUnit, chronoUnit2, 40587L);
            MODIFIED_JULIAN_DAY = field2;
            Field field3 = new Field("RATA_DIE", 2, "RataDie", chronoUnit, chronoUnit2, 719163L);
            RATA_DIE = field3;
            $VALUES = new Field[]{field, field2, field3};
        }

        @Override // X.InterfaceC2375211Hrg
        public boolean isSupportedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
            return interfaceC2375081HrT.isSupported(ChronoField.EPOCH_DAY);
        }

        public static Field valueOf(String str) {
            return (Field) Enum.valueOf(Field.class, str);
        }

        public String getDisplayName(Locale locale) {
            Objects.requireNonNull(locale, "locale");
            return toString();
        }

        @Override // X.InterfaceC2375211Hrg
        public long getFrom(InterfaceC2375081HrT interfaceC2375081HrT) {
            return interfaceC2375081HrT.getLong(ChronoField.EPOCH_DAY) + this.e;
        }

        @Override // X.InterfaceC2375211Hrg
        public ValueRange rangeRefinedBy(InterfaceC2375081HrT interfaceC2375081HrT) {
            if (isSupportedBy(interfaceC2375081HrT)) {
                return range();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported field: ");
            sb.append(this);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC2375211Hrg
        public <R extends InterfaceC2375371Hrw> R adjustInto(R r, long j) {
            boolean z;
            if (range().isValidValue(j)) {
                ChronoField chronoField = ChronoField.EPOCH_DAY;
                long j2 = this.e;
                long j3 = j - j2;
                boolean z2 = true;
                if ((j2 ^ j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((j ^ j3) < 0) {
                    z2 = false;
                }
                if (z | z2) {
                    return (R) r.with(chronoField, j3);
                }
                throw new ArithmeticException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid value: ");
            sb.append(this.a);
            sb.append(" ");
            sb.append(j);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC2375211Hrg
        public /* bridge */ /* synthetic */ InterfaceC2375081HrT resolve(Map map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
            return resolve((Map<InterfaceC2375211Hrg, Long>) map, interfaceC2375081HrT, resolverStyle);
        }

        @Override // X.InterfaceC2375211Hrg
        public InterfaceC2375221Hrh resolve(Map<InterfaceC2375211Hrg, Long> map, InterfaceC2375081HrT interfaceC2375081HrT, ResolverStyle resolverStyle) {
            boolean z;
            long jLongValue = map.remove(this).longValue();
            InterfaceC2375281Hrn interfaceC2375281HrnLIZLLL = C2375171Hrc.LIZLLL(interfaceC2375081HrT);
            if (resolverStyle == ResolverStyle.LENIENT) {
                long j = this.e;
                long j2 = jLongValue - j;
                long j3 = j ^ jLongValue;
                boolean z2 = true;
                if (j3 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((jLongValue ^ j2) < 0) {
                    z2 = false;
                }
                if (z | z2) {
                    return interfaceC2375281HrnLIZLLL.dateEpochDay(j2);
                }
                throw new ArithmeticException();
            }
            range().checkValidValue(jLongValue, this);
            return interfaceC2375281HrnLIZLLL.dateEpochDay(jLongValue - this.e);
        }

        public Field(String str, int i, String str2, ChronoUnit chronoUnit, ChronoUnit chronoUnit2, long j) {
            this.a = str2;
            this.b = chronoUnit;
            this.c = chronoUnit2;
            this.d = ValueRange.of((-365243219162L) + j, 365241780471L + j);
            this.e = j;
        }
    }

    static {
        Field field = Field.JULIAN_DAY;
        LIZ = Field.MODIFIED_JULIAN_DAY;
        Field field2 = Field.JULIAN_DAY;
    }
}
