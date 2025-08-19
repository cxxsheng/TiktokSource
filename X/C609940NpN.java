package X;

import android.os.Bundle;
import com.bytedance.android.window.shop.home.tab.WindowTabFragmentBase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609940NpN {
    public static WindowTabFragmentBase LIZ(int i, String categoryId, String categoryName, long j, boolean z) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        C609560Nol c609560NolLIZ = C609960NpP.LIZ(j);
        if (c609560NolLIZ != null) {
            c609560NolLIZ.LJII();
        }
        WindowTabFragmentBase windowTabFragmentBase = new WindowTabFragmentBase();
        Bundle bundle = new Bundle();
        bundle.putInt("window_tab_type", i);
        bundle.putInt("SHOP_WINDOW_ITEM_TYPE", 100);
        bundle.putString("window_tab_category_id", categoryId);
        bundle.putString("window_tab_category_name", categoryName);
        bundle.putLong("lifecycleMonitorId", j);
        bundle.putBoolean("window_tab_pre_create", z);
        windowTabFragmentBase.setArguments(bundle);
        return windowTabFragmentBase;
    }
}
