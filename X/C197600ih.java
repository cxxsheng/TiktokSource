package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("full_feed_live_scroll_opt")
/* renamed from: X.00ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C197600ih {
    public static final boolean LIZ;

    static {
        new C197600ih();
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("full_feed_live_scroll_opt", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
