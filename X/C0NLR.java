package X;

import Y.AObjectS51S0400000_14;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.store.status.StoreSearchProductLoadingStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NLR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NLR extends QFragmentPresenter {
    public C598380NSf a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NLR(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (C598380NSf) getQContext().vmOfFragment(C598380NSf.class);
        Context context = getQContext().context();
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.zk4).view();
        C598380NSf c598380NSf = null;
        LazyStatusView lazyStatusView = new LazyStatusView(context, null);
        viewGroup.addView(lazyStatusView);
        lazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C0NMG.LIZ, new C0NLQ(6, new ALambdaS539S0200000_14(this, lazyStatusView, 114), null)), TuplesKt.to(C0NMH.LIZ, new C0NLQ(6, new ALambdaS527S0200000_2(this, lazyStatusView, 27), null))));
        lazyStatusView.LIZ(new StoreSearchProductLoadingStatusView(context).LIZ());
        C598380NSf c598380NSf2 = this.a;
        if (c598380NSf2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c598380NSf = c598380NSf2;
        }
        c598380NSf.c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS51S0400000_14(viewGroup, this, lazyStatusView, context, 0));
    }
}
