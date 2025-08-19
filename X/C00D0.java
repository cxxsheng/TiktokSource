package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("landing_recommend_feed_preload")
/* renamed from: X.00D0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00D0 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("landing_recommend_feed_preload", false);
}
