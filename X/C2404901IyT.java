package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1IyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2404901IyT {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("aliceblue", "#f0f8ff"), TuplesKt.to("antiquewhite", "#faebd7"), TuplesKt.to("aqua", "#00ffff"), TuplesKt.to("aquamarine", "#7fffd4"), TuplesKt.to("azure", "#f0ffff"), TuplesKt.to("beige", "#f5f5dc"), TuplesKt.to("bisque", "#ffe4c4"), TuplesKt.to("black", "#000000"), TuplesKt.to("blanchedalmond", "#ffebcd"), TuplesKt.to("blue", "#0000ff"), TuplesKt.to("blueviolet", "#8a2be2"), TuplesKt.to("brown", "#a52a2a"), TuplesKt.to("burlywood", "#deb887"), TuplesKt.to("cadetblue", "#5f9ea0"), TuplesKt.to("chartreuse", "#7fff00"), TuplesKt.to("chocolate", "#d2691e"), TuplesKt.to("coral", "#ff7f50"), TuplesKt.to("cornflowerblue", "#6495ed"), TuplesKt.to("cornsilk", "#fff8dc"), TuplesKt.to("crimson", "#dc143c"), TuplesKt.to("cyan", "#00ffff"), TuplesKt.to("darkblue", "#00008b"), TuplesKt.to("darkcyan", "#008b8b"), TuplesKt.to("darkgoldenrod", "#b8860b"), TuplesKt.to("darkgray", "#a9a9a9"), TuplesKt.to("darkgreen", "#006400"), TuplesKt.to("darkgrey", "#a9a9a9"), TuplesKt.to("darkkhaki", "#bdb76b"), TuplesKt.to("darkmagenta", "#8b008b"), TuplesKt.to("darkolivegreen", "#556b2f"), TuplesKt.to("darkorange", "#ff8c00"), TuplesKt.to("darkorchid", "#9932cc"), TuplesKt.to("darkred", "#8b0000"), TuplesKt.to("darksalmon", "#e9967a"), TuplesKt.to("darkseagreen", "#8fbc8f"), TuplesKt.to("darkslateblue", "#483d8b"), TuplesKt.to("darkslategray", "#2f4f4f"), TuplesKt.to("darkslategrey", "#2f4f4f"), TuplesKt.to("darkturquoise", "#00ced1"), TuplesKt.to("darkviolet", "#9400d3"), TuplesKt.to("deeppink", "#ff1493"), TuplesKt.to("deepskyblue", "#00bfff"), TuplesKt.to("dimgray", "#696969"), TuplesKt.to("dimgrey", "#696969"), TuplesKt.to("dodgerblue", "#1e90ff"), TuplesKt.to("firebrick", "#b22222"), TuplesKt.to("floralwhite", "#fffaf0"), TuplesKt.to("forestgreen", "#228b22"), TuplesKt.to("fuchsia", "#ff00ff"), TuplesKt.to("gainsboro", "#dcdcdc"), TuplesKt.to("ghostwhite", "#f8f8ff"), TuplesKt.to("gold", "#ffd700"), TuplesKt.to("goldenrod", "#daa520"), TuplesKt.to("gray", "#808080"), TuplesKt.to("green", "#008000"), TuplesKt.to("greenyellow", "#adff2f"), TuplesKt.to("grey", "#808080"), TuplesKt.to("honeydew", "#f0fff0"), TuplesKt.to("hotpink", "#ff69b4"), TuplesKt.to("indianred", "#cd5c5c"), TuplesKt.to("indigo", "#4b0082"), TuplesKt.to("ivory", "#fffff0"), TuplesKt.to("khaki", "#f0e68c"), TuplesKt.to("lavender", "#e6e6fa"), TuplesKt.to("lavenderblush", "#fff0f5"), TuplesKt.to("lawngreen", "#7cfc00"), TuplesKt.to("lemonchiffon", "#fffacd"), TuplesKt.to("lightblue", "#add8e6"), TuplesKt.to("lightcoral", "#f08080"), TuplesKt.to("lightcyan", "#e0ffff"), TuplesKt.to("lightgoldenrodyellow", "#fafad2"), TuplesKt.to("lightgray", "#d3d3d3"), TuplesKt.to("lightgreen", "#90ee90"), TuplesKt.to("lightgrey", "#d3d3d3"), TuplesKt.to("lightpink", "#ffb6c1"), TuplesKt.to("lightsalmon", "#ffa07a"), TuplesKt.to("lightseagreen", "#20b2aa"), TuplesKt.to("lightskyblue", "#87cefa"), TuplesKt.to("lightslategray", "#778899"), TuplesKt.to("lightslategrey", "#778899"), TuplesKt.to("lightsteelblue", "#b0c4de"), TuplesKt.to("lightyellow", "#ffffe0"), TuplesKt.to("lime", "#00ff00"), TuplesKt.to("limegreen", "#32cd32"), TuplesKt.to("linen", "#faf0e6"), TuplesKt.to("magenta", "#ff00ff"), TuplesKt.to("maroon", "#800000"), TuplesKt.to("mediumaquamarine", "#66cdaa"), TuplesKt.to("mediumblue", "#0000cd"), TuplesKt.to("mediumorchid", "#ba55d3"), TuplesKt.to("mediumpurple", "#9370db"), TuplesKt.to("mediumseagreen", "#3cb371"), TuplesKt.to("mediumslateblue", "#7b68ee"), TuplesKt.to("mediumspringgreen", "#00fa9a"), TuplesKt.to("mediumturquoise", "#48d1cc"), TuplesKt.to("mediumvioletred", "#c71585"), TuplesKt.to("midnightblue", "#191970"), TuplesKt.to("mintcream", "#f5fffa"), TuplesKt.to("mistyrose", "#ffe4e1"), TuplesKt.to("moccasin", "#ffe4b5"), TuplesKt.to("navajowhite", "#ffdead"), TuplesKt.to("navy", "#000080"), TuplesKt.to("oldlace", "#fdf5e6"), TuplesKt.to("olive", "#808000"), TuplesKt.to("olivedrab", "#6b8e23"), TuplesKt.to("orange", "#ffa500"), TuplesKt.to("orangered", "#ff4500"), TuplesKt.to("orchid", "#da70d6"), TuplesKt.to("palegoldenrod", "#eee8aa"), TuplesKt.to("palegreen", "#98fb98"), TuplesKt.to("paleturquoise", "#afeeee"), TuplesKt.to("palevioletred", "#db7093"), TuplesKt.to("papayawhip", "#ffefd5"), TuplesKt.to("peachpuff", "#ffdab9"), TuplesKt.to("peru", "#cd853f"), TuplesKt.to("pink", "#ffc0cb"), TuplesKt.to("plum", "#dda0dd"), TuplesKt.to("powderblue", "#b0e0e6"), TuplesKt.to("purple", "#800080"), TuplesKt.to("red", "#ff0000"), TuplesKt.to("rosybrown", "#bc8f8f"), TuplesKt.to("royalblue", "#4169e1"), TuplesKt.to("saddlebrown", "#8b4513"), TuplesKt.to("salmon", "#fa8072"), TuplesKt.to("sandybrown", "#f4a460"), TuplesKt.to("seagreen", "#2e8b57"), TuplesKt.to("seashell", "#fff5ee"), TuplesKt.to("sienna", "#a0522d"), TuplesKt.to("silver", "#c0c0c0"), TuplesKt.to("skyblue", "#87ceeb"), TuplesKt.to("slateblue", "#6a5acd"), TuplesKt.to("slategray", "#708090"), TuplesKt.to("slategrey", "#708090"), TuplesKt.to("snow", "#fffafa"), TuplesKt.to("springgreen", "#00ff7f"), TuplesKt.to("steelblue", "#4682b4"), TuplesKt.to("tan", "#d2b48c"), TuplesKt.to("teal", "#008080"), TuplesKt.to("thistle", "#d8bfd8"), TuplesKt.to("tomato", "#ff6347"), TuplesKt.to("turquoise", "#40e0d0"), TuplesKt.to("violet", "#ee82ee"), TuplesKt.to("wheat", "#f5deb3"), TuplesKt.to("white", "#ffffff"), TuplesKt.to("whitesmoke", "#f5f5f5"), TuplesKt.to("yellow", "#ffff00"), TuplesKt.to("yellowgreen", "#9acd32"));

    public static boolean LIZIZ(String color) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(color, "color");
        if (LIZ.get(color) != null) {
            return true;
        }
        if (color.charAt(0) == '#') {
            try {
                String strSubstring = color.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                CharsKt.checkRadix(16);
                Long.parseLong(strSubstring, 16);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.css.CssColorParser", "isCssColor", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        String strSubstring2 = color.substring(0, 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (Intrinsics.areEqual(strSubstring2, "rgb")) {
            return true;
        }
        return false;
    }

    public static String LIZ(String value, C1250330iX6 c1250330iX6) {
        String strPadStart;
        String strPadStart2;
        String strPadStart3;
        String strPadStart4;
        Intrinsics.checkNotNullParameter(value, "value");
        String str = LIZ.get(value);
        if (str != null) {
            return str;
        }
        Character orNull = StringsKt___StringsKt.getOrNull(value, 0);
        if (orNull != null && orNull.charValue() == '#') {
            return value;
        }
        if (c1250330iX6 == null) {
            c1250330iX6 = FuncStringParser.LIZIZ(value);
        }
        String strPadStart5 = null;
        if (Intrinsics.areEqual(c1250330iX6.LIZ, "rgba") && c1250330iX6.LIZIZ.size() == 4) {
            List<String> list = c1250330iX6.LIZIZ;
            Long lLIZIZ = C0IOD.LIZIZ(10, list.get(0));
            if (lLIZIZ != null) {
                long jLongValue = lLIZIZ.longValue();
                CharsKt.checkRadix(16);
                String string = Long.toString(jLongValue, 16);
                Intrinsics.checkNotNullExpressionValue(string, "java.lang.Long.toString(this, checkRadix(radix))");
                strPadStart3 = StringsKt__StringsKt.padStart(string, 2, '0');
            } else {
                strPadStart3 = null;
            }
            Long lLIZIZ2 = C0IOD.LIZIZ(10, list.get(1));
            if (lLIZIZ2 != null) {
                long jLongValue2 = lLIZIZ2.longValue();
                CharsKt.checkRadix(16);
                String string2 = Long.toString(jLongValue2, 16);
                Intrinsics.checkNotNullExpressionValue(string2, "java.lang.Long.toString(this, checkRadix(radix))");
                strPadStart4 = StringsKt__StringsKt.padStart(string2, 2, '0');
            } else {
                strPadStart4 = null;
            }
            Long lLIZIZ3 = C0IOD.LIZIZ(10, list.get(2));
            if (lLIZIZ3 != null) {
                long jLongValue3 = lLIZIZ3.longValue();
                CharsKt.checkRadix(16);
                String string3 = Long.toString(jLongValue3, 16);
                Intrinsics.checkNotNullExpressionValue(string3, "java.lang.Long.toString(this, checkRadix(radix))");
                strPadStart5 = StringsKt__StringsKt.padStart(string3, 2, '0');
            }
            Double dLIZ = C0IOD.LIZ(list.get(3));
            if (dLIZ == null) {
                dLIZ = Double.valueOf(1.0d);
            }
            int iDoubleValue = (int) (dLIZ.doubleValue() * 255);
            CharsKt.checkRadix(16);
            String string4 = Integer.toString(iDoubleValue, 16);
            Intrinsics.checkNotNullExpressionValue(string4, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            String strPadStart6 = StringsKt__StringsKt.padStart(string4, 2, '0');
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(strPadStart3);
            sb.append(strPadStart4);
            sb.append(strPadStart5);
            sb.append(strPadStart6);
            return StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(c1250330iX6.LIZ, "rgb")) {
            List<String> list2 = c1250330iX6.LIZIZ;
            Long lLIZIZ4 = C0IOD.LIZIZ(10, list2.get(0));
            if (lLIZIZ4 != null) {
                long jLongValue4 = lLIZIZ4.longValue();
                CharsKt.checkRadix(16);
                String string5 = Long.toString(jLongValue4, 16);
                Intrinsics.checkNotNullExpressionValue(string5, "java.lang.Long.toString(this, checkRadix(radix))");
                strPadStart = StringsKt__StringsKt.padStart(string5, 2, '0');
            } else {
                strPadStart = null;
            }
            Long lLIZIZ5 = C0IOD.LIZIZ(10, list2.get(1));
            if (lLIZIZ5 != null) {
                long jLongValue5 = lLIZIZ5.longValue();
                CharsKt.checkRadix(16);
                String string6 = Long.toString(jLongValue5, 16);
                Intrinsics.checkNotNullExpressionValue(string6, "java.lang.Long.toString(this, checkRadix(radix))");
                strPadStart2 = StringsKt__StringsKt.padStart(string6, 2, '0');
            } else {
                strPadStart2 = null;
            }
            Long lLIZIZ6 = C0IOD.LIZIZ(10, list2.get(2));
            if (lLIZIZ6 != null) {
                long jLongValue6 = lLIZIZ6.longValue();
                CharsKt.checkRadix(16);
                String string7 = Long.toString(jLongValue6, 16);
                Intrinsics.checkNotNullExpressionValue(string7, "java.lang.Long.toString(this, checkRadix(radix))");
                strPadStart5 = StringsKt__StringsKt.padStart(string7, 2, '0');
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(strPadStart);
            sb2.append(strPadStart2);
            sb2.append(strPadStart5);
            return StringBuilderCache.release(sb2);
        }
        return value;
    }
}
