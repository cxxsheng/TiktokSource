package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1280090jJ6 implements Cloneable {
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C1280090jJ6 clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            if (objClone instanceof C1280090jJ6) {
                return (C1280090jJ6) objClone;
            }
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.tasco.mon.TascoMonitorManager$Config", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return new C1280090jJ6();
    }
}
