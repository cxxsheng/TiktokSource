package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("scan_permission_window_downgrade")
/* renamed from: X.00E4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00E4 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("scan_permission_window_downgrade", false);
}
