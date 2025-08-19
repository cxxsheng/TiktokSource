package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("synthetic_video_quality")
/* renamed from: X.010t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3068010t {
    @JvmStatic
    public static final int LIZ() {
        int intValue = SettingsManager.getInstance().getIntValue("synthetic_video_quality", 18);
        if (intValue >= 1 && intValue <= 51) {
            return intValue;
        }
        return 15;
    }
}
