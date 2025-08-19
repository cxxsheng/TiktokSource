package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_shake_friend_params")
/* renamed from: X.1GMB, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMB {
    public static final /* synthetic */ int LIZ = 0;

    public static C1GMD LIZ() {
        C1GMD c1gmd = (C1GMD) SettingsManager.getInstance().getValueSafely("familiar_shake_friend_params", C1GMD.class, null);
        if (c1gmd == null) {
            return C1GMC.LIZ;
        }
        return c1gmd;
    }
}
