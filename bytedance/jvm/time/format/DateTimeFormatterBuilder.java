package bytedance.jvm.time.format;

import X.C183M;
import X.C2372511HnK;
import X.C2374811Hr2;
import X.C2374861Hr7;
import X.C2374881Hr9;
import X.C2374891HrA;
import X.C2374911HrC;
import X.C2374961HrH;
import X.C2375001HrL;
import X.C2375021HrN;
import X.C2375041HrP;
import X.InterfaceC2374831Hr4;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375211Hrg;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.IsoFields;
import bytedance.jvm.time.temporal.JulianFields;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class DateTimeFormatterBuilder {
    public static final C2375001HrL LJFF = new InterfaceC2374941HrF() { // from class: X.1HrL
        @Override // X.InterfaceC2374941HrF
        public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            Object objQuery = interfaceC2375081HrT.query(C2375101HrV.LIZ);
            if (objQuery != null && !(objQuery instanceof ZoneOffset)) {
                return objQuery;
            }
            return null;
        }
    };
    public static final Map<Character, InterfaceC2375211Hrg> LJI;
    public DateTimeFormatterBuilder LIZ;
    public final DateTimeFormatterBuilder LIZIZ;
    public final List<InterfaceC2374831Hr4> LIZJ;
    public final boolean LIZLLL;
    public int LJ;

    public final void LJIIJJI() {
        LIZIZ(SettingsParser.INSENSITIVE);
    }

    public final void LJIIJ() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.LIZ;
        dateTimeFormatterBuilder.LJ = -1;
        this.LIZ = new DateTimeFormatterBuilder(dateTimeFormatterBuilder);
    }

    public final C2374961HrH LJIIL() {
        return LJIILJJIL(Locale.getDefault());
    }

    public enum SettingsParser implements InterfaceC2374831Hr4 {
        SENSITIVE,
        INSENSITIVE,
        STRICT,
        LENIENT;

        @Override // X.InterfaceC2374831Hr4
        public boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
            return true;
        }

        @Override // java.lang.Enum
        public String toString() {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            return "ParseStrict(false)";
                        }
                        throw new IllegalStateException("Unreachable");
                    }
                    return "ParseStrict(true)";
                }
                return "ParseCaseSensitive(false)";
            }
            return "ParseCaseSensitive(true)";
        }

        @Override // X.InterfaceC2374831Hr4
        public int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            c2374881Hr9.LIZJ = false;
                        }
                        return i;
                    }
                    c2374881Hr9.LIZJ = true;
                    return i;
                }
                c2374881Hr9.LIZIZ = false;
                return i;
            }
            c2374881Hr9.LIZIZ = true;
            return i;
        }
    }

    public DateTimeFormatterBuilder() {
        this.LIZ = this;
        this.LIZJ = new ArrayList();
        this.LJ = -1;
        this.LIZIZ = null;
        this.LIZLLL = false;
    }

    public final void LJIIIZ() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.LIZ;
        if (dateTimeFormatterBuilder.LIZIZ != null) {
            if (((ArrayList) dateTimeFormatterBuilder.LIZJ).size() > 0) {
                DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.LIZ;
                C2374891HrA c2374891HrA = new C2374891HrA(dateTimeFormatterBuilder2.LIZJ, dateTimeFormatterBuilder2.LIZLLL);
                this.LIZ = this.LIZ.LIZIZ;
                LIZIZ(c2374891HrA);
                return;
            }
            this.LIZ = this.LIZ.LIZIZ;
            return;
        }
        throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1HrL] */
    static {
        HashMap map = new HashMap();
        LJI = map;
        map.put('G', ChronoField.ERA);
        map.put('y', ChronoField.YEAR_OF_ERA);
        map.put('u', ChronoField.YEAR);
        InterfaceC2375211Hrg interfaceC2375211Hrg = IsoFields.LIZ;
        map.put('Q', interfaceC2375211Hrg);
        map.put('q', interfaceC2375211Hrg);
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        map.put('M', chronoField);
        map.put('L', chronoField);
        map.put('D', ChronoField.DAY_OF_YEAR);
        map.put('d', ChronoField.DAY_OF_MONTH);
        map.put('F', ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        ChronoField chronoField2 = ChronoField.DAY_OF_WEEK;
        map.put('E', chronoField2);
        map.put('c', chronoField2);
        map.put('e', chronoField2);
        map.put('a', ChronoField.AMPM_OF_DAY);
        map.put('H', ChronoField.HOUR_OF_DAY);
        map.put('k', ChronoField.CLOCK_HOUR_OF_DAY);
        map.put('K', ChronoField.HOUR_OF_AMPM);
        map.put('h', ChronoField.CLOCK_HOUR_OF_AMPM);
        map.put('m', ChronoField.MINUTE_OF_HOUR);
        map.put('s', ChronoField.SECOND_OF_MINUTE);
        ChronoField chronoField3 = ChronoField.NANO_OF_SECOND;
        map.put('S', chronoField3);
        map.put('A', ChronoField.MILLI_OF_DAY);
        map.put('n', chronoField3);
        map.put('N', ChronoField.NANO_OF_DAY);
        map.put('g', JulianFields.LIZ);
    }

    public final C2374961HrH LJIILJJIL(Locale locale) {
        return LJIILL(locale, ResolverStyle.SMART, null);
    }

    public final void LIZJ(char c) {
        LIZIZ(new C2374811Hr2(c));
    }

    public DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder) {
        this.LIZ = this;
        this.LIZJ = new ArrayList();
        this.LJ = -1;
        this.LIZIZ = dateTimeFormatterBuilder;
        this.LIZLLL = true;
    }

    public final void LIZ(C2374961HrH c2374961HrH) {
        Objects.requireNonNull(c2374961HrH, "formatter");
        C2374891HrA c2374891HrA = c2374961HrH.LIZ;
        if (c2374891HrA.b) {
            c2374891HrA = new C2374891HrA(c2374891HrA.a, false);
        }
        LIZIZ(c2374891HrA);
    }

    public final int LIZIZ(InterfaceC2374831Hr4 interfaceC2374831Hr4) {
        Objects.requireNonNull(interfaceC2374831Hr4, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.LIZ;
        dateTimeFormatterBuilder.getClass();
        ((ArrayList) dateTimeFormatterBuilder.LIZJ).add(interfaceC2374831Hr4);
        this.LIZ.LJ = -1;
        return ((ArrayList) r1.LIZJ).size() - 1;
    }

    public final void LIZLLL(final String str) {
        if (!str.isEmpty()) {
            if (str.length() == 1) {
                LIZIZ(new C2374811Hr2(str.charAt(0)));
            } else {
                LIZIZ(new InterfaceC2374831Hr4(str) { // from class: X.1Hr3
                    public final String a;

                    public final String toString() {
                        String strReplace = this.a.replace("'", "''");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("'");
                        sb.append(strReplace);
                        sb.append("'");
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.a = str;
                    }

                    @Override // X.InterfaceC2374831Hr4
                    public final boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
                        sb.append(this.a);
                        return true;
                    }

                    @Override // X.InterfaceC2374831Hr4
                    public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
                        if (i <= charSequence.length() && i >= 0) {
                            String str2 = this.a;
                            if (!c2374881Hr9.LJI(charSequence, i, str2, 0, str2.length())) {
                                return ~i;
                            }
                            return i + this.a.length();
                        }
                        throw new IndexOutOfBoundsException();
                    }
                });
            }
        }
    }

    public final void LJII(C2374861Hr7 c2374861Hr7) {
        C2374861Hr7 c2374861Hr7LIZIZ;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.LIZ;
        int i = dateTimeFormatterBuilder.LJ;
        if (i >= 0) {
            C2374861Hr7 c2374861Hr72 = (C2374861Hr7) ((ArrayList) dateTimeFormatterBuilder.LIZJ).get(i);
            int i2 = c2374861Hr7.b;
            int i3 = c2374861Hr7.c;
            if (i2 == i3 && c2374861Hr7.d == SignStyle.NOT_NEGATIVE) {
                c2374861Hr7LIZIZ = c2374861Hr72.LIZJ(i3);
                LIZIZ(c2374861Hr7.LIZIZ());
                this.LIZ.LJ = i;
            } else {
                c2374861Hr7LIZIZ = c2374861Hr72.LIZIZ();
                this.LIZ.LJ = LIZIZ(c2374861Hr7);
            }
            ((ArrayList) this.LIZ.LIZJ).set(i, c2374861Hr7LIZIZ);
            return;
        }
        dateTimeFormatterBuilder.LJ = LIZIZ(c2374861Hr7);
    }

    public final C2374961HrH LJIILIIL(ResolverStyle resolverStyle, IsoChronology isoChronology) {
        return LJIILL(Locale.getDefault(), resolverStyle, isoChronology);
    }

    public final void LJ(ChronoField chronoField, TextStyle textStyle) {
        Objects.requireNonNull(chronoField, "field");
        Objects.requireNonNull(textStyle, "textStyle");
        LIZIZ(new C2374911HrC(chronoField, textStyle, C2375021HrN.LIZJ));
    }

    public final void LJFF(ChronoField chronoField, Map map) {
        Objects.requireNonNull(chronoField, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        TextStyle textStyle = TextStyle.FULL;
        final C183M c183m = new C183M(Collections.singletonMap(textStyle, linkedHashMap));
        LIZIZ(new C2374911HrC(chronoField, textStyle, new C2375021HrN() { // from class: X.1HrO
            @Override // X.C2375021HrN
            public final Iterator<Map.Entry<String, Long>> LJ(InterfaceC2375211Hrg interfaceC2375211Hrg, TextStyle textStyle2, Locale locale) {
                return c183m.LIZIZ(textStyle2);
            }

            @Override // X.C2375021HrN
            public final String LIZJ(InterfaceC2375211Hrg interfaceC2375211Hrg, long j, TextStyle textStyle2, Locale locale) {
                return c183m.LIZ(j, textStyle2);
            }

            @Override // X.C2375021HrN
            public final Iterator<Map.Entry<String, Long>> LIZLLL(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2375211Hrg interfaceC2375211Hrg, TextStyle textStyle2, Locale locale) {
                return c183m.LIZIZ(textStyle2);
            }

            @Override // X.C2375021HrN
            public final String LIZIZ(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2375211Hrg interfaceC2375211Hrg, long j, TextStyle textStyle2, Locale locale) {
                return c183m.LIZ(j, textStyle2);
            }
        }));
    }

    public final void LJIIIIZZ(InterfaceC2375211Hrg interfaceC2375211Hrg, int i) {
        Objects.requireNonNull(interfaceC2375211Hrg, "field");
        if (i >= 1 && i <= 19) {
            LJII(new C2374861Hr7(interfaceC2375211Hrg, i, i, SignStyle.NOT_NEGATIVE));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The width must be from 1 to 19 inclusive but was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final C2374961HrH LJIILL(Locale locale, ResolverStyle resolverStyle, IsoChronology isoChronology) {
        Objects.requireNonNull(locale, "locale");
        while (this.LIZ.LIZIZ != null) {
            LJIIIZ();
        }
        return new C2374961HrH(new C2374891HrA(this.LIZJ, false), locale, C2372511HnK.LJ, resolverStyle, null, isoChronology, null);
    }

    public final DateTimeFormatterBuilder LJI(InterfaceC2375211Hrg interfaceC2375211Hrg, int i, int i2, SignStyle signStyle) {
        if (i == i2 && signStyle == SignStyle.NOT_NEGATIVE) {
            LJIIIIZZ(interfaceC2375211Hrg, i2);
            return this;
        }
        Objects.requireNonNull(interfaceC2375211Hrg, "field");
        Objects.requireNonNull(signStyle, "signStyle");
        if (i >= 1 && i <= 19) {
            if (i2 >= 1 && i2 <= 19) {
                if (i2 >= i) {
                    LJII(new C2374861Hr7(interfaceC2375211Hrg, i, i2, signStyle));
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The maximum width must exceed or equal the minimum width but ");
                sb.append(i2);
                sb.append(" < ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("The maximum width must be from 1 to 19 inclusive but was ");
            sb2.append(i2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("The minimum width must be from 1 to 19 inclusive but was ");
        sb3.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }
}
