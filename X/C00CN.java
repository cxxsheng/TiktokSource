package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_live_core_disable_share_from_other")
/* renamed from: X.00CN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CN {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("search_live_core_disable_share_from_other", true);
}
