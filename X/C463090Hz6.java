package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Hz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463090Hz6 {
    public static Bitmap LIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Paint paint = new Paint(1);
        if (text.length() > 6) {
            String strSubstring = text.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            text = Intrinsics.stringPlus(strSubstring, "...");
        }
        float fDip2Px = UIUtils.dip2Px(C463110Hz8.LIZIZ(), 10.0f - (text.length() / 6));
        float fDip2Px2 = UIUtils.dip2Px(C463110Hz8.LIZIZ(), 5.0f - (text.length() / 6));
        if (text.length() == 1) {
            fDip2Px = UIUtils.dip2Px(C463110Hz8.LIZIZ(), 12.0f);
            fDip2Px2 = UIUtils.dip2Px(C463110Hz8.LIZIZ(), 6.0f);
        }
        paint.setTextSize(fDip2Px);
        paint.setColor(-1);
        float fMeasureText = paint.measureText(text);
        float f = paint.getFontMetrics().descent - paint.getFontMetrics().ascent;
        Paint paint2 = new Paint(1);
        paint2.setColor(-65536);
        float f2 = 2;
        int i = (int) (fMeasureText + (fDip2Px2 * f2));
        int i2 = (int) (f + fDip2Px2);
        Bitmap bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        if (text.length() == 1) {
            canvas.drawCircle(i / 2.0f, i2 / 2.0f, RangesKt___RangesKt.coerceAtMost(i, i2) / 2.0f, paint2);
        } else {
            float f3 = i;
            float f4 = i2;
            RectF rectF = new RectF(0.0f, 0.0f, f3, f4);
            float f5 = f4 / 2.0f;
            canvas.drawRoundRect(rectF, f5, f5, paint2);
        }
        canvas.drawText(text, fDip2Px2, (i2 / 2) - ((paint.getFontMetrics().descent + paint.getFontMetrics().ascent) / f2), paint);
        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
        return bitmap;
    }
}
