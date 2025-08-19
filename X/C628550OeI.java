package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraSettings;

/* renamed from: X.0OeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628550OeI {
    public static C628550OeI LIZJ;
    public final ThreadLocal<C629330OfY>[] LIZ = new ThreadLocal[2];
    public final Object LIZIZ = new Object();

    public static synchronized C628550OeI LIZIZ() {
        if (LIZJ == null) {
            LIZJ = new C628550OeI();
        }
        return LIZJ;
    }

    public final C629330OfY LIZJ(int i) {
        C629330OfY c629330OfY = null;
        if (i < 0 || i >= 2) {
            return null;
        }
        synchronized (this.LIZIZ) {
            ThreadLocal<C629330OfY> threadLocal = this.LIZ[i];
            if (threadLocal != null) {
                C629330OfY c629330OfY2 = threadLocal.get();
                this.LIZ[i].set(null);
                c629330OfY = c629330OfY2;
            }
        }
        return c629330OfY;
    }

    public static int LIZ(C1767280vyt c1767280vyt, TECameraSettings tECameraSettings) {
        if (LIZIZ().LIZJ(0) != null) {
            try {
                ALogger.i("PrivacyCertManager", "TECameraCapture.connect with Cert");
                return c1767280vyt.LIZJ(tECameraSettings, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.vid.uti.pri10", "camcon9wcer", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("PrivacyCertManager", "cameraConnectWithCert failed", e);
                return -1128616532;
            }
        }
        return c1767280vyt.LIZJ(tECameraSettings, null);
    }

    public final void LIZLLL(int i, C629330OfY c629330OfY) {
        if (i >= 0 && i < 2) {
            synchronized (this.LIZIZ) {
                ThreadLocal<C629330OfY> threadLocal = this.LIZ[i];
                if (threadLocal != null && threadLocal.get() != null) {
                    ALogger.e("PrivacyCertManager", "save cert while it's not emptied before.", new Throwable());
                }
                ThreadLocal<C629330OfY>[] threadLocalArr = this.LIZ;
                if (threadLocalArr[i] == null) {
                    threadLocalArr[i] = new ThreadLocal<>();
                }
                this.LIZ[i].set(c629330OfY);
            }
        }
    }
}
