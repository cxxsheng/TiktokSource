package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("groupon_refresh_bottom_bar_enabled")
/* renamed from: X.00CX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CX {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("groupon_refresh_bottom_bar_enabled", false);
}
