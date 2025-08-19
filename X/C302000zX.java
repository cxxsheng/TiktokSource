package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("moment_mini_publish_next_title")
/* renamed from: X.00zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302000zX {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("moment_mini_publish_next_title", "下一步");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
