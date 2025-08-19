package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("moment_mini_publish_effect_title")
/* renamed from: X.00zW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C301900zW {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("moment_mini_publish_effect_title", "特效");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
