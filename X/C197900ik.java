package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_feed_aweme_mismatch")
/* renamed from: X.00ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C197900ik {
    public static final boolean LIZ;

    static {
        new C197900ik();
        LIZ = SettingsManager.getInstance().getBooleanValue("fix_feed_aweme_mismatch", true);
    }
}
