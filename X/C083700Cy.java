package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("post_tab_fragment_bridge_leak_fix")
/* renamed from: X.00Cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C083700Cy {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("post_tab_fragment_bridge_leak_fix", true);
}
