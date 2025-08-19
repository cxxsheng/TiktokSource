package X;

import Y.AObjectS152S0100000_14;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.pinrecyclerview.ECRecyclerViewPinnableLayout;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NP8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NP8 extends QFragmentPresenter implements LifecycleEventObserver, InterfaceC612520NtX {
    public final View a;
    public final Fragment b;
    public final Lazy c;
    public ECShopRecyclerView d;
    public ECRecyclerViewPinnableLayout e;
    public final WindowTypeSeparatedAdapter f;
    public final WindowTypeSeparatedAdapter g;

    @Override // X.InterfaceC612520NtX
    public final void LJJJJI(C046I recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // X.InterfaceC612520NtX
    public final void LLJILJILJ(C046I recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ECShopRecyclerView eCShopRecyclerView = this.d;
        if (eCShopRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView = null;
        }
        eCShopRecyclerView.swapAdapter(null, true);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.b.getLifecycle().addObserver(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g2j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = (ECRecyclerViewPinnableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = eCRecyclerViewPinnableLayout;
        ECShopRecyclerView eCShopRecyclerView = null;
        if (eCRecyclerViewPinnableLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
            eCRecyclerViewPinnableLayout = null;
        }
        eCRecyclerViewPinnableLayout.setLayoutManager(new LinearLayoutManager(ECUIExtensionsKt.findActivity(getQContext().context())));
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout2 = this.e;
        if (eCRecyclerViewPinnableLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
            eCRecyclerViewPinnableLayout2 = null;
        }
        eCRecyclerViewPinnableLayout2.setAdapter(this.f);
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout3 = this.e;
        if (eCRecyclerViewPinnableLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewPinLayout");
            eCRecyclerViewPinnableLayout3 = null;
        }
        eCRecyclerViewPinnableLayout3.setPinedCallback(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g2g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECShopRecyclerView eCShopRecyclerView2 = (ECShopRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = eCShopRecyclerView2;
        if (eCShopRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView2 = null;
        }
        eCShopRecyclerView2.setItemAnimator(null);
        ECShopRecyclerView eCShopRecyclerView3 = this.d;
        if (eCShopRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView3 = null;
        }
        eCShopRecyclerView3.setAdapter(this.g);
        ECShopRecyclerView eCShopRecyclerView4 = this.d;
        if (eCShopRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            eCShopRecyclerView4 = null;
        }
        eCShopRecyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0NPB
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int iLIZ;
                int iLIZ2;
                int iLIZ3;
                WindowTypeSeparatedAdapter windowTypeSeparatedAdapter;
                C0NPE c0npe;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.ViewHolder viewHolderFindContainingViewHolder = parent.findContainingViewHolder(view);
                C0NPA c0npa = null;
                if ((viewHolderFindContainingViewHolder instanceof C0NL6) && viewHolderFindContainingViewHolder != null) {
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if ((adapter instanceof WindowTypeSeparatedAdapter) && (windowTypeSeparatedAdapter = (WindowTypeSeparatedAdapter) adapter) != null && (c0npe = (C0NPE) ((ArrayList) windowTypeSeparatedAdapter.l).get(childAdapterPosition)) != null) {
                        c0npa = c0npe.h;
                    }
                    int iLIZ4 = 0;
                    if (!(viewHolderFindContainingViewHolder instanceof C596160NJr) && c0npa != null) {
                        iLIZ = C596250NKa.LIZ(Integer.valueOf(c0npa.LIZLLL()));
                    } else {
                        iLIZ = 0;
                    }
                    outRect.top = iLIZ;
                    if (c0npa != null) {
                        iLIZ2 = C596250NKa.LIZ(Integer.valueOf(c0npa.LIZIZ()));
                    } else {
                        iLIZ2 = 0;
                    }
                    outRect.left = iLIZ2;
                    if (c0npa != null) {
                        iLIZ3 = C596250NKa.LIZ(Integer.valueOf(c0npa.LIZJ()));
                    } else {
                        iLIZ3 = 0;
                    }
                    outRect.right = iLIZ3;
                    if (c0npa != null) {
                        iLIZ4 = C596250NKa.LIZ(Integer.valueOf(c0npa.LIZ()));
                    }
                    outRect.bottom = iLIZ4;
                    return;
                }
                super.getItemOffsets(outRect, view, parent, state);
            }
        });
        ECShopRecyclerView eCShopRecyclerView5 = this.d;
        if (eCShopRecyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            eCShopRecyclerView = eCShopRecyclerView5;
        }
        eCShopRecyclerView.setLayoutManager(new StaggeredGridLayoutManager(1, 1));
        ((ECWindowViewModel) this.c.getValue()).k.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 288), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NP8(Fragment tabFragment, View rootView) {
        super(tabFragment);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        this.a = rootView;
        this.b = tabFragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 633));
        this.f = new WindowTypeSeparatedAdapter(getFragment(), CollectionsKt__CollectionsKt.emptyList(), AFLambdaS365S0000000_12.get$arr$(67), AFLambdaS311S0000000_14.get$arr$(460), true);
        this.g = new WindowTypeSeparatedAdapter(getFragment(), CollectionsKt__CollectionsKt.emptyList(), new ALambdaS898S0100000_14(this, 430), AFLambdaS311S0000000_14.get$arr$(459), true);
    }
}
