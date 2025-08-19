package X;

import Y.AObjectS14S0100001_14;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.shopping.store.home.presenter.AbsECShopPresenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601190NbG extends AbsECShopPresenter {
    public SimpleDraweeView e;
    public View f;

    public C601190NbG(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.e = (SimpleDraweeView) getQuery().find(R.id.g7d).view();
        this.f = getQuery().find(R.id.g3g).view();
        d0().f7288m.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 184), false);
        if (d0().i) {
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                view = null;
            }
            view.setVisibility(0);
            SharedUtils.Companion companion = SharedUtils.Companion;
            final float screen_height = companion.getSCREEN_HEIGHT() - companion.getPREFERRED_DIALOG_HEIGHT();
            C337470D4s.LJI(getView(), true, 20.0f, 20.0f, 0.0f, 0.0f);
            getView().setY(screen_height);
            d0().x1.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new Observer() { // from class: X.0MEg
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Integer num = (Integer) obj;
                    if (num.intValue() < 0) {
                        View view2 = this.a.getView();
                        float f = screen_height;
                        Intrinsics.checkNotNull(num);
                        view2.setY(f - num.intValue());
                    }
                }
            }, false);
            d0().C1.LIZIZ(getQContext().lifecycleOwner(), new AObjectS14S0100001_14(this, screen_height, 4), false);
        }
    }
}
