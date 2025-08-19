package X;

import Y.AObjectS152S0100000_14;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKO, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NKO<T extends BaseFollowStoreViewModel> extends QFragmentPresenter {
    public final Class<T> a;
    public LazyStatusView b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LazyStatusView lazyStatusView = (LazyStatusView) getQuery().find(R.id.gzn).view();
        this.b = lazyStatusView;
        if (lazyStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            lazyStatusView = null;
        }
        lazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C0NMI.LIZ, new C0NLQ(6, new ALambdaS845S0100000_14(this, (C0NKO<BaseFollowStoreViewModel>) 479), null)), TuplesKt.to(C0NMH.LIZ, new C0NLQ(6, new ALambdaS845S0100000_14(this, (C0NKO<BaseFollowStoreViewModel>) 480), null))));
        ((BaseFollowStoreViewModel) this.c.getValue()).f.observe(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 242));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NKO(Class vmClazz, Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(vmClazz, "vmClazz");
        this.a = vmClazz;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, (C0NKO<BaseFollowStoreViewModel>) 481));
    }
}
