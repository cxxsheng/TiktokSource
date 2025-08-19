package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_video_type_filter_opt")
/* renamed from: X.00DY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DY {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("follow_video_type_filter_opt", true);
}
