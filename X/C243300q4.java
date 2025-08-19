package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("familiar_recommend_header_description")
/* renamed from: X.00q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243300q4 {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("familiar_recommend_header_description", "推荐的作品将展示在这里");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
