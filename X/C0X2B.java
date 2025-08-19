package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2B, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X2B {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(float f, float f2) {
        float f3 = 1000000;
        int iRound = Math.round(f * f3);
        int iRound2 = Math.round(f2 * f3);
        if (iRound > iRound2) {
            return 1;
        }
        if (iRound < iRound2) {
            return -1;
        }
        return 0;
    }

    @JvmStatic
    public static final int LIZIZ(Context context, float f) {
        if (context != null && LIZ(0.0f, f) != 0) {
            return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }

    @JvmStatic
    public static final Rect LJ(float f, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.setTextSize(f);
        paint.getTextBounds(text, 0, text.length(), rect);
        paint.reset();
        return rect;
    }

    @JvmStatic
    public static final Bitmap LIZJ(int i, int i2, Drawable drawable) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        try {
            if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && bitmap.getHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.postScale((i * 1.0f) / bitmap.getWidth(), (i2 * 1.0f) / bitmap.getHeight());
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.see.Utils", "dra1tbit", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final Bitmap LIZLLL(Context context, int i, int i2, int i3) throws Resources.NotFoundException {
        if (context == null || i <= 0 || i2 <= 0 || i3 == 0) {
            return null;
        }
        Drawable drawable = context.getResources().getDrawable(i3, null);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return LIZJ(i, i2, drawable);
    }
}
