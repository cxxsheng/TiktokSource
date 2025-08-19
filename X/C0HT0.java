package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0HT0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HT0 {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final Lock LIZJ = new ReentrantLock();

    public static boolean LIZ() {
        Lock lock;
        try {
            try {
                lock = LIZJ;
                ((ReentrantLock) lock).lock();
                if (!LIZIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("ttcrypto");
                    LIZIZ = true;
                }
                if (!LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("ttboringssl");
                    LIZ = true;
                }
            } catch (Error e) {
                CatcherTrace.reportThrowable(e, "c.b.boringssl.so.BoringsslLoaderWrapper", "loadBoringssl", "java/lang/Error", ProfileManager.VERSION);
                lock = LIZJ;
            }
            ((ReentrantLock) lock).unlock();
            if (LIZ && LIZIZ) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            ((ReentrantLock) LIZJ).unlock();
            throw th;
        }
    }
}
