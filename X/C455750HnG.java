package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0HnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455750HnG {
    public static byte[] LIZ(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.FontThemeUtils", "bitmapToBytes", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return byteArray;
        }
    }

    public static Bitmap LIZJ(Drawable drawable) {
        Bitmap.Config config;
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, intrinsicHeight, config);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static String LIZLLL(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr != null && bArr.length != 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                return Base64.encodeToString(messageDigest.digest(), 0);
            } catch (NoSuchAlgorithmException e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.FontThemeUtils", "encryptMD5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static Bitmap LIZIZ(Typeface typeface) {
        if (typeface != null && !TextUtils.isEmpty("azAZ01中国")) {
            Paint paint = new Paint();
            paint.setTextSize(24.0f);
            Rect rect = new Rect();
            paint.getTextBounds("azAZ01中国", 0, 8, rect);
            int i = (rect.right - rect.left) + 20;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, (rect.bottom - rect.top) + 20, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            paint.reset();
            paint.setTextScaleX(1.0f);
            paint.setTextSkewX(0.0f);
            paint.setAlpha(0);
            paint.setLetterSpacing(0.0f);
            paint.setAntiAlias(false);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(-1);
            canvas.drawPaint(paint);
            paint.setTypeface(typeface);
            paint.setTextSize(24.0f);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawText("azAZ01中国", (i - paint.measureText("azAZ01中国")) / 2.0f, (rect.bottom - rect.top) + 10, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }
}
