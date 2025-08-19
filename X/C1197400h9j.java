package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeelGoodInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ShowSearchMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.vision.model.data.CardItemList;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.ResultPanelStatus;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppBarStateChangeListener;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchCoordinatorLayout;
import com.ss.android.ugc.aweme.search.vision.util.CachalotAsyncRenderHelper;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.search.vision.videosearch.view.VideoDefaultStatusView;
import com.ss.android.ugc.aweme.settings.PhotoSearchLynxCardAsyncRenderAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.CachalotExtendsKt;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.ALambdaS1S0130000_26;
import kotlin.jvm.internal.ALambdaS597S0200000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0h9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197400h9j extends PhotoSearchBaseFragment implements C0Z51, C0Z7H, C0Z7G, C0Z53, C0Y11, InterfaceC890040Yp5 {
    public static final /* synthetic */ int H0 = 0;
    public IHittingArea A;
    public a0 B;
    public boolean C;
    public boolean D;
    public boolean E;
    public String F;
    public String G;
    public Function0<Unit> H;
    public InterfaceC1198170hAy I;

    /* renamed from: J, reason: collision with root package name */
    public C1192520h1r f3044J;
    public boolean L;
    public int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public FrameLayout f3045O;
    public C1193370h3E R;
    public ViewGroup S;
    public FrameLayout T;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f3047Y;
    public C1198020hAj d;
    public ViewGroup e;
    public C1197420h9l f;
    public C1189180gwT g;
    public ViewGroup h;
    public C0ZF3 j;
    public VideoDefaultStatusView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public AppBarLayout f3048m;
    public C1199340hCr n;
    public C1197500h9t o;
    public ISearchCommonMobParamProvider p;
    public ViewGroup q;
    public ViewGroup r;
    public C0YM8 s;

    /* renamed from: t, reason: collision with root package name */
    public PhotoSearchCoordinatorLayout f3049t;
    public SearchKeywordViewModel u;
    public SelectStatusViewModel v;
    public C1188100guj w;
    public CoroutineScope x;
    public C877790YOw y;
    public final String z = UGCMonitor.TYPE_PHOTO;
    public final C0ZKJ K = new Runnable() { // from class: X.0ZKJ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C0ZF3 c0zf3;
            C1197400h9j c1197400h9j = this.a;
            if (!c1197400h9j.isDestroyed() && (c0zf3 = c1197400h9j.j) != null) {
                Iterator it = ((ArrayList) c0zf3.U(InterfaceC2422821JmH.class)).iterator();
                while (it.hasNext() && !((InterfaceC2422821JmH) it.next()).LJJJJ(false)) {
                }
            }
        }
    };
    public boolean P = true;
    public boolean Q = true;
    public final AObjectS164S0100000_26 U = new AObjectS164S0100000_26(this, 191);
    public final C1193950h4A V = new InterfaceC1182950gmQ() { // from class: X.0h4A
        @Override // X.InterfaceC1182950gmQ
        public final boolean k() {
            return false;
        }

        @Override // X.InterfaceC1182950gmQ
        public final void l() {
        }

        @Override // X.InterfaceC1182950gmQ
        public final View m() {
            return null;
        }

        @Override // X.InterfaceC1182950gmQ
        public final void n(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        @Override // X.InterfaceC1182950gmQ
        public final View o() {
            return null;
        }

        @Override // X.InterfaceC1182950gmQ
        public final void p() {
        }

        @Override // X.InterfaceC1182950gmQ
        public final View getItemView() {
            C1199340hCr c1199340hCr = this.a.n;
            if (c1199340hCr == null) {
                return new View(this.a.requireContext());
            }
            return c1199340hCr;
        }

        @Override // X.InterfaceC1182950gmQ
        public final View q() {
            C1199340hCr c1199340hCr = this.a.n;
            if (c1199340hCr == null) {
                return new View(this.a.requireContext());
            }
            return c1199340hCr;
        }
    };
    public final C1184270goY W = new InterfaceC1182630glu() { // from class: X.0goY
        @Override // X.InterfaceC1182630glu
        public final void LIZ(int i, boolean z) {
        }

        @Override // X.InterfaceC1182630glu
        public final int LIZIZ() {
            return 0;
        }

        @Override // X.InterfaceC1182630glu
        public final void LJ(C1182750gm6 param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // X.InterfaceC1182630glu
        public final void LJFF(boolean z) {
        }

        @Override // X.InterfaceC1182630glu
        @Deprecated(message = "不要直接获取RV，容器化不支持了")
        public final RecyclerView getRecyclerView() {
            return null;
        }

        @Override // X.InterfaceC1182630glu
        public final Fragment getFragment() {
            return this.LIZ;
        }

        @Override // X.InterfaceC1182630glu
        public final View LIZLLL() {
            return this.LIZ.getView();
        }

        @Override // X.InterfaceC1182630glu
        public final View LJI() {
            View view;
            C0ZF3 c0zf3 = this.LIZ.j;
            if (c0zf3 != null) {
                view = c0zf3.b;
            } else {
                view = null;
            }
            Intrinsics.checkNotNull(view);
            return view;
        }

        @Override // X.InterfaceC1182630glu
        public final Integer getFilterOffsetPanY(View feedView) {
            Intrinsics.checkNotNullParameter(feedView, "feedView");
            return null;
        }

        @Override // X.InterfaceC1182630glu
        public final void LIZJ(SearchResultParam searchResultParam) {
            String sortParams;
            Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
            List<JSONObject> filterOptionTotalList = null;
            if (commodityResultParam != null && (sortParams = commodityResultParam.getSortParams()) != null && !StringsKt__StringsKt.isBlank(sortParams)) {
                try {
                    CommodityResultParam commodityResultParamCopy = searchResultParam.getCommodityResultParam().copy();
                    JSONObject jSONObject = new JSONObject(sortParams);
                    jSONObject.put("is_hidden", false);
                    commodityResultParamCopy.setSortParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
                    if (commodityResultParam2 != null) {
                        filterOptionTotalList = commodityResultParam2.getFilterOptionTotalList();
                    }
                    commodityResultParamCopy.setFilterOptionTotalList(filterOptionTotalList);
                    commodityResultParamCopy.setIsHidden(searchResultParam.getCommodityResultParam().getIsHidden());
                    this.LIZ.FV(commodityResultParamCopy);
                    this.LIZ.AV();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.vid33.VideoSearchResultFragment$mSelectsHost$1", "search", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    };

    /* renamed from: X, reason: collision with root package name */
    public final C1184260goX f3046X = new C0ZFX() { // from class: X.0goX
        @Override // X.C0ZFX
        public final int LIZ(int i) {
            WeakReference<InterfaceC1182950gmQ> weakReference;
            InterfaceC1182950gmQ interfaceC1182950gmQ;
            float f = SelectStatusViewModel.o;
            SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(this.LIZ.getContext());
            if (selectStatusViewModelLIZ == null || (weakReference = selectStatusViewModelLIZ.g) == null || (interfaceC1182950gmQ = weakReference.get()) == null) {
                return 0;
            }
            if (i > 0) {
                return interfaceC1182950gmQ.getItemView().getHeight();
            }
            View viewO = interfaceC1182950gmQ.o();
            if (viewO == null) {
                return 0;
            }
            return interfaceC1182950gmQ.getItemView().getHeight() - viewO.getHeight();
        }
    };
    public final C1189280gwd Z = new JsEventSubscriber() { // from class: X.0gwd
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            ResultPanelStatus resultPanelPattern;
            FragmentActivity activity;
            PhotoSearchUIConfig photoSearchUIConfig;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            C1189180gwT c1189180gwT = this.a.g;
            if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
                resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
            } else {
                resultPanelPattern = null;
            }
            if (resultPanelPattern != ResultPanelStatus.HALFSCREEN) {
                FragmentActivity activity2 = this.a.getActivity();
                if (activity2 != null && !activity2.isDestroyed() && (activity = this.a.getActivity()) != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            this.a.getClass();
        }
    };

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
    }

    @Override // X.C0Z51
    public final void Vf0(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z53
    public final String cx() {
        return "search_photo";
    }

    @Override // X.C0Z7G
    public final boolean d0() {
        return true;
    }

    @Override // X.C0Z53
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/videosearch/VideoSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoSearchResultFragment";
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.C0Z51
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0Z51
    public final void showLoadLatestLoading() {
    }

    /* JADX WARN: Type inference failed for: r10v8, types: [X.0Y3t, X.0YOw] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        View dmtLoadingLayout;
        C1197500h9t c1197500h9t;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        View view2;
        C1197500h9t c1197500h9t2;
        View view3;
        C0ZF3 c0zf3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PhotoEnterModel photoEnterModel3;
        String enterFrom;
        Context context;
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData;
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        Context context2;
        PhotoSearchAppbarLayout photoSearchAppbarLayout;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig2;
        PhotoSearchUIConfig photoSearchUIConfig3;
        C0ZF3 c0zf3LIZIZ;
        String searchType;
        C0ZF3 c0zf32;
        PhotoEnterModel photoEnterModel4;
        ViewGroup viewGroup;
        AsyncVhManager<FeedStructModel> asyncVhManagerLLZZZIL;
        PhotoSearchUIConfig photoSearchUIConfig4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                Intent intent = activity2.getIntent();
                this.F = intent != null ? intent.getStringExtra("aweme_id") : null;
                Intent intent2 = activity2.getIntent();
                this.G = intent2 != null ? intent2.getStringExtra("strategy") : null;
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                this.f = (C1197420h9l) ViewModelProviders.of(activity3).get(C1197420h9l.class);
                C1189180gwT c1189180gwTLIZIZ = C0YNI.LIZIZ(activity3);
                this.g = c1189180gwTLIZIZ;
                C1197420h9l c1197420h9l = this.f;
                if (c1197420h9l != null) {
                    c1197420h9l.d = c1189180gwTLIZIZ != null ? c1189180gwTLIZIZ.a : null;
                }
            }
            C1197420h9l c1197420h9l2 = this.f;
            if (c1197420h9l2 != null) {
                c1197420h9l2.f3050m = System.currentTimeMillis();
            }
            C1197420h9l c1197420h9l3 = this.f;
            if (c1197420h9l3 != null) {
                List<String> list = C1199750hDW.LIZ;
                String strLIZIZ = C1199750hDW.LIZIZ(getParentFragment());
                Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                c1197420h9l3.x = strLIZIZ;
            }
            C1189180gwT c1189180gwT2 = this.g;
            this.N = (c1189180gwT2 == null || (photoSearchUIConfig4 = c1189180gwT2.b) == null) ? false : photoSearchUIConfig4.getNoCropImage();
            this.d = (C1198020hAj) ViewModelProviders.of(activity).get(C1198020hAj.class);
            C1197900hAX.LIZ(activity);
            SearchKeywordViewModel searchKeywordViewModel = (SearchKeywordViewModel) ViewModelProviders.of(activity).get(SearchKeywordViewModel.class);
            searchKeywordViewModel.Yk1().setValue(new C899580ZAr(null, null, null, 7));
            this.u = searchKeywordViewModel;
            float f = SelectStatusViewModel.o;
            SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(activity);
            if (selectStatusViewModelLIZ != null) {
                SearchKeywordViewModel searchKeywordViewModel2 = this.u;
                Intrinsics.checkNotNull(searchKeywordViewModel2);
                selectStatusViewModelLIZ.al1(searchKeywordViewModel2, this.W);
                selectStatusViewModelLIZ.g = new WeakReference<>(this.V);
            } else {
                selectStatusViewModelLIZ = null;
            }
            this.v = selectStatusViewModelLIZ;
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            this.I = iCommodityBusinessServiceLIZ != null ? iCommodityBusinessServiceLIZ.LJJIJLIJ(activity) : null;
            this.f3044J = C1192530h1s.LIZ(activity);
        }
        EventBusWrapper.register(this);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihx);
        this.k = (VideoDefaultStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uiz);
        this.S = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_s_res_0x7f0a9199);
        if (C1178790gfi.LJ(getContext())) {
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3720);
            Context context3 = getContext();
            if (context3 != null) {
                C1214150hak.LJIIIIZZ(this.k, 0);
                VideoDefaultStatusView videoDefaultStatusView = this.k;
                if (videoDefaultStatusView != null) {
                    C1197940hAb c1197940hAb = new C1197940hAb(getContext());
                    Boolean bool = Boolean.TRUE;
                    C04D0 c04d0 = new C04D0(context3, bool, null);
                    c1197940hAb.LIZIZ = c04d0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04d0, new FrameLayout.LayoutParams(-1, -1));
                    C04D0 c04d02 = new C04D0(context3, bool, null);
                    c1197940hAb.LIZJ = c04d02;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04d02, new FrameLayout.LayoutParams(-1, -1));
                    C04D0 c04d03 = new C04D0(context3, Boolean.FALSE, aCListenerS40S0100000_2);
                    c1197940hAb.LIZLLL = c04d03;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04d03, new FrameLayout.LayoutParams(-1, -1));
                    DmtLoadingLayout dmtLoadingLayout2 = new DmtLoadingLayout(context3);
                    c1197940hAb.LIZ = dmtLoadingLayout2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout2, new FrameLayout.LayoutParams(-1, -1));
                    videoDefaultStatusView.LIZIZ(c1197940hAb);
                }
                VideoDefaultStatusView videoDefaultStatusView2 = this.k;
                if (videoDefaultStatusView2 != null) {
                    videoDefaultStatusView2.setPanelViewModel(this.d);
                }
            }
        } else {
            Context context4 = getContext();
            if (context4 != null) {
                C1189180gwT c1189180gwT3 = this.g;
                if (Utils.LJIILJJIL(c1189180gwT3 != null ? c1189180gwT3.a : null)) {
                    dmtLoadingLayout = new C1355405Cb(context4);
                } else {
                    dmtLoadingLayout = new DmtLoadingLayout(context4);
                }
                VideoDefaultStatusView videoDefaultStatusView3 = this.k;
                if (videoDefaultStatusView3 != null) {
                    C1197940hAb c1197940hAb2 = new C1197940hAb(getContext());
                    C1056803xz c1056803xz = new C1056803xz(context4);
                    c1197940hAb2.LIZIZ = c1056803xz;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1056803xz, new FrameLayout.LayoutParams(-1, -1));
                    String string = getString(R.string.__res_0x7f11786b);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = getString(R.string.__res_0x7f11786a);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = getString(R.string.__res_0x7f116228);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    C1065203zL c1065203zL = new C1065203zL(context4, string, string2, string3);
                    c1065203zL.setMOnClickListener(new ACListenerS40S0100000_2(this, 3718));
                    c1197940hAb2.LIZJ = c1065203zL;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1065203zL, new FrameLayout.LayoutParams(-1, -1));
                    String string4 = getString(R.string.__res_0x7f11786d);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String string5 = getString(R.string.__res_0x7f11786c);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String string6 = getString(R.string.__res_0x7f116228);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    C1065203zL c1065203zL2 = new C1065203zL(context4, string4, string5, string6);
                    c1065203zL2.setMOnClickListener(new ACListenerS40S0100000_2(this, 3719));
                    c1197940hAb2.LIZLLL = c1065203zL2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1065203zL2, new FrameLayout.LayoutParams(-1, -1));
                    c1197940hAb2.LIZ = dmtLoadingLayout;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
                    videoDefaultStatusView3.LIZIZ(c1197940hAb2);
                }
                VideoDefaultStatusView videoDefaultStatusView4 = this.k;
                if (videoDefaultStatusView4 != null) {
                    videoDefaultStatusView4.setPanelViewModel(this.d);
                }
            }
        }
        Context context5 = getContext();
        String str = "";
        if (context5 != null) {
            if (C1193820h3x.LIZ()) {
                C876030YIc.LJ = hashCode();
            }
            if (PhotoSearchLynxCardAsyncRenderAB.INSTANCE.enable()) {
                C0ZET c0zet = C900620ZEr.LIZ;
                CachalotContext cachalotContext = new CachalotContext(c0zet, this.z, context5);
                CachalotAsyncRenderHelper.LIZ(cachalotContext, this.z);
                c0zf3LIZIZ = (C0ZF3) c0zet.LIZ(cachalotContext, null, "cachalot.container.standard");
                if (c0zf3LIZIZ != null && (asyncVhManagerLLZZZIL = c0zf3LIZIZ.LLZZZIL()) != null) {
                    asyncVhManagerLLZZZIL.LJFF();
                }
            } else {
                c0zf3LIZIZ = CachalotExtendsKt.LIZIZ(C900620ZEr.LIZ, this.z, context5);
            }
            this.j = c0zf3LIZIZ;
            if (c0zf3LIZIZ != null) {
                CachalotContext cachalotContext2 = c0zf3LIZIZ.k;
                Intrinsics.checkNotNull(cachalotContext2);
                if (cachalotContext2 != null) {
                    cachalotContext2.LJFF = this;
                }
            }
            C0ZF3 c0zf33 = this.j;
            if (c0zf33 != null) {
                c0zf33.N(this);
            }
            C0ZF3 c0zf34 = this.j;
            if (c0zf34 != null) {
                ViewGroup viewGroup2 = this.h;
                Intrinsics.checkNotNull(viewGroup2);
                c0zf34.LJJ(viewGroup2);
            }
            C0ZF3 c0zf35 = this.j;
            if (c0zf35 != null) {
                c0zf35.j = this;
            }
            SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(this);
            if (searchFluencyMonitorLIZ != null) {
                searchFluencyMonitorLIZ.j = UGCMonitor.TYPE_PHOTO;
                FragmentActivity activity4 = getActivity();
                searchFluencyMonitorLIZ.k = activity4 != null ? activity4.getWindow() : null;
                C0ZF3 c0zf36 = this.j;
                if (c0zf36 != null) {
                    searchFluencyMonitorLIZ.bl1(c0zf36);
                }
            }
            C0ZF3 c0zf37 = this.j;
            if (c0zf37 != null) {
                CachalotContext cachalotContext3 = c0zf37.k;
                Intrinsics.checkNotNull(cachalotContext3);
                if (cachalotContext3 != null) {
                    cachalotContext3.LIZ(String.class, "labelName", AFLambdaS324S0000000_26.get$arr$(902));
                }
            }
            C0ZF3 c0zf38 = this.j;
            if (c0zf38 != null) {
                CachalotContext cachalotContext4 = c0zf38.k;
                Intrinsics.checkNotNull(cachalotContext4);
                if (cachalotContext4 != null) {
                    cachalotContext4.LIZIZ(InterfaceC890040Yp5.class, new ALambdaS857S0100000_26(this, 1020));
                }
            }
            C0ZF3 c0zf39 = this.j;
            if (c0zf39 != null) {
                CachalotContext cachalotContext5 = c0zf39.k;
                Intrinsics.checkNotNull(cachalotContext5);
                if (cachalotContext5 != null) {
                    cachalotContext5.LIZIZ(Fragment.class, new ALambdaS857S0100000_26(this, 1021));
                }
            }
            a0 a0Var = new a0(new RecyclerViewAbstract() { // from class: X.0ZEI
                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LIZIZ() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LIZLLL() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJII() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIIIZZ(int i) {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIILL() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIZILJ(int i) {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final boolean LJIJ() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIJI(Runnable runnable) {
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final boolean canScrollVertically() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int computeVerticalScrollOffset() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getFirstVisibleItemPosition() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getPaddingTop() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final RecyclerView getRecyclerView() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIJJI() {
                    return RecyclerViewAbstract.DefaultImpls.getLastCompletelyVisibleItemPosition(this);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final Context getContext() {
                    return RecyclerViewAbstract.DefaultImpls.getContext(this);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getOrientation() {
                    C0ZF3 c0zf310 = this.LIZ.j;
                    if (c0zf310 == null || !c0zf310.a0()) {
                        return 0;
                    }
                    return 1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJI(OnScrollListenerOnce onScrollListenerOnce) {
                    RecyclerViewAbstract.DefaultImpls.addOnScrollListenerOnce(this, onScrollListenerOnce);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIJ(View.OnLayoutChangeListener listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIL(w listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILIIL(C0ZIV listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJ(Runnable runnable) {
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    runnable.run();
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIIZ(a0.b runnable) {
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    C0ZF3 c0zf310 = this.LIZ.j;
                    if (c0zf310 != null) {
                        c0zf310.LJIIIZ(runnable);
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILLIIL(final w listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    C0ZF3 c0zf310 = this.LIZ.j;
                    if (c0zf310 != null) {
                        c0zf310.J(new C900590ZEo() { // from class: X.0ZEn
                            @Override // X.C900590ZEo, X.C0ZFA
                            public final void onScrollStateChanged(int i) {
                                listener.LIZ(i);
                            }

                            @Override // X.C900590ZEo, X.C0ZFA
                            public final void LIZIZ(int i, int i2) {
                                listener.LIZIZ(i, i2);
                            }
                        });
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILJJIL(HashMap<Integer, Integer> map, Function0<Unit> function0) {
                    RecyclerViewAbstract.DefaultImpls.LIZ(map, function0);
                }
            }, (t) null, (a0.c) null);
            this.B = a0Var;
            C0ZF3 c0zf310 = this.j;
            if (c0zf310 != null) {
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
                C881920Ybz c881920YbzLJJIII = iCommodityBusinessServiceLIZ2 != null ? iCommodityBusinessServiceLIZ2.LJJIII(c0zf310, a0Var, new ALambdaS857S0100000_26(this, 1022), this) : null;
                if (!(c881920YbzLJJIII instanceof IHittingArea)) {
                    c881920YbzLJJIII = null;
                }
                this.A = c881920YbzLJJIII;
                a0Var.LJII = c881920YbzLJJIII;
            }
            ?? r10 = new InterfaceC872300Y3t() { // from class: X.0YOw
                @Override // X.InterfaceC872300Y3t
                public final String getIdentifier() {
                    return "key_container_search_live";
                }

                @Override // X.InterfaceC872300Y3t
                public final Fragment getContainerFragment() {
                    return this.a;
                }

                @Override // X.InterfaceC872300Y3t
                public final Object getAdapter() throws Exception {
                    throw new Exception("容器化不能调用adapter");
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean isActive() {
                    return this.a.isViewValid();
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean M() {
                    if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && this.a.getUserVisibleHint()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC872300Y3t
                public final Context getContext() {
                    View view4;
                    Context activity5 = this.a.getActivity();
                    if (activity5 == null) {
                        C0ZF3 c0zf311 = this.a.j;
                        if (c0zf311 != null && (view4 = c0zf311.b) != null) {
                            activity5 = view4.getContext();
                        } else {
                            activity5 = null;
                        }
                        if (!(activity5 instanceof FragmentActivity)) {
                            return null;
                        }
                    }
                    return activity5;
                }
            };
            this.y = r10;
            a0 a0Var2 = this.B;
            if (a0Var2 != null) {
                View view4 = getView();
                if ((view4 instanceof ViewGroup) && (viewGroup = (ViewGroup) view4) != null) {
                    C1220080hkJ.LIZJ(viewGroup, new C0YSS(a0Var2, r10, this));
                }
            }
            C0ZF3 c0zf311 = this.j;
            if (c0zf311 != null) {
                CachalotContext cachalotContext6 = c0zf311.k;
                Intrinsics.checkNotNull(cachalotContext6);
                if (cachalotContext6 != null) {
                    cachalotContext6.LIZJ("IContainerStatusProvider", this.y);
                }
            }
            C1189180gwT c1189180gwT4 = this.g;
            if (c1189180gwT4 == null || (photoEnterModel4 = c1189180gwT4.a) == null || (searchType = photoEnterModel4.getSearchType()) == null) {
                searchType = "";
            }
            if (Intrinsics.areEqual(searchType, "search_store") && (c0zf32 = this.j) != null) {
                CachalotContext cachalotContext7 = c0zf32.k;
                Intrinsics.checkNotNull(cachalotContext7);
                if (cachalotContext7 != null) {
                    cachalotContext7.LIZJ("NeedCorner", Boolean.FALSE);
                }
            }
            C0ZF3 c0zf312 = this.j;
            if (c0zf312 != null) {
                CachalotContext cachalotContext8 = c0zf312.k;
                Intrinsics.checkNotNull(cachalotContext8);
                if (cachalotContext8 != null) {
                    cachalotContext8.LIZJ("ScrollStateManager", this.B);
                }
            }
            ALambdaS597S0200000_21 aLambdaS597S0200000_21 = new ALambdaS597S0200000_21(this, context5, 9);
            C0ZF3 c0zf313 = this.j;
            if (c0zf313 != null) {
                CachalotContext cachalotContext9 = c0zf313.k;
                Intrinsics.checkNotNull(cachalotContext9);
                if (cachalotContext9 != null) {
                    cachalotContext9.LIZJ("CB", aLambdaS597S0200000_21);
                }
            }
            C0ZF3 c0zf314 = this.j;
            if (c0zf314 != null) {
                CachalotContext cachalotContext10 = c0zf314.k;
                Intrinsics.checkNotNull(cachalotContext10);
                if (cachalotContext10 != null) {
                    cachalotContext10.LIZJ("ShowFooter", Boolean.FALSE);
                }
            }
            C0ZF3 c0zf315 = this.j;
            if (c0zf315 != null) {
                c0zf315.J(new C900590ZEo() { // from class: X.0hAF
                    @Override // X.C900590ZEo, X.C0ZFA
                    public final void onScrollStateChanged(int i) {
                        View view5;
                        long j;
                        C0ZF3 c0zf316;
                        View view6;
                        C1197400h9j c1197400h9j = this.b;
                        if (i != 0) {
                            c1197400h9j.getClass();
                            if (i == 1 && (c0zf316 = c1197400h9j.j) != null && (view6 = c0zf316.b) != null) {
                                TimonTransmit.android_view_View_removeCallbacks(view6, c1197400h9j.K);
                                return;
                            }
                            return;
                        }
                        C0ZF3 c0zf317 = c1197400h9j.j;
                        if (c0zf317 != null && (view5 = c0zf317.b) != null) {
                            C0ZKJ c0zkj = c1197400h9j.K;
                            if (c1197400h9j.L) {
                                j = 0;
                            } else {
                                j = 300;
                            }
                            TimonTransmit.android_view_View_postDelayed(view5, c0zkj, j);
                        }
                        c1197400h9j.L = false;
                    }

                    @Override // X.C900590ZEo, X.C0ZFA
                    public final void LIZIZ(int i, int i2) {
                        this.b.getClass();
                        Math.abs(i2);
                    }
                });
            }
            C0ZF3 c0zf316 = this.j;
            if (c0zf316 != null) {
                c0zf316.A();
            }
            C0ZF3 c0zf317 = this.j;
            if (c0zf317 != null) {
                c0zf317.C();
            }
            this.E = true;
        }
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tai);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v1t);
        this.q = new FrameLayout(requireContext());
        AppBarLayout appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tae);
        this.f3048m = appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new PhotoSearchAppBarStateChangeListener() { // from class: X.0hBQ
                @Override // com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppBarStateChangeListener
                public final void LIZ(PhotoSearchAppBarStateChangeListener.State state) {
                    PhotoEnterModel photoEnterModel5;
                    PhotoSearchUIConfig photoSearchUIConfig5;
                    PhotoSearchUIConfig photoSearchUIConfig6;
                    String bgColor;
                    PhotoSearchUIConfig photoSearchUIConfig7;
                    C1189180gwT c1189180gwT5 = this.b.g;
                    String bgColor2 = null;
                    if (c1189180gwT5 != null) {
                        photoEnterModel5 = c1189180gwT5.a;
                    } else {
                        photoEnterModel5 = null;
                    }
                    if (!Utils.LJIIIZ(photoEnterModel5)) {
                        return;
                    }
                    if (state != PhotoSearchAppBarStateChangeListener.State.EXPANDED && state != PhotoSearchAppBarStateChangeListener.State.IDLE) {
                        if (state == PhotoSearchAppBarStateChangeListener.State.COLLAPSED) {
                            try {
                                View view5 = view;
                                if (view5 != null) {
                                    view5.setBackgroundColor(-1);
                                }
                                FragmentActivity activity5 = this.b.getActivity();
                                if (activity5 != null) {
                                    StatusBarUtil.setStatusBarColor(activity5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity5, R.color.white));
                                    return;
                                }
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.VideoSearchResultFragment$initAppBarLayout$1", "osta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        C1189180gwT c1189180gwT6 = this.b.g;
                        if (c1189180gwT6 != null && (photoSearchUIConfig5 = c1189180gwT6.b) != null && photoSearchUIConfig5.getBgColor() != null) {
                            View view6 = view;
                            if (view6 != null) {
                                C1189180gwT c1189180gwT7 = this.b.g;
                                if (c1189180gwT7 != null && (photoSearchUIConfig7 = c1189180gwT7.b) != null) {
                                    bgColor = photoSearchUIConfig7.getBgColor();
                                } else {
                                    bgColor = null;
                                }
                                view6.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor));
                            }
                            FragmentActivity activity6 = this.b.getActivity();
                            if (activity6 != null) {
                                C1189180gwT c1189180gwT8 = this.b.g;
                                if (c1189180gwT8 != null && (photoSearchUIConfig6 = c1189180gwT8.b) != null) {
                                    bgColor2 = photoSearchUIConfig6.getBgColor();
                                }
                                StatusBarUtil.setStatusBarColor(activity6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor2));
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.vid33.VideoSearchResultFragment$initAppBarLayout$1", "osta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.f3049t = (PhotoSearchCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2__res_0x7f0a7734);
        boolean zLJ = C1178790gfi.LJ(getContext());
        C1189180gwT c1189180gwT5 = this.g;
        boolean z = ((c1189180gwT5 == null || (photoSearchUIConfig3 = c1189180gwT5.b) == null) ? null : photoSearchUIConfig3.getResultPanelPattern()) != ResultPanelStatus.FULLSCREEN;
        boolean zLIZ = C1198640hBj.LIZ();
        boolean z2 = !zLJ && (!z || (c1189180gwT = this.g) == null || (photoSearchUIConfig2 = c1189180gwT.b) == null || !photoSearchUIConfig2.getNoCropImage()) && !zLIZ;
        AppBarLayout appBarLayout2 = this.f3048m;
        if ((appBarLayout2 instanceof PhotoSearchAppbarLayout) && (photoSearchAppbarLayout = (PhotoSearchAppbarLayout) appBarLayout2) != null) {
            photoSearchAppbarLayout.setNeedInterceptScroll(new ALambdaS139S0110000_26(z, this, 9));
        }
        PhotoSearchCoordinatorLayout photoSearchCoordinatorLayout = this.f3049t;
        if (photoSearchCoordinatorLayout != null) {
            photoSearchCoordinatorLayout.setIsIntercept(z2);
        }
        PhotoSearchCoordinatorLayout photoSearchCoordinatorLayout2 = this.f3049t;
        if (photoSearchCoordinatorLayout2 != null) {
            photoSearchCoordinatorLayout2.setNeedInterceptScroll(new ALambdaS1S0130000_26(this, zLJ, z, zLIZ, 2));
        }
        if (this.N || (context2 = getContext()) == null) {
            c1197500h9t = null;
        } else {
            c1197500h9t = new C1197500h9t(context2);
            this.o = c1197500h9t;
            C1198020hAj c1198020hAj = this.d;
            if (c1198020hAj != null) {
                c1198020hAj.b = c1197500h9t;
            }
            C1197420h9l c1197420h9l4 = this.f;
            C1189180gwT c1189180gwT6 = this.g;
            c1197500h9t.d = c1197420h9l4;
            c1197500h9t.e = c1189180gwT6;
            if (c1197420h9l4 != null) {
                c1197420h9l4.l = c1197500h9t.b;
            }
        }
        if (c1197500h9t != null) {
            if (PhotoSearchUIRefactorAB.LIZ()) {
                C1197500h9t c1197500h9t3 = this.o;
                if (c1197500h9t3 != null) {
                    c1197500h9t3.setCropImageCountChange(new ALambdaS941S0100000_4(this, 92));
                }
            } else {
                C1197500h9t c1197500h9t4 = this.o;
                if (c1197500h9t4 != null) {
                    c1197500h9t4.setCropImageCountChange(new ALambdaS941S0100000_4(this, 93));
                }
            }
            View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d3217, (ViewGroup) null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0u5_res_0x7f0aaec8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            C1197950hAc.LIZ(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS910S0100000_26(this, 621));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0vb_res_0x7f0aaed2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            C1197950hAc.LIZ(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ALambdaS910S0100000_26(this, 622));
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup3 = (ViewGroup) viewInflate;
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
            layoutParams.startToEnd = R.id._0u5_res_0x7f0aaec8;
            layoutParams.endToStart = R.id._0vb_res_0x7f0aaed2;
            layoutParams.bottomToBottom = R.id._0u__res_0x7f0aaecd;
            viewGroup3.addView(this.o, layoutParams);
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                linearLayout.addView(viewGroup3, new ViewGroup.LayoutParams(-1, -2));
            }
            AppBarLayout appBarLayout3 = this.f3048m;
            if (appBarLayout3 != null) {
                appBarLayout3.setBackgroundColor(0);
            }
            ViewGroup viewGroup4 = this.h;
            if (viewGroup4 != null) {
                viewGroup4.setBackgroundResource(R.drawable.__res_0x7f085685);
            }
        } else {
            if (PhotoSearchUIRefactorAB.LIZ()) {
                FrameLayout frameLayout = new FrameLayout(requireContext());
                LinearLayout linearLayout2 = this.l;
                if (linearLayout2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    linearLayout2.addView(frameLayout, marginLayoutParams);
                }
                LinearLayout linearLayout3 = this.l;
                if (linearLayout3 != null) {
                    linearLayout3.addView(this.q);
                }
                if (!this.N && (c1197500h9t2 = this.o) != null) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 167, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams2.gravity = 16;
                    layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    frameLayout.addView(c1197500h9t2, layoutParams2);
                }
                ImageView imageView = new ImageView(requireContext());
                imageView.setImageResource(R.drawable.__res_0x7f0829eb);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS63S0100000_26(this, 65));
                float f2 = 32;
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                float f3 = 12;
                layoutParams3.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.gravity = 21;
                frameLayout.addView(imageView, layoutParams3);
            } else {
                FrameLayout frameLayout2 = new FrameLayout(requireContext());
                frameLayout2.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                LinearLayout linearLayout4 = this.l;
                if (linearLayout4 != null) {
                    linearLayout4.addView(frameLayout2, new ViewGroup.LayoutParams(-1, -2));
                }
                LinearLayout linearLayout5 = this.l;
                if (linearLayout5 != null) {
                    linearLayout5.addView(this.q);
                }
                if (!this.N && (view2 = this.o) != null) {
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
                    layoutParams4.gravity = 1;
                    layoutParams4.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    frameLayout2.addView(view2, layoutParams4);
                }
                ImageView imageView2 = new ImageView(requireContext());
                float f4 = 6;
                imageView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
                imageView2.setBackground(shapeDrawable);
                imageView2.setImageResource(R.drawable.__res_0x7f085606);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS63S0100000_26(this, 66));
                float f5 = 28;
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams5.gravity = 16;
                float f6 = 12;
                layoutParams5.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                frameLayout2.addView(imageView2, layoutParams5);
                C1189180gwT c1189180gwT7 = this.g;
                if (c1189180gwT7 != null && (photoSearchUIConfig = c1189180gwT7.b) != null && photoSearchUIConfig.getShowSearchButton()) {
                    AutoRTLImageView autoRTLImageView = new AutoRTLImageView(requireContext(), null);
                    autoRTLImageView.setImageResource(R.drawable.__res_0x7f0855fb);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS63S0100000_26(this, 67));
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams6.gravity = 21;
                    layoutParams6.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams6.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    frameLayout2.addView(autoRTLImageView, layoutParams6);
                    ShowSearchMobEvent showSearchMobEvent = new ShowSearchMobEvent();
                    C1197420h9l c1197420h9l5 = this.f;
                    showSearchMobEvent.LJJIJIIJI((c1197420h9l5 == null || (photoEnterModel2 = c1197420h9l5.d) == null) ? null : photoEnterModel2.getEnterFrom());
                    C1197420h9l c1197420h9l6 = this.f;
                    showSearchMobEvent.LJJJLL((c1197420h9l6 == null || (photoEnterModel = c1197420h9l6.d) == null) ? null : photoEnterModel.getEnterFromSecond());
                    showSearchMobEvent.post();
                }
            }
            AppBarLayout appBarLayout4 = this.f3048m;
            if (appBarLayout4 != null) {
                appBarLayout4.setBackgroundColor(0);
            }
            ViewGroup viewGroup5 = this.h;
            if (viewGroup5 != null) {
                viewGroup5.setBackgroundResource(R.drawable.__res_0x7f085685);
            }
        }
        C1197420h9l c1197420h9l7 = this.f;
        if (c1197420h9l7 != null && (mutableLiveData4 = c1197420h9l7.q) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new C1322704zm(new ALambdaS905S0100000_21(this, 213)));
        }
        C1197420h9l c1197420h9l8 = this.f;
        if (c1197420h9l8 != null && (mutableLiveData3 = c1197420h9l8.p) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C1322704zm(new ALambdaS910S0100000_26(this, 623)));
        }
        C1197420h9l c1197420h9l9 = this.f;
        if (c1197420h9l9 != null && (mutableLiveData2 = c1197420h9l9.k) != null) {
            mutableLiveData2.removeObserver(this.U);
        }
        C1197420h9l c1197420h9l10 = this.f;
        if (c1197420h9l10 != null && (mutableLiveData = c1197420h9l10.k) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), this.U);
        }
        HV(null);
        if (C1197870hAU.LIZ() && (context = getContext()) != null) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ3 = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ3 != null) {
                iCommodityBusinessServiceLIZ3.LJJJJI(166, context, this.P);
            }
            this.P = false;
        }
        if (C1198530hBY.LIZ.getEnableBackToTop() == 1 && this.R == null && (view3 = getView()) != null && (c0zf3 = this.j) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v_s_res_0x7f0a9199)) != null) {
            C0ZKC c0zkc = new C0ZKC();
            c0zkc.LIZIZ = new ALambdaS857S0100000_26(this, 1018);
            c0zkc.LIZ = new ALambdaS857S0100000_26(this, 1019);
            C1189180gwT c1189180gwT8 = this.g;
            if (c1189180gwT8 != null && (photoEnterModel3 = c1189180gwT8.a) != null && (enterFrom = photoEnterModel3.getEnterFrom()) != null) {
                str = enterFrom;
            }
            c0zkc.LIZJ = str;
            c0zkc.LIZLLL = "ecommerce_photo";
            InterfaceC1193390h3G interfaceC1193390h3G = new InterfaceC1193390h3G() { // from class: X.0h4K
                @Override // X.InterfaceC1193390h3G
                public final void scrollToTop() {
                    C1197400h9j c1197400h9j = this.LIZ;
                    C0ZF3 c0zf318 = c1197400h9j.j;
                    if (c0zf318 != null) {
                        c0zf318.scrollToTop();
                    }
                    AppBarLayout appBarLayout5 = c1197400h9j.f3048m;
                    if (appBarLayout5 != null) {
                        appBarLayout5.setExpanded(true);
                    }
                }
            };
            final C0ZIF c0zif = new C0ZIF(c0zf3);
            c0zf3.J(new C900590ZEo() { // from class: X.0hAv
                @Override // X.C900590ZEo, X.C0ZFA
                public final void LIZIZ(int i, int i2) {
                    if (i2 != 0) {
                        c0zif.Va();
                    }
                }
            });
            c0zf3.Z(new Runnable() { // from class: X.0hAt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c0zif.Va();
                }
            });
            this.R = new C1193370h3E(interfaceC1193390h3G, c0zkc, c0zf3.b, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c0zif, 64);
        }
        Context context6 = getContext();
        if (context6 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context6);
            this.T = frameLayout3;
            ViewGroup viewGroup6 = this.S;
            if (viewGroup6 != null) {
                viewGroup6.addView(frameLayout3, 0, new LinearLayout.LayoutParams(-2, -2));
            }
        }
    }

    @Override // X.C0Z51
    public final void showLoadMoreLoading() {
        C0ZF3 c0zf3 = this.j;
        if (c0zf3 != null) {
            c0zf3.showLoadMoreLoading();
        }
    }

    public final void EV() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0h4J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1183050gma c1183050gma;
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    C1197420h9l c1197420h9l = this.a.f;
                    if (c1197420h9l != null) {
                        c1183050gma = c1197420h9l.e;
                    } else {
                        c1183050gma = null;
                    }
                    C1182980gmT.LIZIZ(c1183050gma);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.D = false;
        JV();
        AV();
    }

    public final void AV() {
        C1196550h8M c1196550h8MLJIJJ;
        FrameLayout frameLayout = this.T;
        if (frameLayout != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
                ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(c1196550h8MLJIJJ, frameLayout, null, 2, null);
            }
        }
    }

    @Override // X.C0Z53
    public final void lt() {
        C1196550h8M c1196550h8MLJIJJ;
        FrameLayout frameLayout = this.T;
        if (frameLayout != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
                ISearchFeelGoodUtils.DefaultImpls.removeFeelGoodEntrance$default(c1196550h8MLJIJJ, frameLayout, null, 2, null);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.D = true;
        JV();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0hAw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            }, 500L);
        }
    }

    public final void JV() {
        if (this.D && this.C) {
            if (this.E) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hAe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        a0 a0Var = this.a.B;
                        if (a0Var != null) {
                            a0Var.LJIILL();
                        }
                    }
                });
            }
        } else {
            if (!this.E) {
                return;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hAn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0 a0Var = this.a.B;
                    if (a0Var != null) {
                        a0Var.LJIILJJIL();
                    }
                }
            });
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Override // X.InterfaceC890040Yp5
    public final AbstractC1023460cdB<Object, Object> LJIIZILJ() {
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        C882430Yco c882430YcoLJJJJ = null;
        FeedModel feedModel = null;
        if (iCommodityBusinessServiceLIZ != null) {
            C0ZF3 c0zf3 = this.j;
            Intrinsics.checkNotNull(c0zf3);
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            C0ZF3 c0zf32 = this.j;
            if (c0zf32 != null) {
                feedModel = c0zf32.s;
            }
            c882430YcoLJJJJ = iCommodityBusinessServiceLIZ.LJJJJ(cachalotContext, feedModel, this.f);
        }
        Intrinsics.checkNotNull(c882430YcoLJJJJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.GeneralFeedModel");
        C0ZF3 c0zf33 = this.j;
        Intrinsics.checkNotNull(c0zf33);
        CachalotContext cachalotContext2 = c0zf33.k;
        Intrinsics.checkNotNull(cachalotContext2);
        return new C888660Ymr(c882430YcoLJJJJ, cachalotContext2);
    }

    public final void MV() {
        PhotoEnterModel photoEnterModel;
        Context context;
        VideoDefaultStatusView videoDefaultStatusView;
        C1189180gwT c1189180gwT = this.g;
        if (c1189180gwT != null) {
            photoEnterModel = c1189180gwT.a;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIILJJIL(photoEnterModel) && (context = getContext()) != null && (videoDefaultStatusView = this.k) != null) {
            DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(context);
            if (!videoDefaultStatusView.d) {
                ((ArrayList) videoDefaultStatusView.a).remove(0);
                ((ArrayList) videoDefaultStatusView.a).add(0, dmtLoadingLayout);
                dmtLoadingLayout.setVisibility(4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(videoDefaultStatusView, 0);
                videoDefaultStatusView.addView(dmtLoadingLayout, 0);
                videoDefaultStatusView.d = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0ZF3 c0zf3 = this.j;
        if (c0zf3 != null) {
            c0zf3.detach();
        }
        if (this.f3047Y) {
            EventCenter.unregisterJsEventSubscriber("ecom_search_float_close_event", this.Z);
            this.f3047Y = false;
        }
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            iCommodityBusinessServiceLIZ.LJJIFFI();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1183050gma c1183050gma;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        CoroutineScope coroutineScope = this.x;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.x = null;
        this.w = null;
        C1197420h9l c1197420h9l = this.f;
        if (c1197420h9l != null && (c1183050gma = c1197420h9l.e) != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LIZ(c1183050gma);
        }
    }

    @Override // X.C0Z51
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        C0ZF3 c0zf3 = this.j;
        if (c0zf3 != null) {
            c0zf3.clearData();
        }
        MV();
        VideoDefaultStatusView videoDefaultStatusView = this.k;
        if (videoDefaultStatusView != null) {
            videoDefaultStatusView.setVisibility(0);
            videoDefaultStatusView.setStatus(1);
        }
        EV();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zV() {
        /*
            r4 = this;
            X.0h9l r1 = r4.f
            r3 = 1
            if (r1 == 0) goto L32
            boolean r0 = r1.isHasMore()
            r2 = 0
            if (r0 != 0) goto L33
            X.0h9y r0 = r1.g
            if (r0 == 0) goto L33
            java.util.List r0 = r0.getFlatList()
            if (r0 == 0) goto L33
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt.LIZ(r0)
            if (r0 == 0) goto L33
            java.lang.Integer r0 = r0.getResultType()
            if (r0 == 0) goto L33
            int r1 = r0.intValue()
            r0 = 11
            if (r1 != r0) goto L33
        L32:
            r2 = 1
        L33:
            X.0ZF3 r0 = r4.j
            if (r0 == 0) goto L3b
            r3 = r3 ^ r2
            r0.LJJJJJL(r3)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1197400h9j.zV():void");
    }

    @Override // X.C0Z51
    public final void showLoading() {
        String searchType;
        ViewGroup.LayoutParams layoutParams;
        int i;
        C0ZF3 c0zf3;
        PhotoEnterModel photoEnterModel;
        C1189180gwT c1189180gwT = this.g;
        if (c1189180gwT == null || (photoEnterModel = c1189180gwT.a) == null || (searchType = photoEnterModel.getSearchType()) == null) {
            searchType = "";
        }
        if (!Intrinsics.areEqual(searchType, "search_store") && (c0zf3 = this.j) != null) {
            c0zf3.clearData();
        }
        VideoDefaultStatusView videoDefaultStatusView = this.k;
        if (videoDefaultStatusView != null) {
            videoDefaultStatusView.setVisibility(0);
            videoDefaultStatusView.setStatus(0);
            View viewLIZ = videoDefaultStatusView.LIZ(0);
            if (viewLIZ != null && (layoutParams = viewLIZ.getLayoutParams()) != null) {
                layoutParams.width = -1;
                C1198020hAj c1198020hAj = videoDefaultStatusView.b;
                if (c1198020hAj != null && ((i = c1198020hAj.a) == 3 || i == 4)) {
                    layoutParams.height = -1;
                } else {
                    layoutParams.height = (int) UIUtils.dip2Px(videoDefaultStatusView.getContext(), 184);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
            }
        }
        C1193370h3E c1193370h3E = this.R;
        if (c1193370h3E != null) {
            c1193370h3E.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103 A[Catch: Exception -> 0x0107, TryCatch #0 {Exception -> 0x0107, blocks: (B:56:0x00f9, B:58:0x0103), top: B:64:0x00f9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleBackPressed() {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1197400h9j.handleBackPressed():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    @Override // X.C0Z7G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadMore() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1197400h9j.loadMore():void");
    }

    @Override // X.C0Z51
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0ZF3 c0zf3 = this.j;
        if (c0zf3 != null) {
            c0zf3.showLoadMoreError(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment
    public final void uV(int i) {
        C1183050gma c1183050gma;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1197420h9l c1197420h9l = this.f;
        if (c1197420h9l != null) {
            c1183050gma = c1197420h9l.e;
        } else {
            c1183050gma = null;
        }
        c1182980gmT.getClass();
        C1182980gmT.LJIIJJI(12, c1183050gma, null, 0L);
    }

    public final void FV(CommodityResultParam commodityResultParam) {
        C1197580hA1 selectedEntityModel;
        String str;
        C1197500h9t c1197500h9t = this.o;
        if (c1197500h9t != null && (selectedEntityModel = c1197500h9t.getSelectedEntityModel()) != null) {
            selectedEntityModel.LJFF = false;
            C1197500h9t c1197500h9t2 = this.o;
            if (c1197500h9t2 != null) {
                int i = selectedEntityModel.LJI;
                String str2 = this.F;
                String str3 = selectedEntityModel.LJIIIZ;
                String str4 = selectedEntityModel.LJIIIIZZ;
                String str5 = selectedEntityModel.LJIIJ;
                String str6 = this.G;
                String str7 = selectedEntityModel.LJII;
                if (commodityResultParam != null) {
                    if (commodityResultParam.isSearchFromSort()) {
                        str = "by_sort";
                    } else {
                        str = "tab_search";
                    }
                } else {
                    str = "switch_entity";
                }
                c1197500h9t2.LIZIZ(Integer.valueOf(i), str2, str3, str4, str5, str7, str6, str, commodityResultParam);
                return;
            }
            return;
        }
        HV(commodityResultParam);
    }

    @Override // X.C0Z53
    public final void K5(FeelGoodEntranceParams params) {
        FrameLayout frameLayout;
        C1196550h8M c1196550h8MLJIJJ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (getActivity() != null && (frameLayout = this.T) != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
                ISearchFeelGoodUtils.DefaultImpls.showFeelGoodView$default(c1196550h8MLJIJJ, this, frameLayout, params, null, null, 24, null);
            }
            if (frameLayout.getChildCount() > 0) {
                UIUtils.updateLayoutMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0), 0, 0, 0, 0);
            }
        }
    }

    public final void KV(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        C882430Yco c882430YcoLJJJJ = null;
        FeedModel feedModel = null;
        if (iCommodityBusinessServiceLIZ != null) {
            C0ZF3 c0zf3 = this.j;
            Intrinsics.checkNotNull(c0zf3);
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            C0ZF3 c0zf32 = this.j;
            if (c0zf32 != null) {
                feedModel = c0zf32.s;
            }
            c882430YcoLJJJJ = iCommodityBusinessServiceLIZ.LJJJJ(cachalotContext, feedModel, this.f);
        }
        if ((c882430YcoLJJJJ instanceof C0LMX) && c882430YcoLJJJJ != null) {
            c882430YcoLJJJJ.getAwemeList();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z != this.C) {
            this.C = z;
            JV();
        }
        if (z && this.u != null) {
            SelectStatusViewModel selectStatusViewModel = this.v;
            if (selectStatusViewModel != null) {
                SearchKeywordViewModel searchKeywordViewModel = this.u;
                Intrinsics.checkNotNull(searchKeywordViewModel);
                selectStatusViewModel.al1(searchKeywordViewModel, this.W);
            }
            SelectStatusViewModel selectStatusViewModel2 = this.v;
            if (selectStatusViewModel2 != null) {
                selectStatusViewModel2.g = new WeakReference<>(this.V);
            }
        }
    }

    @Override // X.C0Z51
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0ZF3 c0zf3 = this.j;
        if (c0zf3 != null) {
            c0zf3.clearData();
        }
        MV();
        Context context = GlobalContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (NetworkUtils.isNetworkAvailable(context)) {
            VideoDefaultStatusView videoDefaultStatusView = this.k;
            if (videoDefaultStatusView != null) {
                videoDefaultStatusView.setVisibility(0);
                videoDefaultStatusView.setStatus(2);
            }
        } else {
            VideoDefaultStatusView videoDefaultStatusView2 = this.k;
            if (videoDefaultStatusView2 != null) {
                videoDefaultStatusView2.setVisibility(0);
                videoDefaultStatusView2.setStatus(3);
            }
        }
        EV();
    }

    public final void xV(boolean z) {
        C1188080guh c1188080guh;
        LinearLayout linearLayout;
        C1188080guh c1188080guh2;
        LinearLayout linearLayout2;
        if (z) {
            C1188100guj c1188100guj = this.w;
            if (c1188100guj != null && (c1188080guh2 = c1188100guj.LIZ) != null && (linearLayout2 = c1188080guh2.LJI) != null) {
                ViewExtensionsKt.LJIIIIZZ(linearLayout2);
            }
            ViewGroup viewGroup = this.h;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
                return;
            }
            return;
        }
        C1188100guj c1188100guj2 = this.w;
        if (c1188100guj2 != null && (c1188080guh = c1188100guj2.LIZ) != null && (linearLayout = c1188080guh.LJI) != null) {
            ViewExtensionsKt.makeGone(linearLayout);
        }
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setBackgroundResource(R.drawable.__res_0x7f085685);
    }

    public final void HV(CommodityResultParam commodityResultParam) {
        String enterFrom;
        String enterMethod;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        C1197420h9l c1197420h9l = this.f;
        if (c1197420h9l != null) {
            C1197730hAG c1197730hAG = new C1197730hAG();
            c1197730hAG.LIZ = this.F;
            c1197730hAG.LJFF = this.G;
            C1189180gwT c1189180gwT = this.g;
            String federationInfo = null;
            if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                enterFrom = photoEnterModel3.getEnterFrom();
            } else {
                enterFrom = null;
            }
            c1197730hAG.LJI = enterFrom;
            C1189180gwT c1189180gwT2 = this.g;
            if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                enterMethod = photoEnterModel2.getEnterMethod();
            } else {
                enterMethod = null;
            }
            c1197730hAG.LJII = enterMethod;
            C1189180gwT c1189180gwT3 = this.g;
            if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                federationInfo = photoEnterModel.getFederationInfo();
            }
            c1197730hAG.LJIIJJI = federationInfo;
            c1197420h9l.fl1(c1197730hAG, commodityResultParam);
        }
    }

    public final void BV(CardItemList cardItemList) {
        boolean z;
        List<SearchAggregateCommodity> cardItems;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams2;
        List<SearchAggregateCommodity> cardItems2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams3;
        FrameLayout frameLayout2;
        ViewGroup.LayoutParams layoutParams4;
        String schema;
        String rawData;
        List<SearchAggregateCommodity> cardItems3;
        if (PhotoSearchUIRefactorAB.LIZ() && !C1178790gfi.LJ(ActivityStack.getTopActivity())) {
            int i = -2;
            if (this.f3045O == null) {
                FrameLayout frameLayout3 = new FrameLayout(requireContext());
                this.f3045O = frameLayout3;
                LinearLayout linearLayout = this.l;
                if (linearLayout != null) {
                    linearLayout.addView(frameLayout3, new ViewGroup.MarginLayoutParams(-1, -2));
                }
                z = true;
            } else {
                z = false;
            }
            if (cardItemList != null) {
                cardItems = cardItemList.getCardItems();
            } else {
                cardItems = null;
            }
            if (cardItems == null || (cardItemList != null && (cardItems3 = cardItemList.getCardItems()) != null && cardItems3.size() == 0)) {
                if (!z && ((frameLayout = this.f3045O) == null || (layoutParams2 = frameLayout.getLayoutParams()) == null || layoutParams2.height != 0)) {
                    IV(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                }
                View view = getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xdy)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 113, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    return;
                }
                return;
            }
            FrameLayout frameLayout4 = this.f3045O;
            if (frameLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
            }
            if (cardItemList != null) {
                cardItems2 = cardItemList.getCardItems();
            } else {
                cardItems2 = null;
            }
            Intrinsics.checkNotNull(cardItems2);
            for (SearchAggregateCommodity searchAggregateCommodity : cardItems2) {
                Integer resultType = searchAggregateCommodity.getResultType();
                if (resultType != null && resultType.intValue() == 99) {
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    BulletContainerView bulletContainerView = new BulletContainerView(contextRequireContext, null, 0);
                    FrameLayout frameLayout5 = this.f3045O;
                    if (frameLayout5 != null) {
                        frameLayout5.addView(bulletContainerView, new ViewGroup.LayoutParams(-1, i));
                    }
                    SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
                    if (dynamicPatch != null) {
                        schema = dynamicPatch.getSchema();
                    } else {
                        schema = null;
                    }
                    Uri uri = Uri.parse(schema);
                    Intrinsics.checkNotNull(uri);
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                    SearchCommodityDynamicPatch dynamicPatch2 = searchAggregateCommodity.getDynamicPatch();
                    if (dynamicPatch2 == null || (rawData = dynamicPatch2.getRawData()) == null) {
                        rawData = "";
                    }
                    LynxInitDataWrapper lynxInitDataWrapperFromString = companion.fromString(rawData);
                    lynxInitDataWrapperFromString.put("log_info", searchAggregateCommodity.getLogInfo());
                    contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
                    bulletContainerView.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0hAh
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri2, "uri");
                            super.onLoadUriSuccess(uri2, iKitViewService);
                        }
                    });
                }
                i = -2;
            }
            if (!z && (frameLayout2 = this.f3045O) != null && (layoutParams4 = frameLayout2.getLayoutParams()) != null && layoutParams4.height == 0) {
                IV(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xdy)) != null && (layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 154, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0136  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C21629419e5 r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1197400h9j.onEvent(X.19e5):void");
    }

    public final void CV(final PhotoSearchBusinessConfig photoSearchBusinessConfig, C0Z53 c0z53) {
        final FeelGoodInfo feelgoodInfo;
        C1196550h8M c1196550h8MLJIJJ;
        if (photoSearchBusinessConfig != null) {
            feelgoodInfo = photoSearchBusinessConfig.getFeelgoodInfo();
        } else {
            feelgoodInfo = null;
        }
        if (c0z53 == null || feelgoodInfo == null || !feelgoodInfo.getShowEntrance()) {
            return;
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c1196550h8MLJIJJ = iSearchBusinessServiceLIZIZ.LJIJJ()) != null) {
            final C1197400h9j c1197400h9j = (C1197400h9j) c0z53;
            c1196550h8MLJIJJ.LIZJ(0, c1197400h9j, new InterfaceC970420bFd(c1197400h9j) { // from class: X.0h7S
                public final /* synthetic */ C0Z53 LIZ;

                {
                    this.LIZ = c1197400h9j;
                }

                @Override // X.InterfaceC970420bFd
                public final void LIZ(boolean z, String str, int i, C970430bFe c970430bFe) {
                    String enterFrom;
                    String enterFromSecond;
                    SearchEnterParam searchEnterParamLJJJZ;
                    PhotoEnterModel photoEnterModel;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1197400h9j c1197400h9j2 = this;
                    PhotoSearchBusinessConfig photoSearchBusinessConfig2 = photoSearchBusinessConfig;
                    FeelGoodInfo feelGoodInfo = feelgoodInfo;
                    C1189180gwT c1189180gwT = c1197400h9j2.g;
                    String str2 = "";
                    if (c1189180gwT == null || (photoEnterModel = c1189180gwT.a) == null || (enterFrom = photoEnterModel.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    linkedHashMap.put("enter_from", enterFrom);
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ2 == null || (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ2.LJJJZ(c1197400h9j2.getActivity())) == null || (enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond()) == null) {
                        enterFromSecond = "";
                    }
                    linkedHashMap.put("enter_from_second", enterFromSecond);
                    String imageQueryUri = photoSearchBusinessConfig2.getImageQueryUri();
                    if (imageQueryUri != null) {
                        str2 = imageQueryUri;
                    }
                    linkedHashMap.put("query_tos", str2);
                    linkedHashMap.put("device_id", TeaAgent.getServerDeviceId());
                    linkedHashMap.put("show_tips_type", String.valueOf(feelGoodInfo.getShowTipsType()));
                    if (z && str != null) {
                        C0Z53 c0z532 = this.LIZ;
                        c0z532.K5(new FeelGoodEntranceParams(0, str, c0z532.cx(), i, feelgoodInfo.getTitle(), feelgoodInfo.getSubtitle(), feelgoodInfo.getParams(), feelgoodInfo.getShowTipsType(), feelgoodInfo.getShowTipsStartDelay(), feelgoodInfo.getShowTipsDuration(), feelgoodInfo.getIcon(), linkedHashMap, null, null, null, null, null, null, 520192));
                    }
                }
            }, null, "search_photo", null, null);
        }
    }

    @Override // X.C0Z51
    public final void ED(boolean z, FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C0ZF3 c0zf3 = this.j;
        if (c0zf3 != null) {
            c0zf3.K(data);
        }
        zV();
        if (!z) {
            C0ZF3 c0zf32 = this.j;
            if (c0zf32 != null) {
                c0zf32.LJJJJL();
            }
        } else {
            C0ZF3 c0zf33 = this.j;
            if (c0zf33 != null) {
                c0zf33.LJJJJLI();
            }
        }
        KV(data);
    }

    public final void IV(int i, int i2) {
        ValueAnimator duration = ValueAnimator.ofInt(i, i2).setDuration(300L);
        duration.setInterpolator(new C1140180ffR());
        duration.addUpdateListener(new AUListenerS192S0100000_4(this, BalanceExecutionNormalLow.ID));
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV(boolean r31, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r32) {
        /*
            Method dump skipped, instructions count: 964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1197400h9j.GV(boolean, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider] */
    @Override // X.C0Z51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void NV0(boolean r9, com.ss.ugc.android.cachalot.core.model.FeedModel r10) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1197400h9j.NV0(boolean, com.ss.ugc.android.cachalot.core.model.FeedModel):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.x = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d300e, viewGroup, false);
    }
}
