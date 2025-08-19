package X;

import com.bytedance.ies.abmock.SettingsManager;

/* renamed from: X.0146, reason: invalid class name */
/* loaded from: classes.dex */
public final /* synthetic */ class AnonymousClass0146 {
    public static boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("anchor_regular_feature_switch", 1) == 1) {
            return true;
        }
        return false;
    }
}
