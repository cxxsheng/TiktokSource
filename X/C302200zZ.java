package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("effect_sdk_config_settings")
/* renamed from: X.00zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302200zZ {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("effect_sdk_config_settings", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
