package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("permission_diff_debug")
/* renamed from: X.00E1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00E1 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("permission_diff_debug", false);
}
