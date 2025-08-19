package X;

import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0px8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535550px8 {
    public static StatusFontMode LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        StatusFontMode[] statusFontModeArrValues = StatusFontMode.values();
        int length = statusFontModeArrValues.length;
        for (int i = 0; i < length; i++) {
            StatusFontMode statusFontMode = statusFontModeArrValues[i];
            if (Intrinsics.areEqual(string, statusFontMode.getValue()) || Intrinsics.areEqual(string, statusFontMode.getAliasValue())) {
                return statusFontMode;
            }
        }
        return null;
    }
}
