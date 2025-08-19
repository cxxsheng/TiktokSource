package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209400hT5 {
    public static String LIZ(C1209540hTJ insertTag) {
        C970040bF1 c970040bF1LIZIZ;
        String strLJFF;
        C1209150hSg c1209150hSgLIZ;
        Intrinsics.checkNotNullParameter(insertTag, "insertTag");
        C1209390hT4 c1209390hT4 = insertTag.f;
        String str = "";
        if (c1209390hT4 != null && (c970040bF1LIZIZ = c1209390hT4.LIZIZ()) != null) {
            String strLIZLLL = c970040bF1LIZIZ.LIZLLL();
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                C1205890hNQ c1205890hNQ = insertTag.d;
                if (c1205890hNQ != null && (c1209150hSgLIZ = c1205890hNQ.LIZ()) != null) {
                    strLJFF = c1209150hSgLIZ.LJFF();
                } else {
                    strLJFF = null;
                }
                if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
                    Locale locale = Locale.getDefault();
                    String strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1104b8);
                    if (strLJIIIIZZ != null) {
                        str = strLJIIIIZZ;
                    }
                    String str2 = String.format(locale, str, Arrays.copyOf(new Object[]{strLJFF, c970040bF1LIZIZ.LIZLLL()}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    return str2;
                }
                if (StringExtKt.isNotNullOrEmpty(c970040bF1LIZIZ.LIZIZ())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c970040bF1LIZIZ.LIZIZ());
                    sb.append(' ');
                    sb.append(c970040bF1LIZIZ.LIZLLL());
                    return StringBuilderCache.release(sb);
                }
                return c970040bF1LIZIZ.LIZLLL();
            }
            C1200500hEj.LJIIIIZZ("DecisionTitleDataHandler", "formatTitle, title.text is null or empty!");
            return "";
        }
        C1200500hEj.LJIIIIZZ("DecisionTitleDataHandler", "formatTitle, highLightTitleInfo is null!");
        return "";
    }
}
