package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.tabs.template.TemplateListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326400kVn {
    public static void LIZ(TemplateListFragment effectListFragment, int i, String str, String str2, boolean z, String str3, int i2) {
        Intrinsics.checkNotNullParameter(effectListFragment, "effectListFragment");
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("userid", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("sec_user_id", str2);
        }
        bundle.putBoolean("is_me", z);
        bundle.putInt("bottom_bar_height", i);
        bundle.putInt("is_prop_creator", i2);
        bundle.putString("event_map_json", str3);
        effectListFragment.setArguments(bundle);
    }
}
