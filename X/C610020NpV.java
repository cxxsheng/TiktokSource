package X;

import android.os.Bundle;
import com.bytedance.android.window.shop.home.tab.WindowTabLynxFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610020NpV {
    public static WindowTabLynxFragment LIZ(long j, String categoryId, String categoryName) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        WindowTabLynxFragment windowTabLynxFragment = new WindowTabLynxFragment();
        Bundle bundle = new Bundle();
        bundle.putString("window_tab_category_id", categoryId);
        bundle.putString("window_tab_category_name", categoryName);
        bundle.putLong("lifecycleMonitorId", j);
        windowTabLynxFragment.setArguments(bundle);
        return windowTabLynxFragment;
    }
}
