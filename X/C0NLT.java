package X;

import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import Y.ASListenerS1S0101000_14;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.SimpleViewHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorSceneWrapper;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorScenes;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.status.DefaultStoreTadLoadingStatusView;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.store.widget.ECRoundedLinearLayout;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.moments.ECStoreMixFragment;
import com.bytedance.android.shopping.store.moments.dto.ECStoreMomentResponse;
import com.bytedance.android.shopping.store.moments.dto.HybridListDTO;
import com.bytedance.android.shopping.store.moments.module.ECStoreShortVideoLoadMoreViewModule;
import com.bytedance.android.shopping.store.moments.module.ECStoreShortVideoViewModuleNew;
import com.bytedance.android.shopping.store.moments.viewmodel.ECStoreMomentViewModel;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NLT, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NLT extends QFragmentPresenter implements ByteXGenericLifecycleObserver {
    public final ECStoreViewModel a;
    public final StoreTabConfig b;
    public ECHybridListContainer c;
    public ECHybridListEngine d;
    public final Lazy e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final ECStoreMomentViewModel LLJJL() {
        return (ECStoreMomentViewModel) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String roomId;
        String anchorId;
        String strLJ;
        Object objCreateFailure;
        ECStoreMixFragment eCStoreMixFragment;
        ECStoreMomentResponse eCStoreMomentResponse;
        HybridListDTO hybridList;
        ECHybridListStyleVO listStyle;
        String sceneId;
        ECHybridListEngine eCHybridListEngine;
        ECHybridRecyclerView recyclerView;
        ECHybridRecyclerView recyclerView2;
        ECHybridRecyclerView recyclerView3;
        Activity activityFindActivity;
        this.c = (ECHybridListContainer) getQuery().find(R.id.g_f_res_0x7f0a32b4).view();
        if (this.a.Dl1()) {
            C337470D4s.LJI(getView(), true, 12.0f, 12.0f, 0.0f, 0.0f);
        }
        LLJJL().Yk1();
        Context context = getQContext().context();
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.zlc).view();
        LazyStatusView lazyStatusView = new LazyStatusView(context, null);
        viewGroup.addView(lazyStatusView);
        boolean z = false;
        lazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C0NMG.LIZ, new C0NLQ(6, new ALambdaS838S0100000_7(this, 1029), null)), TuplesKt.to(C0NMH.LIZ, new C0NLQ(6, new ALambdaS838S0100000_7(this, 1030), null))));
        lazyStatusView.LIZ(new DefaultStoreTadLoadingStatusView(context).LIZ());
        LLJJL().f7272m.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS71S0200000_14(viewGroup, lazyStatusView, 15));
        final Map mutableMap = MapsKt__MapsKt.toMutableMap(this.a.f.getTabMetaInfo(Integer.valueOf(TabEnum.MOMENTS_TAB.getType()), null));
        StoreV3LiveRoomVO value = this.a.s.getValue();
        if (value != null) {
            roomId = value.getRoomId();
        } else {
            roomId = null;
        }
        String str = "";
        if (roomId == null) {
            roomId = "";
        }
        mutableMap.put("room_id", roomId);
        StoreV3LiveRoomVO value2 = this.a.s.getValue();
        if (value2 == null || (anchorId = value2.getAnchorId()) == null) {
            anchorId = "";
        }
        mutableMap.put("anchor_id", anchorId);
        View view = getView();
        Intrinsics.checkNotNullParameter(view, "<this>");
        Context context2 = view.getContext();
        if (context2 == null || (activityFindActivity = ECUIExtensionsKt.findActivity(context2)) == null || (strLJ = C0NYP.LJ(activityFindActivity)) == null) {
            strLJ = "";
        }
        mutableMap.put("entrance_info", strLJ);
        ECHybridListEngine.Builder builder = new ECHybridListEngine.Builder(getQContext().context(), this.a.D4);
        ECHybridListContainer eCHybridListContainer = this.c;
        if (eCHybridListContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            eCHybridListContainer = null;
        }
        builder.bindView(eCHybridListContainer);
        builder.bindLifecycle(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()));
        builder.setEarlyCountForAutoLoad(2);
        builder.setPerformanceTraceMonitorScene(new HybridMonitorSceneWrapper(HybridMonitorScenes.EC_STORE_FPS, "moments", null, null, 12, null));
        ECShopABSettings.LIZ.getClass();
        builder.LJIILJJIL = ECShopABSettings.LJIIJJI();
        builder.addFirstScreenCallback(new ALambdaS1001S0100000_14(this, 14));
        builder.registerAbility(LoadMoreAbility.class, new LoadMoreAbility() { // from class: X.0NLZ
            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility
            public final void loadMore() {
                if (this.a.LLJJL().l) {
                    this.a.LLJJL().Yk1();
                }
            }
        });
        builder.registerAbility(LynxHolderCreator.class, new LynxHolderCreator() { // from class: X.0NIO
            @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
            public final ECLynxCardHolder createLynxHolder(Context context3) {
                Intrinsics.checkNotNullParameter(context3, "context");
                ECRoundedLinearLayout eCRoundedLinearLayout = new ECRoundedLinearLayout(context3, null, 6);
                eCRoundedLinearLayout.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCRoundedLinearLayout, new RecyclerView.LayoutParams(-1, -2));
                ECLynxCardHolder eCLynxCardHolder = new ECLynxCardHolder(eCRoundedLinearLayout, this.a.a.D4, ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
                eCLynxCardHolder.setGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("metaInfo", mutableMap)));
                return eCLynxCardHolder;
            }
        });
        builder.registerAbility(LoadMoreHolderCreator.class, new LoadMoreHolderCreator() { // from class: X.0NLV
            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
            public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i = C0NLY.r;
                ECStoreMomentViewModel viewModel = this.a.LLJJL();
                Fragment fragment = this.a.getFragment();
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                QUIManager qUIManager = new QUIManager();
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                View view2 = companion.get(context3).getView(R.layout.__res_0x7f0d3468, null, false);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zk5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new LinearLayout.LayoutParams(-1, DimensUtilKt.getDp(44)));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, DimensUtilKt.getDp(12), 0, DimensUtilKt.getDp(12));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(-1, -2));
                ECStoreShortVideoLoadMoreViewModule eCStoreShortVideoLoadMoreViewModule = new ECStoreShortVideoLoadMoreViewModule(view2, new C596510NLa(), fragment);
                Context context4 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                qUIManager.init(eCStoreShortVideoLoadMoreViewModule, context4, fragment);
                return new C0NLY(qUIManager, view2, viewModel);
            }
        });
        builder.setLoadSession(LLJJL().c);
        this.d = builder.build();
        try {
            objCreateFailure = (List) new Gson().fromJson(SettingKeys.getSTORE_MOMENT_TAB_PREFETCH_LYNX_URL(), new TypeToken<List<? extends String>>() { // from class: X.01lD
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.mom2.mod.pre.ecs83", "ineng", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Iterable arrayList = (List) objCreateFailure;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), 1);
        }
        ECHybridListEngine eCHybridListEngine2 = this.d;
        if (eCHybridListEngine2 != null && (recyclerView3 = eCHybridListEngine2.getRecyclerView()) != null) {
            recyclerView3.changeExposureLimit(0.6d);
        }
        ECHybridListEngine eCHybridListEngine3 = this.d;
        if (eCHybridListEngine3 != null && (recyclerView2 = eCHybridListEngine3.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS1S0101000_14(this, 2));
        }
        if (ECStoreSettings.LIZIZ() == 0 && (eCHybridListEngine = this.d) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
            MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(MonitorScenes.EC_SHOP_FPS, "moments", null);
            companion.getClass();
            FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).startRecyclerView(recyclerView);
        }
        ECHybridListEngine eCHybridListEngine4 = this.d;
        if (eCHybridListEngine4 != null) {
            ECHybridListEngine.preLoadCard$default(eCHybridListEngine4, linkedHashMap, null, null, false, 14, null);
        }
        ECHybridListEngine.Companion companion2 = ECHybridListEngine.Companion;
        ECHybridListEngine eCHybridListEngine5 = this.d;
        if (eCHybridListEngine5 != null && (sceneId = eCHybridListEngine5.getSceneId()) != null) {
            str = sceneId;
        }
        companion2.registerNativeHolder(str, ECHybridListItemType.SHOP_MOMENTS_SHORT_VIDEO_CARD_V2.getType(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new SimpleViewHolderCreator() { // from class: X.0NLU
            {
                super(null);
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.ViewHolderCreator
            public final BaseViewHolder createViewHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i = C0NLW.f1829t;
                C0NLT c0nlt = this.LIZIZ;
                ECStoreViewModel storeViewModel = c0nlt.a;
                Fragment fragment = c0nlt.getFragment();
                Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                QUIManager qUIManager = new QUIManager();
                View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d34c9, (ViewGroup) null);
                C596510NLa c596510NLa = new C596510NLa();
                Intrinsics.checkNotNull(viewInflate);
                C0NLW c0nlw = new C0NLW(qUIManager, viewInflate, c596510NLa, parent);
                qUIManager.setFragment(fragment);
                ECStoreShortVideoViewModuleNew eCStoreShortVideoViewModuleNew = new ECStoreShortVideoViewModuleNew(storeViewModel, viewInflate, c596510NLa, fragment, c0nlw);
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                qUIManager.init((QUIModule) eCStoreShortVideoViewModuleNew, context3, true);
                return c0nlw;
            }
        });
        Fragment fragment = getQContext().getFragment();
        if ((fragment instanceof ECStoreMixFragment) && (eCStoreMixFragment = (ECStoreMixFragment) fragment) != null && (eCStoreMomentResponse = eCStoreMixFragment.o) != null && (hybridList = eCStoreMomentResponse.getHybridList()) != null) {
            ECHybridListEngine eCHybridListEngine6 = this.d;
            if (eCHybridListEngine6 != null) {
                HybridListDTO.Companion.getClass();
                ECHybridListVO eCHybridListVOLIZ = C0NJF.LIZ(hybridList);
                if (this.a.Dl1() && (listStyle = eCHybridListVOLIZ.getListStyle()) != null) {
                    listStyle.setBackgroundColor("#00000000");
                }
                eCHybridListEngine6.setData(eCHybridListVOLIZ, true, "default");
            }
            LLJJL().f7272m.setValue(LoadStatus.InitializeSuccess);
        }
        LLJJL().g.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 247), true);
        this.a.il1();
        MutableLiveData<Boolean> mutableLiveData = LLJJL().d;
        if (this.a.al1() || !this.a.isFullScreen()) {
            z = true;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NLT(ECStoreMixFragment fragment, StoreTabConfig storeTabConfig, ECStoreViewModel storeViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.a = storeViewModel;
        this.b = storeTabConfig;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 486));
    }
}
