package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("shoot_scan_title_default")
/* renamed from: X.00pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240800pf {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("shoot_scan_title_default", "对准物品自动识别");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
