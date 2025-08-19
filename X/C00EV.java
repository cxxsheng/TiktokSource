package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("permission_setting_minimal_version")
/* renamed from: X.00EV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EV {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("permission_setting_minimal_version", 22);
}
