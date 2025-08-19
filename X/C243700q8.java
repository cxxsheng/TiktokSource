package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("jx_daily_tag_text")
/* renamed from: X.00q8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243700q8 {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("jx_daily_tag_text", "每日精选内容");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
