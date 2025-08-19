package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_private_to_detail_params")
/* renamed from: X.018C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018C {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_private_to_detail_params", true);
}
