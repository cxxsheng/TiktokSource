package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.JvmStatic;

@SettingsKey("vcd_v2_popup")
/* renamed from: X.0VgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808280VgV {
    static {
        new C808280VgV();
    }

    @JvmStatic
    public static final C808390Vgg LIZ() {
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ()) {
            return null;
        }
        try {
            return (C808390Vgg) SettingsManager.getInstance().getValue("vcd_v2_popup", C808390Vgg.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.vc.vcd3", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
