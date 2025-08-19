package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKA extends QFragmentPresenter implements InterfaceC594710NEc {
    public C1013990cNu a;
    public C594740NEf b;

    @Override // X.InterfaceC594710NEc
    public final ViewModel getViewModel() {
        return this.b;
    }

    @Override // X.InterfaceC594710NEc
    public final Fragment u2() {
        return this.a;
    }

    @Override // X.InterfaceC594710NEc
    public final void jC() {
        C1013990cNu c1013990cNu = this.a;
        if (c1013990cNu != null) {
            c1013990cNu.nf(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NKA(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0cNu, androidx.fragment.app.Fragment] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.b = (C594740NEf) getQContext().vmOfFragment(C594740NEf.class);
        ?? r3 = new FullScreenFeedFragment() { // from class: X.0cNu
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/commerce/sdk/mall/multitab/coinfeed/ECMallCoinFeedContainerFragment";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "ECMallCoinFeedContainerFragment";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
                feedSwipeRefreshLayout.h = true;
                feedSwipeRefreshLayout.g = false;
                DoubleColorBallAnimationView doubleColorBallAnimationView = feedSwipeRefreshLayout.y;
                if (doubleColorBallAnimationView != null) {
                    doubleColorBallAnimationView.setVisibility(8);
                }
                this.o.setOnSwipeChangeListener(new InterfaceC202449143g() { // from class: X.0cNv
                    @Override // X.InterfaceC202449143g
                    public final /* synthetic */ void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onOverScroll(float f, float f2) {
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onRefreshFinish() {
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onRefreshStartManually() {
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onReleaseAndRefresh() {
                    }

                    @Override // X.InterfaceC202449143g
                    public final void onReleaseAndScrollBack() {
                    }
                });
            }
        };
        Bundle bundle = new Bundle();
        bundle.putString("FullFeedExtensionsFactoryKey", "homepage_mall_coin_feed");
        r3.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getFragment().getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.rnu, (Fragment) r3);
        fragmentTransactionBeginTransaction.commit();
        this.a = r3;
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(InterfaceC594710NEc.class, this);
    }
}
