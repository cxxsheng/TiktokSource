package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("now_video_bitrate_mode")
/* renamed from: X.00CH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CH {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("now_video_bitrate_mode", 3);
}
