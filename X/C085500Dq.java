package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ml_video_channel_lifecycle_fix")
/* renamed from: X.00Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C085500Dq {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("ml_video_channel_lifecycle_fix", 0) == 0) {
            z = true;
        }
        LIZ = z;
    }
}
