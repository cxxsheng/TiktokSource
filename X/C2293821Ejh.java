package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ejh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2293821Ejh {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(Bitmap bitmap, float f) {
        boolean z;
        if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.setScale(0.5f, 0.5f);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Paint paint = new Paint(3);
            Canvas canvas = new Canvas();
            paint.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_ATOP));
            canvas.scale(0.5f, 0.5f);
            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, 0.0f, paint);
            Bitmap bitmapLIZIZ = LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, f);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapLIZIZ, width, height, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            if (!bitmapLIZIZ.isRecycled()) {
                bitmapLIZIZ.recycle();
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.uti.BitmapBlurUtils", "fastBlur", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C1771850w6G.LJFF(e);
            return bitmap;
        }
    }

    public static Bitmap LIZIZ(Bitmap src, float f) {
        Intrinsics.checkNotNullParameter(src, "src");
        Bitmap bitmapCopy = src.copy(src.getConfig(), true);
        RenderScript renderScriptCreate = null;
        try {
            try {
                renderScriptCreate = RenderScript.create(CukaieManifest.LIZ());
                renderScriptCreate.setMessageHandler(new RenderScript.RSMessageHandler());
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCopy, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.setRadius(f);
                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                allocationCreateTyped.copyTo(bitmapCopy);
                renderScriptCreate.destroy();
                Intrinsics.checkNotNull(bitmapCopy);
                return bitmapCopy;
            } catch (ExceptionInInitializerError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.uti.BitmapBlurUtils", "renderScriptBlur", "java/lang/ExceptionInInitializerError", ProfileManager.VERSION);
                if (renderScriptCreate != null) {
                    renderScriptCreate.destroy();
                }
                return src;
            }
        } catch (Throwable th) {
            if (renderScriptCreate != null) {
                renderScriptCreate.destroy();
            }
            throw th;
        }
    }
}
