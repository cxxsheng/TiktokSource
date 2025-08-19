package com.bytedance.android.ec.hybrid.data;

import X.C0NF3;
import X.C0NFS;
import X.C2068807wp;
import X.C5643021u;
import X.C587750Mug;
import X.C587800Mul;
import X.C587830Muo;
import X.C587960Mv1;
import X.C588200MvP;
import X.C588560Mvz;
import X.InterfaceC584110Moo;
import X.InterfaceC587730Mue;
import X.InterfaceC587770Mui;
import X.InterfaceC587780Muj;
import X.InterfaceC587790Muk;
import Y.ACallableS3S2000000_14;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridApiConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader;
import com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridDataEngine implements InterfaceC587770Mui {
    public static final Lazy<Boolean> LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(56));
    public static final Lazy<Boolean> LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(57));
    public static final Lazy<Integer> LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(58));
    public static final Lazy<Boolean> LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(55));
    public static final Lazy<Long> LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(54));
    public static final ConcurrentHashMap<String, C587960Mv1> LJJ = new ConcurrentHashMap<>();
    public static final DefaultGeckoDataLoader LJJI = new DefaultGeckoDataLoader();
    public final String LIZ;
    public final InterfaceC587790Muk LIZIZ;
    public INetworkExtraApplier LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final InterfaceC584110Moo LJFF;
    public final InterfaceC587730Mue LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;
    public ECHybridConfigDTO LJIIIZ;
    public C587750Mug LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final CopyOnWriteArraySet<Object> LJIILJJIL;
    public final AtomicInteger LJIILL;
    public boolean LJIILLIIL;
    public List<String> LJIIZILJ;

    @Override // X.InterfaceC587770Mui
    public final void LIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJI.LIZ(params);
    }

    @Override // X.InterfaceC587770Mui
    public final void LIZIZ(List<String> apiKeyList, C2068807wp c2068807wp, ECHybridNetworkTask.Callback callback) {
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI.LIZIZ(apiKeyList, c2068807wp, callback);
    }

    @Override // X.InterfaceC587770Mui
    public final void LIZJ(C588200MvP callback, String tabId, List apiKeyList, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI.LIZJ(callback, tabId, apiKeyList, map, z);
    }

    @Override // X.InterfaceC587770Mui
    public final void LIZLLL(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        this.LJI.LIZLLL(apiKey);
    }

    @Override // X.InterfaceC587770Mui
    public final void LJ() {
        this.LJI.LJ();
    }

    @Override // X.InterfaceC587770Mui
    public final void LJII(String str) {
        this.LJI.LJII(str);
    }

    @Override // X.InterfaceC587770Mui
    public void fetch(String apiKey, Map<String, ? extends Object> map, Map<String, String> map2, ECHybridNetworkTask.Callback callback) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI.fetch(apiKey, map, map2, callback);
    }

    @Override // X.InterfaceC587770Mui
    public void fetchList(List<String> apiKeyList, ECHybridNetworkTask.Callback callback) {
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI.fetchList(apiKeyList, callback);
    }

    @Override // X.InterfaceC587770Mui
    public String getCacheByApiKey(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return this.LJI.getCacheByApiKey(apiKey);
    }

    public static final class Companion {
        public static boolean LIZJ() {
            return ECHybridDataEngine.LJIJ.getValue().booleanValue();
        }

        public static void LIZ(String str, String str2) {
            Single singleFromCallable = Single.fromCallable(new ACallableS3S2000000_14(str, str2, 0));
            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
            if (ECHybridDataEngine.LJIJJLI.getValue().booleanValue()) {
                Observable.timer(ECHybridDataEngine.LJIL.getValue().longValue(), TimeUnit.SECONDS).flatMapSingle(new AFunctionS447S0100000_14(new ALambdaS893S0100000_9(singleFromCallable, (Single<Unit>) 7), 1)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
            } else {
                singleFromCallable.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
            }
        }

        public static void LIZIZ(InterfaceC587790Muk interfaceC587790Muk, String str, RequestParams requestParams, String str2, boolean z, InterfaceC587780Muj interfaceC587780Muj) {
            if (LIZJ()) {
                interfaceC587790Muk = KevaGeckoDataLoader.a;
            }
            if (interfaceC587790Muk instanceof KevaGeckoDataLoader) {
                KevaGeckoDataLoader.a.getClass();
                if (((Boolean) KevaGeckoDataLoader.b.getValue()).booleanValue()) {
                    interfaceC587790Muk.getClass();
                    C587830Muo c587830MuoLIZJ = KevaGeckoDataLoader.LIZJ(str, str2);
                    if (c587830MuoLIZJ != null) {
                        interfaceC587780Muj.LIZ(c587830MuoLIZJ.LIZ, c587830MuoLIZJ.LIZJ);
                    }
                }
            }
            interfaceC587790Muk.Ci(str, Boolean.valueOf(z), requestParams, new C587800Mul(interfaceC587780Muj, str2, str));
        }
    }

    public final void LJIILLIIL() {
        C5643021u.LIZIZ(new ALambdaS845S0100000_14(this, 18));
    }

    public final Map<String, Integer> getPreloadTemplateConfig() {
        ECHybridConfigDTO eCHybridConfigDTO = this.LJIIIZ;
        if (eCHybridConfigDTO != null) {
            return eCHybridConfigDTO.getPreloadSchemaMap(this.LJ);
        }
        return null;
    }

    public final List<String> getRefreshApiKeyList() {
        ECHybridApiConfigDTO eCHybridApiConfigDTOLJIIJJI = LJIIJJI();
        if (eCHybridApiConfigDTOLJIIJJI != null) {
            return eCHybridApiConfigDTOLJIIJJI.getRefreshKeyList();
        }
        return null;
    }

    public final ECHybridApiConfigDTO LJIIJJI() {
        InterfaceC584110Moo interfaceC584110Moo = this.LJFF;
        if (interfaceC584110Moo == null) {
            ECHybridConfigDTO eCHybridConfigDTO = this.LJIIIZ;
            if (eCHybridConfigDTO != null) {
                return eCHybridConfigDTO.getApiConfig();
            }
            return null;
        }
        return interfaceC584110Moo.LIZ(this.LJIIIZ);
    }

    public final List<String> getLoadMoreApiKeyList() {
        ECHybridApiConfigDTO apiConfig;
        ECHybridConfigDTO eCHybridConfigDTO = this.LJIIIZ;
        if (eCHybridConfigDTO != null && (apiConfig = eCHybridConfigDTO.getApiConfig()) != null) {
            return apiConfig.getLoadMoreKeyList();
        }
        return null;
    }

    public static final class Builder {
        public String LIZ;
        public DefaultGeckoDataLoader LIZIZ;
        public INetworkExtraApplier LIZJ;
        public String LIZLLL = "";
        public InterfaceC584110Moo LJ;

        public final ECHybridDataEngine build() throws Throwable {
            if (this.LIZIZ == null) {
                this.LIZIZ = new DefaultGeckoDataLoader();
            }
            if (this.LIZ != null) {
                String str = this.LIZ;
                Intrinsics.checkNotNull(str);
                DefaultGeckoDataLoader defaultGeckoDataLoader = this.LIZIZ;
                if (defaultGeckoDataLoader == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceDataLoader");
                    defaultGeckoDataLoader = null;
                }
                return new ECHybridDataEngine(str, defaultGeckoDataLoader, this.LIZJ, this.LIZLLL, this.LJ);
            }
            throw new Throwable("configJsonPath can not be null");
        }

        public final Builder setHostVersionName(String v) {
            Intrinsics.checkNotNullParameter(v, "v");
            this.LIZLLL = v;
            return this;
        }

        public final Builder setNetworkExtraApplier(INetworkExtraApplier applier) {
            Intrinsics.checkNotNullParameter(applier, "applier");
            this.LIZJ = applier;
            return this;
        }
    }

    public final void LJIJ() {
        if (Companion.LIZJ()) {
            KevaGeckoDataLoader kevaGeckoDataLoader = KevaGeckoDataLoader.a;
            String str = this.LIZ;
            kevaGeckoDataLoader.getClass();
            if (KevaGeckoDataLoader.LIZ(str)) {
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZ(C588560Mvz.LIZIZ, "ECHybridDataEngine#writeConfigToKeva()");
                Companion.LIZ(this.LIZ, this.LIZLLL);
            }
        }
    }

    public final List<String> LJIIL() {
        List<String> mutableList = this.LJIIZILJ;
        if (mutableList == null) {
            ECHybridApiConfigDTO eCHybridApiConfigDTOLJIIJJI = LJIIJJI();
            if (eCHybridApiConfigDTOLJIIJJI != null) {
                mutableList = eCHybridApiConfigDTOLJIIJJI.getFirstScreenKeyList();
            } else {
                mutableList = null;
            }
        }
        if (((Boolean) this.LJIILIIL.getValue()).booleanValue()) {
            if (mutableList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : mutableList) {
                    if (true ^ Intrinsics.areEqual(obj, "popup_get")) {
                        arrayList.add(obj);
                    }
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (mutableList != null) {
                    mutableList.remove("marketing_resource_get");
                    mutableList.add(1, "marketing_resource_get");
                }
            }
            return null;
        }
        return mutableList;
    }

    public final boolean LJIIZILJ(boolean z) {
        if (!z) {
            HybridAppInfoService.INSTANCE.getClass();
            if (HybridAppInfoService.LJIIJJI() && this.LJIILL.get() != 0) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NF3 c0nf3 = C0NF3.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DataEngine won't release, because boundTimes = ");
                sb.append(this.LJIILL.get());
                ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
                return false;
            }
        }
        LJ();
        ((CompositeDisposable) this.LJIIIIZZ.getValue()).dispose();
        LJJI.release();
        return true;
    }

    public final void checkValidAndInit(final Function2<? super Boolean, ? super Throwable, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CompositeDisposable) this.LJIIIIZZ.getValue()).add(this.LIZIZ.Nl(this.LIZ).map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(7), 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14((Function2) callback, (Function2<? super Boolean, ? super Throwable, Unit>) this, (ECHybridDataEngine) 1), 3), new AConsumerS101S0100000_14((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.hybrid.data.ECHybridDataEngine.checkValidAndInit.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(Boolean.FALSE, th);
                return Unit.INSTANCE;
            }
        }, 3)));
    }

    public static void LJIILL(ECHybridDataEngine eCHybridDataEngine, ECHybridNetworkTask.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<String> listLJIIL = eCHybridDataEngine.LJIIL();
        if (listLJIIL == null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C588560Mvz.LIZIZ, "ECHybridDataEngine#prefetch(), return because firstScreenKeyList is null");
        } else {
            eCHybridDataEngine.LJI.LJI(listLJIIL, callback, false, null);
        }
    }

    public final void LJIILIIL(ECHybridConfigDTO eCHybridConfigDTO, Map map) {
        boolean zAreEqual;
        Map<String, ECHybridNetworkDTO> apiKey2NetworkDTOMap;
        if (map != null) {
            zAreEqual = Intrinsics.areEqual(map.get("is_from_keva"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.LJII = zAreEqual;
        if (eCHybridConfigDTO != null) {
            this.LJIIIZ = eCHybridConfigDTO;
            ECHybridApiConfigDTO eCHybridApiConfigDTOLJIIJJI = LJIIJJI();
            if (eCHybridApiConfigDTOLJIIJJI != null && (apiKey2NetworkDTOMap = eCHybridApiConfigDTOLJIIJJI.getApiKey2NetworkDTOMap()) != null) {
                this.LJI.LJIIIIZZ(apiKey2NetworkDTOMap);
            }
        }
    }

    public final void LJIIJ(RequestParams requestParams, boolean z, final InterfaceC587780Muj callback) {
        boolean z2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((Boolean) this.LJIIJJI.getValue()).booleanValue()) {
            C587750Mug c587750Mug = this.LJIIJ;
            if (c587750Mug != null) {
                Intrinsics.checkNotNull(c587750Mug);
                synchronized (c587750Mug.LIZ) {
                    z2 = c587750Mug.LIZIZ;
                }
                if (!z2) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, "load config callback merge to forwardCallback");
                    C587750Mug c587750Mug2 = this.LJIIJ;
                    if (c587750Mug2 != null) {
                        c587750Mug2.LIZLLL(callback);
                        return;
                    }
                    return;
                }
            }
            Lazy lazy2 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C0NFS.LIZIZ, "load config callback add to forwardCallback");
            final C587750Mug c587750Mug3 = new C587750Mug();
            c587750Mug3.LIZLLL(callback);
            this.LJIIJ = c587750Mug3;
            Companion.LIZIZ(this.LIZIZ, this.LIZ, requestParams, this.LIZLLL, z, new InterfaceC587780Muj() { // from class: X.0Muh
                @Override // X.InterfaceC587780Muj
                public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                    Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
                    this.LIZ.LJIIZILJ = CollectionsKt___CollectionsKt.toList(apiConfigDTOMap.keySet());
                    this.LIZ.LJI.LJIIIIZZ(apiConfigDTOMap);
                    InterfaceC587780Muj interfaceC587780Muj = c587750Mug3;
                    if (interfaceC587780Muj != null) {
                        interfaceC587780Muj.LIZ(l, apiConfigDTOMap);
                    }
                }

                @Override // X.InterfaceC587780Muj
                public final void LIZJ(Long l, String str, Throwable th) {
                    this.LIZ.getClass();
                    InterfaceC587780Muj interfaceC587780Muj = c587750Mug3;
                    if (interfaceC587780Muj != null) {
                        interfaceC587780Muj.LIZJ(l, str, th);
                    }
                }

                @Override // X.InterfaceC587780Muj
                public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
                    this.LIZ.LJIILIIL(eCHybridConfigDTO, map);
                    InterfaceC587780Muj interfaceC587780Muj = c587750Mug3;
                    if (interfaceC587780Muj != null) {
                        interfaceC587780Muj.LIZIZ(str, l, eCHybridConfigDTO, null);
                    }
                }
            });
            return;
        }
        Companion.LIZIZ(this.LIZIZ, this.LIZ, requestParams, this.LIZLLL, z, new InterfaceC587780Muj() { // from class: X.0Muh
            @Override // X.InterfaceC587780Muj
            public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
                Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
                this.LIZ.LJIIZILJ = CollectionsKt___CollectionsKt.toList(apiConfigDTOMap.keySet());
                this.LIZ.LJI.LJIIIIZZ(apiConfigDTOMap);
                InterfaceC587780Muj interfaceC587780Muj = callback;
                if (interfaceC587780Muj != null) {
                    interfaceC587780Muj.LIZ(l, apiConfigDTOMap);
                }
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZJ(Long l, String str, Throwable th) {
                this.LIZ.getClass();
                InterfaceC587780Muj interfaceC587780Muj = callback;
                if (interfaceC587780Muj != null) {
                    interfaceC587780Muj.LIZJ(l, str, th);
                }
            }

            @Override // X.InterfaceC587780Muj
            public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
                this.LIZ.LJIILIIL(eCHybridConfigDTO, map);
                InterfaceC587780Muj interfaceC587780Muj = callback;
                if (interfaceC587780Muj != null) {
                    interfaceC587780Muj.LIZIZ(str, l, eCHybridConfigDTO, null);
                }
            }
        });
    }

    public final boolean LJIILJJIL(List<String> list, ECHybridNetworkTask.Callback callback, boolean z, C2068807wp c2068807wp) {
        List<String> listLJIIL;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((c2068807wp == null || (listLJIIL = c2068807wp.LIZIZ) == null) && (listLJIIL = LJIIL()) == null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridDataEngine#prefetch(), return because firstScreenKeyList is null, chunkedKeys = ");
            sb.append(list);
            ECMallLogUtil.LIZIZ(c588560Mvz, StringBuilderCache.release(sb));
            return false;
        }
        this.LJI.LJIIIZ(c2068807wp, callback, listLJIIL, list, z);
        return true;
    }

    public ECHybridDataEngine(String str, InterfaceC587790Muk interfaceC587790Muk, INetworkExtraApplier iNetworkExtraApplier, String str2, InterfaceC584110Moo interfaceC584110Moo) {
        HybridFetchDefault hybridFetchDefault = new HybridFetchDefault();
        this.LIZ = str;
        this.LIZIZ = interfaceC587790Muk;
        this.LIZJ = iNetworkExtraApplier;
        this.LIZLLL = str2;
        this.LJ = null;
        this.LJFF = interfaceC584110Moo;
        this.LJI = hybridFetchDefault;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy((ECHybridDataEngine$compositeDisposable$2) new Function0<CompositeDisposable>() { // from class: com.bytedance.android.ec.hybrid.data.ECHybridDataEngine$compositeDisposable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ CompositeDisposable invoke() {
                return new CompositeDisposable();
            }
        });
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(163));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(164));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(59));
        this.LJIILJJIL = new CopyOnWriteArraySet<>();
        this.LJIILL = new AtomicInteger(0);
        hybridFetchDefault.LIZJ = this.LIZJ;
    }
}
