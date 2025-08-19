package X;

import Y.ACallableS118S0200000_23;
import Y.ARunnableS356S0100000_20;
import Y.ASListenerS14S0100000_23;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyTabSingleClickExperiment;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide.LowActiveUserGuide;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0cB1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006000cB1 extends C1012670cLm implements InterfaceC989490bkO {
    public final int[] I;

    /* renamed from: J, reason: collision with root package name */
    public String f2785J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public C1000430c22 f2786O;
    public Disposable P;
    public LowActiveUserGuide Q;
    public boolean R;
    public C1004290c8G S;
    public boolean T;
    public final C1006030cB4 U;
    public boolean V;
    public boolean W;

    @Override // X.AbstractC1017750cTy
    public final void LLIL() {
        if (!C994550bsY.LIZ) {
            C1006140cBF.LJIJJLI(null);
        }
    }

    @Override // X.C1012670cLm, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        super.onDestroyView();
        C1006580cBx.LIZLLL(this.o);
        C1004290c8G c1004290c8G = this.S;
        if (c1004290c8G != null) {
            c1004290c8G.getClass();
            EventBusWrapper.unregister(c1004290c8G);
        }
    }

    @Override // X.C1012670cLm, X.AbstractC1017750cTy, X.C0XH9
    public final void showLoadEmpty() {
        super.showLoadEmpty();
        View statusView = this.d.getStatusView(1);
        if ((statusView instanceof C1000540c2D) && C1003020c6D.LIZ()) {
            ((C1000540c2D) statusView).setForceDarkTheme(Boolean.TRUE);
        }
    }

    @Override // X.C1012670cLm, X.AbstractC1017750cTy
    public final void LLIILZL() {
        super.LLIILZL();
        LowActiveUserGuide lowActiveUserGuide = this.Q;
        if (lowActiveUserGuide != null) {
            lowActiveUserGuide.LJII = false;
            lowActiveUserGuide.LJIIIIZZ = false;
        }
        if (this.f2786O != null) {
            C1000430c22.LIZLLL = false;
        }
        Activity activity = getActivity();
        if (activity != null) {
            C1477805jh.LIZ((FragmentActivity) activity).b.setValue(Boolean.FALSE);
        }
        C999990c1K.LIZ = false;
        C1006580cBx.LIZJ(this.o);
    }

    public final C1000430c22 LLILLL() {
        if (this.f2786O == null) {
            C1000430c22 c1000430c22 = new C1000430c22(C979750bUg.LIZJ(Integer.valueOf(this.q)));
            this.f2786O = c1000430c22;
            c1000430c22.LIZIZ(C999180c01.LIZ);
            this.f2786O.LIZIZ(new InterfaceC787540Uo9() { // from class: X.0cB9
                @Override // X.InterfaceC787540Uo9
                public final int getLevel() {
                    return 102;
                }

                @Override // X.InterfaceC787540Uo9
                public final void LIZ(Activity activity, NearbyPageType pageType, Function0<Unit> dismissListener) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                    SharkMobHelper.LIZJ("unexpected_reach", "NearbyRecommendRecallDialog#show", "", null);
                    HomepageCommonService.LJII().LJJIZ(dismissListener);
                }

                @Override // X.InterfaceC787540Uo9
                public final boolean LIZIZ(Activity activity, NearbyPageType pageType, String from) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(from, "from");
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    if (!Intrinsics.areEqual(from, "from_set_user_visible_hint") && !Intrinsics.areEqual(from, "from_cold_boot")) {
                        return false;
                    }
                    HomepageCommonService.LJII().LJJIJL(activity);
                    return false;
                }
            });
            LowActiveUserGuide lowActiveUserGuide = this.Q;
            if (lowActiveUserGuide != null) {
                this.f2786O.LIZIZ(lowActiveUserGuide);
            } else {
                this.R = true;
            }
        }
        return this.f2786O;
    }

    public final void LLILZ() {
        String strLJIIJJI;
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            return;
        }
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            strLJIIJJI = C1006140cBF.LIZJ();
        } else {
            strLJIIJJI = C1006140cBF.LJIIJJI();
        }
        if (!TextUtils.isEmpty(this.f2785J) && this.f2785J.equals(strLJIIJJI)) {
            return;
        }
        TextUtils.isEmpty(this.f2785J);
        this.f2785J = strLJIIJJI;
    }

    @Override // X.C1012670cLm, X.AbstractC1017750cTy
    public final void handlePageResume() throws JSONException {
        super.handlePageResume();
        C1006580cBx.LIZ(this.o);
        ComponentCallbacks2 activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1000440c23 interfaceC1000440c23 = (InterfaceC1000440c23) C788130Up6.LJFF(InterfaceC1000440c23.class, (LifecycleOwner) activity);
            if (interfaceC1000440c23 != null) {
                interfaceC1000440c23.Ka1();
            }
            C1477805jh.LIZ((FragmentActivity) activity).b.setValue(Boolean.TRUE);
        }
        C1006580cBx.LIZ(this.o);
        wU();
    }

    @Override // X.C1012670cLm, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        LowActiveUserGuide lowActiveUserGuide = this.Q;
        if (lowActiveUserGuide != null) {
            EventBusWrapper.unregister(lowActiveUserGuide);
        }
        C1004290c8G c1004290c8G = this.S;
        if (c1004290c8G != null) {
            EventBusWrapper.unregister(c1004290c8G);
        }
        Disposable disposable = this.P;
        if (disposable != null && !disposable.isDisposed()) {
            this.P.dispose();
        }
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
        NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(nearbyPageType);
        if (nearbyLifecycleLIZ != null) {
            ((ArrayList) nearbyLifecycleLIZ.LIZIZ).remove(this);
        }
    }

    @Override // X.C1012670cLm, X.AbstractC1017750cTy, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() throws JSONException {
        super.onResume();
        ViewOnLayoutChangeListenerC1012680cLn viewOnLayoutChangeListenerC1012680cLn = this.f2797t;
        if (viewOnLayoutChangeListenerC1012680cLn != null) {
            viewOnLayoutChangeListenerC1012680cLn.LIZIZ(true);
        }
        C1006130cBE.LJ(getActivity(), this.U);
        LLILLL().LIZJ(getActivity(), "from_on_resume");
        if (this.T) {
            this.T = false;
        }
    }

    @Override // X.C1012670cLm, X.AbstractC1017750cTy, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onStop() {
        super.onStop();
        if (MainActivityTabServiceImpl.LJI().isUnderMainTab(getActivity()) && getUserVisibleHint() && AppMonitor.INSTANCE.isAppBackground()) {
            C1006580cBx.LIZJ(this.o);
        }
        C999990c1K.LIZ = false;
    }

    @Override // X.InterfaceC989490bkO
    public final void wU() {
        NewNearbyUndertakeManager newNearbyUndertakeManager = NewNearbyUndertakeManager.getInstance(NearbyPageType.TAB_NEARBY);
        if (newNearbyUndertakeManager != null && newNearbyUndertakeManager.getSubPage() != null) {
            NearbyOpenSubPageHandler subPage = newNearbyUndertakeManager.getSubPage();
            NearbyPageType pageType = NearbyPageType.TAB_NEARBY;
            subPage.getClass();
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            subPage.LJ(pageType, true, false);
        }
    }

    public final void LLILZIL() {
        NearbyDiamondCell[] nearbyDiamondCellArrLIZ;
        if (NearbyTabSingleClickExperiment.LIZIZ) {
            nearbyDiamondCellArrLIZ = new NearbyDiamondCell[0];
        } else {
            CrashlyticsWrapper.logExcludePoorDevice(4, "Diamond", " NearbyDiamondCell Default");
            try {
                nearbyDiamondCellArrLIZ = (NearbyDiamondCell[]) SettingsManager.getInstance().getValue("nearby_diamond_tab_defaults", NearbyDiamondCell[].class);
                if (nearbyDiamondCellArrLIZ == null || nearbyDiamondCellArrLIZ.length == 0) {
                    nearbyDiamondCellArrLIZ = C1006020cB3.LIZ();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not1.dia.nea146", "gcel", "java/lang/Throwable", ProfileManager.VERSION);
                nearbyDiamondCellArrLIZ = C1006020cB3.LIZ();
            }
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(nearbyDiamondCellArrLIZ));
        C1012570cLc c1012570cLc = this.A;
        if (c1012570cLc != null) {
            c1012570cLc.LLJJIJIL(arrayList);
        }
    }

    @Override // X.C1012670cLm, X.InterfaceC993950bra
    public final void i20(Exception exc) {
        super.i20(exc);
        LLILZIL();
    }

    @Override // X.AbstractC1017750cTy
    public final void handleHasMore(boolean z) {
        if (this.V) {
            return;
        }
        super.handleHasMore(z);
    }

    @Override // X.AbstractC1017750cTy
    public final void LLILL(C1004220c89 c1004220c89) {
        this.r = c1004220c89;
        C1004290c8G c1004290c8G = new C1004290c8G(this, c1004220c89, this.N);
        this.S = c1004290c8G;
        EventBusWrapper.register(c1004290c8G);
        c1004290c8G.LJ.bindModel(c1004290c8G.LJFF);
        c1004290c8G.LJ.LJJ(new C1015360cQ7());
    }

    @Override // X.C1012670cLm, X.AbstractC1979207iN
    public final void setUserVisibleHint(boolean z) throws JSONException {
        if (z == getUserVisibleHint()) {
            return;
        }
        super.setUserVisibleHint(z);
        if (z) {
            if (getActivity() != null && (getActivity() instanceof FragmentActivity)) {
                NearbyPageType pageType = NearbyPageType.TAB_NEARBY;
                Intrinsics.checkNotNullParameter(pageType, "pageType");
                if (!C999180c01.LIZ.LIZLLL(pageType)) {
                    CrashlyticsWrapper.log(4, "LocationPermission", "will show bubble");
                } else {
                    CrashlyticsWrapper.log(4, "LocationPermission", "not show bubble");
                }
            }
            if (getActivity() != null) {
                LLILLL().LIZJ(getActivity(), "from_set_user_visible_hint");
            }
            wU();
        }
        LowActiveUserGuide lowActiveUserGuide = this.Q;
        if (lowActiveUserGuide != null) {
            if (!z) {
                lowActiveUserGuide.LJII = false;
                lowActiveUserGuide.LJIIIIZZ = false;
            } else {
                return;
            }
        } else if (z) {
            return;
        }
        C1289380jY5.LJFF(1, "feed", "nearby", null);
    }

    @Override // X.AbstractC1017750cTy, X.C0XH9
    public final void showLoadError(Exception exc) {
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "feed", "nearby", null);
        C19353610gt.LIZIZ(this.o);
        if (!isViewValid()) {
            return;
        }
        C1006620cC1.LIZLLL();
        this.l.setRefreshing(false);
        if (!this.s && !this.V) {
            if (!this.W) {
                this.d.setVisibility(0);
                this.d.showError();
            }
        } else {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        }
        this.K = true;
    }

    @Override // X.C1012670cLm, X.InterfaceC993950bra
    public final void nQ(NearbySettingResponse nearbySettingResponse, C993750brG c993750brG) {
        super.nQ(nearbySettingResponse, c993750brG);
        if ((getActivity() instanceof InterfaceC1006050cB6) && !((InterfaceC1006050cB6) getActivity()).LIZ()) {
            return;
        }
        if (nearbySettingResponse != null) {
            List<String> list = nearbySettingResponse.preloadTimors;
            if (list != null && list.size() > 0) {
                Disposable disposable = this.P;
                if (disposable != null && !disposable.isDisposed()) {
                    this.P.dispose();
                }
                this.P = Schedulers.io().scheduleDirect(new ARunnableS356S0100000_20(nearbySettingResponse, 12), 2L, TimeUnit.SECONDS);
            }
            if (nearbySettingResponse.diamond != null) {
                return;
            }
        }
        LLILZIL();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0G80] */
    @Override // X.C1012670cLm, X.AbstractC1017750cTy, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        FeedItemList feedItemList;
        super.onLoadMoreResult(list, z);
        if (!isViewValid()) {
            return;
        }
        int size = list.size();
        C1004220c89 c1004220c89 = this.r;
        if (c1004220c89 == null || c1004220c89.getModel() == 0 || (feedItemList = (FeedItemList) c1004220c89.getModel().getData()) == null) {
            return;
        }
        FeedItemList feedItemList2 = new FeedItemList();
        feedItemList2.setPoiClassInfoStructList(feedItemList.getPoiClassInfoStructList());
        if (size > 20) {
            list = list.subList(size - 20, size);
        }
        feedItemList2.setItems(list);
        Task.callInBackground(new ACallableS118S0200000_23(this, feedItemList2, 10));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0G80] */
    @Override // X.C1012670cLm, X.AbstractC1017750cTy, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        FeedItemList feedItemList;
        LowActiveUserGuide.LJIILIIL = true;
        this.V = false;
        this.K = false;
        C1004220c89 c1004220c89 = this.r;
        if (c1004220c89 != null && c1004220c89.getModel() != 0 && this.f2797t != null && c1004220c89.getModel().getData() != null && (feedItemList = (FeedItemList) c1004220c89.getModel().getData()) != null) {
            Task.callInBackground(new ACallableS118S0200000_23(this, feedItemList, 10));
        }
        super.onRefreshResult(list, z);
        C1006130cBE.LJ(getActivity(), this.U);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb  */
    @Override // X.C1012670cLm, X.InterfaceC1002270c50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.NearbyCities.CityBean r10, int r11) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1006000cB1.LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean, int):void");
    }

    @Override // X.C1012670cLm, X.AbstractC1017760cTz, X.AbstractC1017750cTy, X.AbstractC1017770cU0, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(final View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r22);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r07);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3___res_0x7f0ac439);
        if (MainPageExperimentServiceImpl.LJI().LIZ() && !(getActivity() instanceof InterfaceC1006050cB6)) {
            int statusBarHeight = UIUtils.getStatusBarHeight(getContext()) + getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
            layoutParams.height = statusBarHeight;
            layoutParams2.height = statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
            imageView.setVisibility(0);
            Context context = getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            imageView.setImageDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
        } else {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
        if (MainPageExperimentServiceImpl.LJI().LJFF() && !(getActivity() instanceof InterfaceC1006050cB6)) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Activity activity = getActivity();
            c14he.getClass();
            layoutParams3.height = C14HE.LJ(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u);
        if (!MainPageExperimentServiceImpl.LJI().LJFF() && !(getActivity() instanceof InterfaceC1006050cB6)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getFragment().requireContext(), R.color.BGPrimary);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 16777215 & iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        this.Q = new LowActiveUserGuide(this, view);
        if (this.R) {
            LLILLL().LIZIZ(this.Q);
            LLILLL().LIZJ(getActivity(), "from_on_view_created");
            this.R = false;
        }
        if (getActivity() instanceof InterfaceC1006050cB6) {
            this.j.setPadding(0, 0, 0, 0);
        } else {
            this.j.setPadding(0, 0, 0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f07070d));
        }
        if (C1003020c6D.LIZ()) {
            this.d.setForceDarkTheme(Boolean.TRUE);
            DmtStatusView dmtStatusView = this.d;
            Context context2 = getContext();
            Intrinsics.checkNotNullParameter(context2, "context");
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        this.e.addOnScrollListener(new ASListenerS14S0100000_23(this, 22));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.e.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cB2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                PageLoadReporter.LJIJJLI(this.a.o).LIZLLL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.e.getViewTreeObserver(), this);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        if (MainPageExperimentServiceImpl.LJI().LJFF()) {
            String eventType = this.o;
            new Object() { // from class: X.0cB5
            };
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            AutoRefreshType type = AutoRefreshType.NONE;
            Intrinsics.checkNotNullParameter(type, "type");
        }
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
        NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(nearbyPageType);
        if (nearbyLifecycleLIZ != null) {
            ((ArrayList) nearbyLifecycleLIZ.LIZIZ).add(this);
        }
        SharkMobHelper.LIZJ("unexpected_reach", "StaggeredNearbyFeedFragmentPanel#onViewCreated", "", null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0cB4] */
    public C1006000cB1(InterfaceC1477705jg interfaceC1477705jg, InterfaceC1017920cUF interfaceC1017920cUF, int i) {
        super(interfaceC1477705jg, interfaceC1017920cUF);
        this.I = new int[2];
        this.L = true;
        this.T = true;
        this.U = new C0L2B() { // from class: X.0cB4
            @Override // X.C0L2B
            public final void onPermissionDenied() {
            }

            @Override // X.C0L2B
            public final void onPermissionGranted() {
                EventBusWrapper.post(new C994460bsP());
            }
        };
        this.V = false;
        this.W = false;
        this.N = i;
        SharkMobHelper.LIZJ("unexpected_reach", "StaggeredNearbyFeedFragmentPanel#init", "", null);
    }

    @Override // X.C1012670cLm, X.AbstractC1017760cTz, X.AbstractC1970207gv
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SharkMobHelper.LIZJ("unexpected_reach", "StaggeredNearbyFeedFragmentPanel#onCreateView", "", null);
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (C1003020c6D.LIZ() && viewOnCreateView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.i53);
            Context context = getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        return viewOnCreateView;
    }
}
