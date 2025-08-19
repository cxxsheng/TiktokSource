package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("groupon_enable_scroll_to_top_play_fix")
/* renamed from: X.012Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012Q {
    public static final boolean LIZ;

    static {
        new C012Q();
        LIZ = SettingsManager.getInstance().getBooleanValue("groupon_enable_scroll_to_top_play_fix", true);
    }
}
