package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_sdk_log")
/* renamed from: X.019J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019J {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("enable_sdk_log", false);
    }
}
