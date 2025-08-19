package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0OPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623130OPk {
    public static float LIZ() {
        Float currentFontScale = ECAppInfoService.INSTANCE.getCurrentFontScale();
        if (currentFontScale != null) {
            float fFloatValue = currentFontScale.floatValue();
            if ((fFloatValue < 1.0f || fFloatValue >= 1.15f) && fFloatValue >= 1.15f) {
                return 1.15f;
            }
        }
        return 1.0f;
    }
}
