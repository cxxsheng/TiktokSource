package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("preview_topic_comment_config")
/* renamed from: X.0a3H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924320a3H {
    @JvmStatic
    public static final C924310a3G LIZ() {
        C924310a3G c924310a3G = (C924310a3G) SettingsManager.getInstance().getValueSafely("preview_topic_comment_config", C924310a3G.class, null);
        if (c924310a3G == null) {
            return new C924310a3G();
        }
        return c924310a3G;
    }
}
