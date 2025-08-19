package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C707702im {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Bitmap bitmap, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecs13", "sabitasfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ut.ecs13", "sabitasfi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static Bitmap LIZ(int i, Bitmap bitmap) {
        int i2;
        if (i <= 0) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > i && height > i) {
            int iMax = (Math.max(width, height) * i) / Math.min(width, height);
            if (width > height) {
                i2 = iMax;
            } else {
                i2 = i;
            }
            if (width > height) {
                iMax = i;
            }
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i2, iMax, true);
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (i2 - i) / 2, (iMax - i) / 2, i, i);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecs13", "cesqsca1bit", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ut.ecs13", "cesqsca1bit", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return bitmap;
    }
}
