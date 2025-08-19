package com.bytedance.android.ec.hybrid.data.network;

import X.C2068807wp;
import X.C5643021u;
import X.C588200MvP;
import X.C589660Mxl;
import X.InterfaceC587730Mue;
import Y.ACallableS392S0100000_4;
import Y.AConsumerS101S0100000_14;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.INetworkExtraApplier;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS17S1200100_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class HybridFetchDefault implements InterfaceC587730Mue {
    public INetworkExtraApplier LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HybridFetchDefault$networkFetcher$2) new Function0<ECHybridNetworkFetcher>() { // from class: com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault$networkFetcher$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ECHybridNetworkFetcher invoke() {
            return new ECHybridNetworkFetcher();
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HybridFetchDefault$apiKeyToNetworkDTOMap$2) new Function0<Map<String, ECHybridNetworkDTO>>() { // from class: com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault$apiKeyToNetworkDTOMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ECHybridNetworkDTO> invoke() {
            return new LinkedHashMap();
        }
    });
    public final ConcurrentHashMap<String, Object> LIZLLL = new ConcurrentHashMap<>();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(77));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(165));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(76));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(78));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 23));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 22));

    public final Map<String, ECHybridNetworkDTO> LJIIJJI() {
        return (Map) this.LIZIZ.getValue();
    }

    public final ECHybridNetworkFetcher LJIILIIL() {
        return (ECHybridNetworkFetcher) this.LIZ.getValue();
    }

    @Override // X.InterfaceC587770Mui
    public final void LJ() {
        ECHybridNetworkFetcher eCHybridNetworkFetcherLJIILIIL = LJIILIIL();
        eCHybridNetworkFetcherLJIILIIL.LJFF().clear();
        Iterator<Map.Entry<String, ECHybridNetworkTask>> it = eCHybridNetworkFetcherLJIILIIL.LJ().entrySet().iterator();
        while (it.hasNext()) {
            ECHybridNetworkTask value = it.next().getValue();
            ((CopyOnWriteArrayList) value.LIZIZ().LIZ.getValue()).clear();
            Disposable disposable = value.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
            value.LJ = true;
        }
        eCHybridNetworkFetcherLJIILIIL.LJ().clear();
        Iterator it2 = ((CopyOnWriteArrayList) eCHybridNetworkFetcherLJIILIIL.LIZJ.getValue()).iterator();
        while (it2.hasNext()) {
            Disposable disposable2 = (Disposable) it2.next();
            if (!disposable2.isDisposed()) {
                disposable2.dispose();
            }
        }
        ((CopyOnWriteArrayList) eCHybridNetworkFetcherLJIILIIL.LIZJ.getValue()).clear();
    }

    @Override // X.InterfaceC587730Mue
    public final void LJFF(INetworkExtraApplier iNetworkExtraApplier) {
        this.LIZJ = iNetworkExtraApplier;
    }

    @Override // X.InterfaceC587730Mue
    public final void LJIIIIZZ(Map<String, ECHybridNetworkDTO> configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        LJIIJJI().putAll(configs);
    }

    @Override // X.InterfaceC587770Mui
    public final void LIZLLL(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        ECHybridNetworkFetcher eCHybridNetworkFetcherLJIILIIL = LJIILIIL();
        eCHybridNetworkFetcherLJIILIIL.getClass();
        eCHybridNetworkFetcherLJIILIIL.LJFF().remove(apiKey);
    }

    @Override // X.InterfaceC587770Mui
    public final void LJII(String str) {
        ECHybridNetworkFetcher eCHybridNetworkFetcherLJIILIIL = LJIILIIL();
        eCHybridNetworkFetcherLJIILIIL.getClass();
        if (str != null) {
            eCHybridNetworkFetcherLJIILIIL.LJFF().put("homepage", str);
        } else {
            eCHybridNetworkFetcherLJIILIIL.LJFF().remove("homepage");
        }
    }

    @Override // X.InterfaceC587770Mui
    public final String getCacheByApiKey(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        ECHybridNetworkFetcher eCHybridNetworkFetcherLJIILIIL = LJIILIIL();
        eCHybridNetworkFetcherLJIILIIL.getClass();
        return eCHybridNetworkFetcherLJIILIIL.LJFF().get(apiKey);
    }

    @Override // X.InterfaceC587770Mui
    public final void LIZ(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
            if (entry.getValue() == null) {
                this.LIZLLL.remove(entry.getKey());
            } else {
                ConcurrentHashMap<String, Object> concurrentHashMap = this.LIZLLL;
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    concurrentHashMap.put(key, value);
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
        }
    }

    @Override // X.InterfaceC587770Mui
    public final void fetchList(List<String> apiKeyList, ECHybridNetworkTask.Callback callback) {
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ(apiKeyList, null, callback);
    }

    @Override // X.InterfaceC587770Mui
    public final void LIZIZ(List<String> apiKeyList, C2068807wp c2068807wp, ECHybridNetworkTask.Callback callback) {
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        for (Object obj : apiKeyList) {
            String str = (String) obj;
            if (!LJIIJJI().containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not find ");
                sb.append(str);
                sb.append(" in ");
                sb.append(LJIIJJI());
                callback.LJ(str, new Throwable(StringBuilderCache.release(sb)), null, false);
            } else {
                arrayList.add(obj);
            }
        }
        LJIIJ(c2068807wp, callback, arrayList, null, false);
    }

    @Override // X.InterfaceC587730Mue
    public final void LJI(List<String> prefetchKeys, ECHybridNetworkTask.Callback callback, boolean z, C2068807wp c2068807wp) {
        Intrinsics.checkNotNullParameter(prefetchKeys, "prefetchKeys");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z && ((Boolean) this.LJFF.getValue()).booleanValue()) {
            C5643021u.LIZIZ(new ALambdaS539S0200000_14((List) prefetchKeys, (List<String>) this, (HybridFetchDefault) 8));
        }
        LJIIJ(c2068807wp, callback, prefetchKeys, null, true);
    }

    @Override // X.InterfaceC587770Mui
    public final void fetch(String apiKey, Map<String, ? extends Object> map, Map<String, String> map2, ECHybridNetworkTask.Callback callback) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECHybridNetworkVO eCHybridNetworkVOLJIIL = LJIIL(this, apiKey, false, null, false, null, null, 124);
        if (eCHybridNetworkVOLJIIL != null) {
            if (map != null) {
                eCHybridNetworkVOLJIIL.LIZIZ().putAll(map);
            }
            if (map2 != null) {
                eCHybridNetworkVOLJIIL.LIZ().putAll(map2);
            }
            LJIILIIL().LIZIZ(apiKey, eCHybridNetworkVOLJIIL, callback, false, false, null);
        }
    }

    public final void LJIILJJIL(ECHybridNetworkVO eCHybridNetworkVO, boolean z, C589660Mxl c589660Mxl, C2068807wp c2068807wp) {
        boolean z2;
        C589660Mxl c589660Mxl2 = c589660Mxl;
        if (((Number) this.LJ.getValue()).intValue() >= 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (Intrinsics.areEqual(eCHybridNetworkVO.LIZIZ().get("page_name"), "personal_homepage_ecom") && ((Number) this.LJI.getValue()).intValue() > 0) {
            eCHybridNetworkVO.LIZIZ().put("count", Integer.valueOf(((Number) this.LJI.getValue()).intValue()));
        }
        ECHybridNetworkFetcher eCHybridNetworkFetcherLJIILIIL = LJIILIIL();
        String str = eCHybridNetworkVO.LJ;
        int i = eCHybridNetworkVO.LIZJ;
        if (i != 0 && i != 2 && z) {
            c589660Mxl2 = null;
        }
        eCHybridNetworkFetcherLJIILIIL.LIZIZ(str, eCHybridNetworkVO, c589660Mxl2, z, z2, c2068807wp);
    }

    @Override // X.InterfaceC587730Mue
    public final void LJIIIZ(C2068807wp c2068807wp, ECHybridNetworkTask.Callback callback, List prefetchKeys, List list, boolean z) {
        Intrinsics.checkNotNullParameter(prefetchKeys, "prefetchKeys");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z && ((Boolean) this.LJFF.getValue()).booleanValue()) {
            C5643021u.LIZIZ(new ALambdaS288S0300000_14(prefetchKeys, (List<String>) this, (HybridFetchDefault) list, (List<String>) 1));
        }
        LJIIJ(c2068807wp, callback, prefetchKeys, list, true);
    }

    @Override // X.InterfaceC587770Mui
    public final void LIZJ(C588200MvP callback, String tabId, List apiKeyList, Map map, boolean z) {
        Pair pair;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        for (Object obj : apiKeyList) {
            String str = (String) obj;
            if (!LJIIJJI().containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not find ");
                sb.append(str);
                sb.append(" in ");
                sb.append(LJIIJJI());
                callback.LJ(str, new Throwable(StringBuilderCache.release(sb)), null, false);
            } else {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            ECHybridNetworkVO eCHybridNetworkVOLJIIL = LJIIL(this, str2, false, tabId, z, map, null, 96);
            if (eCHybridNetworkVOLJIIL != null && (pair = TuplesKt.to(str2, eCHybridNetworkVOLJIIL)) != null) {
                arrayList2.add(pair);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Pair pair2 = (Pair) it2.next();
            LJIILIIL().LIZIZ((String) pair2.getFirst(), (ECHybridNetworkVO) pair2.getSecond(), callback, false, false, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, X.0Mxl] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, X.0Mxl] */
    public final void LJIIJ(final C2068807wp c2068807wp, final ECHybridNetworkTask.Callback callback, final List list, final List list2, final boolean z) {
        final boolean z2;
        final List list3;
        IHybridHostABService hostAB;
        Object value;
        if (((Number) this.LJ.getValue()).intValue() >= 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final HashMap map = new HashMap();
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_fetch_execute_opt", num)) != 0) {
            num = value;
        }
        final int iIntValue = num.intValue();
        final String str = "homepage";
        Iterator it = list.iterator();
        final String str2 = "";
        while (it.hasNext()) {
            final String str3 = (String) it.next();
            ECHybridNetworkDTO eCHybridNetworkDTO = LJIIJJI().get(str3);
            if (eCHybridNetworkDTO != null && eCHybridNetworkDTO.getUrl() != null && eCHybridNetworkDTO.getMethod() != null && eCHybridNetworkDTO.isMain() == 1) {
                objectRef.element = new ECHybridNetworkTask.Callback(callback, str3) { // from class: X.0Mxl
                    public final ECHybridNetworkTask.Callback LIZ;
                    public final String LIZIZ;
                    public final HashMap<String, Pair<ECHybridNetworkVO, String>> LIZJ;
                    public volatile boolean LIZLLL;

                    {
                        boolean z3;
                        Intrinsics.checkNotNullParameter(callback, "realCallback");
                        Intrinsics.checkNotNullParameter(str3, "mainApiKey");
                        this.LIZ = callback;
                        this.LIZIZ = str3;
                        this.LIZJ = new HashMap<>();
                        if (str3.length() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        this.LIZLLL = z3;
                    }

                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str4, String str5, boolean z3) {
                        C582800Mmh.LIZIZ(str4, str5, eCHybridNetworkVO);
                    }

                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                    public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z3) {
                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Lazy lazy = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS17S1200100_14(this, apiKey, jCurrentTimeMillis, requestVO, 0));
                        this.LIZ.LIZLLL(requestVO, apiKey, result, false);
                    }

                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z3) {
                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Lazy lazy = ECMallLogUtil.LIZ;
                        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ECHybridMainApiPreferredCallback#onError()@");
                        sb.append(hashCode());
                        sb.append(", dispatch Callback#onError(), apiKey = ");
                        sb.append(apiKey);
                        sb.append(", requestVO = ");
                        sb.append(eCHybridNetworkVO);
                        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
                        this.LIZ.LJ(apiKey, t2, eCHybridNetworkVO, false);
                    }

                    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z3) {
                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                        if (this.LIZLLL) {
                            Lazy lazy = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS143S1200000_14(this, apiKey, requestVO, 0));
                            this.LIZ.LIZJ(requestVO, apiKey, result, false);
                            return;
                        }
                        if (!Intrinsics.areEqual(apiKey, this.LIZIZ)) {
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS143S1200000_14(this, apiKey, requestVO, 1));
                            this.LIZJ.put(apiKey, TuplesKt.to(requestVO, result));
                            this.LIZ.LIZIZ(requestVO, apiKey, result, false);
                            return;
                        }
                        Lazy lazy3 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS143S1200000_14(this, apiKey, requestVO, 2));
                        this.LIZ.LIZJ(requestVO, apiKey, result, false);
                        this.LIZLLL = true;
                        for (Map.Entry<String, Pair<ECHybridNetworkVO, String>> entry : this.LIZJ.entrySet()) {
                            Pair<ECHybridNetworkVO, String> value2 = entry.getValue();
                            ECHybridNetworkVO first = value2.getFirst();
                            String second = value2.getSecond();
                            Lazy lazy4 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS288S0300000_14(this, (C589660Mxl) entry, (Map.Entry<String, Pair<ECHybridNetworkVO, String>>) first, (ECHybridNetworkVO) 0));
                            this.LIZ.LIZJ(first, entry.getKey(), second, false);
                        }
                        this.LIZJ.clear();
                    }
                };
                str2 = str3;
            }
        }
        if (objectRef.element == 0) {
            objectRef.element = new ECHybridNetworkTask.Callback(callback, str2) { // from class: X.0Mxl
                public final ECHybridNetworkTask.Callback LIZ;
                public final String LIZIZ;
                public final HashMap<String, Pair<ECHybridNetworkVO, String>> LIZJ;
                public volatile boolean LIZLLL;

                {
                    boolean z3;
                    Intrinsics.checkNotNullParameter(callback, "realCallback");
                    Intrinsics.checkNotNullParameter(str2, "mainApiKey");
                    this.LIZ = callback;
                    this.LIZIZ = str2;
                    this.LIZJ = new HashMap<>();
                    if (str2.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.LIZLLL = z3;
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str4, String str5, boolean z3) {
                    C582800Mmh.LIZIZ(str4, str5, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z3) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS17S1200100_14(this, apiKey, jCurrentTimeMillis, requestVO, 0));
                    this.LIZ.LIZLLL(requestVO, apiKey, result, false);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z3) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ECHybridMainApiPreferredCallback#onError()@");
                    sb.append(hashCode());
                    sb.append(", dispatch Callback#onError(), apiKey = ");
                    sb.append(apiKey);
                    sb.append(", requestVO = ");
                    sb.append(eCHybridNetworkVO);
                    ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
                    this.LIZ.LJ(apiKey, t2, eCHybridNetworkVO, false);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z3) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    if (this.LIZLLL) {
                        Lazy lazy = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS143S1200000_14(this, apiKey, requestVO, 0));
                        this.LIZ.LIZJ(requestVO, apiKey, result, false);
                        return;
                    }
                    if (!Intrinsics.areEqual(apiKey, this.LIZIZ)) {
                        Lazy lazy2 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS143S1200000_14(this, apiKey, requestVO, 1));
                        this.LIZJ.put(apiKey, TuplesKt.to(requestVO, result));
                        this.LIZ.LIZIZ(requestVO, apiKey, result, false);
                        return;
                    }
                    Lazy lazy3 = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS143S1200000_14(this, apiKey, requestVO, 2));
                    this.LIZ.LIZJ(requestVO, apiKey, result, false);
                    this.LIZLLL = true;
                    for (Map.Entry<String, Pair<ECHybridNetworkVO, String>> entry : this.LIZJ.entrySet()) {
                        Pair<ECHybridNetworkVO, String> value2 = entry.getValue();
                        ECHybridNetworkVO first = value2.getFirst();
                        String second = value2.getSecond();
                        Lazy lazy4 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LJ(C588560Mvz.LIZIZ, new ALambdaS288S0300000_14(this, (C589660Mxl) entry, (Map.Entry<String, Pair<ECHybridNetworkVO, String>>) first, (ECHybridNetworkVO) 0));
                        this.LIZ.LIZJ(first, entry.getKey(), second, false);
                    }
                    this.LIZJ.clear();
                }
            };
        }
        if (iIntValue == 2 && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && list.contains("homepage") && Intrinsics.areEqual(str2, "homepage")) {
            list3 = (List) C5643021u.LIZ(list, new Function0<List<? extends String>>() { // from class: com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault$fetchListInternal$apiKeys$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends String> invoke() {
                    boolean z3;
                    HybridFetchDefault hybridFetchDefault = this.this$0;
                    String str4 = str;
                    List<String> list4 = list2;
                    if (list4 != null && list4.contains(str4)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ECHybridNetworkVO eCHybridNetworkVOLJIIL = HybridFetchDefault.LJIIL(hybridFetchDefault, str4, z3, null, false, null, map, 28);
                    if (eCHybridNetworkVOLJIIL != null) {
                        HybridFetchDefault hybridFetchDefault2 = this.this$0;
                        boolean z4 = z;
                        Ref.ObjectRef<C589660Mxl> objectRef2 = objectRef;
                        C2068807wp c2068807wp2 = c2068807wp;
                        List<String> list5 = list;
                        String str5 = str;
                        hybridFetchDefault2.LJIILJJIL(eCHybridNetworkVOLJIIL, z4, objectRef2.element, c2068807wp2);
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(list5);
                        arrayList.remove(str5);
                        return arrayList;
                    }
                    return list;
                }
            });
        } else {
            list3 = list;
        }
        Runnable runnable = new Runnable() { // from class: X.0Mxj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z3;
                List<String> list4 = list3;
                HybridFetchDefault hybridFetchDefault = this;
                List<String> list5 = list2;
                HashMap<String, Object> map2 = map;
                C2068807wp c2068807wp2 = c2068807wp;
                boolean z4 = z2;
                Ref.ObjectRef<C589660Mxl> objectRef2 = objectRef;
                boolean z5 = z;
                ArrayList arrayList = new ArrayList();
                for (String str4 : list4) {
                    if (list5 != null && list5.contains(str4)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ECHybridNetworkVO eCHybridNetworkVOLJIIL = HybridFetchDefault.LJIIL(hybridFetchDefault, str4, z3, null, false, null, map2, 28);
                    if (eCHybridNetworkVOLJIIL != null) {
                        if ((eCHybridNetworkVOLJIIL.LIZLLL && z4) || (objectRef2.element != null && Intrinsics.areEqual(str4, "marketing_resource_get") && ((Boolean) hybridFetchDefault.LJIIIIZZ.getValue()).booleanValue())) {
                            hybridFetchDefault.LJIILJJIL(eCHybridNetworkVOLJIIL, z5, objectRef2.element, c2068807wp2);
                        } else if (eCHybridNetworkVOLJIIL != null) {
                            arrayList.add(eCHybridNetworkVOLJIIL);
                        }
                    }
                }
                int i = iIntValue;
                final HybridFetchDefault hybridFetchDefault2 = this;
                final boolean z6 = z;
                final Ref.ObjectRef<C589660Mxl> objectRef3 = objectRef;
                final C2068807wp c2068807wp3 = c2068807wp;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    final ECHybridNetworkVO eCHybridNetworkVO = (ECHybridNetworkVO) it2.next();
                    Runnable runnable2 = new Runnable() { // from class: X.0Mxk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            hybridFetchDefault2.LJIILJJIL(eCHybridNetworkVO, z6, objectRef3.element, c2068807wp3);
                        }
                    };
                    if (i == 1 && !eCHybridNetworkVO.LIZLLL && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        hybridFetchDefault2.getClass();
                        Single.fromCallable(new ACallableS392S0100000_4(runnable2, 3)).subscribeOn(Schedulers.io()).subscribe();
                    } else if (Intrinsics.areEqual(eCHybridNetworkVO.LJ, "negfeedback") && ((Boolean) hybridFetchDefault2.LJIIIZ.getValue()).booleanValue()) {
                        Single.timer(3L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(runnable2, 12), 6), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(10), 6));
                    } else {
                        runnable2.run();
                    }
                }
            }
        };
        if (iIntValue == 2 && list.contains("homepage") && list3.size() != list.size()) {
            Single.fromCallable(new ACallableS392S0100000_4(runnable, 3)).subscribeOn(Schedulers.io()).subscribe();
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0 A[PHI: r7
      0x00c0: PHI (r7v8 java.util.Map<java.lang.String, java.lang.Object>) = 
      (r7v5 java.util.Map<java.lang.String, java.lang.Object>)
      (r7v11 java.util.Map<java.lang.String, java.lang.Object>)
      (r7v11 java.util.Map<java.lang.String, java.lang.Object>)
     binds: [B:88:0x0138, B:53:0x00bb, B:54:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO LJIIL(com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault r12, java.lang.String r13, boolean r14, java.lang.String r15, boolean r16, java.util.Map r17, java.util.HashMap r18, int r19) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault.LJIIL(com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault, java.lang.String, boolean, java.lang.String, boolean, java.util.Map, java.util.HashMap, int):com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO");
    }
}
