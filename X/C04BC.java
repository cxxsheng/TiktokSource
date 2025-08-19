package X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04BC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04BC {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(int i, Bitmap originBitmap) {
        Intrinsics.checkNotNullParameter(originBitmap, "originBitmap");
        if (originBitmap.getWidth() == 0 || originBitmap.getHeight() == 0 || i <= 0) {
            return originBitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(1);
        Matrix matrix = new Matrix();
        float f = i;
        matrix.postScale(f / originBitmap.getWidth(), f / originBitmap.getHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(originBitmap, 0, 0, originBitmap.getWidth(), originBitmap.getHeight(), matrix, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, tileMode, tileMode));
        float f2 = f * 0.5f;
        canvas.drawCircle(f2, f2, f2, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
