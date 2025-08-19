package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

@SettingsKey("enable_timon_sdk")
/* renamed from: X.01Wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C388301Wc {
    public static boolean LIZ() {
        int intValue = SettingsManager.getInstance().getIntValue("enable_timon_sdk", 0);
        IMLog.LIZ("enable_timon_config = " + intValue);
        if (intValue != 1) {
            return false;
        }
        return true;
    }
}
