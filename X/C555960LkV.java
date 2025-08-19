package X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555960LkV {
    public static Bitmap LIZ(Bitmap[] bitmapArr, int i) {
        Intrinsics.checkNotNullParameter(bitmapArr, "bitmapArr");
        int length = bitmapArr.length;
        if (length < 1) {
            return null;
        }
        int iDp2px = UnitUtils.dp2px(1.0d);
        int i2 = 2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((i * length) - (((length - 1) * 2) * iDp2px)) + UnitUtils.dp2px(2.0d), i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        int length2 = bitmapArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length2) {
            Bitmap bitmap = bitmapArr[i3];
            int i5 = i4 + 1;
            if (bitmap != null) {
                if (i4 == 0) {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                } else {
                    Canvas canvas2 = new Canvas(bitmap);
                    Paint paint2 = new Paint();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                    float f = i;
                    float f2 = f / i2;
                    canvas2.drawCircle(f2, f2, f2, paint2);
                    paint2.reset();
                    paint2.setAntiAlias(true);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    canvas2.drawCircle(1 - f2, f2, UnitUtils.dp2px(2.0d) + f2, paint2);
                    canvas.drawBitmap(bitmap, (f - iDp2px) * i4, 0.0f, paint);
                }
            }
            i3++;
            i4 = i5;
            i2 = 2;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
