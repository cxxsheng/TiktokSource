package X;

import Y.AActionS578S0100000_14;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import Y.ASListenerS1S0101000_14;
import Y.ASListenerS3S0200000_14;
import Y.ASListenerS7S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.ViewHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECItemOperationType;
import com.bytedance.android.ec.hybrid.list.entity.ECSectionOperationType;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.InteractiveControl;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.status.DefaultStoreTadLoadingStatusView;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.store.utils.playable.controller.RestrictMarginAreaProcessor;
import com.bytedance.android.ec.store.utils.playable.controller.playcontrol.PlayControlStrategy;
import com.bytedance.android.ec.vlayout.layout.StickyLayoutHelper;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ShopMarketingScene;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopProductListBffResponseDTO;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridDataTransformer;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridHolderCreatorSource;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridTabExtKt;
import com.bytedance.android.shopping.store.hybridproduct.holder.ECShopLynxCardHolder;
import com.bytedance.android.shopping.store.hybridproduct.holder.creator.ECShopHybridHolderFactory;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopHybridProductLoadMoreModule;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0NMQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NMQ extends QFragmentPresenter implements LifecycleEventObserver {
    public static final int C = ExtensionsKt.LIZ(100);
    public final C596940NMr A;
    public final C596950NMs B;
    public final ECStoreViewModel a;
    public final String b;
    public final ECStoreParam c;
    public final Map<String, ? super Object> d;
    public final boolean e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public ECHybridListContainer i;
    public ECHybridListEngine j;
    public ViewGroup k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1832m;
    public boolean n;
    public boolean o;
    public Float p;
    public Integer q;
    public final TreeMap<Integer, StickyLayoutHelper> r;
    public final List<Runnable> s;

    /* renamed from: t, reason: collision with root package name */
    public C597260NNx f1833t;
    public final Set<String> u;
    public final C596980NMv v;
    public C0NMS w;
    public RunnableC590930Mzo x;
    public CompositeDisposable y;
    public boolean z;

    public final ECShopHybridProductViewModel LLJL() {
        return (ECShopHybridProductViewModel) this.h.getValue();
    }

    public final LifecycleOwner getLifecycleOwner() {
        return (LifecycleOwner) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C0NMS c0nms = this.w;
        if (c0nms != null) {
            C596830NMg c596830NMg = c0nms.d;
            if (c596830NMg != null) {
                c596830NMg.LIZ.LIZJ();
            }
            EventBusWrapper.unregister(c0nms);
            c0nms.b.getLifecycle().removeObserver(c0nms);
        }
        EventCenter.unregisterJsEventSubscriber("ecom.shop.update_product_notify_status", this.v);
        ECLiveHybridUtil.unregisterJsEventSubscriber("successJoinVip", this.A);
        ECLiveHybridUtil.unregisterJsEventSubscriber("successExitVip", this.B);
        this.a.tl1().LJFF();
        getFragment().getLifecycle().removeObserver(this);
    }

    public final void LLJLILLLLZIIL(ECShopProductListBffResponseDTO eCShopProductListBffResponseDTO) {
        final ECHybridListDTO hybridList = eCShopProductListBffResponseDTO.getHybridList();
        if (hybridList != null) {
            CompositeDisposable compositeDisposable = this.y;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            this.y = new CompositeDisposable();
            ECHybridListDTO.Companion.getClass();
            final boolean z = false;
            final C589820My1 c589820My1 = null;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0NHy
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<ECHybridListVO> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                    ECHybridListDTO eCHybridListDTO = hybridList;
                    boolean z2 = z;
                    C589820My1 c589820My12 = c589820My1;
                    companion.getClass();
                    emitter.onNext(ECHybridListDTO.Companion.LIZLLL(eCHybridListDTO, z2, c589820My12));
                    emitter.onComplete();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Disposable disposableSubscribe = observableCreate.doOnNext(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 308), 61)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(eCShopProductListBffResponseDTO, this, 67), 61), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(164), 61), new AActionS578S0100000_14(this, 1));
            CompositeDisposable compositeDisposable2 = this.y;
            if (compositeDisposable2 != null) {
                compositeDisposable2.add(disposableSubscribe);
            }
        }
    }

    public final int LLJJL(ECHybridListSectionVO eCHybridListSectionVO) {
        ECHybridListAdapter adapter;
        BaseViewHolder baseViewHolderFindViewHolderById;
        View view;
        ECHybridListAdapter adapter2;
        String itemId;
        ECHybridListItemVO eCHybridListItemVO;
        ArrayList<ECHybridListItemVO> items = eCHybridListSectionVO.getItems();
        if (items != null) {
            Iterator<ECHybridListItemVO> it = items.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getItemId(), LLJL().r)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf != null && numValueOf.intValue() != -1) {
                ArrayList<ECHybridListItemVO> items2 = eCHybridListSectionVO.getItems();
                if (items2 != null) {
                    int size = items2.size();
                    ECHybridListEngine eCHybridListEngine = this.j;
                    if (eCHybridListEngine != null && (adapter = eCHybridListEngine.getAdapter()) != null && (baseViewHolderFindViewHolderById = adapter.findViewHolderById("__PRODUCTS_SECTION__", LLJL().r)) != null && (view = baseViewHolderFindViewHolderById.itemView) != null) {
                        Rect rect = new Rect();
                        Rect rect2 = new Rect();
                        view.getGlobalVisibleRect(rect);
                        for (int iIntValue = numValueOf.intValue(); iIntValue < size; iIntValue++) {
                            ECHybridListEngine eCHybridListEngine2 = this.j;
                            if (eCHybridListEngine2 != null && (adapter2 = eCHybridListEngine2.getAdapter()) != null) {
                                ArrayList<ECHybridListItemVO> items3 = eCHybridListSectionVO.getItems();
                                if (items3 == null || (eCHybridListItemVO = items3.get(iIntValue)) == null || (itemId = eCHybridListItemVO.getItemId()) == null) {
                                    itemId = "";
                                }
                                BaseViewHolder baseViewHolderFindViewHolderById2 = adapter2.findViewHolderById("__PRODUCTS_SECTION__", itemId);
                                if (baseViewHolderFindViewHolderById2 != null) {
                                    View itemView = baseViewHolderFindViewHolderById2.itemView;
                                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                    itemView.getGlobalVisibleRect(rect2);
                                    if (rect2.top > rect.bottom) {
                                        int i2 = rect2.left;
                                        int i3 = rect.right;
                                        int i4 = C;
                                        if (i2 < i3 - i4 && rect2.right > rect.left + i4) {
                                            return iIntValue;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0NQi] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ECHybridListEngine eCHybridListEngineBuild;
        ECHybridRecyclerView recyclerView;
        ArrayList<ECHybridListSectionVO> sections;
        int i;
        int size;
        ECHybridListVO data;
        ArrayList<ECHybridListSectionVO> sections2;
        ECHybridListSectionVO next;
        ECHybridRecyclerView recyclerView2;
        ECHybridRecyclerView recyclerView3;
        ECHybridRecyclerView recyclerView4;
        ECHybridRecyclerView recyclerView5;
        this.i = (ECHybridListContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g52);
        GradientDrawable gradientDrawableLIZ = C596910NMo.LIZ(10);
        ECHybridListContainer eCHybridListContainer = this.i;
        if (eCHybridListContainer != null) {
            eCHybridListContainer.setBackground(gradientDrawableLIZ);
        }
        if (!this.e) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.kwv);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C337470D4s.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false, ExtensionsKt.LIZIZ(12), ExtensionsKt.LIZIZ(12), 0.0f, 0.0f);
        }
        ECHybridListContainer eCHybridListContainer2 = this.i;
        if (eCHybridListContainer2 != null && (recyclerView5 = eCHybridListContainer2.getRecyclerView()) != null) {
            recyclerView5.setNeedFixCanScrollVerticallyAPI(true);
        }
        Context context = getQContext().context();
        this.k = (ViewGroup) getQuery().find(R.id.g53).view();
        LazyStatusView lazyStatusView = new LazyStatusView(context, null);
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusViewContainer");
            viewGroup = null;
        }
        viewGroup.addView(lazyStatusView);
        int i2 = 2;
        lazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C0NMG.LIZ, new C0NLQ(6, new ALambdaS838S0100000_7(this, 1026), null)), TuplesKt.to(C0NMH.LIZ, new C0NLQ(6, new ALambdaS838S0100000_7(this, 1027), null))));
        lazyStatusView.LIZ(new DefaultStoreTadLoadingStatusView(context).LIZ());
        LLJL().i.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS71S0200000_14(this, lazyStatusView, 12));
        final Fragment fragment = getFragment();
        final C605070NhW c605070NhW = new C605070NhW();
        final ECShopHybridProductViewModel tabViewModel = LLJL();
        final ECStoreViewModel viewModel = this.a;
        String sceneId = this.b;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Map mapLIZ = ShopHybridHolderCreatorSource.LIZ(ECShopHybridHolderFactory.LIZ);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) mapLIZ).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Function5 function5 = (Function5) entry.getValue();
            C596770NMa c596770NMa = ShopHybridDataTransformer.LIZ.get(Integer.valueOf(iIntValue));
            if (c596770NMa != null) {
                arrayList.add(new C0NMR(iIntValue, c596770NMa.LIZ, c596770NMa.LIZIZ, function5));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0NMR c0nmr = (C0NMR) it.next();
            final Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NOI> function52 = c0nmr.LIZLLL;
            ViewHolderCreator viewHolderCreator = new ViewHolderCreator() { // from class: X.0NMV
                @Override // com.bytedance.android.ec.hybrid.list.ability.ViewHolderCreator
                public final BaseViewHolder createViewHolder(ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return function52.invoke(fragment, parent, c605070NhW, tabViewModel, viewModel);
                }
            };
            Function2 function2 = c0nmr.LIZJ;
            Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any, kotlin.String?, com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridItemVO>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, i2);
            C596460NKv c596460NKv = new C596460NKv(c0nmr.LIZIZ, function2);
            int i3 = c0nmr.LIZ;
            Boolean[] boolArr = new Boolean[i2];
            boolArr[0] = Boolean.TRUE;
            boolArr[1] = Boolean.FALSE;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) boolArr);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it2 = listListOf.iterator();
            while (it2.hasNext()) {
                ((Boolean) it2.next()).booleanValue();
                arrayList2.add(Integer.valueOf(i3));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                ((Number) next2).intValue();
                linkedHashMap.put(next2, viewHolderCreator);
            }
            ECHybridListEngine.Companion.registerNativeHolder(sceneId, fragment, TuplesKt.to(Integer.valueOf(i3), c596460NKv), linkedHashMap);
            i2 = 2;
        }
        C0NOD c0nodTl1 = this.a.tl1();
        final ECStoreViewModel eCStoreViewModel = this.a;
        c0nodTl1.LJ(new InterfaceC615100Nxh(eCStoreViewModel) { // from class: X.0NQi
            @Override // X.InterfaceC615100Nxh
            public final void LIZ(SlcTemplateContext templateContext) {
                Intrinsics.checkNotNullParameter(templateContext, "templateContext");
            }

            {
                Intrinsics.checkNotNullParameter(eCStoreViewModel, "storeViewModel");
            }
        });
        ECHybridListContainer eCHybridListContainer3 = this.i;
        if (eCHybridListContainer3 != null) {
            ECHybridListEngine.Builder builder = new ECHybridListEngine.Builder(getQContext().context(), this.b);
            builder.bindView(eCHybridListContainer3);
            builder.bindLifecycle(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()));
            builder.setEarlyCountForAutoLoad(((C596860NMj) ECStoreSettings.LIZLLL.getValue()).LIZ());
            builder.addFirstScreenCallback(new ALambdaS1001S0100000_14(this, 9));
            builder.registerAbility(LynxHolderCreator.class, new LynxHolderCreator() { // from class: X.0NLk
                @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
                public final ECLynxCardHolder createLynxHolder(Context context2) {
                    Window window;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    C346330DbA c346330DbA = new C346330DbA(context2);
                    c346330DbA.setOrientation(1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c346330DbA, new RecyclerView.LayoutParams(-1, -2));
                    C0NMQ c0nmq = this.a;
                    ECShopLynxCardHolder eCShopLynxCardHolder = new ECShopLynxCardHolder(c346330DbA, c0nmq.b, c0nmq.a);
                    Pair[] pairArr = new Pair[1];
                    C0NMQ c0nmq2 = this.a;
                    Map<String, ? super Object> map = c0nmq2.d;
                    map.put("tab_id", c0nmq2.LLJL().g.getRequestTabType());
                    Activity activityFindActivity = ECUIExtensionsKt.findActivity(c0nmq2.getQContext().context());
                    String str = null;
                    if (activityFindActivity != null && (window = activityFindActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                        str = (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) & 8192) == 8192 ? "lite" : "dark";
                    }
                    map.put("status-bar-translucent-style", str);
                    pairArr[0] = TuplesKt.to("meta_info", map);
                    eCShopLynxCardHolder.setGlobalProps(MapsKt__MapsKt.mutableMapOf(pairArr));
                    return eCShopLynxCardHolder;
                }
            });
            builder.registerAbility(ItemTypeMappingAbility.class, new ItemTypeMappingAbility() { // from class: X.0NMT
                @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
                public final void release() {
                }

                @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
                public final int getHybridOriginVoType(int i4) {
                    C0NMY c0nmy;
                    IntRange intRange = C596780NMb.LIZ;
                    IntRange intRange2 = C596780NMb.LIZ;
                    int first = intRange2.getFirst();
                    if (i4 <= intRange2.getLast() && first <= i4) {
                        c0nmy = C596780NMb.LIZJ;
                    } else {
                        c0nmy = C596780NMb.LIZIZ;
                    }
                    Integer num = c0nmy.LIZJ.get(Integer.valueOf(i4));
                    if (num != null) {
                        return num.intValue();
                    }
                    return i4;
                }

                @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
                public final int getHybridRecyclerViewItemType(ECHybridListItemVO vo) {
                    int iIntValue2;
                    boolean z;
                    int iIntValue3;
                    C0NMY c0nmy;
                    ConcurrentHashMap<Integer, Integer> concurrentHashMap;
                    Intrinsics.checkNotNullParameter(vo, "vo");
                    IntRange intRange = C596780NMb.LIZ;
                    Integer itemType = vo.getItemType();
                    if (itemType == null) {
                        return 0;
                    }
                    int iIntValue4 = itemType.intValue();
                    ECHybridListItemType.Companion companion = ECHybridListItemType.Companion;
                    if (companion.isLynxCard(iIntValue4)) {
                        Integer itemType2 = vo.getItemType();
                        if (itemType2 != null) {
                            iIntValue2 = itemType2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        Integer numValueOf = Integer.valueOf(iIntValue2);
                        Integer spanSize = vo.getSpanSize();
                        if (spanSize != null && spanSize.intValue() >= 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (numValueOf != null) {
                            if (!companion.isLynxCard(numValueOf.intValue())) {
                                return numValueOf.intValue();
                            }
                            iIntValue3 = numValueOf.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        IntRange intRange2 = C596780NMb.LIZ;
                        int first = intRange2.getFirst();
                        if (iIntValue3 <= intRange2.getLast() && first <= iIntValue3) {
                            c0nmy = C596780NMb.LIZJ;
                        } else {
                            c0nmy = C596780NMb.LIZIZ;
                        }
                        if (z) {
                            concurrentHashMap = c0nmy.LIZIZ;
                        } else {
                            concurrentHashMap = c0nmy.LIZ;
                        }
                        Integer num = concurrentHashMap.get(Integer.valueOf(iIntValue3));
                        if (num != null) {
                            return num.intValue();
                        }
                        int andIncrement = c0nmy.LIZLLL.getAndIncrement();
                        concurrentHashMap.put(Integer.valueOf(iIntValue3), Integer.valueOf(andIncrement));
                        c0nmy.LIZJ.put(Integer.valueOf(andIncrement), Integer.valueOf(iIntValue3));
                        return andIncrement;
                    }
                    return iIntValue4;
                }
            });
            builder.registerAbility(LoadMoreAbility.class, new LoadMoreAbility() { // from class: X.0NMc
                @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility
                public final void loadMore() {
                    if (this.a.LLJL().Q) {
                        this.a.LLJL().Zk1();
                    }
                }
            });
            builder.registerAbility(LoadMoreHolderCreator.class, new LoadMoreHolderCreator() { // from class: X.0NJx
                @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
                public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    int i4 = C596230NJy.r;
                    ECShopHybridProductViewModel viewModel2 = this.a.LLJL();
                    Fragment fragment2 = this.a.getFragment();
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    QUIManager qUIManager = new QUIManager();
                    ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                    Context context2 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    View view = companion.get(context2).getView(R.layout.__res_0x7f0d3468, null, false);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk5);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new LinearLayout.LayoutParams(-1, DimensUtilKt.getDp(44)));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(0, DimensUtilKt.getDp(12), 0, DimensUtilKt.getDp(12));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, -2));
                    ECShopHybridProductLoadMoreModule eCShopHybridProductLoadMoreModule = new ECShopHybridProductLoadMoreModule(fragment2, view);
                    Context context3 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    qUIManager.init(eCShopHybridProductLoadMoreModule, context3, fragment2);
                    return new C596230NJy(qUIManager, view, viewModel2);
                }
            });
            eCHybridListEngineBuild = builder.build();
        } else {
            eCHybridListEngineBuild = null;
        }
        this.j = eCHybridListEngineBuild;
        if (eCHybridListEngineBuild != null && (recyclerView3 = eCHybridListEngineBuild.getRecyclerView()) != null) {
            this.w = new C0NMS(recyclerView3, getFragment(), new RestrictMarginAreaProcessor(RestrictMarginAreaProcessor.Companion.LIZ(), RestrictMarginAreaProcessor.Companion.LIZ(), RestrictMarginAreaProcessor.Companion.LIZ(), RestrictMarginAreaProcessor.Companion.LIZ()));
            this.f1833t = new C597260NNx();
            ECHybridListEngine eCHybridListEngine = this.j;
            if (eCHybridListEngine != null && (recyclerView4 = eCHybridListEngine.getRecyclerView()) != null) {
                recyclerView4.setItemAnimator(this.f1833t);
            }
        }
        C0NMS c0nms = this.w;
        if (c0nms != null) {
            c0nms.b.getLifecycle().addObserver(c0nms);
            C596830NMg c596830NMg = new C596830NMg(new C0NN7(), new C596840NMh(c0nms.a), c0nms.c, PlayControlStrategy.ORDER_FIRST_IMAGE);
            RecyclerView recyclerView6 = c0nms.a;
            Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
            c596830NMg.LJ = recyclerView6;
            recyclerView6.addOnScrollListener(c596830NMg.LJII);
            c0nms.d = c596830NMg;
            EventBusWrapper.register(c0nms);
        }
        ECHybridListEngine eCHybridListEngine2 = this.j;
        if (eCHybridListEngine2 != null && (recyclerView2 = eCHybridListEngine2.getRecyclerView()) != null) {
            recyclerView2.addOnScrollListener(new ASListenerS3S0200000_14(recyclerView2, this, 1));
        }
        ECHybridListEngine eCHybridListEngine3 = this.j;
        if (eCHybridListEngine3 != null) {
            eCHybridListEngine3.setStickySectionStateChangedListener(new ECHybridListEngine.IStickySectionStateChangedListener() { // from class: X.0NMZ
                @Override // com.bytedance.android.ec.hybrid.list.ECHybridListEngine.IStickySectionStateChangedListener
                public final void onStickySectionStateChanged(BaseViewHolder baseViewHolder, int i4, String sectionId, boolean z) {
                    Intrinsics.checkNotNullParameter(sectionId, "sectionId");
                    if (z && Intrinsics.areEqual(sectionId, "__PRODUCTS_END_SECTION__")) {
                        this.LIZ.a.K4.setValue(Boolean.FALSE);
                    } else {
                        this.LIZ.a.K4.setValue(Boolean.TRUE);
                    }
                }
            });
        }
        ECHybridListVO eCHybridListVO = LLJL().P;
        if (eCHybridListVO != null && (sections = eCHybridListVO.getSections()) != null && !sections.isEmpty()) {
            ECHybridListVO eCHybridListVO2 = LLJL().P;
            if (eCHybridListVO2 != null) {
                ShopHybridTabExtKt.LJ(this, eCHybridListVO2, LLJL().Q);
                ECHybridListEngine eCHybridListEngine4 = this.j;
                if (eCHybridListEngine4 != null) {
                    eCHybridListEngine4.appendData(eCHybridListVO2);
                }
                ECHybridListEngine eCHybridListEngine5 = this.j;
                if (eCHybridListEngine5 != null && (data = eCHybridListEngine5.getData()) != null && (sections2 = data.getSections()) != null) {
                    Iterator<ECHybridListSectionVO> it4 = sections2.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (Intrinsics.areEqual(next.getSectionId(), "__PRODUCTS_SECTION__")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ECHybridListSectionVO eCHybridListSectionVO = next;
                    if (eCHybridListSectionVO != null) {
                        eCHybridListSectionVO.setOperationType(ECSectionOperationType.INSERT_SECTION);
                        ECHybridListEngine eCHybridListEngine6 = this.j;
                        if (eCHybridListEngine6 != null) {
                            ECHybridListEngine.updateSection$default(eCHybridListEngine6, eCHybridListSectionVO, Boolean.TRUE, null, 4, null);
                        }
                    }
                }
                C0NOK c0nok = this.a.h;
                ArrayList<ECHybridListSectionVO> sections3 = eCHybridListVO2.getSections();
                if (sections3 != null) {
                    Iterator<ECHybridListSectionVO> it5 = sections3.iterator();
                    i = 0;
                    while (it5.hasNext()) {
                        ArrayList<ECHybridListItemVO> items = it5.next().getItems();
                        if (items != null) {
                            size = items.size();
                        } else {
                            size = 0;
                        }
                        i += size;
                    }
                } else {
                    i = 0;
                }
                c0nok.LJ = i;
                final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 446);
                Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0NMW
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j) {
                        C599400NWd c599400NWd;
                        ECStorePerfMonitor eCStorePerfMonitor = this.a.a.L4;
                        if (eCStorePerfMonitor != null && (c599400NWd = eCStorePerfMonitor.LJIIJ) != null) {
                            c599400NWd.LIZJ(11, null);
                        }
                        aLambdaS845S0100000_14.invoke();
                    }
                });
            }
        } else {
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(LLJL().f.getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                c599500NWnLIZ.LJJIIZ(LLJL().H);
            }
            LLJL().Zk1();
        }
        ECHybridListEngine eCHybridListEngine7 = this.j;
        if (eCHybridListEngine7 != null && (recyclerView = eCHybridListEngine7.getRecyclerView()) != null) {
            recyclerView.setHasFixedSize(true);
        }
        this.a.v4.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 217), false);
        this.a.w4.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 218), false);
        LLJL().K.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 226), false);
        LLJL().M.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 227), false);
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NNc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECHybridRecyclerView recyclerView7;
                ViewTreeObserver viewTreeObserver;
                ECHybridRecyclerView recyclerView8;
                ECHybridListEngine eCHybridListEngine8;
                ECHybridRecyclerView recyclerView9;
                ECHybridRecyclerView recyclerView10;
                ECHybridRecyclerView recyclerView11;
                ECHybridRecyclerView recyclerView12;
                ECHybridRecyclerView recyclerView13;
                ECHybridRecyclerView recyclerView14;
                ECHybridRecyclerView recyclerView15;
                ShopHybridTabExtKt.LIZ(this.a);
                final C0NMQ c0nmq = this.a;
                Intrinsics.checkNotNullParameter(c0nmq, "<this>");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) c0nmq.g.getValue()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0NLo
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((View) c0nmq.g.getValue(), iArr);
                        int i4 = iArr[1];
                        Integer num = c0nmq.q;
                        if (num == null || i4 != num.intValue()) {
                            c0nmq.q = Integer.valueOf(iArr[1]);
                            TimonTransmit.android_view_View_post((View) c0nmq.g.getValue(), new Runnable() { // from class: X.0NLn
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    EventBusWrapper.post(new C0NJP());
                                }
                            });
                        }
                    }
                });
                c0nmq.a.C1.LIZIZ(c0nmq.getLifecycleOwner(), new Observer<Float>() { // from class: X.0NLl
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        EventBusWrapper.post(new C0NJP());
                    }
                }, false);
                C0NMQ c0nmq2 = this.a;
                c0nmq2.LLJL().L.setValue(Boolean.FALSE);
                c0nmq2.LLJL().L.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(c0nmq2.getQContext()), new AObjectS152S0100000_14(c0nmq2, 228), false);
                C0NMQ c0nmq3 = this.a;
                Intrinsics.checkNotNullParameter(c0nmq3, "<this>");
                c0nmq3.a.q4.LIZIZ(c0nmq3.getLifecycleOwner(), new AObjectS152S0100000_14(c0nmq3, 219), false);
                if (c0nmq3.l > 0) {
                    ShopHybridTabExtKt.LJFF(c0nmq3, C597070NNe.LIZ(c0nmq3.j));
                } else {
                    ShopHybridTabExtKt.LJFF(c0nmq3, -1);
                }
                ECHybridListEngine eCHybridListEngine9 = c0nmq3.j;
                if (eCHybridListEngine9 != null && (recyclerView15 = eCHybridListEngine9.getRecyclerView()) != null) {
                    recyclerView15.addOnScrollListener(new ASListenerS7S0100000_14(c0nmq3, 12));
                }
                ECHybridListEngine eCHybridListEngine10 = c0nmq3.j;
                if (eCHybridListEngine10 != null && (recyclerView14 = eCHybridListEngine10.getRecyclerView()) != null) {
                    recyclerView14.addOnScrollListener(new ASListenerS7S0100000_14(c0nmq3, 13));
                }
                ECHybridListEngine eCHybridListEngine11 = c0nmq3.j;
                if (eCHybridListEngine11 != null && (recyclerView13 = eCHybridListEngine11.getRecyclerView()) != null) {
                    recyclerView13.addOnScrollListener(new ASListenerS7S0100000_14(c0nmq3, 14));
                }
                C0NMQ c0nmq4 = this.a;
                Intrinsics.checkNotNullParameter(c0nmq4, "<this>");
                ECHybridListEngine eCHybridListEngine12 = c0nmq4.j;
                if (eCHybridListEngine12 != null && (recyclerView12 = eCHybridListEngine12.getRecyclerView()) != null) {
                    recyclerView12.addOnScrollListener(new ASListenerS7S0100000_14(c0nmq4, 11));
                }
                C0NMQ c0nmq5 = this.a;
                Intrinsics.checkNotNullParameter(c0nmq5, "<this>");
                Integer requestTabType = c0nmq5.LLJL().g.getRequestTabType();
                if (requestTabType != null && requestTabType.intValue() == 3) {
                    c0nmq5.LLJL().E.LIZIZ(c0nmq5.getLifecycleOwner(), new AObjectS152S0100000_14(c0nmq5, 222), false);
                    c0nmq5.LLJL().F.LIZIZ(c0nmq5.getLifecycleOwner(), new AObjectS152S0100000_14(c0nmq5, 223), false);
                    c0nmq5.LLJL().G.LIZIZ(c0nmq5.getLifecycleOwner(), new AObjectS152S0100000_14(c0nmq5, 224), false);
                }
                C0NMQ c0nmq6 = this.a;
                Intrinsics.checkNotNullParameter(c0nmq6, "<this>");
                c0nmq6.LLJL().k.LIZIZ(c0nmq6.getLifecycleOwner(), new AObjectS152S0100000_14(c0nmq6, 220), false);
                C0NMQ c0nmq7 = this.a;
                Intrinsics.checkNotNullParameter(c0nmq7, "<this>");
                c0nmq7.LLJL().n.LIZIZ(c0nmq7.getLifecycleOwner(), new AObjectS152S0100000_14(c0nmq7, 225), false);
                final C0NMQ c0nmq8 = this.a;
                c0nmq8.getClass();
                ECHybridListEngine eCHybridListEngine13 = c0nmq8.j;
                if (eCHybridListEngine13 != null && (recyclerView11 = eCHybridListEngine13.getRecyclerView()) != null) {
                    recyclerView11.addOnScrollListener(new ASListenerS1S0101000_14(c0nmq8, 1));
                }
                ECHybridListEngine eCHybridListEngine14 = c0nmq8.j;
                if (eCHybridListEngine14 != null && (recyclerView10 = eCHybridListEngine14.getRecyclerView()) != null) {
                    recyclerView10.addOnScrollListener(new RecyclerViewPerformanceMonitor(new MonitorSceneWrapper(MonitorScenes.EC_STORE_FPS, "products_hybrid", null)));
                }
                if (ECStoreSettings.LIZIZ() == 0 && (eCHybridListEngine8 = c0nmq8.j) != null && (recyclerView9 = eCHybridListEngine8.getRecyclerView()) != null) {
                    FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                    MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper(MonitorScenes.EC_SHOP_FPS, "products_hybrid", null);
                    companion.getClass();
                    FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).startRecyclerView(recyclerView9);
                }
                ECHybridListEngine eCHybridListEngine15 = c0nmq8.j;
                if (eCHybridListEngine15 != null && (recyclerView8 = eCHybridListEngine15.getRecyclerView()) != null) {
                    recyclerView8.addOnScrollListener(new ASListenerS3S0200000_14(recyclerView8, c0nmq8, 0));
                }
                ECHybridListEngine eCHybridListEngine16 = c0nmq8.j;
                if (eCHybridListEngine16 != null && (recyclerView7 = eCHybridListEngine16.getRecyclerView()) != null && (viewTreeObserver = recyclerView7.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0NNd
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            BaseViewHolder baseViewHolderFindViewHolderById;
                            ECHybridListEngine eCHybridListEngine17 = c0nmq8.j;
                            if (eCHybridListEngine17 != null && (baseViewHolderFindViewHolderById = eCHybridListEngine17.findViewHolderById("__FILTER_SECTION__", "666")) != null) {
                                View itemView = baseViewHolderFindViewHolderById.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                int iLJFF = C337620D5h.LJFF(0, ArraysKt___ArraysKt.getOrNull(C0DU9.LIZJ(itemView), 1)) + C337620D5h.LJFF(0, Integer.valueOf(baseViewHolderFindViewHolderById.itemView.getHeight()));
                                Integer value = c0nmq8.a.y2.getValue();
                                if (value == null || value.intValue() != iLJFF) {
                                    c0nmq8.a.y2.setValue(Integer.valueOf(iLJFF));
                                }
                            }
                        }
                    });
                }
                C0NMQ c0nmq9 = this.a;
                Intrinsics.checkNotNullParameter(c0nmq9, "<this>");
                c0nmq9.LLJL().v.LIZIZ(c0nmq9.getLifecycleOwner(), new AObjectS152S0100000_14(c0nmq9, 221), false);
            }
        });
        LLJL().C = true;
        Iterator it6 = ((ArrayList) LLJL().D).iterator();
        while (it6.hasNext()) {
            ((Runnable) it6.next()).run();
        }
        EventCenter.registerJsEventSubscriber("ecom.shop.update_product_notify_status", this.v);
        ECLiveHybridUtil.registerJsEventSubscriber("successJoinVip", this.A);
        ECLiveHybridUtil.registerJsEventSubscriber("successExitVip", this.B);
        getFragment().getLifecycle().addObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C23638097x.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.z = true;
                    return;
                }
                return;
            } else {
                CompositeDisposable compositeDisposable = this.y;
                if (compositeDisposable == null) {
                    return;
                }
                compositeDisposable.dispose();
                return;
            }
        }
        synchronized (this) {
            while (!((ArrayList) this.s).isEmpty()) {
                ((Runnable) ((ArrayList) this.s).remove(0)).run();
            }
        }
        if (!this.z) {
            return;
        }
        this.a.Jl1(ShopMarketingScene.CART_UPDATE, null);
        this.z = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0NMv] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0NMr] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0NMs] */
    public C0NMQ(final ECStoreModuleBinderFragment fragment, ECStoreViewModel storeViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.a = storeViewModel;
        this.b = storeViewModel.D4;
        this.c = storeViewModel.f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = storeViewModel.N4;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("extra_dict", storeViewModel.f.getSchemaQueryMap());
        String passThroughParam = storeViewModel.f.getPassThroughParam("pass_through_api");
        linkedHashMap.put("pass_through_api", passThroughParam == null ? "" : passThroughParam);
        this.d = linkedHashMap;
        this.e = storeViewModel.Dl1();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 445));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 447));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 448));
        this.r = new TreeMap<>();
        this.s = new ArrayList();
        this.u = new LinkedHashSet();
        this.v = new JsEventSubscriber() { // from class: X.0NMv
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map2 = params.toMap()) != null) {
                    Object obj = map2.get("sec_shop_id");
                    String strValueOf = String.valueOf(map2.get("product_id"));
                    String strValueOf2 = String.valueOf(map2.get("from"));
                    String strValueOf3 = String.valueOf(map2.get("status"));
                    if (!Intrinsics.areEqual(obj, this.a.LLJL().f.getSecShopId()) || !Intrinsics.areEqual(strValueOf2, "new_category_tab")) {
                        return;
                    }
                    C602430NdG<C596990NMw> c602430NdG = this.a.LLJL().p;
                    C596990NMw c596990NMw = new C596990NMw();
                    c596990NMw.LIZ = strValueOf;
                    c596990NMw.LIZIZ = strValueOf3;
                    c602430NdG.setValue(c596990NMw);
                }
            }
        };
        this.A = new IECJsEventSubscriber() { // from class: X.0NMr
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECShopMemberCardPresenter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("successJoinVip:");
                sb.append(params.opt("sec_shop_id"));
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(params.opt("sec_shop_id"), this.LIZ.LLJL().f.getSecShopId())) {
                    return;
                }
                if (fragment.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                    this.LIZ.LLJL().el1();
                    return;
                }
                final C0NMQ c0nmq = this.LIZ;
                ((ArrayList) c0nmq.s).add(new Runnable() { // from class: X.0NMt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c0nmq.LLJL().el1();
                    }
                });
            }
        };
        this.B = new IECJsEventSubscriber() { // from class: X.0NMs
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECShopMemberCardPresenter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("successJoinVip:");
                sb.append(params.opt("sec_shop_id"));
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(params.opt("sec_shop_id"), this.LIZ.LLJL().f.getSecShopId())) {
                    return;
                }
                if (fragment.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                    this.LIZ.LLJL().el1();
                    return;
                }
                final C0NMQ c0nmq = this.LIZ;
                ((ArrayList) c0nmq.s).add(new Runnable() { // from class: X.0NMu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c0nmq.LLJL().el1();
                    }
                });
            }
        };
    }

    public final void LLJLIL(InteractiveControl interactiveControl, final List<ECHybridListItemDTO> list, final ECHybridListSectionVO eCHybridListSectionVO, final Map<String, ECHybridListVO.ECHybridListItemConfig> map) {
        Integer numFindItemIndex;
        if (interactiveControl.getRemoveUnexposedProducts()) {
            HashSet<String> hashSet = LLJL().q;
            hashSet.removeAll(LLJL().l);
            Iterator<String> it = hashSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                ECHybridListEngine eCHybridListEngine = this.j;
                if (eCHybridListEngine != null && (numFindItemIndex = eCHybridListEngine.findItemIndex("__PRODUCTS_SECTION__", next)) != null) {
                    int iIntValue = numFindItemIndex.intValue();
                    ECHybridListEngine eCHybridListEngine2 = this.j;
                    if (eCHybridListEngine2 != null) {
                        eCHybridListEngine2.removeItemAtPosition(iIntValue);
                    }
                } else {
                    return;
                }
            }
            eCHybridListSectionVO.setOperationType(ECSectionOperationType.NONE);
            if (list.size() > 1) {
                for (ECHybridListItemDTO eCHybridListItemDTO : list.subList(1, list.size())) {
                    ArrayList<ECHybridListItemVO> items = eCHybridListSectionVO.getItems();
                    if (items != null) {
                        ECHybridListItemDTO.Companion companion = ECHybridListItemDTO.Companion;
                        String sectionId = eCHybridListSectionVO.getSectionId();
                        companion.getClass();
                        ECHybridListItemVO eCHybridListItemVOLIZIZ = ECHybridListItemDTO.Companion.LIZIZ(eCHybridListItemDTO, sectionId, false, null);
                        eCHybridListItemVOLIZIZ.setOperationType(ECItemOperationType.INSERT);
                        ShopHybridTabExtKt.LIZJ(eCHybridListItemVOLIZIZ, eCHybridListSectionVO);
                        items.add(eCHybridListItemVOLIZIZ);
                    }
                }
            }
            eCHybridListSectionVO.setOperationType(ECSectionOperationType.INSERT_SECTION);
            ECHybridListEngine eCHybridListEngine3 = this.j;
            if (eCHybridListEngine3 != null) {
                eCHybridListEngine3.updateSectionAndItemConfig(eCHybridListSectionVO, Boolean.FALSE, map);
            }
        }
        final String sectionId2 = eCHybridListSectionVO.getSectionId();
        TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.0Mzn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C597260NNx c597260NNx;
                int iLLJJL = this.a.LLJJL(eCHybridListSectionVO);
                if (iLLJJL != -1) {
                    ECHybridListItemDTO eCHybridListItemDTO2 = (ECHybridListItemDTO) CollectionsKt___CollectionsKt.firstOrNull(list);
                    if (eCHybridListItemDTO2 != null) {
                        ECHybridListItemDTO.Companion companion2 = ECHybridListItemDTO.Companion;
                        String str = sectionId2;
                        companion2.getClass();
                        ECHybridListItemVO eCHybridListItemVOLIZIZ2 = ECHybridListItemDTO.Companion.LIZIZ(eCHybridListItemDTO2, str, false, null);
                        eCHybridListItemVOLIZIZ2.setOperationType(ECItemOperationType.INSERT);
                        ShopHybridTabExtKt.LIZJ(eCHybridListItemVOLIZIZ2, eCHybridListSectionVO);
                        String itemId = eCHybridListItemVOLIZIZ2.getItemId();
                        if (itemId != null && (c597260NNx = this.a.f1833t) != null) {
                            ((ArrayList) c597260NNx.LJIIL).add(itemId);
                        }
                        try {
                            ArrayList<ECHybridListItemVO> items2 = eCHybridListSectionVO.getItems();
                            if (items2 != null) {
                                items2.add(iLLJJL, eCHybridListItemVOLIZIZ2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.ECShopHybridProductListPresenter$realInsertProduct$$inlined$Runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere();
                        }
                    }
                    eCHybridListSectionVO.setOperationType(ECSectionOperationType.INSERT_SECTION);
                    ECHybridListEngine eCHybridListEngine4 = this.a.j;
                    if (eCHybridListEngine4 != null) {
                        eCHybridListEngine4.updateSectionAndItemConfig(eCHybridListSectionVO, Boolean.FALSE, map);
                    }
                }
            }
        }, 500L);
    }
}
