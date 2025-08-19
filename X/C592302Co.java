package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("split_shoot_tab_name")
/* renamed from: X.02Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C592302Co {
    public static String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "split_shoot_tab_name", 31744, "");
        if (stringValue == null || StringsKt__StringsKt.isBlank(stringValue)) {
            String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f5);
            Intrinsics.checkNotNull(string);
            return string;
        }
        return stringValue;
    }
}
