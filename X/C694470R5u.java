package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("long_video_threshold")
/* renamed from: X.0R5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694470R5u {
    @JvmStatic
    public static final long LIZ() {
        return SettingsManager.getInstance().getLongValue("long_video_threshold", 60000L);
    }
}
