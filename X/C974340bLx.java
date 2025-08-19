package X;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate.PrecreateCachePool;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate.PrecreateTriggerType;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadedCachePool;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS297S0300000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974340bLx {
    public static final C974340bLx LIZ = new C974340bLx();
    public static final C974350bLy LIZIZ = new C974350bLy();
    public static final C974830bMk LIZJ = new C974830bMk();
    public static final PreloadedCachePool LIZLLL = new PreloadedCachePool();
    public static final PrecreateCachePool LJ = new PrecreateCachePool();
    public static final AbstractC974570bMK LJFF = C974440bM7.LIZ(PreloadTriggerType.APP_COLD_START, null);
    public static final AbstractC974560bMJ LJI = C974460bM9.LIZ(PrecreateTriggerType.APP_COLD_START, null);
    public static volatile boolean LJII;
    public static volatile boolean LJIIIIZZ;

    static {
        AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0bLs
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                Unit unit;
                C974340bLx c974340bLx = C974340bLx.LIZ;
                PreloadedCachePool preloadedCachePool = C974340bLx.LIZLLL;
                synchronized (preloadedCachePool.LIZIZ) {
                    Iterator it = ((LinkedHashMap) preloadedCachePool.LIZIZ).entrySet().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((Map) ((Map.Entry) it.next()).getValue()).entrySet().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((Iterable) ((Map.Entry) it2.next()).getValue()).iterator();
                            while (it3.hasNext()) {
                                try {
                                    InterfaceC973870bLC interfaceC973870bLC = ((C974270bLq) it3.next()).LIZ;
                                    if (interfaceC973870bLC != null) {
                                        interfaceC973870bLC.LJIILLIIL();
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    Result.m1866constructorimpl(unit);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.pre1.PreloadedCachePool", "relal", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        }
                    }
                    ((LinkedHashMap) preloadedCachePool.LIZIZ).clear();
                }
                C974340bLx.LJ.LIZLLL();
            }
        });
    }

    public static void LIZ(C1B2O fragment, final NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (UtilsKt.LIZJ() && GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
            if (NearbyC2LynxPreloadExp.LIZIZ()) {
                if (UtilsKt.LIZJ() && GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
                    final C974350bLy c974350bLy = LIZIZ;
                    c974350bLy.getClass();
                    c974350bLy.LJ = true;
                    if (fragment.getContext() != null) {
                        C978530bSi c978530bSi = C978530bSi.LIZ;
                        ALambdaS297S0300000_23 aLambdaS297S0300000_23 = new ALambdaS297S0300000_23(fragment, c974350bLy, nearbyPageType, 0);
                        c978530bSi.getClass();
                        C978530bSi.LIZJ(aLambdaS297S0300000_23);
                    }
                    C972830bJW<C2FullLinkFmpComponent> c972830bJW = C2FullLinkFmpComponent.LJLJL;
                    C2FullLinkFmpComponent c2FullLinkFmpComponentLIZIZ = C976990bQE.LIZIZ(nearbyPageType);
                    if (c2FullLinkFmpComponentLIZIZ != null) {
                        c2FullLinkFmpComponentLIZIZ.LJLJJLL.add(new InterfaceC974390bM2() { // from class: X.0bLz
                            @Override // X.InterfaceC974390bM2
                            public final void LIZ() {
                                C974350bLy c974350bLy2 = c974350bLy;
                                c974350bLy2.LJ = false;
                                ThreadPoolHelper.getScheduledExecutor().schedule(new C08DA(nearbyPageType, "last_load_lynx_config_before_tti", null, c974350bLy2.LIZJ), 5L, TimeUnit.SECONDS);
                            }
                        });
                    }
                }
                PreloadTriggerType preloadTriggerType = PreloadTriggerType.ENTER_PAGE;
                C781840Uex c781840Uex = new C781840Uex();
                c781840Uex.LIZIZ(NearbyPageType.class, nearbyPageType);
                c781840Uex.LIZIZ(Fragment.class, fragment);
                AbstractC974570bMK abstractC974570bMKLIZ = C974440bM7.LIZ(preloadTriggerType, c781840Uex);
                if (abstractC974570bMKLIZ.LIZ()) {
                    abstractC974570bMKLIZ.LIZIZ();
                    return;
                }
                return;
            }
            NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
            NearbyC2LynxCardPreloadManager.LJII(fragment, nearbyPageType);
        }
    }

    public static List LIZJ(List list, Map map) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C968040bBn c968040bBn = (C968040bBn) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c968040bBn.LIZJ());
                sb.append('_');
                sb.append(c968040bBn.LIZ());
                String strRelease = StringBuilderCache.release(sb);
                if (map.containsKey(strRelease)) {
                    arrayList.add(new C968030bBm((String) map.get(strRelease), c968040bBn.LIZLLL(), c968040bBn.LIZIZ(), 0, c968040bBn.LJFF()));
                } else if (StringExtKt.isNotNullOrEmpty(c968040bBn.LJ())) {
                    arrayList.add(new C968030bBm(c968040bBn.LJ(), c968040bBn.LIZLLL(), c968040bBn.LIZIZ(), 0, c968040bBn.LJFF()));
                }
            }
        }
        return arrayList;
    }

    public static void LJI(NearbyPageType nearbyPageType, String originUri) {
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        if (UtilsKt.LIZJ() && NearbyC2LynxPreloadExp.LIZIZ() && nearbyPageType != null && GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
            C974350bLy c974350bLy = LIZIZ;
            c974350bLy.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("准备记录的加载lynx卡片[");
            sb.append(c974350bLy.LJ);
            sb.append("]，nearbyPageType=");
            sb.append(nearbyPageType);
            sb.append(",url=");
            sb.append(originUri);
            UtilsKt.LJFF(StringBuilderCache.release(sb));
            C974350bLy.LIZ(c974350bLy.LIZLLL, nearbyPageType, originUri);
            if (c974350bLy.LJ) {
                C974350bLy.LIZ(c974350bLy.LIZJ, nearbyPageType, originUri);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Map] */
    public static List LIZIZ(NearbyPageType nearbyPageType, List list) {
        Unit unit;
        JSONObject jSONObjectOptJSONObject;
        LinkedHashMap linkedHashMapEmptyMap;
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        C974350bLy c974350bLy = LIZIZ;
        c974350bLy.getClass();
        if (c974350bLy.LIZIZ.containsKey(nearbyPageType.name())) {
            ?? r5 = (Map) ((LinkedHashMap) c974350bLy.LIZIZ).get(nearbyPageType.name());
            linkedHashMapEmptyMap = r5;
            if (r5 == 0) {
                linkedHashMapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                Lazy lazy = UtilsKt.LIZ;
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_repo_nearby_preload_record", 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("all_last_load_lynx_config");
                sb.append('_');
                sb.append(nearbyPageType.getServerCode());
                String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString(StringBuilderCache.release(sb), "{}");
                if (string != null && (jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("loaded_lynx_config")) != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        String strOptString = jSONObjectOptJSONObject.optString(next);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        linkedHashMap.put(next, strOptString);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.LastLoadRecorder", "readLastAllLoadedLynxConfig", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c974350bLy.LIZIZ.put(nearbyPageType.name(), linkedHashMap);
            linkedHashMapEmptyMap = linkedHashMap;
        }
        return LIZJ(list, linkedHashMapEmptyMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Map] */
    public static List LIZLLL(NearbyPageType nearbyPageType, List list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        JSONObject jSONObjectOptJSONObject;
        LinkedHashMap linkedHashMapEmptyMap;
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Unit unit = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C968040bBn) obj).LJI()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (list != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!((C968040bBn) obj2).LJI()) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null) {
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList != null) {
                arrayList3.addAll(LIZIZ(nearbyPageType, arrayList));
            }
        }
        if (arrayList2 != null) {
            if (!(!arrayList2.isEmpty())) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                C974350bLy c974350bLy = LIZIZ;
                c974350bLy.getClass();
                if (c974350bLy.LIZ.containsKey(nearbyPageType.name())) {
                    ?? r5 = (Map) ((LinkedHashMap) c974350bLy.LIZ).get(nearbyPageType.name());
                    linkedHashMapEmptyMap = r5;
                    if (r5 == 0) {
                        linkedHashMapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    try {
                        Lazy lazy = UtilsKt.LIZ;
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_repo_nearby_preload_record", 1);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("last_load_lynx_config_before_tti");
                        sb.append('_');
                        sb.append(nearbyPageType.getServerCode());
                        String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString(StringBuilderCache.release(sb), "{}");
                        if (string != null && (jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("loaded_lynx_config")) != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Intrinsics.checkNotNull(next);
                                String strOptString = jSONObjectOptJSONObject.optString(next);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                linkedHashMap.put(next, strOptString);
                            }
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.LastLoadRecorder", "readLastBeforeTTiLoadedLynxConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    c974350bLy.LIZ.put(nearbyPageType.name(), linkedHashMap);
                    linkedHashMapEmptyMap = linkedHashMap;
                }
                arrayList3.addAll(LIZJ(arrayList2, linkedHashMapEmptyMap));
            }
        }
        return arrayList3;
    }

    public static InterfaceC973870bLC LJFF(Context context, NearbyPageType it, String originUri) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        if (context == null) {
            return null;
        }
        if (NearbyC2LynxPreloadExp.LIZIZ()) {
            return LJ.LIZ(context, it, originUri);
        }
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        if (!NearbyC2LynxCardPreloadManager.LJIIIZ()) {
            NearbyC2LynxCardPreloadManager.LJIL(-1, null, it, originUri, "precreate");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("尝试获取预创建容器，对应的url为");
        sb.append(originUri);
        sb.append(",context为");
        sb.append(context);
        sb.append(",nearbyPageType为");
        sb.append(it);
        NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
        Map<String, Integer> map = NearbyC2LynxCardPreloadManager.LJIILJJIL;
        Integer num = (Integer) ((LinkedHashMap) map).get(originUri);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(originUri, Integer.valueOf(iIntValue + 1));
        Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map2 = NearbyC2LynxCardPreloadManager.LJI;
        synchronized (map2) {
            Map map3 = (Map) ((LinkedHashMap) map2).get(new C974330bLw(context, it));
            if (map3 != null && !map3.isEmpty()) {
                List list = (List) map3.get(new C974320bLv(originUri));
                if (list != null && !list.isEmpty()) {
                    C973920bLH c973920bLH = (C973920bLH) list.remove(0);
                    InterfaceC973870bLC interfaceC973870bLC = c973920bLH.LIZ;
                    if (interfaceC973870bLC == null) {
                        NearbyC2LynxCardPreloadManager.LJIL(-4, null, it, originUri, "precreate");
                        return null;
                    }
                    if (!interfaceC973870bLC.isPreloadSuccess()) {
                        NearbyC2LynxCardPreloadManager.LJIL(-5, null, it, originUri, "precreate");
                        return null;
                    }
                    InterfaceC973870bLC interfaceC973870bLC2 = c973920bLH.LIZ;
                    NearbyC2LynxCardPreloadManager.LJIL(1, c973920bLH.LIZIZ, it, originUri, "precreate");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("触发了获取预创建容器，对应的url为");
                    sb2.append(originUri);
                    NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb2));
                    return interfaceC973870bLC2;
                }
                NearbyC2LynxCardPreloadManager.LJIL(-3, null, it, originUri, "precreate");
                return null;
            }
            NearbyC2LynxCardPreloadManager.LJIL(-2, null, it, originUri, "precreate");
            return null;
        }
    }

    public static InterfaceC973870bLC LJ(Context context, NearbyPageType it, String originUri) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        if (NearbyC2LynxPreloadExp.LIZIZ()) {
            PreloadedCachePool preloadedCachePool = LIZLLL;
            preloadedCachePool.getClass();
            int iIntValue3 = -1;
            if (!UtilsKt.LIZJ()) {
                preloadedCachePool.LIZLLL(originUri, -1, it, null);
                return null;
            }
            Integer num = (Integer) ((LinkedHashMap) preloadedCachePool.LIZJ).get(originUri);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num2 = (Integer) ((LinkedHashMap) preloadedCachePool.LIZLLL).get(originUri);
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            }
            if (iIntValue < iIntValue3) {
                Map<String, Integer> map = preloadedCachePool.LIZJ;
                Integer num3 = (Integer) ((LinkedHashMap) map).get(originUri);
                if (num3 != null) {
                    iIntValue2 = num3.intValue();
                } else {
                    iIntValue2 = 0;
                }
                map.put(originUri, Integer.valueOf(iIntValue2 + 1));
            }
            synchronized (preloadedCachePool.LIZIZ) {
                Map map2 = (Map) ((LinkedHashMap) preloadedCachePool.LIZIZ).get(new C974280bLr(context, it));
                if (map2 != null && !map2.isEmpty()) {
                    List list = (List) map2.get(new C974310bLu(originUri));
                    if (list != null && !list.isEmpty()) {
                        C974270bLq c974270bLq = (C974270bLq) list.remove(0);
                        InterfaceC973870bLC interfaceC973870bLC = c974270bLq.LIZ;
                        if (interfaceC973870bLC == null) {
                            preloadedCachePool.LIZLLL(originUri, -4, it, null);
                            return null;
                        }
                        if (!interfaceC973870bLC.isPreloadSuccess()) {
                            preloadedCachePool.LIZLLL(originUri, -5, it, null);
                            return null;
                        }
                        InterfaceC973870bLC interfaceC973870bLC2 = c974270bLq.LIZ;
                        preloadedCachePool.LIZLLL(originUri, 1, it, c974270bLq.LIZIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("触发了获取缓存，对应的url为");
                        sb.append(originUri);
                        sb.append(",预加载产物为");
                        sb.append(interfaceC973870bLC2);
                        UtilsKt.LJFF(StringBuilderCache.release(sb));
                        return interfaceC973870bLC2;
                    }
                    preloadedCachePool.LIZLLL(originUri, -3, it, null);
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Page(context=");
                sb2.append(context);
                sb2.append(",nearbyPageType=");
                sb2.append(it);
                sb2.append("不在预加载缓存池中)");
                UtilsKt.LJFF(StringBuilderCache.release(sb2));
                preloadedCachePool.LIZLLL(originUri, -2, it, null);
                return null;
            }
        }
        return NearbyC2LynxCardPreloadManager.LIZ.LJIIL(context, it, originUri);
    }
}
