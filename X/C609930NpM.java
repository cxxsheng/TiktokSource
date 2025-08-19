package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609930NpM extends QPresenter implements ByteXGenericLifecycleObserver {
    public ECWindowViewModel a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View view = getQuery().find(R.id.status_bar).view();
        view.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(view.getContext());
        this.a = (ECWindowViewModel) getQContext().vmOfActivity(ECWindowViewModel.class);
        View view2 = getQuery().find(R.id.hcx).view();
        ECWindowViewModel eCWindowViewModel = this.a;
        ECWindowViewModel eCWindowViewModel2 = null;
        if (eCWindowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCWindowViewModel = null;
        }
        Integer targetTabType = eCWindowViewModel.i.getTargetTabType();
        if (targetTabType != null) {
            if (targetTabType.intValue() == 200) {
                view2.setBackgroundResource(R.drawable.__res_0x7f081b75);
            } else if (targetTabType.intValue() == 300) {
                view2.setBackgroundResource(R.drawable.__res_0x7f081b74);
            } else if (targetTabType.intValue() == 500) {
                C612510NtW.LIZLLL(view2, null);
            }
        }
        ECWindowViewModel eCWindowViewModel3 = this.a;
        if (eCWindowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCWindowViewModel3 = null;
        }
        eCWindowViewModel3.h.LJFF.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 361), false);
        ECWindowViewModel eCWindowViewModel4 = this.a;
        if (eCWindowViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            eCWindowViewModel2 = eCWindowViewModel4;
        }
        eCWindowViewModel2.g.LIZJ.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 362), false);
    }
}
