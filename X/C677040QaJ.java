package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.R;
import kotlin.text.StringsKt__StringsKt;

@ABKey("live_shoot_tab_name")
/* renamed from: X.0QaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677040QaJ {
    public static String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "live_shoot_tab_name", 31744, "");
        if (stringValue == null || StringsKt__StringsKt.isBlank(stringValue)) {
            return C739390Ssg.LIZJ(R.string.__res_0x7f117437);
        }
        return stringValue;
    }
}
