package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("csr_color_effect_res_settings")
/* renamed from: X.15jI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20642515jI {

    @Group(isDefault = true, value = "default")
    public static final C20642415jH LIZ;
    public static final C20642415jH LIZIZ;

    static {
        C20642415jH c20642415jH = new C20642415jH("csr_color_effect_lut_files", "https://lf26-dy-cdn-tos.bytegecko.com/obj/ies.fe.gecko/3b05cef2156db0b52695eb70584c6545", "csr_eye_protect_demo_video", "csr_color_correct_demo_imgs");
        LIZ = c20642415jH;
        try {
            C20642415jH c20642415jH2 = (C20642415jH) SettingsManager.getInstance().getValueSafely("csr_color_effect_res_settings", C20642415jH.class, c20642415jH);
            if (c20642415jH2 != null) {
                c20642415jH = c20642415jH2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.CsrColorEffectResSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c20642415jH = LIZ;
        }
        LIZIZ = c20642415jH;
    }
}
