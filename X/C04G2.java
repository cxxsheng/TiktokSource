package X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04G2, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04G2 {
    public static Bitmap LIZ(int i, int i2, Bitmap bitmap) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(i / width, i2 / height);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, Math.round(width * fMax), Math.round(height * fMax), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0, 0, i, i2);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        float fDp2px = UnitUtils.dp2px(12.0d);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, tileMode, tileMode));
        Path path = new Path();
        path.lineTo(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() - fDp2px, 0.0f);
        float f = 2 * fDp2px;
        path.arcTo(new RectF(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() - f, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), f), 270.0f, 90.0f);
        path.lineTo(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
        path.lineTo(0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
        path.lineTo(0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() - fDp2px);
        path.arcTo(new RectF(0.0f, 0.0f, f, f), 180.0f, 90.0f);
        path.close();
        canvas.drawPath(path, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
    }
}
