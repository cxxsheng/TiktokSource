package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("synthetic_video_bitrate")
/* renamed from: X.0T4P, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4P {
    @JvmStatic
    public static final float LIZ() {
        return SettingsManager.getInstance().getFloatValue("synthetic_video_bitrate", 1.0f);
    }
}
