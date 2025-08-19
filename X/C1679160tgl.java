package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.innerflow.di.CloseInnerFeedPageEvent;
import com.bytedance.android.ec.innerflow.di.IProductFlowCallback;
import com.bytedance.android.ec.innerflow.di.InnerFlowClose;
import com.bytedance.android.ec.innerflow.di.InnerFlowEvent;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.event.RouteToHomepageMallEvent;
import com.bytedance.android.shopping.feed.model.FullProductFlowConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.presenter.FullProductFlowPageAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowModel;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowPanel;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.widget.FullProductGuideSlideView;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0tgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679160tgl extends C140Z<C1006930cCW> implements InterfaceC21013084y<Aweme> {
    public static final /* synthetic */ int G = 0;
    public C1679190tgo A;
    public FullProductFlowModel B;
    public IProductFlowCallback C;
    public Fragment D;
    public C1679210tgq E;
    public View v;
    public FullProductFlowPanel w;
    public boolean x = true;
    public boolean y = true;
    public boolean z = true;
    public final FeedParam F = new FeedParam();

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/fullproductflow/FullProductFlowFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FullProductFlowFragment";
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        TV();
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        return new C1006930cCW(this);
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return SV();
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return SV();
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        this.z = false;
        super.onPause();
    }

    public final FullProductFlowPanel SV() {
        FullProductFlowPanel fullProductFlowPanel = this.w;
        if (fullProductFlowPanel != null) {
            return fullProductFlowPanel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFragmentPanel");
        return null;
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return SV().getCurFeedViewHolder();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        this.z = true;
        SV().setUserVisibleHint(true);
        super.onResume();
    }

    @Override // X.C140Z
    public final boolean BV() {
        T t2;
        AbstractC1023460cdB abstractC1023460cdB;
        if (!super.BV() || (t2 = this.r) == 0 || (abstractC1023460cdB = (AbstractC1023460cdB) t2.getModel()) == null || !abstractC1023460cdB.isHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z
    public final boolean NV() {
        C1006930cCW c1006930cCW = (C1006930cCW) this.r;
        if (c1006930cCW != null) {
            c1006930cCW.a = true;
        }
        TV();
        T t2 = this.r;
        if (t2 != 0) {
            return t2.isLoading();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, SV());
        return sparseArrayRegisterComponents;
    }

    public final void TV() {
        T t2;
        if (SV().b2 != null && (t2 = this.r) != 0) {
            t2.sendRequest(4, new C1679250tgu());
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        SV().onDestroyView();
        Context context = getContext();
        if (context != null) {
            C1994307ko.b.getClass();
            FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
            feedParamLIZ.setPreviousPage(this.F.getPreviousPage());
            feedParamLIZ.setEventType(this.F.getEventType());
        }
    }

    public final JSONObject RV() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        View view = this.v;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        PageFinder pageFinderVia = PageFinder.via(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0vm_res_0x7f0aaedd));
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams("a1.b84174.c998135.d31584", pageFinderVia).entrySet()) {
            jSONObject.putOpt(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        SV().handlePageStop(z);
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        SV().setUserVisibleHint(z);
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        C1679210tgq c1679210tgq = this.E;
        if (c1679210tgq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullProductFlowParam");
            c1679210tgq = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b84174", c1679210tgq.LIZIZ);
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            if (z) {
                SV().tryResumePlay();
            } else {
                SV().handlePageResume();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseProductFeedPageEvent(CloseInnerFeedPageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ProductFlowFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCloseProductFeedPageEvent: ");
        sb.append(event);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.04u4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new InnerFlowClose());
                }
            }, 500L);
        }
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        if (context == null) {
            return null;
        }
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1643);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS40S0100000_2);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        Intrinsics.checkNotNull(aCListenerS62S0100000_25LJFF);
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS62S0100000_25LJFF);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        return dmtStatusView;
    }

    @Override // X.C1B2O
    public final void initArguments(Bundle bundle) {
        super.initArguments(bundle);
        if (getArguments() != null) {
            FullProductFlowPanel fullProductFlowPanelSV = SV();
            C1679210tgq c1679210tgq = this.E;
            C1679210tgq c1679210tgq2 = null;
            if (c1679210tgq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullProductFlowParam");
                c1679210tgq = null;
            }
            fullProductFlowPanelSV.getClass();
            Intrinsics.checkNotNullParameter(c1679210tgq, "<set-?>");
            fullProductFlowPanelSV.b2 = c1679210tgq;
            FullProductFlowPanel fullProductFlowPanelSV2 = SV();
            C1679210tgq c1679210tgq3 = this.E;
            if (c1679210tgq3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullProductFlowParam");
            } else {
                c1679210tgq2 = c1679210tgq3;
            }
            FeedParam feedParam = new FeedParam();
            feedParam.setEventType(c1679210tgq2.LIZ);
            feedParam.setPreviousPage("");
            fullProductFlowPanelSV2.setParam(feedParam);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseProductFeedPageByMallEvent(RouteToHomepageMallEvent event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.INSTANCE.tag("ProductFlowFragment").i("onCloseProductFeedPageByMallEvent: " + event + ", fragment isActive: " + isActive());
        try {
            if (!isActive() && (view = getView()) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04u3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EventBusWrapper.post(new InnerFlowClose());
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ful4.ful10", "oclopro5fepagbmale", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        String string;
        Serializable serializable;
        FullProductFlowConfig fullProductFlowConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        C1679210tgq c1679210tgq = new C1679210tgq();
        c1679210tgq.LIZ = "immersive_product_flow_page";
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        c1679210tgq.LIZIZ = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("full_product_flow_config");
        } else {
            serializable = null;
        }
        if (serializable instanceof FullProductFlowConfig) {
            fullProductFlowConfig = (FullProductFlowConfig) serializable;
        } else {
            fullProductFlowConfig = null;
        }
        c1679210tgq.LIZJ = fullProductFlowConfig;
        this.E = c1679210tgq;
        this.d = "immersive_product_flow_page";
        C1679210tgq c1679210tgq2 = this.E;
        if (c1679210tgq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullProductFlowParam");
            c1679210tgq2 = null;
        }
        C1679210tgq c1679210tgq3 = this.E;
        if (c1679210tgq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullProductFlowParam");
            c1679210tgq3 = null;
        }
        FeedParam feedParam = new FeedParam();
        feedParam.setEventType(c1679210tgq3.LIZ);
        feedParam.setPreviousPage("");
        this.w = new FullProductFlowPanel(c1679210tgq2, feedParam);
        super.onAttach(context);
        C1679190tgo c1679190tgo = (C1679190tgo) ViewModelProviders.of(this).get(C1679190tgo.class);
        this.A = c1679190tgo;
        if (c1679190tgo != null) {
            C1679210tgq param = this.E;
            if (param == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullProductFlowParam");
                param = null;
            }
            Intrinsics.checkNotNullParameter(param, "param");
            c1679190tgo.a.postValue(param);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && ((C1994307ko) ViewModelProviders.of(activity).get(C1994307ko.class)).a != null) {
            C1994307ko.b.getClass();
            FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
            this.F.setEventType(feedParamLIZ.getEventType());
            this.F.setPreviousPage(feedParamLIZ.getPreviousPage());
            feedParamLIZ.setPreviousPage(feedParamLIZ.getEventType());
            feedParamLIZ.setEventType("immersive_product_flow_page");
        } else {
            C562730LvQ c562730LvQ = C1994307ko.b;
            FeedParam feedParam2 = new FeedParam();
            feedParam2.setEventType("immersive_product_flow_page");
            c562730LvQ.getClass();
            C562730LvQ.LIZIZ(context, feedParam2);
        }
        IProductFlowCallback iProductFlowCallback = this.C;
        if (iProductFlowCallback != null) {
            iProductFlowCallback.setOnBackPressListener(new ALambdaS864S0100000_33(this, 182));
        }
    }

    @Subscribe
    public final void innerFlowEvent(InnerFlowEvent event) {
        IProductFlowCallback iProductFlowCallback;
        Intrinsics.checkNotNullParameter(event, "event");
        FullProductFlowPanel fullProductFlowPanelSV = SV();
        boolean z = event.LIZ;
        Iterator it = ((ArrayList) fullProductFlowPanelSV.G3).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(z));
        }
        FullProductFlowPageAdapter fullProductFlowPageAdapterLLLZZ = fullProductFlowPanelSV.LLLZZ();
        if (fullProductFlowPageAdapterLLLZZ != null) {
            if (z) {
                View viewLJJLL = fullProductFlowPageAdapterLLLZZ.LJJLL(1);
                if (viewLJJLL != null) {
                    viewLJJLL.setTranslationY(-fullProductFlowPageAdapterLLLZZ.LJJLJLI());
                }
            } else {
                View viewLJJLL2 = fullProductFlowPageAdapterLLLZZ.LJJLL(1);
                if (viewLJJLL2 != null) {
                    viewLJJLL2.setTranslationY(-fullProductFlowPageAdapterLLLZZ.LJJLJLI());
                }
                View viewLJJLL3 = fullProductFlowPageAdapterLLLZZ.LJJLL(1);
                if (viewLJJLL3 != null) {
                    viewLJJLL3.setTranslationZ(1.0f);
                }
            }
        }
        fullProductFlowPanelSV.C3 = z;
        if (z) {
            View view = fullProductFlowPanelSV.C2;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeTipBar");
                view = null;
            }
            view.setVisibility(8);
            View view2 = fullProductFlowPanelSV.v2;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topArea");
                view2 = null;
            }
            ViewExKt.LIZJ(C047S.LIZ(44), view2);
            View view3 = fullProductFlowPanelSV.y2;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                view3 = null;
            }
            view3.setVisibility(0);
            if (fullProductFlowPanelSV.V2 == 0 && fullProductFlowPanelSV.T2) {
                FullProductGuideSlideView fullProductGuideSlideView = fullProductFlowPanelSV.x2;
                if (fullProductGuideSlideView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideView");
                    fullProductGuideSlideView = null;
                }
                fullProductGuideSlideView.setVisibility(0);
            } else {
                FullProductGuideSlideView fullProductGuideSlideView2 = fullProductFlowPanelSV.x2;
                if (fullProductGuideSlideView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideView");
                    fullProductGuideSlideView2 = null;
                }
                fullProductGuideSlideView2.setVisibility(8);
            }
        } else {
            View view4 = fullProductFlowPanelSV.v2;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topArea");
                view4 = null;
            }
            ViewExKt.LIZJ(C047S.LIZ(10), view4);
            View view5 = fullProductFlowPanelSV.y2;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeView");
                view5 = null;
            }
            view5.setVisibility(8);
            View view6 = fullProductFlowPanelSV.C2;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swipeTipBar");
                view6 = null;
            }
            view6.setVisibility(0);
        }
        this.o.setNestedScrollingEnabled(false);
        if (this.y) {
            IProductFlowCallback iProductFlowCallback2 = this.C;
            if (iProductFlowCallback2 != null) {
                iProductFlowCallback2.logFullProductFlowPageSlide(null);
            }
            Context context = getContext();
            if (context != null && (iProductFlowCallback = this.C) != null) {
                iProductFlowCallback.logShowCartEntranceEvent(context, null, RV(), "full_screen");
            }
            this.y = false;
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C0G80 model;
        IProductFlowCallback iProductFlowCallback;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.v = view;
        SV().getPageType();
        FullProductFlowModel fullProductFlowModel = new FullProductFlowModel(this);
        fullProductFlowModel.a = this.C;
        this.B = fullProductFlowModel;
        T t2 = this.r;
        if (t2 != 0) {
            t2.bindModel(fullProductFlowModel);
        }
        T t3 = this.r;
        if (t3 != 0) {
            t3.LJJ(SV());
        }
        T t4 = this.r;
        if (t4 != 0) {
            t4.LJJJJL(SV());
        }
        C1006930cCW c1006930cCW = (C1006930cCW) this.r;
        if (c1006930cCW != null) {
            FullProductFlowPanel preLoadView = SV();
            Intrinsics.checkNotNullParameter(preLoadView, "preLoadView");
            c1006930cCW.b = preLoadView;
        }
        SV().onViewCreated(view, bundle);
        FullProductFlowPanel fullProductFlowPanelSV = SV();
        T t5 = this.r;
        if (t5 != 0) {
            model = t5.getModel();
        } else {
            model = null;
        }
        fullProductFlowPanelSV.setViewModel(model);
        SV().LLLLLLZ(this);
        SV().setCheckLoadMoreListener(this);
        SV().setDeleteItemListener(this);
        SV().setInsertItemListener(this);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(false);
            this.o.setCanTouchForLimit(false);
            this.o.setEnabled(false);
        }
        this.o.setNestedScrollingEnabled(false);
        LoadMoreFrameLayout loadMoreFrameLayout = this.l;
        if (loadMoreFrameLayout != null) {
            loadMoreFrameLayout.setInterceptPredicate(new InterfaceC1313910kBe() { // from class: X.0tgr
                @Override // X.InterfaceC1313910kBe
                public final boolean enableIntercept() {
                    return false;
                }
            });
        }
        T t6 = this.r;
        if (t6 != 0) {
            t6.sendRequest(1, new C1679250tgu());
        }
        ((C1006930cCW) this.r).a = true;
        SV().b = true;
        T t7 = this.r;
        if (t7 != 0) {
            ((FullProductFlowModel) t7.getModel()).LJIILIIL();
        }
        EventBusWrapper.register(this);
        SV().feedOverScroller().LIZ();
        SV().getViewPager().LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0tgn
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 1) {
                    C1679160tgl c1679160tgl = this.a;
                    if (c1679160tgl.x) {
                        c1679160tgl.x = false;
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (i != 0) {
                    this.a.o.setNestedScrollingEnabled(true);
                } else {
                    this.a.o.setNestedScrollingEnabled(false);
                }
            }
        });
        IProductFlowCallback iProductFlowCallback2 = this.C;
        if (iProductFlowCallback2 != null) {
            iProductFlowCallback2.setTracker(getContext(), BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this)));
        }
        C1679190tgo c1679190tgo = this.A;
        if (c1679190tgo != null && (qArchLiveData = c1679190tgo.b) != null) {
            qArchLiveData.observe(this, new C05KQ(new ALambdaS898S0100000_14(this, 509)));
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity).g;
            c2209381BSj.LIZ("page_root");
            c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
        }
        Context context = getContext();
        if (context != null && (iProductFlowCallback = this.C) != null) {
            iProductFlowCallback.logShowCartEntranceEvent(context, null, RV(), "half_screen");
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0748, viewGroup, false);
    }
}
