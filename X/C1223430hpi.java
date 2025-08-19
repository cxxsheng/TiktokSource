package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchAutoTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223430hpi extends BaseCommonHorizonPresenter implements ByteXGenericLifecycleObserver {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final HorizonSearchTagPresenter f3085m;
    public final HorizonSearchAutoTagPresenter n;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        SearchTagViewGroup searchTagViewGroup;
        QLiveData<Boolean> qLiveData;
        if (!this.l) {
            this.f3085m.unbind();
        } else {
            HorizonSearchAutoTagPresenter horizonSearchAutoTagPresenter = this.n;
            FeedItemFragmentVM feedItemFragmentVM = horizonSearchAutoTagPresenter.LJIIIZ;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.removeObserver(horizonSearchAutoTagPresenter.LJIIL);
            }
            horizonSearchAutoTagPresenter.LIZIZ = 0;
            horizonSearchAutoTagPresenter.LIZJ = null;
            horizonSearchAutoTagPresenter.LIZLLL = null;
            horizonSearchAutoTagPresenter.LJ = null;
            horizonSearchAutoTagPresenter.LJFF = 0;
            horizonSearchAutoTagPresenter.LJI = -1;
            horizonSearchAutoTagPresenter.LJII = null;
            horizonSearchAutoTagPresenter.LIZ();
            ICommonHorizonView commonHorizonView = horizonSearchAutoTagPresenter.LIZ.getCommonHorizonView();
            if (commonHorizonView != null) {
                HandyViewPager handyViewPager = commonHorizonView.getHandyViewPager();
                int childCount = handyViewPager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, i);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                    HorizonPagerAdapter.Holder childViewHolder = commonHorizonView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (childViewHolder != null) {
                        ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                        View searchTagViewGroup2 = ((HolderAbilityVM) viewModel).getSearchTagViewGroup();
                        if ((searchTagViewGroup2 instanceof SearchTagViewGroup) && (searchTagViewGroup = (SearchTagViewGroup) searchTagViewGroup2) != null) {
                            searchTagViewGroup.LJIIJ();
                        }
                    }
                }
            }
        }
        setAweme(null);
        this.l = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1223430hpi(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.f3085m = new HorizonSearchTagPresenter(params);
        this.n = new HorizonSearchAutoTagPresenter(params);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        View rootView;
        if (!this.l) {
            this.f3085m.onPageScrollStateChanged(i);
            return;
        }
        final HorizonSearchAutoTagPresenter horizonSearchAutoTagPresenter = this.n;
        horizonSearchAutoTagPresenter.LJIIIIZZ = i;
        if (i != 0 || (rootView = horizonSearchAutoTagPresenter.LIZ.getRootView()) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0hpk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HorizonSearchAutoTagPresenter horizonSearchAutoTagPresenter2 = horizonSearchAutoTagPresenter;
                horizonSearchAutoTagPresenter2.LIZIZ(horizonSearchAutoTagPresenter2.LJFF);
            }
        });
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(final int i) {
        View rootView;
        if (!this.l) {
            this.f3085m.onPageSelected(i);
            return;
        }
        final HorizonSearchAutoTagPresenter horizonSearchAutoTagPresenter = this.n;
        if (horizonSearchAutoTagPresenter.LJFF != i) {
            horizonSearchAutoTagPresenter.LIZ();
        }
        horizonSearchAutoTagPresenter.LJFF = i;
        if (horizonSearchAutoTagPresenter.LJIIIIZZ != 0 || (rootView = horizonSearchAutoTagPresenter.LIZ.getRootView()) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0hpl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                horizonSearchAutoTagPresenter.LIZIZ(i);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1223430hpi.onBind(com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel):void");
    }
}
