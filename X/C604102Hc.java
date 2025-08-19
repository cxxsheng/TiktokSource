package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("live_preview_shopping_opt_setting")
/* renamed from: X.02Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C604102Hc {
    public static boolean LIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("live_preview_shopping_opt_setting", false);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.set1.liv676", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            C1484260ocP.LIZJ("LivePreviewShoppingOptSetting", th, booleanValue);
            return booleanValue;
        }
    }
}
