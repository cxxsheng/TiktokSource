package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.16ED, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ED extends C0LMC implements InterfaceC20742615zR {
    public final C16EF C2;
    public ConstraintLayout C3;
    public DmtTextView G2;
    public DmtTextView H2;
    public DmtTextView P2;
    public ImageView T2;
    public RelativeLayout V2;
    public ViewGroup o3;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.InterfaceC20742615zR
    public final ViewGroup LJJIIJ() {
        return this.o3;
    }

    @Override // X.InterfaceC20742615zR
    public final View LJJIIZI() {
        return this.T2;
    }

    @Override // X.InterfaceC20742615zR
    public final DmtTextView LJJIJ() {
        return this.G2;
    }

    @Override // X.InterfaceC20742615zR
    public final RelativeLayout LJJIJL() {
        return this.V2;
    }

    @Override // X.InterfaceC20742615zR
    public final DmtTextView LJJJJLI() {
        return this.P2;
    }

    @Override // X.InterfaceC20742615zR
    public final DmtTextView LJJLIIIJL() {
        return this.H2;
    }

    @Override // X.InterfaceC20742615zR
    public final int LJLJI() {
        return this.cleanModeType;
    }

    @Override // X.InterfaceC20742615zR
    public final ConstraintLayout LJZL() {
        return this.C3;
    }

    @Override // X.InterfaceC20742615zR
    public final Object LJIILL() {
        Object mViewModel = this.mViewModel;
        Intrinsics.checkNotNullExpressionValue(mViewModel, "mViewModel");
        return mViewModel;
    }

    @Override // X.InterfaceC20742615zR
    public final Aweme LJIL() {
        return getCurrentAweme();
    }

    @Override // X.InterfaceC20742615zR
    public final FeedParam LJJLJLI() {
        FeedParam param = this.param;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return param;
    }

    @Override // X.InterfaceC20742615zR
    public final boolean LJLJLJ() {
        return isViewValid();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC20742615zR
    public final Fragment LJ() {
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        return fragment;
    }

    @Override // X.InterfaceC20742615zR
    public final View LJJLIIIJLJLI() {
        Fragment fragment = getFragment();
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.PoiTradeDouDetailFeedFragment");
        return ((C1351240l9r) fragment).h;
    }

    @Override // X.InterfaceC20742615zR
    public final void LJLL() {
        this.mViewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.16EG
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.C2.LIZ();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.C2.onPageSelected(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                this.a.C2.onPageScrolled(i, f, i2);
            }
        });
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        this.C2.onDestroyView();
        super.onDestroyView();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void initPanel() {
        super.initPanel();
        if (this.C2.LJIIIZ()) {
            showLoading();
            this.C2.LJIIJ();
        }
    }

    public final void v() {
        View view;
        Object objLJI = this.C2.LJI();
        if (objLJI instanceof View) {
            view = (View) objLJI;
        } else {
            view = null;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.V2;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // X.C0LMC
    public final void g() {
        if (getActivity() != null && !getActivity().isFinishing() && getFragment() != null && getFragment().getView() != null && isViewValid()) {
            this.C2.LJII();
        }
    }

    @Override // X.C0LMC, X.C0XH9
    public final void showLoadEmpty() {
        super.showLoadEmpty();
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setForceDarkTheme(Boolean.TRUE);
            statusViewSafely.setVisibility(0);
            statusViewSafely.showEmpty();
        }
        if (this.C2.LJIIIZ()) {
            v();
        }
        this.C2.LJIIIIZZ();
    }

    @Override // X.C0LMC, X.InterfaceC2264711Ddq, X.C0XH9
    public final void showLoading() {
        View view;
        super.showLoading();
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setForceDarkTheme(Boolean.TRUE);
            statusViewSafely.setVisibility(0);
            statusViewSafely.showLoading();
            if (this.C2.LJIIIZ()) {
                Object objLJI = this.C2.LJI();
                if ((objLJI instanceof View) && (view = (View) objLJI) != null) {
                    view.setVisibility(8);
                }
            }
        }
    }

    @Override // X.C0LMC
    public final void LLLLLLZ() {
        super.LLLLLLZ();
        if (this.C2.LJIIIZ()) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
            builder.LIZLLL(R.drawable.__res_0x7f0840bf);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4639));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView statusViewSafely = getStatusViewSafely(true);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            statusViewSafely.setBuilder(builderCreateDefaultBuilder);
            getStatusViewSafely(true).setForceDarkTheme(Boolean.TRUE);
        }
    }

    @Override // X.C0LMC
    public final void LLZL(PoiStruct poiStruct) {
        this.C2.LIZJ(poiStruct);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    public C16ED(C16EF mPoiPanel) {
        Intrinsics.checkNotNullParameter(mPoiPanel, "mPoiPanel");
        this.C2 = mPoiPanel;
        mPoiPanel.LJFF(this);
    }

    @Override // X.InterfaceC20742615zR
    public final void LJIIIZ(final int i) {
        VerticalViewPager verticalViewPager = this.mViewPager;
        if (verticalViewPager != null) {
            TimonTransmit.android_view_View_post(verticalViewPager, new Runnable() { // from class: X.0lB4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VerticalViewPager viewPager = this.a.getViewPager();
                    if (viewPager != null) {
                        viewPager.LJJIL(i, false);
                    }
                }
            });
        }
    }

    @Override // X.C0LMC, X.C0XH9
    public final void showLoadError(Exception exc) {
        super.showLoadError(exc);
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        if (statusViewSafely != null) {
            statusViewSafely.setForceDarkTheme(Boolean.TRUE);
            statusViewSafely.setVisibility(0);
            statusViewSafely.showError();
        }
        if (this.C2.LJIIIZ()) {
            v();
        }
    }

    @Override // X.C0LMC
    public final void LLLF(View view) {
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        ImageView imageView;
        RelativeLayout relativeLayout;
        ViewGroup viewGroup;
        super.LLLF(view);
        ConstraintLayout constraintLayout = null;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._04f_res_0x7f0ab043);
        } else {
            dmtTextView = null;
        }
        this.G2 = dmtTextView;
        if (view != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._04g_res_0x7f0ab044);
        } else {
            dmtTextView2 = null;
        }
        this.H2 = dmtTextView2;
        if (view != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._04d_res_0x7f0ab041);
        } else {
            dmtTextView3 = null;
        }
        this.P2 = dmtTextView3;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._04e_res_0x7f0ab042);
        } else {
            imageView = null;
        }
        this.T2 = imageView;
        if (view != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._04h_res_0x7f0ab045);
        } else {
            relativeLayout = null;
        }
        this.V2 = relativeLayout;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._04c_res_0x7f0ab040);
        } else {
            viewGroup = null;
        }
        this.o3 = viewGroup;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._04a_res_0x7f0ab03e);
        }
        this.C3 = constraintLayout;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void collectEvent(C20744015zf poiCollectEvent) {
        Intrinsics.checkNotNullParameter(poiCollectEvent, "poiCollectEvent");
        if (poiCollectEvent.LIZIZ == null) {
            return;
        }
        List<Aweme> listLLLJL = LLLJL();
        Intrinsics.checkNotNullExpressionValue(listLLLJL, "getAwemeItems(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLLLJL) {
            if (Intrinsics.areEqual(((Aweme) obj).getPoiStruct().poiId, poiCollectEvent.LIZIZ.poiId)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Aweme) it.next()).getPoiStruct().setCollectStatus(poiCollectEvent.LIZ);
        }
    }

    @Override // X.C0LMC
    public final boolean LLLLLL(View view, View view2) {
        return this.C2.LJ();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        this.C2.onViewCreated(view);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleMaskLayer(boolean z, boolean z2, boolean z3, int i) {
        super.handleMaskLayer(z, z2, z3, i);
        this.C2.LIZLLL(z);
    }

    @Override // X.C0LMC
    public final void o(List list, boolean z, final boolean z2, final boolean z3) {
        if (this.C2.LIZIZ()) {
            C16D1.LIZ.observe(getFragment(), new Observer() { // from class: X.16EE
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) obj;
                    List<Aweme> awemes = null;
                    if (poiAwemeFeedResponse != null && poiAwemeFeedResponse.getAwemes() != null && this.a.mAdapter.getCount() == 0) {
                        this.a.getStatusViewSafely(true).setLoadSucceed();
                        this.a.getStatusViewSafely(true).setVisibility(8);
                        C16ED c16ed = this.a;
                        boolean z4 = z2;
                        boolean z5 = z3;
                        if (poiAwemeFeedResponse != null) {
                            awemes = poiAwemeFeedResponse.getAwemes();
                        }
                        super/*X.0LMC*/.o(awemes, true, z4, z5);
                    }
                }
            });
        } else {
            super.o(list, z, z2, z3);
        }
    }
}
