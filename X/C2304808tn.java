package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2304808tn extends C2377609Df implements InterfaceC2272308oY {
    @Override // X.InterfaceC2272308oY
    public final Fragment getFragment() {
        return TeenQuickExtKt.LJ(this);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        TeenAmeBaseFragment teenAmeBaseFragmentLJ = TeenQuickExtKt.LJ(this);
        if (teenAmeBaseFragmentLJ != null && teenAmeBaseFragmentLJ.d) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = QPresenterKt.getActivity(this);
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2272308oY.class, this, activity);
        }
        TeenAmeBaseFragment teenAmeBaseFragmentLJ2 = TeenQuickExtKt.LJ(this);
        if (teenAmeBaseFragmentLJ2 != null) {
            teenAmeBaseFragmentLJ2.vV(new ALambdaS888S0100000_4(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        }
    }
}
