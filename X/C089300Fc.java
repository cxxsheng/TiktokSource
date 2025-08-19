package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("edit_aweme_bottom_hint")
/* renamed from: X.00Fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C089300Fc {
    public static String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "edit_aweme_bottom_hint", 31744, "每日最多修改1次，发布超过30天后不可修改");
        if (stringValue == null) {
            return "";
        }
        return stringValue;
    }
}
