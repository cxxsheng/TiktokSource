package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationPropCoverExportWidth;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04G6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04G6 {
    public static final Bitmap LIZ(Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            float f = width;
            float f2 = height;
            if (f / f2 < 0.75f) {
                float f3 = f / 0.75f;
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, (int) ((f2 - f3) / 2), width, (int) f3);
            } else {
                float f4 = f2 * 0.75f;
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, (int) ((f - f4) / 2), 0, (int) f4, height);
            }
            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, ((Number) AICreationPropCoverExportWidth.LIZIZ.getValue()).intValue(), ((Number) AICreationPropCoverExportWidth.LIZJ.getValue()).intValue(), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        }
        return null;
    }

    public static final Bitmap LIZIZ(Bitmap bitmap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        if (width < height) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, (height - width) / 2, width, width);
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, (width - height) / 2, 0, height, height);
        }
        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 250, 250, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmap) && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
        float f = 250 * 0.155f;
        int width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() + 20;
        int height2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + 20;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        Paint paint = new Paint(1);
        paint.setColor(0);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawRect(0.0f, 0.0f, width2, height2, paint);
        float f2 = 10;
        RectF rectF = new RectF(f2, f2, width2 - 10, height2 - 10);
        Path path = new Path();
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(path);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (Rect) null, rectF, paint);
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
    }
}
