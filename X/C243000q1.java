package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("AWEStudioAssetDetectFaceEffectID")
/* renamed from: X.00q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243000q1 {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("AWEStudioAssetDetectFaceEffectID", "89060942");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
