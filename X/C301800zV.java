package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("moment_mini_publish_back_title")
/* renamed from: X.00zV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C301800zV {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("moment_mini_publish_back_title", "返回");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
