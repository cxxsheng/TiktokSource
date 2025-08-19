package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("video_size")
/* renamed from: X.0RQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699880RQp {
    @JvmStatic
    public static final String LIZ() {
        return SettingsManager.getInstance().getStringValue("video_size", "");
    }
}
