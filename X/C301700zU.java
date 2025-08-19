package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ve_runtime_config")
/* renamed from: X.00zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C301700zU {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("ve_runtime_config", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
