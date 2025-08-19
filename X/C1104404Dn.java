package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1104404Dn {
    public static int LIZJ(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ut.BitmapUtils$Companion", "gcol", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static Bitmap LIZLLL(Bitmap bitmap, ArrayList radius, float f) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        if (radius.size() == 4 && bitmap != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint(1);
            canvas.drawARGB(0, 0, 0, 0);
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), new float[]{UnitUtils.dp2px(((Number) radius.get(0)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(0)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(2)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(2)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(3)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(3)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(1)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(1)).floatValue()) * f}, Path.Direction.CW);
            canvas.drawPath(path, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return bitmap;
    }

    public static Bitmap LIZIZ(Bitmap bitmap, String str, Float f, Float f2) {
        if (bitmap != null && str != null && f != null) {
            float f3 = 2;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (bitmap.getWidth() + (f.floatValue() * f3)), (int) (bitmap.getHeight() + (f3 * f.floatValue())), bitmap.getConfig());
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawBitmap(bitmap, f.floatValue(), f.floatValue(), (Paint) null);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(LIZJ(str));
            paint.setStrokeWidth(f.floatValue());
            paint.setStyle(Paint.Style.STROKE);
            RectF rectF = new RectF(f.floatValue(), f.floatValue(), f.floatValue() + bitmap.getWidth(), f.floatValue() + bitmap.getHeight());
            if (f2 != null && f2.floatValue() > 0.0f) {
                canvas.drawRoundRect(rectF, f2.floatValue(), f2.floatValue(), paint);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            canvas.drawRect(rectF, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return bitmap;
    }

    public static Bitmap LIZ(Drawable drawable, int i, int i2, ArrayList radius, float f) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        if (drawable == null) {
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        if (radius.size() == 4 && f > 0.0f) {
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()), new float[]{UnitUtils.dp2px(((Number) radius.get(0)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(0)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(2)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(2)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(3)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(3)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(1)).floatValue()) * f, UnitUtils.dp2px(((Number) radius.get(1)).floatValue()) * f}, Path.Direction.CW);
            canvas.clipPath(path);
        }
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
