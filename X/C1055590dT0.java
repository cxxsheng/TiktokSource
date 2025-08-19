package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("comment_risk_user_info")
/* renamed from: X.0dT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055590dT0 {
    public static final C1055450dSm LIZ;

    static {
        C1055450dSm c1055450dSm = new C1055450dSm();
        C1055450dSm c1055450dSm2 = (C1055450dSm) SettingsManager.getInstance().getValueSafely("comment_risk_user_info", C1055450dSm.class, c1055450dSm);
        if (c1055450dSm2 != null) {
            c1055450dSm = c1055450dSm2;
        }
        LIZ = c1055450dSm;
    }
}
