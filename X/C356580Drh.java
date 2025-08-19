package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import Y.ASListenerS3S0100000_7;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.abscontainer.arch.core.ability.impl.DefaultFetcherAbility;
import com.bytedance.android.shopping.abscontainer.arch.core.lifecycle.LifecycleEnum;
import com.bytedance.android.shopping.abscontainer.arch.core.lifecycle.LifecycleImp;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import com.bytedance.android.shopping.abscontainer.arch.platform.slice.PlatformSliceSDK;
import com.bytedance.android.shopping.abscontainer.arch.platform.yata.PlatformYataAbilityProvider;
import com.bytedance.android.shopping.abscontainer.arch.platform.yata.PlatformYataBuilder;
import com.bytedance.android.shopping.abscontainer.commonbiz.platform.SliceTemplateManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.ImmersionBar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* renamed from: X.0Drh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356580Drh<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> {
    public final InterfaceC356610Drk<STATE, PROPS> LIZ;
    public final PageInfo LIZIZ;
    public C356630Drm<STATE, PROPS> LIZJ;
    public final C355390Dpm<STATE, PROPS> LIZLLL;
    public final C355630DqA LJ;
    public final C356670Drq LJFF;
    public final C356650Dro LJI;
    public final PROPS LJII;
    public final C356720Drv LJIIIIZZ;
    public final C356700Drt<STATE> LJIIIZ;
    public final C355550Dq2<STATE, PROPS> LJIIJ;
    public final DefaultFetcherAbility<STATE, PROPS> LJIIJJI;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        String sessionID;
        C356600Drj c356600Drj;
        C357950Dtu c357950Dtu = this.LJIIIIZZ.LIZIZ.LIZ;
        if (c357950Dtu == null) {
            c357950Dtu = new C357950Dtu(0);
        }
        this.LJIIIZ.LIZ(C357950Dtu.LIZ(c357950Dtu, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, 383));
        LJIJJ();
        PageInfo pageInfo = this.LIZIZ;
        if (pageInfo != null && (sessionID = pageInfo.getSessionID()) != null && (c356600Drj = (C356600Drj) ((LinkedHashMap) C356870DsA.LIZ).get(sessionID)) != null) {
            c356600Drj.LIZJ = this;
            c356600Drj.LJFF = true;
        }
    }

    public final void LIZIZ() {
        LJIL();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZJ.LIZIZ.LIZ).entrySet()) {
            ECLiveHybridUtil.unregisterJsEventSubscriber((String) entry.getKey(), (IECJsEventSubscriber) entry.getValue());
        }
        Map<String, C356600Drj> map = C356870DsA.LIZ;
        C356600Drj c356600DrjRemove = map.remove(this.LJII.LIZ.getSessionID());
        if (c356600DrjRemove != null) {
            map.remove(c356600DrjRemove.LIZ.LIZ.getSessionID());
        }
        this.LIZLLL.LIZ.destroy();
        CoroutineScopeKt.cancel$default(this.LJI.LIZ, null, 1, null);
    }

    public final void LIZJ(C355940Dqf response) {
        C356920DsF c356920DsF;
        C356880DsB c356880DsB;
        Intrinsics.checkNotNullParameter(response, "response");
        C356600Drj c356600Drj = (C356600Drj) ((LinkedHashMap) C356870DsA.LIZ).get(this.LIZIZ.getSessionID());
        if (c356600Drj != null && (c356920DsF = c356600Drj.LIZLLL) != null && (c356880DsB = c356920DsF.LIZ) != null) {
            C357950Dtu c357950Dtu = this.LJIIIIZZ.LIZIZ.LIZ;
            if (c357950Dtu == null) {
                c357950Dtu = new C357950Dtu(0);
            }
            this.LJIIIZ.LIZ(C357950Dtu.LIZ(c357950Dtu, c356880DsB.LIZ, c356880DsB.LIZIZ, c356880DsB.LIZJ, c356880DsB.LIZLLL, c356880DsB.LJ, c356880DsB.LJFF, null, null, null, 448));
        }
        this.LJ.LIZLLL(response.LIZIZ);
        LJ(response);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Drq] */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0DqE] */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0DqB] */
    public C356580Drh(final InterfaceC355980Dqj platformContainerDelegate, InterfaceC356610Drk<STATE, PROPS> injector, PageInfo pageInfo) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(injector, "injector");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        this.LIZ = injector;
        this.LIZIZ = pageInfo;
        final DefaultFetcherAbility<STATE, PROPS> defaultFetcherAbility = new DefaultFetcherAbility<>();
        this.LJIIJJI = defaultFetcherAbility;
        C356600Drj c356600Drj = (C356600Drj) ((LinkedHashMap) C356870DsA.LIZ).get(pageInfo.getSessionID());
        if (c356600Drj != null) {
            defaultFetcherAbility.LIZ(c356600Drj.LJ);
        }
        PROPS props = (PROPS) injector.initCustomProps(pageInfo);
        this.LJII = props;
        InterfaceC354840Dot interfaceC354840DotInitCustomState = injector.initCustomState();
        C356720Drv c356720Drv = new C356720Drv(null);
        this.LJIIIIZZ = c356720Drv;
        C356700Drt<STATE> c356700Drt = new C356700Drt<>(interfaceC354840DotInitCustomState, c356720Drv);
        this.LJIIIZ = c356700Drt;
        final C355560Dq3 c355560Dq3InitView = injector.initView(platformContainerDelegate.getRootView());
        final C356200Dr5 c356200Dr5 = new C356200Dr5(platformContainerDelegate, props.LIZIZ.LIZ);
        PlatformSliceSDK.LIZIZ(pageInfo, props, platformContainerDelegate);
        injector.preloadLayout(platformContainerDelegate);
        AbstractC355830DqU<STATE, PROPS> abstractC355830DqUInjectUplinkApi = injector.injectUplinkApi();
        Pair pairLIZ = PlatformYataBuilder.LIZ(props, c355560Dq3InitView, abstractC355830DqUInjectUplinkApi, platformContainerDelegate, c356200Dr5, defaultFetcherAbility);
        YaTaInstance yataInstance = (YaTaInstance) pairLIZ.getFirst();
        final C355390Dpm<STATE, PROPS> c355390Dpm = new C355390Dpm<>(yataInstance, (PlatformYataAbilityProvider) pairLIZ.getSecond());
        this.LIZLLL = c355390Dpm;
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        final C355630DqA c355630DqA = new C355630DqA(platformContainerDelegate, (SlcRenderContext) yataInstance.LJJIIZI(Reflection.getOrCreateKotlinClass(SlcRenderContext.class)));
        this.LJ = c355630DqA;
        Set<Object> customElements = injector.injectSliceCustomElements();
        Intrinsics.checkNotNullParameter(customElements, "customElements");
        SliceTemplateManager.LIZ();
        C356390DrO c356390DrOInjectCustomAbilities = injector.injectCustomAbilities(yataInstance);
        final InterfaceC355520Dpz interfaceC355520Dpz = (c356390DrOInjectCustomAbilities == null || (interfaceC355520Dpz = c356390DrOInjectCustomAbilities.LIZ) == null) ? new InterfaceC355520Dpz(platformContainerDelegate, c355560Dq3InitView) { // from class: X.0Dqk
            public final InterfaceC355980Dqj LIZ;

            @Override // X.InterfaceC355520Dpz
            public final View findSliceView(Map<String, ?> map) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC355520Dpz
            public final Map<String, Integer> getBoundingRect(View view) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC355520Dpz
            public final Pair<Integer, String> getSliceMetaInfo(Map<String, ?> map) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC355520Dpz
            public final View getViewByCode(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC355520Dpz
            public final void showToast(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC355520Dpz
            public final void setStatusBar(String theme) {
                ImmersionBar immersionBarWith;
                Intrinsics.checkNotNullParameter(theme, "theme");
                if (Intrinsics.areEqual(theme, "dark")) {
                    ImmersionBar immersionBarWith2 = ImmersionBar.with(this.LIZ.getContainerContext());
                    if (immersionBarWith2 != null) {
                        immersionBarWith2.statusBarDarkFont(false);
                        immersionBarWith2.init();
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(theme, "light") || (immersionBarWith = ImmersionBar.with(this.LIZ.getContainerContext())) == null) {
                    return;
                }
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }

            {
                Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
                Intrinsics.checkNotNullParameter(c355560Dq3InitView, "layoutStruct");
                this.LIZ = platformContainerDelegate;
            }

            @Override // X.InterfaceC355520Dpz
            public final void scrollToComponent(View view, View view2, Integer num, Map<String, ?> map, String str, Function0<Unit> function0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }
        } : interfaceC355520Dpz;
        final C356650Dro c356650Dro = new C356650Dro();
        this.LJI = c356650Dro;
        final ?? r14 = new InterfaceC356070Dqs() { // from class: X.0DqE
            @Override // X.InterfaceC356070Dqs
            public final void LIZ(String eventName, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                ECLiveHybridUtil.enqueueEvent(eventName, ECHybridGsonUtilKt.toJSONObject(params));
            }
        };
        C355550Dq2<C355260DpZ, C355230DpW> c355550Dq2 = new C355550Dq2<>(c356700Drt.LIZIZ, c356700Drt.LIZ, props, new InterfaceC355570Dq4(c355390Dpm, c355630DqA, interfaceC355520Dpz, defaultFetcherAbility, r14, c356200Dr5, c356650Dro, platformContainerDelegate) { // from class: X.0DqB
            public final InterfaceC355370Dpk LIZ;
            public final InterfaceC355970Dqi LIZIZ;
            public final InterfaceC355520Dpz LIZJ;
            public final InterfaceC356490DrY LIZLLL;
            public final InterfaceC356070Dqs LJ;
            public final C355590Dq6 LJFF;
            public final C355850DqW LJI;
            public final C355650DqC LJII;

            @Override // X.InterfaceC355570Dq4
            public final C355590Dq6 LIZ() {
                return this.LJFF;
            }

            @Override // X.InterfaceC355570Dq4
            public final InterfaceC355970Dqi LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC355570Dq4
            public final InterfaceC355370Dpk LIZJ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC355570Dq4
            public final C355850DqW LIZLLL() {
                return this.LJI;
            }

            @Override // X.InterfaceC355570Dq4
            public final InterfaceC356490DrY LJ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC355570Dq4
            public final InterfaceC356070Dqs LJFF() {
                return this.LJ;
            }

            @Override // X.InterfaceC355570Dq4
            public final C355650DqC LJI() {
                return this.LJII;
            }

            @Override // X.InterfaceC355570Dq4
            public final InterfaceC355520Dpz uiAbility() {
                return this.LIZJ;
            }

            {
                Intrinsics.checkNotNullParameter(c355390Dpm, "yataAbility");
                Intrinsics.checkNotNullParameter(c355630DqA, "sliceAbility");
                Intrinsics.checkNotNullParameter(interfaceC355520Dpz, "uiAbility");
                Intrinsics.checkNotNullParameter(defaultFetcherAbility, "fetcherAbility");
                Intrinsics.checkNotNullParameter(r14, "eventAbility");
                Intrinsics.checkNotNullParameter(c356200Dr5, "tracker");
                Intrinsics.checkNotNullParameter(c356650Dro, "asyncScope");
                Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainer");
                this.LIZ = c355390Dpm;
                this.LIZIZ = c355630DqA;
                this.LIZJ = interfaceC355520Dpz;
                this.LIZLLL = defaultFetcherAbility;
                this.LJ = r14;
                this.LJFF = new C355590Dq6(c356200Dr5);
                new Object() { // from class: X.0DrP
                    {
                        new LinkedHashMap();
                    }
                };
                this.LJI = new C355850DqW(platformContainerDelegate);
                this.LJII = new C355650DqC(c356650Dro);
            }
        }, c355560Dq3InitView, platformContainerDelegate);
        this.LJIIJ = c355550Dq2;
        final C356660Drp<STATE, PROPS> c356660DrpInjectBizModule = injector.injectBizModule(c355550Dq2);
        this.LIZJ = new C356630Drm<>(c356660DrpInjectBizModule);
        this.LJFF = new LifecycleImp(c356660DrpInjectBizModule) { // from class: X.0Drq
            public final Map<LifecycleEnum, C356850Ds8> LIZ;
            public final Map<LifecycleEnum, ? extends List<? extends AbstractC356710Dru<?, ?>>> LIZIZ;

            @Override // com.bytedance.android.shopping.abscontainer.arch.core.lifecycle.LifecycleImp
            public final List<AbstractC356710Dru<?, ?>> LJIIIIZZ(LifecycleEnum name) {
                Intrinsics.checkNotNullParameter(name, "name");
                List<AbstractC356710Dru<?, ?>> list = (List) this.LIZIZ.get(name);
                if (list == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return list;
            }

            {
                Intrinsics.checkNotNullParameter(c356660DrpInjectBizModule, "bizModule");
                this.LIZ = MapsKt__MapsKt.emptyMap();
                this.LIZIZ = MapsKt__MapsKt.emptyMap();
                Collection collection = c356660DrpInjectBizModule.LIZIZ;
                Map<LifecycleEnum, C356850Ds8> map = c356660DrpInjectBizModule.LIZ;
                this.LIZ = map;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (LifecycleEnum lifecycleEnum : LifecycleEnum.values()) {
                    linkedHashMap.put(lifecycleEnum, collection);
                }
                for (Map.Entry<LifecycleEnum, C356850Ds8> entry : map.entrySet()) {
                    LifecycleEnum key = entry.getKey();
                    C356850Ds8 value = entry.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : collection) {
                        if (value.LIZ.contains(((AbstractC356710Dru) obj).LJII())) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : collection) {
                        if (value.LIZIZ.contains(((AbstractC356710Dru) obj2).LJII())) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : collection) {
                        AbstractC356710Dru abstractC356710Dru = (AbstractC356710Dru) obj3;
                        if (!value.LIZ.contains(abstractC356710Dru.LJII()) && !value.LIZIZ.contains(abstractC356710Dru.LJII())) {
                            arrayList3.add(obj3);
                        }
                    }
                    linkedHashMap.put(key, CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3), (Iterable) arrayList2));
                }
                this.LIZIZ = linkedHashMap;
            }
        };
        C355130DpM c355130DpM = (C355130DpM) abstractC355830DqUInjectUplinkApi;
        c355130DpM.getClass();
        c355130DpM.LIZ = c355550Dq2;
        C356440DrT btmInfo = props.LIZIZ;
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        platformContainerDelegate.getPlatformContainer();
        if (platformContainerDelegate instanceof Fragment) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate((Fragment) platformContainerDelegate, btmInfo.LIZ, btmInfo.LIZIZ);
        } else if (platformContainerDelegate instanceof Activity) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate((Activity) platformContainerDelegate, btmInfo.LIZ, btmInfo.LIZIZ);
        }
        BcmSDK.setPageParams(PageFinder.via(platformContainerDelegate), "page_show", new BcmParams());
        c355560Dq3InitView.LIZ.addOnScrollListener(new ASListenerS3S0100000_7(this, 40));
        C356630Drm<STATE, PROPS> c356630Drm = new C356630Drm<>(c356660DrpInjectBizModule);
        this.LIZJ = c356630Drm;
        C356820Ds5 c356820Ds5 = c356630Drm.LIZIZ;
        List<InterfaceC356840Ds7> subscribers = c356630Drm.LIZ;
        c356820Ds5.getClass();
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(subscribers, 10)), 16));
        Iterator it = ((ArrayList) subscribers).iterator();
        while (it.hasNext()) {
            final InterfaceC356840Ds7 interfaceC356840Ds7 = (InterfaceC356840Ds7) it.next();
            Pair pair = TuplesKt.to(interfaceC356840Ds7.getEventName(), new IECJsEventSubscriber() { // from class: X.0Ds4
                @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                public void onReceiveJsEvent(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    interfaceC356840Ds7.onReceivedEvent(StringExtensionsKt.LJFF(params));
                }
            });
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ECLiveHybridUtil.registerJsEventSubscriber((String) entry.getKey(), (IECJsEventSubscriber) entry.getValue());
        }
        c356820Ds5.LIZ.putAll(linkedHashMap);
        final C355390Dpm<STATE, PROPS> c355390Dpm2 = this.LIZLLL;
        c355390Dpm2.getClass();
        c355390Dpm2.LIZIZ.LJ = this;
        YaTaInstance yaTaInstance = c355390Dpm2.LIZ;
        final C356670Drq c356670Drq = this.LJFF;
        yaTaInstance.LJJIFFI(new C1GLU() { // from class: X.0Drs
            @Override // X.C1GLU
            public final C358760DvD LIZ(C0E68 eventTriggerInfo) {
                Intrinsics.checkNotNullParameter(eventTriggerInfo, "eventTriggerInfo");
                C356670Drq c356670Drq2 = c356670Drq;
                String str = eventTriggerInfo.LIZIZ.LIZLLL;
                eventTriggerInfo.LIZ();
                return new C358760DvD(c356670Drq2.LJIILIIL(new C356170Dr2(eventTriggerInfo.LIZIZ.LJ, str)).LIZ);
            }
        });
        YaTaInstance yaTaInstance2 = c355390Dpm2.LIZ;
        final C356670Drq c356670Drq2 = this.LJFF;
        yaTaInstance2.LJJII(new InterfaceC357650DtQ() { // from class: X.0Drl
            @Override // X.InterfaceC357650DtQ
            public final C353200DmF LIZIZ(C356890DsC info) {
                C02MT c02mtLIZ;
                C353200DmF c353200DmF;
                boolean z;
                Intrinsics.checkNotNullParameter(info, "info");
                Object obj = c355390Dpm2.LIZJ;
                C356670Drq c356670Drq3 = c356670Drq2;
                synchronized (obj) {
                    C353250DmK c353250DmK = info.LIZIZ;
                    DownLinkDataResponse downLinkDataResponse = info.LIZJ;
                    String strLJIJ = info.LIZ.LJIJ();
                    Map<String, Object> map = c353250DmK.LIZIZ;
                    if (downLinkDataResponse != null) {
                        c02mtLIZ = C355870DqY.LIZ(downLinkDataResponse);
                    } else {
                        c02mtLIZ = null;
                    }
                    if (!c356670Drq3.LJIIJJI(new C355960Dqh(strLJIJ, map, c02mtLIZ)).LIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c353200DmF = new C353200DmF(z);
                }
                return c353200DmF;
            }
        });
        YaTaInstance yaTaInstance3 = c355390Dpm2.LIZ;
        final C356670Drq c356670Drq3 = this.LJFF;
        yaTaInstance3.LJIIJJI().LIZIZ = new InterfaceC353190DmE() { // from class: X.0Drr
            @Override // X.InterfaceC353190DmE
            public final C356940DsH LIZ(C353090Dm4 info) {
                Intrinsics.checkNotNullParameter(info, "info");
                String str = info.LIZIZ;
                Map<String, Object> map = info.LIZJ;
                C356860Ds9 c356860Ds9LJIIL = LJIIL(new C356830Ds6(info.LIZ, map, str));
                C0E66 c0e66LIZJ = null;
                if (c356860Ds9LJIIL.LIZ) {
                    c0e66LIZJ = C0E67.LIZJ(false, null, null, 7);
                }
                return new C356940DsH(c356860Ds9LJIIL.LIZ, c0e66LIZJ);
            }
        };
        YaTaInstance yaTaInstance4 = c355390Dpm2.LIZ;
        final C356670Drq c356670Drq4 = this.LJFF;
        yaTaInstance4.LIZIZ(new AbstractC362200E1v() { // from class: X.0Dry
            @Override // X.AbstractC362200E1v
            public final void LIZIZ(C357680DtT modifier) {
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                C356670Drq c356670Drq5 = c356670Drq4;
                String strLIZ = modifier.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                c356670Drq5.LJIIJ(strLIZ, modifier.LIZIZ());
            }
        });
        DefaultFetcherAbility<STATE, PROPS> defaultFetcherAbility2 = this.LJIIJJI;
        defaultFetcherAbility2.getClass();
        defaultFetcherAbility2.LIZ = this;
        Set<AbstractC354900Doz<STATE, PROPS>> events = this.LIZ.injectCustomEvents(this.LJIIJ);
        C355390Dpm<STATE, PROPS> c355390Dpm3 = this.LIZLLL;
        c355390Dpm3.getClass();
        Intrinsics.checkNotNullParameter(events, "events");
        Iterator<T> it2 = events.iterator();
        while (it2.hasNext()) {
            AbstractC354900Doz abstractC354900Doz = (AbstractC354900Doz) it2.next();
            c355390Dpm3.LIZ.LJJ(abstractC354900Doz.LIZLLL(), abstractC354900Doz);
        }
    }
}
