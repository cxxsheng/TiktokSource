package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("moment_mini_publish_save_title")
/* renamed from: X.00zY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302100zY {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("moment_mini_publish_save_title", "保存");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
