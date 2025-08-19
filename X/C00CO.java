package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_live_feed_anchor_scroll_settings")
/* renamed from: X.00CO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CO {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("search_live_feed_anchor_scroll_settings", true);
}
