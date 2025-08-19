package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_feed_request_optimize")
/* renamed from: X.00ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C197700ii {
    public static final boolean LIZ;

    static {
        new C197700ii();
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("follow_feed_request_optimize", 1) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
