package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14Qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20306314Qw {
    public static C20306514Qy LIZ() {
        try {
            C20306514Qy c20306514Qy = (C20306514Qy) SettingsManager.getInstance().getValueSafely("im_push_guide_popup_config_V2", C20306514Qy.class, C20306414Qx.LIZ);
            if (c20306514Qy != null) {
                if (c20306514Qy.LIZIZ() == 0) {
                    c20306514Qy.LIZJ();
                    return c20306514Qy;
                }
                return c20306514Qy;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.imp32", "gpusgupop1con", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return C20306414Qx.LIZ;
    }
}
