package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("moment_mini_publish_effect_image")
/* renamed from: X.00zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303100zi {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("moment_mini_publish_effect_image", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
