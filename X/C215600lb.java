package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_feed_active_live_collector")
/* renamed from: X.00lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C215600lb {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("follow_feed_active_live_collector", false);
}
