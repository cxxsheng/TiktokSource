package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.util.zip.ZipFile;

/* renamed from: X.0HPT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPT {
    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.uti.IoUtil", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.uti.IoUtil", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(String str) {
        try {
            C02OP.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.FileUtils"), str, 493, -1, -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.uti.jni.jav1", "calsta3met", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
