package X;

import androidx.core.view.ViewCompat;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0PLE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLE {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String rgbAColor) {
        boolean z;
        Intrinsics.checkNotNullParameter(rgbAColor, "rgbAColor");
        if (rgbAColor.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            GameCPLogger.LJ("ColorUtils", "rgbAColor is empty");
            return "";
        }
        boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(rgbAColor, "#", false, 2, null);
        if ((!zStartsWith$default || rgbAColor.length() > 7) && rgbAColor.length() > 6) {
            int length = rgbAColor.length();
            int i = (zStartsWith$default ? 1 : 0) + 8;
            if (length != i) {
                GameCPLogger.LJ("ColorUtils", "rgbAColor format error");
                return rgbAColor;
            }
            int i2 = (zStartsWith$default ? 1 : 0) + 2;
            String strSubstring = rgbAColor.substring(zStartsWith$default ? 1 : 0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i3 = (zStartsWith$default ? 1 : 0) + 4;
            String strSubstring2 = rgbAColor.substring(i2, i3);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int i4 = (zStartsWith$default ? 1 : 0) + 6;
            String strSubstring3 = rgbAColor.substring(i3, i4);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String strSubstring4 = rgbAColor.substring(i4, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(strSubstring4);
            sb.append(strSubstring);
            sb.append(strSubstring2);
            sb.append(strSubstring3);
            return StringBuilderCache.release(sb);
        }
        return rgbAColor;
    }

    public static int LIZ(float f, int i) {
        return (Math.min(255, Math.max(0, (int) (f * 255))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK);
    }
}
