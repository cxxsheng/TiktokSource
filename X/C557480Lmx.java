package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lmx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557480Lmx {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZIZ(Bitmap bitmap, Bitmap bitmap2) {
        Paint paint = new Paint(2);
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
        Canvas canvas = new Canvas(bitmapCopy);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        int i = (height - ((int) ((height2 / width2) * width))) / 2;
        canvas.drawBitmap(bitmap2, new Rect(0, 0, width2, height2), new Rect(0, i, width, height - i), paint);
        return bitmapCopy;
    }

    public static Bitmap LIZ(Bitmap bitmap, Bitmap bitmap2) {
        Paint paint = new Paint(2);
        Paint paint2 = new Paint();
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2.getWidth(), bitmap2.getHeight(), bitmap2.getConfig());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Rect rect = new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        canvas.drawRect(rect, paint2);
        if (bitmap.getHeight() < bitmap2.getHeight()) {
            int height = (bitmap2.getHeight() - ((int) ((bitmap.getHeight() / bitmap.getWidth()) * bitmap2.getWidth()))) / 2;
            canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, height, bitmap2.getWidth(), bitmap2.getHeight() - height), paint);
        }
        canvas.drawBitmap(bitmap2, rect, rect, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
