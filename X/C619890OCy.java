package X;

import android.graphics.Color;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619890OCy {
    public static String LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.size() != 3) {
            return "";
        }
        float f = 100;
        int iHSVToColor = Color.HSVToColor(new float[]{Float.parseFloat((String) list.get(0)), Float.parseFloat((String) list.get(1)) / f, Float.parseFloat((String) list.get(2)) / f});
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        String hexString = Integer.toHexString(iHSVToColor);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        String strSubstring = hexString.substring(2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return StringBuilderCache.release(sb);
    }
}
