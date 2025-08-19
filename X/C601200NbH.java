package X;

import Y.AObjectS14S0100001_14;
import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.shopping.store.home.presenter.AbsECShopPresenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601200NbH extends AbsECShopPresenter {
    public SimpleDraweeView e;
    public View f;
    public SimpleDraweeView g;

    public C601200NbH(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.e = (SimpleDraweeView) getQuery().find(R.id.g7d).view();
        this.f = getQuery().find(R.id.g3g).view();
        View viewLIZ = C0NMO.LIZ(getQuery().find(R.id.g2_));
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        SimpleDraweeView simpleDraweeView = this.e;
        View view = null;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgView");
            simpleDraweeView = null;
        }
        ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = C357840Dtj.LIZIZ(300);
        }
        d0().f7288m.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 120), false);
        if (d0().i) {
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            SharedUtils.Companion companion = SharedUtils.Companion;
            float screen_height = companion.getSCREEN_HEIGHT() - companion.getPREFERRED_DIALOG_HEIGHT();
            C337470D4s.LJI(getView(), true, 20.0f, 20.0f, 0.0f, 0.0f);
            getView().setY(screen_height);
            d0().x1.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS14S0100001_14(this, screen_height, 1), false);
            d0().C1.LIZIZ(getQContext().lifecycleOwner(), new AObjectS14S0100001_14(this, screen_height, 2), false);
        }
    }
}
