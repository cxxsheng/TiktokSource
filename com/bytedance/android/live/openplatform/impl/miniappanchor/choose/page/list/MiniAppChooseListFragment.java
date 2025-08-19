package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list;

import X.AbstractC1472900oK5;
import X.AbstractC1472990oKE;
import X.AbstractC1473000oKF;
import X.AbstractC1473030oKI;
import X.AbstractC1473040oKJ;
import X.C07GN;
import X.C1439540nSH;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1468990oDm;
import X.C1473060oKL;
import X.C1473370oKq;
import X.C1473780oLV;
import X.C2359291HGy;
import X.C678860QdF;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1473810oLY;
import X.InterfaceC2217908fm;
import X.RunnableC1473020oKH;
import Y.ACListenerS67S0100000_30;
import Y.AObjectS167S0100000_30;
import Y.ASListenerS20S0100000_30;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppBanner;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.MiniAppChooseListViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselIndicator;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselViewPager;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.repository.MiniAppListRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppChooseListFragment extends AbstractC1472990oKE {
    public static final /* synthetic */ int p = 0;
    public MiniAppChooseScope f;
    public MiniAppChooseListViewModel g;
    public C1473780oLV<MiniAppEntranceCell> j;
    public C1473780oLV<MiniAppEntranceCell> l;

    /* renamed from: m, reason: collision with root package name */
    public C678860QdF f6024m;
    public boolean n;
    public Map<Integer, View> e = new LinkedHashMap();
    public final Lazy h = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 581));
    public final Lazy k = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 582));
    public final RunnableC1473020oKH o = new Runnable() { // from class: X.0oKH
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.uV(true);
        }
    };

    @Override // X.AbstractC1472990oKE, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/openplatform/impl/miniappanchor/choose/page/list/MiniAppChooseListFragment";
    }

    @Override // X.AbstractC1472990oKE, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MiniAppChooseListFragment";
    }

    @Override // X.AbstractC1472990oKE, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        MainThreadPostUtils.LIZLLL(this.o);
        ((LinkedHashMap) this.e).clear();
    }

    @Override // X.AbstractC1472990oKE
    public final void loadData() {
        long j;
        C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LIST).LJIIL(null, "list_request_data_begin");
        MiniAppChooseListViewModel miniAppChooseListViewModel = this.g;
        if (miniAppChooseListViewModel != null) {
            miniAppChooseListViewModel.d.setValue(C1473060oKL.LIZ);
            MiniAppListRepository miniAppListRepository = miniAppChooseListViewModel.c;
            if (miniAppListRepository != null) {
                if (C1468990oDm.LIZLLL(miniAppChooseListViewModel.b)) {
                    j = 2;
                } else {
                    j = 1;
                }
                miniAppListRepository.LJI(j, miniAppChooseListViewModel.getRoomId());
            }
        }
    }

    public final void uV(boolean z) {
        if (z && this.n) {
            ((ImageView) _$_findCachedViewById(R.id.dqt)).setVisibility(0);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.dqt)).setVisibility(8);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void vV(boolean z) {
        int i;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.py2);
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.pw5);
        if (!z) {
            i2 = 8;
        }
        liveDoubleColorBallAnimationView.setVisibility(i2);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource("interaction_button");
        }
        MiniAppChooseScope miniAppChooseScope = this.f;
        AbstractC1472900oK5 abstractC1472900oK5 = (AbstractC1472900oK5) ViewModelProviders.of(this).get(MiniAppChooseListViewModel.class);
        abstractC1472900oK5.b = miniAppChooseScope;
        if (miniAppChooseScope != null) {
            abstractC1472900oK5.Yk1();
        }
        this.g = (MiniAppChooseListViewModel) abstractC1472900oK5;
        if (bundle == null) {
            C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LIST).LJIILL();
        } else {
            C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LIST).LJIILJJIL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v64, types: [X.0nAB] */
    @Override // X.AbstractC1472990oKE, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        MutableLiveData<AbstractC1473030oKI> mutableLiveData;
        MutableLiveData<AbstractC1473040oKJ> mutableLiveData2;
        MutableLiveData<AbstractC1473040oKJ> mutableLiveData3;
        MutableLiveData<AbstractC1473000oKF> mutableLiveData4;
        C1462200o2p c1462200o2pLIZ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C07GN c07gn;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        Intrinsics.checkNotNullParameter(view, "view");
        _$_findCachedViewById(R.id.s0l).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s0l), new ACListenerS67S0100000_30(this, 24));
        ((RecyclerView) _$_findCachedViewById(R.id.vj0)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0oK4
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                MiniAppChooseListViewModel miniAppChooseListViewModel;
                MiniAppListRepository miniAppListRepository;
                Result<C1472930oK8> result;
                Map<Long, List<MiniAppEntranceCell>> map;
                List<MiniAppEntranceCell> list;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int measuredWidth = parent.getMeasuredWidth();
                int iLIZJ = C1621630sBy.LIZJ(68.0f);
                int iLIZJ2 = C1621630sBy.LIZJ(44.0f);
                int i = 0;
                if (parent.getChildAdapterPosition(view2) != 0 && (miniAppChooseListViewModel = this.a.g) != null && (miniAppListRepository = miniAppChooseListViewModel.c) != null && (result = miniAppListRepository.b.LIZ) != null) {
                    Object objM1875unboximpl = result.m1875unboximpl();
                    if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                        objM1875unboximpl = null;
                    }
                    C1472930oK8 c1472930oK8 = (C1472930oK8) objM1875unboximpl;
                    if (c1472930oK8 != null && (map = c1472930oK8.LIZ) != null && (list = map.get(2L)) != null && list.size() > 5) {
                        i = (int) ((((measuredWidth - (iLIZJ2 * 5.5d)) - ((iLIZJ - iLIZJ2) / 2)) / 5) - (r6 * 2));
                    }
                }
                outRect.left = i;
            }
        });
        int i = 2;
        _$_findCachedViewById(R.id.vj0).setOverScrollMode(2);
        ((RecyclerView) _$_findCachedViewById(R.id.vj0)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.vj0)).setAdapter((RecyclerView.Adapter) this.h.getValue());
        this.j = new C1473780oLV<>((RecyclerView) _$_findCachedViewById(R.id.vj0), 0, 1, new InterfaceC1473810oLY<MiniAppEntranceCell>() { // from class: X.0oJv
            @Override // X.InterfaceC1473810oLY
            public final boolean LIZIZ(MiniAppEntranceCell miniAppEntranceCell, MiniAppEntranceCell miniAppEntranceCell2) {
                MiniAppEntranceCell newVisibleData = miniAppEntranceCell;
                MiniAppEntranceCell oldVisibleData = miniAppEntranceCell2;
                Intrinsics.checkNotNullParameter(newVisibleData, "newVisibleData");
                Intrinsics.checkNotNullParameter(oldVisibleData, "oldVisibleData");
                return Intrinsics.areEqual(newVisibleData.e, oldVisibleData.e);
            }

            @Override // X.InterfaceC1473810oLY
            public final void LIZ(int i2, Object obj) {
                MiniAppEntranceCell data = (MiniAppEntranceCell) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                if (C1468990oDm.LIZ(this.LIZ.f) != null) {
                    String str = data.e;
                    if (str == null) {
                        str = "";
                    }
                    C1469180oE5.LIZJ(str, C1472850oK0.LIZ(data.d), C1468990oDm.LIZLLL(this.LIZ.f), Integer.valueOf(i2), data.getRecommendReason());
                }
            }
        });
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ2 != null && (interfaceC1162204ZtEl1 = c1462200o2pLIZ2.el1()) != null && interfaceC1162204ZtEl1.getValue().booleanValue()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.bo7);
            int screenWidth = (int) (ScreenUtils.getScreenWidth() - UtilityKotlinExtentionsKt.LJIIIZ(32));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, new FrameLayout.LayoutParams(screenWidth, (int) (screenWidth * 0.24489796f)));
            this.f6024m = new C678860QdF(this.f, new InterfaceC2217908fm() { // from class: X.0nAB
                @Override // X.InterfaceC2217908fm
                public final void LIZ(MiniAppBanner item) {
                    String str;
                    Class<Room> cls;
                    MiniAppChooseScope miniAppChooseScope;
                    Context context;
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (item.c == 1 && (miniAppChooseScope = this.LIZ.f) != null && (context = miniAppChooseScope.getContext()) != null) {
                        String str2 = item.d;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String versionName = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionName();
                        ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sslocal://webcast_webview?hide_nav_bar=1&trans_status_bar=1&status_bar_color=black&web_bg_color=%23ffffffff&url=");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append("?app_version=");
                        sb2.append(versionName);
                        sb2.append("&status_bar_height=");
                        sb2.append(C1621630sBy.LJJIJ(C1621630sBy.LJJII()));
                        sb.append(Uri.encode(StringBuilderCache.release(sb2)));
                        iLiveActionHandlerActionHandler.handle(context, StringBuilderCache.release(sb));
                    }
                    if (C1468990oDm.LIZ(this.LIZ.f) != null) {
                        boolean zLIZLLL = C1468990oDm.LIZLLL(this.LIZ.f);
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
                        if (zLIZLLL) {
                            str = "in_live";
                        } else {
                            str = "before_live";
                        }
                        pairArr[1] = TuplesKt.to("live_status", str);
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        Object[] objArr = new Object[1];
                        if (zLIZLLL) {
                            cls = Room.class;
                        } else {
                            cls = null;
                        }
                        objArr[0] = cls;
                        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_bind_landing_page_banner_click", false, mapMutableMapOf, objArr);
                    }
                }
            });
            ((SimpleCarouselViewPager) _$_findCachedViewById(R.id.bo7)).setAdapter(this.f6024m);
            ((SimpleCarouselIndicator) _$_findCachedViewById(R.id.bo9)).setDotsClickable(false);
            ((SimpleCarouselIndicator) _$_findCachedViewById(R.id.bo9)).setDotsStrokeWidth(0.0f);
            ((SimpleCarouselIndicator) _$_findCachedViewById(R.id.bo9)).setViewPager((SimpleCarouselViewPager) _$_findCachedViewById(R.id.bo7));
        }
        _$_findCachedViewById(R.id.vl0).setOverScrollMode(2);
        ((RecyclerView) _$_findCachedViewById(R.id.vl0)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.vl0)).setAdapter((RecyclerView.Adapter) this.k.getValue());
        ((RecyclerView) _$_findCachedViewById(R.id.vl0)).addOnScrollListener(new ASListenerS20S0100000_30(this, 4));
        ((RecyclerView) _$_findCachedViewById(R.id.vl0)).addOnScrollListener(new ASListenerS20S0100000_30(this, 5));
        this.l = new C1473780oLV<>((RecyclerView) _$_findCachedViewById(R.id.vl0), 1, 1, new InterfaceC1473810oLY<MiniAppEntranceCell>() { // from class: X.0oJw
            @Override // X.InterfaceC1473810oLY
            public final boolean LIZIZ(MiniAppEntranceCell miniAppEntranceCell, MiniAppEntranceCell miniAppEntranceCell2) {
                MiniAppEntranceCell newVisibleData = miniAppEntranceCell;
                MiniAppEntranceCell oldVisibleData = miniAppEntranceCell2;
                Intrinsics.checkNotNullParameter(newVisibleData, "newVisibleData");
                Intrinsics.checkNotNullParameter(oldVisibleData, "oldVisibleData");
                return Intrinsics.areEqual(newVisibleData.e, oldVisibleData.e);
            }

            @Override // X.InterfaceC1473810oLY
            public final void LIZ(int i2, Object obj) {
                MiniAppEntranceCell data = (MiniAppEntranceCell) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                if (C1468990oDm.LIZ(this.LIZ.f) != null) {
                    String str = data.e;
                    if (str == null) {
                        str = "";
                    }
                    C1469180oE5.LIZJ(str, C1472850oK0.LIZ(data.d), C1468990oDm.LIZLLL(this.LIZ.f), Integer.valueOf(i2), data.getRecommendReason());
                }
            }
        });
        if (C1468990oDm.LIZLLL(this.f) && (c1462200o2pLIZ = C1461930o2O.LIZ()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462200o2pLIZ.i.LIZ(c1462200o2pLIZ, C1462200o2p.p[3])) != null && (c07gn = (C07GN) interfaceC1162304Zu.getValue()) != null && c07gn.LIZ) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        if (z) {
            ((ImageView) _$_findCachedViewById(R.id.dqt)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dqt), new ACListenerS67S0100000_30(this, 23));
            if (C1468990oDm.LIZ(this.f) != null) {
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_add_coupon_icon_show", false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app")), Room.class);
            }
        }
        MiniAppChooseListViewModel miniAppChooseListViewModel = this.g;
        if (miniAppChooseListViewModel != null && (mutableLiveData4 = miniAppChooseListViewModel.d) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new AObjectS167S0100000_30(this, 50));
        }
        MiniAppChooseListViewModel miniAppChooseListViewModel2 = this.g;
        if (miniAppChooseListViewModel2 != null && (mutableLiveData3 = miniAppChooseListViewModel2.e) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObjectS167S0100000_30(this, 51));
        }
        MiniAppChooseListViewModel miniAppChooseListViewModel3 = this.g;
        if (miniAppChooseListViewModel3 != null && (mutableLiveData2 = miniAppChooseListViewModel3.f) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS167S0100000_30(this, 52));
        }
        MiniAppChooseListViewModel miniAppChooseListViewModel4 = this.g;
        if (miniAppChooseListViewModel4 != null && (mutableLiveData = miniAppChooseListViewModel4.g) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS167S0100000_30(this, 53));
        }
        super.onViewCreated(view, bundle);
        C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LIST).LJIIL(null, "view_created");
        if (!C1468990oDm.LIZLLL(this.f)) {
            i = 1;
        }
        C1439540nSH.LIZLLL(1, i, 1, "", "");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f68, viewGroup, false);
    }
}
