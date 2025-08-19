package X;

import android.os.Bundle;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326410kVo {
    public static void LIZ(C1326420kVp effectListFragment, int i, String str, String str2, boolean z, String str3, int i2) {
        Intrinsics.checkNotNullParameter(effectListFragment, "effectListFragment");
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("userid", str);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("sec_user_id", str2);
        }
        bundle.putBoolean("is_me", z);
        bundle.putInt("bottom_bar_height", i);
        bundle.putInt("is_prop_creator", i2);
        bundle.putString("event_map_json", str3);
        effectListFragment.setArguments(bundle);
    }
}
