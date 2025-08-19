package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("duet_permission_decision_by_server")
/* renamed from: X.00Dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086400Dz {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("duet_permission_decision_by_server", true);
}
