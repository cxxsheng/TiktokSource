package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_douyin_one_key_login_and_bind")
/* renamed from: X.0VBE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VBE {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if ((SettingsManager.getInstance().getIntValue("enable_douyin_one_key_login_and_bind", 3) & 1) == 1) {
            return true;
        }
        return false;
    }
}
