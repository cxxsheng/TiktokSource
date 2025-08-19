package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.secondary.ECWindowSecondaryPageActivity;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NP6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NP6 {
    public static final BaseWindowTabViewModel LIZ(QContext qContext, Fragment fragment) {
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() instanceof ECWindowSecondaryPageActivity) {
            return (BaseWindowTabViewModel) qContext.vmOfFragment(WindowTabViewModel.class, fragment);
        }
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (WindowConstDef.LIZIZ) {
            return (BaseWindowTabViewModel) qContext.vmOfFragment(WindowHybridTabViewModel.class, fragment);
        }
        return (BaseWindowTabViewModel) qContext.vmOfFragment(WindowTabViewModel.class, fragment);
    }
}
