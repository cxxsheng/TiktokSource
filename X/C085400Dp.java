package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("compilation_video_count_upper_limit")
/* renamed from: X.00Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C085400Dp {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("compilation_video_count_upper_limit", 1000);
}
