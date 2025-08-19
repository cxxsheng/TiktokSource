package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("upload_extra_params_config")
/* renamed from: X.010D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010D {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("upload_extra_params_config", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
