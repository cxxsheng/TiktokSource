package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("photos_flow_anchor_weak_icons_replace")
/* renamed from: X.00CI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CI {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("photos_flow_anchor_weak_icons_replace", true);
}
