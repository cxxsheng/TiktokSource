package com.bytedance.android.ec.hybrid.data.network;

import X.C2068807wp;
import X.C588560Mvz;
import X.C589380MxJ;
import X.InterfaceC1632220sT3;
import X.InterfaceC591810N2y;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.ECMallConfigs;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkFetcher;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS29S0200100_14;
import kotlin.jvm.internal.ALambdaS34S1100100_14;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECHybridNetworkFetcher {
    public static final Lazy<Long> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(72));
    public static final Lazy<Integer> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(71));
    public static final Lazy<Integer> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(70));
    public static final Lazy<Boolean> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(68));
    public static final Lazy<Boolean> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(69));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECHybridNetworkFetcher$responseCacheMap$2) new Function0<Map<String, String>>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkFetcher$responseCacheMap$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, String> invoke() {
            IHybridHostABService hostAB;
            Object value;
            Boolean bool = Boolean.TRUE;
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_network_fetcher_concurrent_map_enable", bool)) != 0) {
                bool = value;
            }
            if (bool.booleanValue()) {
                return new ConcurrentHashMap();
            }
            return new HashMap();
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECHybridNetworkFetcher$requestTaskMap$2) new Function0<Map<String, ECHybridNetworkTask>>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkFetcher$requestTaskMap$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ECHybridNetworkTask> invoke() {
            IHybridHostABService hostAB;
            Object value;
            Boolean bool = Boolean.TRUE;
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_hybrid_network_fetcher_concurrent_map_enable", bool)) != 0) {
                bool = value;
            }
            if (bool.booleanValue()) {
                return new ConcurrentHashMap();
            }
            return new HashMap();
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(73));

    public final Map<String, ECHybridNetworkTask> LJ() {
        return (Map) this.LIZIZ.getValue();
    }

    public final Map<String, String> LJFF() {
        return (Map) this.LIZ.getValue();
    }

    public static boolean LJI() {
        if (LJII()) {
            Lazy<Boolean> lazy = LJI;
            if (lazy.getValue().booleanValue()) {
                if (lazy.getValue().booleanValue() && HybridAppInfoService.INSTANCE.LIZ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean LJII() {
        String serverDeviceId;
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        hybridAppInfoService.getClass();
        if ((!HybridAppInfoService.LJIIJJI() && !LJII.getValue().booleanValue()) || ((serverDeviceId = hybridAppInfoService.getServerDeviceId()) != null && serverDeviceId.length() != 0 && hybridAppInfoService.LIZIZ())) {
            return true;
        }
        return false;
    }

    public final void LIZ(String apiKey, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Map<String, ECHybridNetworkTask> mapLJ = LJ();
        Boolean boolValueOf = Boolean.valueOf(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(apiKey);
        sb.append('_');
        sb.append(boolValueOf);
        ECHybridNetworkTask eCHybridNetworkTaskRemove = mapLJ.remove(StringBuilderCache.release(sb));
        if (eCHybridNetworkTaskRemove != null) {
            ((CopyOnWriteArrayList) eCHybridNetworkTaskRemove.LIZIZ().LIZ.getValue()).clear();
            Disposable disposable = eCHybridNetworkTaskRemove.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
            eCHybridNetworkTaskRemove.LJ = true;
        }
        LJFF().remove(apiKey);
    }

    public static String LIZLLL(String str, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
        Object objValueOf = null;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            if (eCHybridNetworkVO != null) {
                objValueOf = Integer.valueOf(eCHybridNetworkVO.hashCode());
            }
            sb.append(objValueOf);
            return StringBuilderCache.release(sb);
        }
        if (eCHybridNetworkVO != null) {
            objValueOf = Boolean.valueOf(eCHybridNetworkVO.LJFF);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('_');
        sb2.append(objValueOf);
        return StringBuilderCache.release(sb2);
    }

    public final void LIZIZ(final String apiKey, final ECHybridNetworkVO networkVO, ECHybridNetworkTask.Callback callback, boolean z, boolean z2, C2068807wp c2068807wp) {
        boolean zAreEqual;
        InterfaceC591810N2y iHybridHostNetService;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(networkVO, "networkVO");
        if (LJFF.getValue().intValue() == 1) {
            networkVO.LIZ().put("Lane-C-Mall-Api-Fusion", ProfileManager.VERSION);
        }
        if (c2068807wp != null) {
            zAreEqual = Intrinsics.areEqual(c2068807wp.LIZ, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        final String strLIZJ = null;
        if (zAreEqual) {
            Map<String, Object> params = networkVO.LIZIZ();
            Intrinsics.checkNotNullParameter(params, "params");
            if (Intrinsics.areEqual(params.get("page_name"), "xtab_homepage")) {
                Object obj = params.get("enter_from");
                if ((obj instanceof String) && (str2 = (String) obj) != null) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "homepage_top_tab", false, 2, (Object) null)) {
                        str = "a1.b1923.c0.d0";
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "homepage_bottom_tab", false, 2, (Object) null)) {
                        str = "a1.b250658.c0.d0";
                    }
                    networkVO.LIZ().put("prefetch-btm", str);
                }
            } else if (Intrinsics.areEqual(params.get("page_name"), "order_homepage")) {
                str = "a1.b6388.c0.d0";
                networkVO.LIZ().put("prefetch-btm", str);
            }
        }
        String strLIZLLL = LIZLLL(apiKey, networkVO, z);
        if (LJ().containsKey(strLIZLLL)) {
            ECHybridNetworkTask eCHybridNetworkTask = LJ().get(strLIZLLL);
            if (eCHybridNetworkTask != null) {
                eCHybridNetworkTask.LIZ(callback);
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(apiKey);
            sb.append(" is requesting, merge callback");
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
            return;
        }
        final ECHybridNetworkTask eCHybridNetworkTask2 = new ECHybridNetworkTask(apiKey, networkVO, z, z2);
        eCHybridNetworkTask2.LIZ(new ECHybridNetworkTask.Callback() { // from class: X.0Mxf
            @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
            public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str3, String str4, boolean z3) {
                C582800Mmh.LIZIZ(str3, str4, eCHybridNetworkVO);
            }

            @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
            public final void LJ(String apiKey2, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z3) {
                Intrinsics.checkNotNullParameter(apiKey2, "apiKey");
                Intrinsics.checkNotNullParameter(t2, "t");
                this.getClass();
                this.LJ().remove(ECHybridNetworkFetcher.LIZLLL(apiKey2, eCHybridNetworkVO, z3));
            }

            @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
            public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey2, String result, boolean z3) {
                Intrinsics.checkNotNullParameter(apiKey2, "apiKey");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                this.getClass();
                String strLIZLLL2 = ECHybridNetworkFetcher.LIZLLL(apiKey2, requestVO, z3);
                ECHybridNetworkVO eCHybridNetworkVO = networkVO;
                int i = eCHybridNetworkVO.LIZJ;
                if ((i == 1 || i == 2) && !eCHybridNetworkVO.LJFF) {
                    this.LJFF().put(apiKey2, result);
                }
                this.LJ().remove(strLIZLLL2);
            }

            @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
            public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey2, String result, boolean z3) {
                Intrinsics.checkNotNullParameter(apiKey2, "apiKey");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                C582800Mmh.LIZJ(apiKey2, result, requestVO);
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJIIJJI() && !networkVO.LJFF && ECMallConfigs.INSTANCE.getLegouPrefetchFlowOptEnable() && z3) {
                    int i = networkVO.LIZJ;
                    if (i == 1 || i == 2) {
                        this.LJFF().put(apiKey2, result);
                    }
                }
            }
        });
        eCHybridNetworkTask2.LIZ(callback);
        LJ().put(strLIZLLL, eCHybridNetworkTask2);
        if (LJI()) {
            eCHybridNetworkTask2.LIZJ();
            return;
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostNetService = iHybridHostServiceObtainECHostService.getIHybridHostNetService()) != null && (strLIZJ = iHybridHostNetService.LIZJ(apiKey)) != null && strLIZJ.length() != 0) {
            networkVO.LJIIIIZZ.setCookieAttached(true);
            eCHybridNetworkTask2.LJFF = strLIZJ;
            if (LJII()) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cookie is available, execute network task immediately, url = ");
                sb2.append(eCHybridNetworkTask2.LIZIZ.LIZ);
                sb2.append(", cookie = ");
                sb2.append(strLIZJ);
                ECMallLogUtil.LIZ(c589380MxJ, StringBuilderCache.release(sb2));
                eCHybridNetworkTask2.LIZJ();
                return;
            }
        }
        if (!NetworkUtils.isNetworkAvailable(HybridAppInfoService.INSTANCE.getApplicationContext())) {
            Lazy lazy3 = ECMallLogUtil.LIZ;
            C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("network is not available, execute network task immediately, url = ");
            sb3.append(eCHybridNetworkTask2.LIZIZ.LIZ);
            ECMallLogUtil.LIZ(c589380MxJ2, StringBuilderCache.release(sb3));
            eCHybridNetworkTask2.LIZJ();
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy4 = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ3 = C589380MxJ.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("pending execute network task after basic params prepared, timestamp = ");
        sb4.append(jCurrentTimeMillis);
        sb4.append(", url = ");
        sb4.append(eCHybridNetworkTask2.LIZIZ.LIZ);
        ECMallLogUtil.LIZ(c589380MxJ3, StringBuilderCache.release(sb4));
        final Ref.IntRef intRef = new Ref.IntRef();
        ((CopyOnWriteArrayList) this.LIZJ.getValue()).add(Observable.timer(LIZLLL.getValue().longValue(), TimeUnit.MILLISECONDS, Schedulers.io()).repeatUntil(new InterfaceC1632220sT3() { // from class: X.0Mxh
            @Override // X.InterfaceC1632220sT3
            public final boolean getAsBoolean() {
                if (intRef.element > ECHybridNetworkFetcher.LJ.getValue().intValue()) {
                    return true;
                }
                String str3 = strLIZJ;
                if (str3 != null && str3.length() != 0) {
                    this.getClass();
                    if (ECHybridNetworkFetcher.LJII()) {
                        return true;
                    }
                }
                this.getClass();
                if (ECHybridNetworkFetcher.LJI()) {
                    return true;
                }
                return false;
            }
        }).doOnComplete(new Action() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkFetcher$fetch$4
            @Override // io.reactivex.functions.Action
            public final void run() throws JSONException {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                networkVO.LJIIIIZZ.setWaitingDuration(Long.valueOf(jCurrentTimeMillis2));
                eCHybridNetworkTask2.LIZJ();
                Lazy lazy5 = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ4 = C589380MxJ.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("execute network task on complete, duration = ");
                sb5.append(jCurrentTimeMillis2);
                sb5.append(", repeatCount = ");
                sb5.append(intRef.element);
                sb5.append(", url = ");
                sb5.append(eCHybridNetworkTask2.LIZIZ.LIZ);
                ECMallLogUtil.LIZ(c589380MxJ4, StringBuilderCache.release(sb5));
                HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
                if (hybridAppInfoService.isLocalTest()) {
                    if (hybridAppInfoService.isDebug() || Intrinsics.areEqual(apiKey, "homepage")) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS34S1100100_14(apiKey, jCurrentTimeMillis2, intRef, 0));
                    }
                }
            }
        }).doOnError(new AConsumerS101S0100000_14((Function1) new ALambdaS29S0200100_14(eCHybridNetworkTask2, jCurrentTimeMillis, intRef, 0), 5)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS896S0100000_12(intRef, 19), 5), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(9), 5)));
    }
}
