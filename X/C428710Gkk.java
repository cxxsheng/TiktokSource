package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;

/* renamed from: X.0Gkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428710Gkk {
    public static boolean LIZ(Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        boolean z = false;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
            } finally {
                th = th;
                if (bufferedOutputStream == null) {
                }
                try {
                    bufferedOutputStream.close();
                    throw th;
                } finally {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        } catch (Exception e) {
            e = e;
        }
        if (bitmap.isRecycled()) {
            return false;
        }
        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        try {
            bitmap.compress(compressFormat, 70, bufferedOutputStream);
            bufferedOutputStream.flush();
            try {
                bufferedOutputStream.close();
            } catch (Throwable th) {
            }
            z = true;
        } catch (Exception e2) {
            e = e2;
            bufferedOutputStream2 = bufferedOutputStream;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                    return false;
                } catch (Throwable th2) {
                    return false;
                }
            }
            return z;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream.close();
            throw th;
        }
        return z;
    }
}
