package X;

import android.os.Bundle;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599950NYg {
    public static TabKitBottomSheetFragment LIZ(Class tabKitFragmentClass, Bundle bundle) {
        Intrinsics.checkNotNullParameter(tabKitFragmentClass, "tabKitFragmentClass");
        TabKitBottomSheetFragment tabKitBottomSheetFragment = new TabKitBottomSheetFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("tabkit_fragment_clazz", tabKitFragmentClass);
        bundle2.putBundle("biz_arguments", bundle);
        tabKitBottomSheetFragment.setArguments(bundle2);
        return tabKitBottomSheetFragment;
    }
}
