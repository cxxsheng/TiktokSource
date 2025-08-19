package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2213208f1 {
    public static void LIZ(Canvas canvas, float f, float f2, Paint paint, float f3, int i, String str) {
        if (canvas != null && paint != null && str != null) {
            float textSize = paint.getTextSize();
            paint.setTextSize(f3);
            float f4 = i;
            if (paint.measureText(str) > f4) {
                int iBreakText = paint.breakText(str, true, f4 - paint.measureText("..."), null);
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = str.substring(0, iBreakText);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                str = StringBuilderCache.release(sb);
            }
            canvas.drawText(str, f, f2, paint);
            paint.setTextSize(textSize);
        }
    }
}
