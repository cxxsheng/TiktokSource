package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("first_video_guide_threshold")
/* renamed from: X.00od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C234400od {
    public static final int LIZ;

    static {
        new C234400od();
        LIZ = SettingsManager.getInstance().getIntValue("first_video_guide_threshold", 5);
    }
}
