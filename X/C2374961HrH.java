package X;

import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.LocalDateTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.DateTimeParseException;
import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.format.SignStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.IsoFields;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.1HrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374961HrH {
    public static final C2374961HrH LJII;
    public static final C2374961HrH LJIIIIZZ;
    public static final C2374961HrH LJIIIZ;
    public static final C2374961HrH LJIIJ;
    public static final C2374961HrH LJIIJJI;
    public static final C2374961HrH LJIIL;
    public static final C2374961HrH LJIILIIL;
    public final C2374891HrA LIZ;
    public final Locale LIZIZ;
    public final C2372511HnK LIZJ;
    public final ResolverStyle LIZLLL;
    public final Set<InterfaceC2375211Hrg> LJ;
    public final InterfaceC2375281Hrn LJFF;
    public final ZoneId LJI;

    public final String toString() {
        String string = this.LIZ.toString();
        if (!string.startsWith("[")) {
            return string.substring(1, string.length() - 1);
        }
        return string;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        ChronoField chronoField = ChronoField.YEAR;
        SignStyle signStyle = SignStyle.EXCEEDS_PAD;
        dateTimeFormatterBuilder.LJI(chronoField, 4, 10, signStyle);
        dateTimeFormatterBuilder.LIZJ('-');
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        dateTimeFormatterBuilder.LJIIIIZZ(chronoField2, 2);
        dateTimeFormatterBuilder.LIZJ('-');
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        dateTimeFormatterBuilder.LJIIIIZZ(chronoField3, 2);
        ResolverStyle resolverStyle = ResolverStyle.STRICT;
        IsoChronology isoChronology = IsoChronology.INSTANCE;
        C2374961HrH c2374961HrHLJIILIIL = dateTimeFormatterBuilder.LJIILIIL(resolverStyle, isoChronology);
        LJII = c2374961HrHLJIILIIL;
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        DateTimeFormatterBuilder.SettingsParser settingsParser = DateTimeFormatterBuilder.SettingsParser.INSENSITIVE;
        dateTimeFormatterBuilder2.LIZIZ(settingsParser);
        dateTimeFormatterBuilder2.LIZ(c2374961HrHLJIILIIL);
        C2374841Hr5 c2374841Hr5 = C2374841Hr5.e;
        dateTimeFormatterBuilder2.LIZIZ(c2374841Hr5);
        dateTimeFormatterBuilder2.LJIILIIL(resolverStyle, isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder3 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder3.LIZIZ(settingsParser);
        dateTimeFormatterBuilder3.LIZ(c2374961HrHLJIILIIL);
        dateTimeFormatterBuilder3.LJIIJ();
        dateTimeFormatterBuilder3.LIZIZ(c2374841Hr5);
        dateTimeFormatterBuilder3.LJIILIIL(resolverStyle, isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder4 = new DateTimeFormatterBuilder();
        ChronoField chronoField4 = ChronoField.HOUR_OF_DAY;
        dateTimeFormatterBuilder4.LJIIIIZZ(chronoField4, 2);
        dateTimeFormatterBuilder4.LIZJ(':');
        ChronoField chronoField5 = ChronoField.MINUTE_OF_HOUR;
        dateTimeFormatterBuilder4.LJIIIIZZ(chronoField5, 2);
        dateTimeFormatterBuilder4.LJIIJ();
        dateTimeFormatterBuilder4.LIZJ(':');
        ChronoField chronoField6 = ChronoField.SECOND_OF_MINUTE;
        dateTimeFormatterBuilder4.LJIIIIZZ(chronoField6, 2);
        dateTimeFormatterBuilder4.LJIIJ();
        dateTimeFormatterBuilder4.LIZIZ(new C2374851Hr6(ChronoField.NANO_OF_SECOND));
        C2374961HrH c2374961HrHLJIILIIL2 = dateTimeFormatterBuilder4.LJIILIIL(resolverStyle, null);
        LJIIIIZZ = c2374961HrHLJIILIIL2;
        DateTimeFormatterBuilder dateTimeFormatterBuilder5 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder5.LIZIZ(settingsParser);
        dateTimeFormatterBuilder5.LIZ(c2374961HrHLJIILIIL2);
        dateTimeFormatterBuilder5.LIZIZ(c2374841Hr5);
        LJIIIZ = dateTimeFormatterBuilder5.LJIILIIL(resolverStyle, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder6 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder6.LIZIZ(settingsParser);
        dateTimeFormatterBuilder6.LIZ(c2374961HrHLJIILIIL2);
        dateTimeFormatterBuilder6.LJIIJ();
        dateTimeFormatterBuilder6.LIZIZ(c2374841Hr5);
        dateTimeFormatterBuilder6.LJIILIIL(resolverStyle, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder7 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder7.LIZIZ(settingsParser);
        dateTimeFormatterBuilder7.LIZ(c2374961HrHLJIILIIL);
        dateTimeFormatterBuilder7.LIZJ('T');
        dateTimeFormatterBuilder7.LIZ(c2374961HrHLJIILIIL2);
        C2374961HrH c2374961HrHLJIILIIL3 = dateTimeFormatterBuilder7.LJIILIIL(resolverStyle, isoChronology);
        LJIIJ = c2374961HrHLJIILIIL3;
        DateTimeFormatterBuilder dateTimeFormatterBuilder8 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder8.LIZIZ(settingsParser);
        dateTimeFormatterBuilder8.LIZ(c2374961HrHLJIILIIL3);
        DateTimeFormatterBuilder.SettingsParser settingsParser2 = DateTimeFormatterBuilder.SettingsParser.LENIENT;
        dateTimeFormatterBuilder8.LIZIZ(settingsParser2);
        dateTimeFormatterBuilder8.LIZIZ(c2374841Hr5);
        DateTimeFormatterBuilder.SettingsParser settingsParser3 = DateTimeFormatterBuilder.SettingsParser.STRICT;
        dateTimeFormatterBuilder8.LIZIZ(settingsParser3);
        C2374961HrH c2374961HrHLJIILIIL4 = dateTimeFormatterBuilder8.LJIILIIL(resolverStyle, isoChronology);
        LJIIJJI = c2374961HrHLJIILIIL4;
        DateTimeFormatterBuilder dateTimeFormatterBuilder9 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder9.LIZ(c2374961HrHLJIILIIL4);
        dateTimeFormatterBuilder9.LJIIJ();
        dateTimeFormatterBuilder9.LIZJ('[');
        DateTimeFormatterBuilder.SettingsParser settingsParser4 = DateTimeFormatterBuilder.SettingsParser.SENSITIVE;
        dateTimeFormatterBuilder9.LIZIZ(settingsParser4);
        C2375001HrL c2375001HrL = DateTimeFormatterBuilder.LJFF;
        dateTimeFormatterBuilder9.LIZIZ(new C2374971HrI(c2375001HrL, "ZoneRegionId()"));
        dateTimeFormatterBuilder9.LIZJ(']');
        LJIIL = dateTimeFormatterBuilder9.LJIILIIL(resolverStyle, isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder10 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder10.LIZ(c2374961HrHLJIILIIL3);
        dateTimeFormatterBuilder10.LJIIJ();
        dateTimeFormatterBuilder10.LIZIZ(c2374841Hr5);
        dateTimeFormatterBuilder10.LJIIJ();
        dateTimeFormatterBuilder10.LIZJ('[');
        dateTimeFormatterBuilder10.LIZIZ(settingsParser4);
        dateTimeFormatterBuilder10.LIZIZ(new C2374971HrI(c2375001HrL, "ZoneRegionId()"));
        dateTimeFormatterBuilder10.LIZJ(']');
        dateTimeFormatterBuilder10.LJIILIIL(resolverStyle, isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder11 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder11.LIZIZ(settingsParser);
        dateTimeFormatterBuilder11.LJI(chronoField, 4, 10, signStyle);
        dateTimeFormatterBuilder11.LIZJ('-');
        dateTimeFormatterBuilder11.LJIIIIZZ(ChronoField.DAY_OF_YEAR, 3);
        dateTimeFormatterBuilder11.LJIIJ();
        dateTimeFormatterBuilder11.LIZIZ(c2374841Hr5);
        dateTimeFormatterBuilder11.LJIILIIL(resolverStyle, isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder12 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder12.LIZIZ(settingsParser);
        dateTimeFormatterBuilder12.LJI(IsoFields.LIZJ, 4, 10, signStyle);
        dateTimeFormatterBuilder12.LIZLLL("-W");
        dateTimeFormatterBuilder12.LJIIIIZZ(IsoFields.LIZIZ, 2);
        dateTimeFormatterBuilder12.LIZJ('-');
        ChronoField chronoField7 = ChronoField.DAY_OF_WEEK;
        dateTimeFormatterBuilder12.LJIIIIZZ(chronoField7, 1);
        dateTimeFormatterBuilder12.LJIIJ();
        dateTimeFormatterBuilder12.LIZIZ(c2374841Hr5);
        dateTimeFormatterBuilder12.LJIILIIL(resolverStyle, isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder13 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder13.LIZIZ(settingsParser);
        dateTimeFormatterBuilder13.LIZIZ(new InterfaceC2374831Hr4() { // from class: X.1HrG
            public final String toString() {
                return "Instant()";
            }

            @Override // X.InterfaceC2374831Hr4
            public final boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
                Long lValueOf;
                long jLongValue;
                Long lLIZ = c2375041HrP.LIZ(ChronoField.INSTANT_SECONDS);
                InterfaceC2375081HrT interfaceC2375081HrT = c2375041HrP.LIZ;
                ChronoField chronoField8 = ChronoField.NANO_OF_SECOND;
                if (interfaceC2375081HrT.isSupported(chronoField8)) {
                    lValueOf = Long.valueOf(c2375041HrP.LIZ.getLong(chronoField8));
                } else {
                    lValueOf = null;
                }
                if (lLIZ == null) {
                    return false;
                }
                long jLongValue2 = lLIZ.longValue();
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
                int iCheckValidIntValue = chronoField8.checkValidIntValue(jLongValue);
                if (jLongValue2 >= -62167219200L) {
                    long j = (jLongValue2 - 315569520000L) + 62167219200L;
                    long j2 = j / 315569520000L;
                    if (j - (j2 * 315569520000L) != 0 && (((j ^ 315569520000L) >> 63) | 1) < 0) {
                        j2--;
                    }
                    long j3 = j2 + 1;
                    long j4 = j % 315569520000L;
                    if (j4 == 0) {
                        j4 = 0;
                    } else if ((((j ^ 315569520000L) >> 63) | 1) <= 0) {
                        j4 += 315569520000L;
                    }
                    LocalDateTime localDateTimeOfEpochSecond = LocalDateTime.ofEpochSecond(j4 - 62167219200L, 0, ZoneOffset.UTC);
                    if (j3 > 0) {
                        sb.append('+');
                        sb.append(j3);
                    }
                    sb.append(localDateTimeOfEpochSecond);
                    if (localDateTimeOfEpochSecond.getSecond() == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j5 = jLongValue2 + 62167219200L;
                    long j6 = j5 / 315569520000L;
                    long j7 = j5 % 315569520000L;
                    LocalDateTime localDateTimeOfEpochSecond2 = LocalDateTime.ofEpochSecond(j7 - 62167219200L, 0, ZoneOffset.UTC);
                    int length = sb.length();
                    sb.append(localDateTimeOfEpochSecond2);
                    if (localDateTimeOfEpochSecond2.getSecond() == 0) {
                        sb.append(":00");
                    }
                    if (j6 < 0) {
                        if (localDateTimeOfEpochSecond2.getYear() == -10000) {
                            sb.replace(length, length + 2, Long.toString(j6 - 1));
                        } else if (j7 == 0) {
                            sb.insert(length, j6);
                        } else {
                            sb.insert(length + 1, Math.abs(j6));
                        }
                    }
                }
                if (iCheckValidIntValue > 0) {
                    sb.append('.');
                    int i = EnvDetectWindow.WINDOW_MASK;
                    int i2 = 0;
                    while (true) {
                        int i3 = iCheckValidIntValue / i;
                        sb.append((char) (i3 + 48));
                        iCheckValidIntValue -= i3 * i;
                        i /= 10;
                        i2++;
                        if (iCheckValidIntValue <= 0 && i2 % 3 == 0 && i2 >= -2) {
                            break;
                        }
                    }
                }
                sb.append('Z');
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x0107 A[Catch: RuntimeException -> 0x0136, TryCatch #0 {RuntimeException -> 0x0136, blocks: (B:30:0x00d3, B:32:0x0107, B:35:0x010d, B:37:0x0115, B:42:0x0130, B:43:0x0135), top: B:46:0x00d3 }] */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
            @Override // X.InterfaceC2374831Hr4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int parse(X.C2374881Hr9 r22, java.lang.CharSequence r23, int r24) {
                /*
                    Method dump skipped, instructions count: 312
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2374951HrG.parse(X.1Hr9, java.lang.CharSequence, int):int");
            }
        });
        LJIILIIL = dateTimeFormatterBuilder13.LJIILIIL(resolverStyle, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilder14 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder14.LIZIZ(settingsParser);
        dateTimeFormatterBuilder14.LJIIIIZZ(chronoField, 4);
        dateTimeFormatterBuilder14.LJIIIIZZ(chronoField2, 2);
        dateTimeFormatterBuilder14.LJIIIIZZ(chronoField3, 2);
        dateTimeFormatterBuilder14.LJIIJ();
        dateTimeFormatterBuilder14.LIZIZ(settingsParser2);
        dateTimeFormatterBuilder14.LIZIZ(new C2374841Hr5("+HHMMss", "Z"));
        dateTimeFormatterBuilder14.LIZIZ(settingsParser3);
        dateTimeFormatterBuilder14.LJIILIIL(resolverStyle, isoChronology);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        DateTimeFormatterBuilder dateTimeFormatterBuilder15 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder15.LIZIZ(settingsParser);
        dateTimeFormatterBuilder15.LIZIZ(settingsParser2);
        dateTimeFormatterBuilder15.LJIIJ();
        dateTimeFormatterBuilder15.LJFF(chronoField7, map);
        dateTimeFormatterBuilder15.LIZLLL(", ");
        dateTimeFormatterBuilder15.LJIIIZ();
        dateTimeFormatterBuilder15.LJI(chronoField3, 1, 2, SignStyle.NOT_NEGATIVE);
        dateTimeFormatterBuilder15.LIZJ(' ');
        dateTimeFormatterBuilder15.LJFF(chronoField2, map2);
        dateTimeFormatterBuilder15.LIZJ(' ');
        dateTimeFormatterBuilder15.LJIIIIZZ(chronoField, 4);
        dateTimeFormatterBuilder15.LIZJ(' ');
        dateTimeFormatterBuilder15.LJIIIIZZ(chronoField4, 2);
        dateTimeFormatterBuilder15.LIZJ(':');
        dateTimeFormatterBuilder15.LJIIIIZZ(chronoField5, 2);
        dateTimeFormatterBuilder15.LJIIJ();
        dateTimeFormatterBuilder15.LIZJ(':');
        dateTimeFormatterBuilder15.LJIIIIZZ(chronoField6, 2);
        dateTimeFormatterBuilder15.LJIIIZ();
        dateTimeFormatterBuilder15.LIZJ(' ');
        dateTimeFormatterBuilder15.LIZIZ(new C2374841Hr5("+HHMM", "GMT"));
        dateTimeFormatterBuilder15.LJIILIIL(ResolverStyle.SMART, isoChronology);
    }

    public final C2374961HrH LIZLLL(AbstractC2375471Hs6 abstractC2375471Hs6) {
        if (Objects.equals(this.LJFF, abstractC2375471Hs6)) {
            return this;
        }
        return new C2374961HrH(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, abstractC2375471Hs6, this.LJI);
    }

    public final String LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
        StringBuilder sb = new StringBuilder(32);
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        try {
            this.LIZ.format(new C2375041HrP(interfaceC2375081HrT, this), sb);
            return sb.toString();
        } catch (IOException e) {
            throw new DateTimeException(e.getMessage(), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01aa, code lost:
    
        if (r2 <= 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ac, code lost:
    
        r10.LIZIZ();
        r10.LJI(r10.c.resolveDate(r10.a, r10.e));
        r10.LJ();
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2375061HrR LIZJ(java.lang.CharSequence r20) {
        /*
            Method dump skipped, instructions count: 1094
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2374961HrH.LIZJ(java.lang.CharSequence):X.1HrR");
    }

    public final <T> T LIZIZ(CharSequence charSequence, InterfaceC2374941HrF<T> interfaceC2374941HrF) {
        String string;
        Objects.requireNonNull(charSequence, "text");
        try {
            return (T) LIZJ(charSequence).query(interfaceC2374941HrF);
        } catch (DateTimeParseException e) {
            throw e;
        } catch (RuntimeException e2) {
            if (charSequence.length() > 64) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(charSequence.subSequence(0, 64).toString());
                sb.append("...");
                string = StringBuilderCache.release(sb);
            } else {
                string = charSequence.toString();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Text '");
            sb2.append(string);
            sb2.append("' could not be parsed: ");
            sb2.append(e2.getMessage());
            throw new DateTimeParseException(StringBuilderCache.release(sb2), charSequence, 0, e2);
        }
    }

    public C2374961HrH(C2374891HrA c2374891HrA, Locale locale, C2372511HnK c2372511HnK, ResolverStyle resolverStyle, Set set, AbstractC2375471Hs6 abstractC2375471Hs6, ZoneId zoneId) {
        Objects.requireNonNull(c2374891HrA, "printerParser");
        this.LIZ = c2374891HrA;
        this.LJ = set;
        Objects.requireNonNull(locale, "locale");
        this.LIZIZ = locale;
        Objects.requireNonNull(c2372511HnK, "decimalStyle");
        this.LIZJ = c2372511HnK;
        Objects.requireNonNull(resolverStyle, "resolverStyle");
        this.LIZLLL = resolverStyle;
        this.LJFF = abstractC2375471Hs6;
        this.LJI = zoneId;
    }
}
