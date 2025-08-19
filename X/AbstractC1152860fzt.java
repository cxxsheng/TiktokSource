package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0fzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1152860fzt<T> {
    public volatile T a;

    public abstract String LJ();

    public final T LIZ() {
        T t2;
        if (this.a != null) {
            return this.a;
        }
        synchronized (getClass()) {
            if (this.a == null) {
                try {
                    t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LJ()).newInstance();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.BaseServiceProxy", "getImpl", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!(t2 instanceof Object)) {
                    t2 = null;
                }
                this.a = t2;
            }
        }
        return this.a;
    }
}
