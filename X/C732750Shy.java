package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("upload_origin_audio_track")
/* renamed from: X.0Shy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732750Shy {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("upload_origin_audio_track", false);
    }
}
