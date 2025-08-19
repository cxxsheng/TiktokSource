package X;

import Y.AComparatorS93S0000000_43;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1HrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2375021HrN {
    public static final ConcurrentMap<Map.Entry<InterfaceC2375211Hrg, Locale>, Object> LIZ = new ConcurrentHashMap(16, 0.75f, 2);
    public static final AComparatorS93S0000000_43 LIZIZ = new AComparatorS93S0000000_43(1);
    public static final C2375021HrN LIZJ = new C2375021HrN();

    public static Object LIZ(InterfaceC2375211Hrg interfaceC2375211Hrg, Locale locale) {
        Object c183m;
        boolean z;
        String strSubstring;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(interfaceC2375211Hrg, locale);
        Object obj = ((ConcurrentHashMap) LIZ).get(simpleImmutableEntry);
        if (obj == null) {
            HashMap map = new HashMap();
            if (interfaceC2375211Hrg == ChronoField.ERA) {
                DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                String[] eras = dateFormatSymbols.getEras();
                for (int i = 0; i < eras.length; i++) {
                    if (!eras[i].isEmpty()) {
                        long j = i;
                        map2.put(Long.valueOf(j), eras[i]);
                        Long lValueOf = Long.valueOf(j);
                        String str = eras[i];
                        map3.put(lValueOf, str.substring(0, Character.charCount(str.codePointAt(0))));
                    }
                }
                if (!map2.isEmpty()) {
                    map.put(TextStyle.FULL, map2);
                    map.put(TextStyle.SHORT, map2);
                    map.put(TextStyle.NARROW, map3);
                }
                c183m = new C183M(map);
            } else if (interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR) {
                int length = DateFormatSymbols.getInstance(locale).getMonths().length;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (long j2 = 1; j2 <= length; j2++) {
                    String strLIZIZ = C1770150w3W.LIZIZ(j2, "LLLL", locale);
                    linkedHashMap.put(Long.valueOf(j2), strLIZIZ);
                    linkedHashMap2.put(Long.valueOf(j2), strLIZIZ.substring(0, Character.charCount(strLIZIZ.codePointAt(0))));
                    linkedHashMap3.put(Long.valueOf(j2), C1770150w3W.LIZIZ(j2, "LLL", locale));
                }
                if (length > 0) {
                    map.put(TextStyle.FULL_STANDALONE, linkedHashMap);
                    map.put(TextStyle.NARROW_STANDALONE, linkedHashMap2);
                    map.put(TextStyle.SHORT_STANDALONE, linkedHashMap3);
                    map.put(TextStyle.FULL, linkedHashMap);
                    map.put(TextStyle.NARROW, linkedHashMap2);
                    map.put(TextStyle.SHORT, linkedHashMap3);
                }
                c183m = new C183M(map);
            } else if (interfaceC2375211Hrg == ChronoField.DAY_OF_WEEK) {
                int length2 = DateFormatSymbols.getInstance(locale).getWeekdays().length;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                if (locale != Locale.SIMPLIFIED_CHINESE && locale != Locale.TRADITIONAL_CHINESE) {
                    z = false;
                } else {
                    z = true;
                }
                for (long j3 = 1; j3 <= length2; j3++) {
                    String strLIZ = C1770150w3W.LIZ(j3, "cccc", locale);
                    linkedHashMap4.put(Long.valueOf(j3), strLIZ);
                    Long lValueOf2 = Long.valueOf(j3);
                    if (z) {
                        int iCodePointBefore = strLIZ.codePointBefore(strLIZ.length());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.appendCodePoint(iCodePointBefore);
                        strSubstring = StringBuilderCache.release(sb);
                    } else {
                        strSubstring = strLIZ.substring(0, Character.charCount(strLIZ.codePointAt(0)));
                    }
                    linkedHashMap5.put(lValueOf2, strSubstring);
                    linkedHashMap6.put(Long.valueOf(j3), C1770150w3W.LIZ(j3, "ccc", locale));
                }
                if (length2 > 0) {
                    map.put(TextStyle.FULL_STANDALONE, linkedHashMap4);
                    map.put(TextStyle.NARROW_STANDALONE, linkedHashMap5);
                    map.put(TextStyle.SHORT_STANDALONE, linkedHashMap6);
                    map.put(TextStyle.FULL, linkedHashMap4);
                    map.put(TextStyle.NARROW, linkedHashMap5);
                    map.put(TextStyle.SHORT, linkedHashMap6);
                }
                c183m = new C183M(map);
            } else if (interfaceC2375211Hrg == ChronoField.AMPM_OF_DAY) {
                DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
                HashMap map4 = new HashMap();
                HashMap map5 = new HashMap();
                String[] amPmStrings = dateFormatSymbols2.getAmPmStrings();
                for (int i2 = 0; i2 < amPmStrings.length; i2++) {
                    if (!amPmStrings[i2].isEmpty()) {
                        long j4 = i2;
                        map4.put(Long.valueOf(j4), amPmStrings[i2]);
                        Long lValueOf3 = Long.valueOf(j4);
                        String str2 = amPmStrings[i2];
                        map5.put(lValueOf3, str2.substring(0, Character.charCount(str2.codePointAt(0))));
                    }
                }
                if (!map4.isEmpty()) {
                    map.put(TextStyle.FULL, map4);
                    map.put(TextStyle.SHORT, map4);
                    map.put(TextStyle.NARROW, map5);
                }
                c183m = new C183M(map);
            } else {
                c183m = "";
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
            concurrentHashMap.putIfAbsent(simpleImmutableEntry, c183m);
            return concurrentHashMap.get(simpleImmutableEntry);
        }
        return obj;
    }

    public Iterator<Map.Entry<String, Long>> LJ(InterfaceC2375211Hrg interfaceC2375211Hrg, TextStyle textStyle, Locale locale) {
        Object objLIZ = LIZ(interfaceC2375211Hrg, locale);
        if (objLIZ instanceof C183M) {
            return ((C183M) objLIZ).LIZIZ(textStyle);
        }
        return null;
    }

    public Iterator<Map.Entry<String, Long>> LIZLLL(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2375211Hrg interfaceC2375211Hrg, TextStyle textStyle, Locale locale) {
        if (interfaceC2375281Hrn != IsoChronology.INSTANCE && (interfaceC2375211Hrg instanceof ChronoField)) {
            return null;
        }
        return LJ(interfaceC2375211Hrg, textStyle, locale);
    }

    public String LIZJ(InterfaceC2375211Hrg interfaceC2375211Hrg, long j, TextStyle textStyle, Locale locale) {
        Object objLIZ = LIZ(interfaceC2375211Hrg, locale);
        if (objLIZ instanceof C183M) {
            return ((C183M) objLIZ).LIZ(j, textStyle);
        }
        return null;
    }

    public String LIZIZ(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2375211Hrg interfaceC2375211Hrg, long j, TextStyle textStyle, Locale locale) {
        if (interfaceC2375281Hrn != IsoChronology.INSTANCE && (interfaceC2375211Hrg instanceof ChronoField)) {
            return null;
        }
        return LIZJ(interfaceC2375211Hrg, j, textStyle, locale);
    }
}
