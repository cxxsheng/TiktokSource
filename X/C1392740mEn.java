package X;

import Y.AObjectS339S0100000_52;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0mEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392740mEn {
    public Bitmap LIZ;

    public final boolean LIZIZ(String str) throws Throwable {
        FileOutputStream fileOutputStream;
        Bitmap bitmap;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (FileNotFoundException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream = fileOutputStream2;
            if (fileOutputStream != null) {
            }
            bitmap = this.LIZ;
            if (bitmap == null && !bitmap.isRecycled()) {
                bitmap.recycle();
                throw th;
            }
            throw th;
        }
        try {
            this.LIZ.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wat.wat4", "sa", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            Bitmap bitmap2 = this.LIZ;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
                return true;
            }
            return true;
        } catch (FileNotFoundException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat.wat4", "sa", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.wat.wat4", "sa", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
            Bitmap bitmap3 = this.LIZ;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                bitmap3.recycle();
                return false;
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            try {
                fileOutputStream.close();
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.wat.wat4", "sa", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            bitmap = this.LIZ;
            if (bitmap == null) {
                throw th;
            }
            throw th;
        }
    }

    public final void LIZ(String str, Bitmap bitmap, boolean z) {
        float width;
        Resources resources = C2317371Fga.LIZ.getResources();
        Bitmap bitmap2 = (Bitmap) AwemePaasTargetUtilsKt.call(new AObjectS339S0100000_52(bitmap, 6));
        if (TextUtils.isEmpty(str)) {
            this.LIZ = bitmap2;
            return;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061150));
        textPaint.setTextSize(30.0f);
        float fLIZ = C04AB.LIZ(C2317371Fga.LIZ, 1.0f);
        textPaint.setShadowLayer(2.0f * fLIZ, 0.0f, fLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060967));
        int iMax = Math.max(bitmap2.getWidth(), (int) (textPaint.measureText(str) + 5.0f)) + 15;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMax, bitmap2.getHeight() + 44 + 2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (z) {
            width = 4.0f;
        } else {
            width = iMax - bitmap2.getWidth();
        }
        canvas.drawBitmap(bitmap2, width, 0.0f, paint);
        canvas.drawText(str, (iMax - r7) - 4, (bitmap2.getHeight() + 2) - textPaint.ascent(), textPaint);
        this.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
