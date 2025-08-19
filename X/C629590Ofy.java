package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;

/* renamed from: X.0Ofy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629590Ofy {
    public static final void LIZ() {
        PrivacyCertManager.CertUnit certUnitPopCert = PrivacyCertManager.getInstance().popCert(1);
        if (certUnitPopCert != null) {
            try {
                C0P9S.LIZJ("LinkManager", "checkAudioCaptureCert");
                certUnitPopCert.check();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.lin.LinkManager_live_link_kmp_implKt", "chaucapcer", "java/lang/Exception", ProfileManager.VERSION);
                C0P9S.LIZIZ("LinkManager", "Method \"" + certUnitPopCert.methodName + "\" check audio cert failed. " + e);
            }
        }
    }
}
