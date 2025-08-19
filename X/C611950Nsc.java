package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611950Nsc extends AbstractC609590Noo {
    public ECDraweeView h;
    public View i;
    public View j;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.h = (ECDraweeView) getQuery().find(R.id.hbq).view();
        this.i = getQuery().find(R.id.hbs).view();
        this.j = getQuery().find(R.id.hbv).view();
        a0().k.LIZIZ(d0(), new AObjectS152S0100000_14(this, 316), false);
        ECDraweeView eCDraweeView = this.h;
        View view = null;
        if (eCDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseBgPic");
            eCDraweeView = null;
        }
        final float y = eCDraweeView.getY();
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgTransitionMask");
        } else {
            view = view2;
        }
        final float y2 = view.getY();
        a0().w.LIZIZ(d0(), new Observer() { // from class: X.0Nsd
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                ECDraweeView eCDraweeView2 = this.a.h;
                View view3 = null;
                if (eCDraweeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("baseBgPic");
                    eCDraweeView2 = null;
                }
                eCDraweeView2.setY(y - Math.abs(((Number) pair.getFirst()).intValue()));
                View view4 = this.a.j;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgTransitionMask");
                } else {
                    view3 = view4;
                }
                view3.setY(y2 - Math.abs(((Number) pair.getFirst()).intValue()));
            }
        }, false);
    }
}
