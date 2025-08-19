package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_preview_behavior_monitor")
/* renamed from: X.00Dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084600Dh {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("live_preview_behavior_monitor", false);
}
