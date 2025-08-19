package com.bytedance.android.ec.store.sortbar;

import X.C362780E4b;
import X.InterfaceC598170NRk;
import X.InterfaceC598180NRl;
import X.InterfaceC598190NRm;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public abstract class ECStoreSortBarBasePresenter extends QFragmentPresenter implements View.OnClickListener {
    public final Lazy a;
    public final Lazy b;
    public boolean c;

    public abstract InterfaceC598180NRl LLJL();

    public abstract InterfaceC598190NRm LLJLIL();

    public abstract InterfaceC598170NRk LLJLILLLLZIIL();

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LLJLILLLLZIIL().LIZLLL().LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 0), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreSortBarBasePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 60));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 59));
    }

    public final void LLJJL(LayoutTypes layoutTypes) {
        View view = getQuery().find(R.id.i9b).view();
        LLJLILLLLZIIL().LJ();
        if (layoutTypes.getType() == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
            LLJLILLLLZIIL().LJ();
            view.setBackgroundResource(R.drawable.__res_0x7f081b98);
        } else {
            LLJLILLLLZIIL().LJ();
            view.setBackgroundResource(R.drawable.__res_0x7f081b96);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf;
        ViewEventTracker.onViewClick(view);
        if (view == null || (numValueOf = Integer.valueOf(view.getId())) == null || numValueOf.intValue() != R.id.i9b || C362780E4b.LIZ(R.id.i9b)) {
            return;
        }
        LLJLILLLLZIIL().LIZ();
        LLJLIL().onClick();
        LayoutTypes value = LLJLILLLLZIIL().getLayoutType().getValue();
        LayoutTypes layoutTypes = LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
        if (value == layoutTypes) {
            layoutTypes = LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
        }
        LLJJL(layoutTypes);
        LLJLILLLLZIIL().LJFF(layoutTypes);
        LLJLILLLLZIIL().LIZIZ(layoutTypes);
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NLm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new C0NJP());
            }
        });
    }
}
