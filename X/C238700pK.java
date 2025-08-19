package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_shop_card_block_status_request_settings")
/* renamed from: X.00pK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C238700pK {
    public static boolean LIZ() {
        try {
            if (SettingsManager.getInstance().getIntValue("im_shop_card_block_status_request_settings", 1) == 1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ims17", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }
}
