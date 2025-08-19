package X;

import Y.AObjectS51S0400000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.ec.window.base.status.WindowSearchProductLoadingStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606350Nja extends QFragmentPresenter {
    public C0NT8 a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C606350Nja(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (C0NT8) getQContext().vmOfFragment(C0NT8.class);
        Context context = getQContext().context();
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.zk4).view();
        C0NT8 c0nt8 = null;
        WindowLazyStatusView windowLazyStatusView = new WindowLazyStatusView(context, null);
        viewGroup.addView(windowLazyStatusView);
        windowLazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C606550Nju.LIZ, new C606500Njp(new ALambdaS527S0200000_2(this, windowLazyStatusView, 28), null, null)), TuplesKt.to(C606560Njv.LIZ, new C606500Njp(new ALambdaS527S0200000_2(this, windowLazyStatusView, 29), null, null))));
        Map<? extends AbstractC606460Njl, C606500Njp<? extends View>> viewCreators = new WindowSearchProductLoadingStatusView(context).LIZ();
        Intrinsics.checkNotNullParameter(viewCreators, "viewCreators");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(windowLazyStatusView);
        ((LinkedHashMap) windowLazyStatusView.b).clear();
        windowLazyStatusView.a.putAll(viewCreators);
        C0NT8 c0nt82 = this.a;
        if (c0nt82 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c0nt8 = c0nt82;
        }
        c0nt8.c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS51S0400000_14(viewGroup, this, windowLazyStatusView, context, 1));
    }
}
