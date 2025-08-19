package com.bytedance.android.annie.resource;

import X.AbstractC1534390pvG;
import X.C1252650iaq;
import X.C1429820nCb;
import X.C1482410oZQ;
import X.C1482800oa3;
import X.C1484260ocP;
import X.C1529570pnU;
import X.C1530850ppY;
import X.C1531470pqY;
import X.C1534330pvA;
import X.C1534360pvD;
import X.C319210CWm;
import X.C939290aRQ;
import X.InterfaceC1458630nx4;
import X.InterfaceC1482660oZp;
import X.InterfaceC1486220ofZ;
import X.InterfaceC1537800q0l;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.resource.AnnieForestResourceLoader;
import com.bytedance.android.annie.service.preload.PreLoadUtils;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieForestResourceLoader implements InterfaceC1537800q0l {
    static {
        C1252650iaq.LIZ();
    }

    @Override // X.InterfaceC1537800q0l
    public final boolean LJJJJI(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Forest.Companion.isPreloaded(url, null);
    }

    @Override // X.InterfaceC1537800q0l
    public final boolean LJJLJLI(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return GeckoXAdapter.Companion.canParsed(url);
    }

    @Override // X.InterfaceC1537800q0l
    public final boolean LLIIL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return GeckoXAdapter.Companion.isCDNMultiVersionResource(url);
    }

    @Override // X.InterfaceC1537800q0l
    public final void closeSession(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Forest forestLIZ = ForestLoader.LIZ();
        if (forestLIZ != null) {
            forestLIZ.closeSession(containerId);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LLILII(org.json.JSONArray r12) {
        /*
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r6 = r12.length()
            r5 = 0
            r4 = 0
        Lb:
            if (r4 >= r6) goto L70
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r12, r4)
            java.lang.String r8 = "url"
            java.lang.String r10 = r1.optString(r8)
            java.lang.String r3 = "key"
            java.lang.String r11 = r1.optString(r3)
            java.lang.String r0 = "size"
            long r1 = r1.optLong(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r8)
            boolean r0 = kotlin.text.StringsKt.isBlank(r10)
            r0 = r0 ^ 1
            if (r0 == 0) goto L4a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r3)
            boolean r0 = kotlin.text.StringsKt.isBlank(r11)
            r0 = r0 ^ 1
            if (r0 == 0) goto L4a
            r8 = 0
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 <= 0) goto L4a
            X.0aRQ r0 = new X.0aRQ
            r0.<init>(r11, r1, r10)
            r7.add(r0)
        L47:
            int r4 = r4 + 1
            goto Lb
        L4a:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "invalid config key "
            r3.append(r0)
            r3.append(r11)
            java.lang.String r0 = " url "
            r3.append(r0)
            r3.append(r10)
            java.lang.String r0 = " size "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "AnnieForestResourceLoader"
            X.C1484260ocP.LIZLLL(r0, r1, r5)
            goto L47
        L70:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.resource.AnnieForestResourceLoader.LLILII(org.json.JSONArray):java.util.List");
    }

    @Override // X.InterfaceC1537800q0l
    public final String LLIIIILZ(String url) {
        Uri uri;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!C1482800oa3.LJI || !C1482800oa3.LIZIZ().LIZ.LIZ || !((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).LLIIL(url) || (uri = Uri.parse(url)) == null) {
            return url;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Iterator it = ((CopyOnWriteArrayList) C1482410oZQ.LIZIZ).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((InterfaceC1486220ofZ) it.next()).LIZ(null, url, null).entrySet()) {
                if (uri.getQueryParameter((String) entry.getKey()) == null) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZIZ && uri.getHost() != null) {
            String host = uri.getHost();
            Intrinsics.checkNotNull(host);
            String host2 = uri.getHost();
            if (host2 != null && !StringsKt__StringsKt.contains$default((CharSequence) host2, (CharSequence) "boe", false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(host);
                sb.append(".boe-gateway.byted.org");
                host = StringBuilderCache.release(sb);
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
            String host3 = uri.getHost();
            Intrinsics.checkNotNull(host3);
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, host3, host, false, 4, (Object) null);
            if (StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "https", false, 2, null)) {
                return StringsKt__StringsJVMKt.replaceFirst$default(strReplace$default, "https", "http", false, 4, (Object) null);
            }
            return strReplace$default;
        }
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "{\n            uriBuilder…ld().toString()\n        }");
        return string2;
    }

    @Override // X.InterfaceC1537800q0l
    public final AbstractC1534390pvG LJJIL(String url, RequestConfig requestConfig) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
        return new C1534360pvD(url, requestConfig, null);
    }

    public final void LLIIZ(C939290aRQ c939290aRQ, boolean z) {
        NetWorker netWorker;
        Forest forestLIZ = ForestLoader.LIZ();
        if (forestLIZ != null) {
            String str = c939290aRQ.LIZJ;
            RequestParams requestParams = new RequestParams(Scene.LYNX_CHILD_RESOURCE);
            requestParams.setDisableCdn(true);
            requestParams.setDisableBuiltin(true);
            if (z) {
                netWorker = NetWorker.TTNet;
            } else {
                netWorker = NetWorker.Downloader;
            }
            requestParams.LJIILLIIL = netWorker;
            forestLIZ.fetchResourceAsync(str, requestParams, new ALambdaS504S0200000_31(c939290aRQ, this, 4));
        }
    }

    @Override // X.InterfaceC1537800q0l
    public final C1534330pvA LJJJZ(String url, String str) {
        String accessKey;
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            return new C1534330pvA(0);
        }
        Forest forestLIZ = ForestLoader.LIZ();
        if (forestLIZ != null) {
            Request requestLIZ = C1529570pnU.LIZ(forestLIZ, new RequestParams(null, 1, null), new C1530850ppY(forestLIZ.getApplication()), url, false);
            if (StringsKt__StringsKt.isBlank(requestLIZ.getGeckoModel().getAccessKey())) {
                GeckoModel geckoModel = requestLIZ.getGeckoModel();
                GeckoConfig geckoConfig = forestLIZ.getConfig().getGeckoConfig();
                if (geckoConfig == null || (accessKey = geckoConfig.getAccessKey()) == null) {
                    accessKey = "";
                }
                geckoModel.LIZ = accessKey;
            }
            return new C1534330pvA(requestLIZ.getGeckoModel().getAccessKey(), requestLIZ.getGeckoModel().getChannel(), requestLIZ.getGeckoModel().getBundle());
        }
        GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(url, GeckoXAdapter.Companion.getPrefixAsGeckoCDN(str));
        if (channelBundleByPrefix != null) {
            return new C1534330pvA(channelBundleByPrefix.getAccessKey(), channelBundleByPrefix.getChannel(), channelBundleByPrefix.getBundle());
        }
        return new C1534330pvA(0);
    }

    public final C319210CWm LLIL(JSONObject jSONObject, boolean z) {
        NetWorker netWorker;
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
        while (itKeys.hasNext()) {
            String _key = itKeys.next();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, _key);
            Intrinsics.checkNotNullExpressionValue(jSONArray, "this.getJSONArray(_key)");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                String url = jSONObject2.optString("url");
                Intrinsics.checkNotNullExpressionValue(url, "url");
                if (!StringsKt__StringsKt.isBlank(url)) {
                    String strLLIIIILZ = LLIIIILZ(url);
                    boolean zOptBoolean = jSONObject2.optBoolean("enableMemory", false);
                    if (z) {
                        netWorker = NetWorker.TTNet;
                    } else {
                        netWorker = NetWorker.Downloader;
                    }
                    arrayList2.add(new ResourceConfig(strLLIIIILZ, zOptBoolean, (Long) null, false, netWorker));
                    arrayList3.add(url);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("url is null index ");
                    sb.append(jSONObject2);
                    sb.append('}');
                    C1484260ocP.LIZLLL("AnnieForestResourceLoader", StringBuilderCache.release(sb), false);
                }
            }
            Pair pair = new Pair(arrayList2, arrayList3);
            Intrinsics.checkNotNullExpressionValue(_key, "_key");
            linkedHashMap.put(_key, pair.getFirst());
            arrayList.addAll((Collection) pair.getSecond());
        }
        return new C319210CWm(linkedHashMap, arrayList);
    }

    @Override // X.InterfaceC1537800q0l
    public final AbstractC1534390pvG LJIJI(String url, RequestConfig requestConfig, Function1<? super C1531470pqY, Unit> resolve) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        return new C1534360pvD(url, requestConfig, resolve);
    }

    @Override // X.InterfaceC1537800q0l
    public final int LJJLIL(String str, boolean z, String str2, String str3, IHybridComponent.HybridType type, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(type, "type");
        Forest forestLIZ = ForestLoader.LIZ();
        if (forestLIZ != null) {
            try {
                String strLLIIIILZ = LLIIIILZ(str);
                if (strLLIIIILZ == null) {
                    strLLIIIILZ = "";
                }
                RequestParams requestParams = new RequestParams(Scene.WEB_MAIN_DOCUMENT);
                ResourceLoaderHelper.LIZ.getClass();
                if (AnnieConfigSettingKeys.RL_FOREST_RESOLUTION.LIZ().intValue() % 2 != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                requestParams.setDisableCdn(z3);
                requestParams.LIZLLL = true;
                if (z2) {
                    requestParams.LJIILLIIL = NetWorker.TTNet;
                }
                forestLIZ.preload(strLLIIIILZ, requestParams, z, str2, str3);
                return 0;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.res2.ann29", "preres2", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZJ("AnnieForestResourceLoader", th, false);
                return 302;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC1537800q0l
    public final int LJJLIIJ(IHybridComponent.HybridType type, String str, String source, String str2, String str3, String bizKey, JSONObject jSONObject, final boolean z) throws JSONException {
        Object objRemove;
        JSONArray jSONArray;
        Object objCreateFailure;
        String strLLIIIILZ;
        PreloadType preloadType;
        Map<String, List<ResourceConfig>> map;
        NetWorker netWorker;
        List<String> list;
        List<ResourceConfig> list2;
        int size;
        long jSumOfLong;
        int size2;
        long jSumOfLong2;
        String str4;
        C1429820nCb c1429820nCb;
        long jLongValue;
        Map<String, List<ResourceConfig>> map2;
        List listLLILII;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        Forest forestLIZ = ForestLoader.LIZ();
        if (forestLIZ != null) {
            if (jSONObject != null) {
                objRemove = jSONObject.remove(UGCMonitor.TYPE_VIDEO);
            } else {
                objRemove = null;
            }
            if (objRemove instanceof JSONArray) {
                jSONArray = (JSONArray) objRemove;
            } else {
                jSONArray = null;
            }
            try {
                C319210CWm c319210CWmLLIL = LLIL(jSONObject, z);
                if (jSONArray != null) {
                    listLLILII = LLILII(jSONArray);
                } else {
                    listLLILII = null;
                }
                objCreateFailure = new Pair(c319210CWmLLIL, listLLILII);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.res2.ann29", "preres2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                final Pair pair = (Pair) objCreateFailure;
                Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0aRP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure2;
                        Pair<C319210CWm, List<C939290aRQ>> pair2 = pair;
                        AnnieForestResourceLoader annieForestResourceLoader = this;
                        boolean z2 = z;
                        try {
                            List<C939290aRQ> second = pair2.getSecond();
                            if (second != null) {
                                Iterator<T> it = second.iterator();
                                while (it.hasNext()) {
                                    annieForestResourceLoader.LLIIZ((C939290aRQ) it.next(), z2);
                                }
                                objCreateFailure2 = Unit.INSTANCE;
                            } else {
                                objCreateFailure2 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.ann.res2.AnnieForestResourceLoader$preloadResource$1$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl != null) {
                            C1484260ocP.LIZJ("AnnieForestResourceLoader", thM1869exceptionOrNullimpl, false);
                        }
                    }
                });
                if (str != null) {
                    strLLIIIILZ = LLIIIILZ(str);
                } else {
                    strLLIIIILZ = null;
                }
                if (type == IHybridComponent.HybridType.LYNX) {
                    preloadType = PreloadType.LYNX;
                } else {
                    preloadType = PreloadType.WEB;
                }
                C319210CWm c319210CWm = (C319210CWm) pair.getFirst();
                if (c319210CWm != null) {
                    map = c319210CWm.LIZ;
                } else {
                    map = null;
                }
                if (z) {
                    netWorker = NetWorker.TTNet;
                } else {
                    netWorker = NetWorker.Downloader;
                }
                PreloadConfig preloadConfig = new PreloadConfig(strLLIIIILZ, preloadType, map, true, false, netWorker);
                C319210CWm c319210CWm2 = (C319210CWm) pair.getFirst();
                if (c319210CWm2 != null) {
                    list = c319210CWm2.LIZIZ;
                } else {
                    list = null;
                }
                if (str != null) {
                    PreLoadUtils.LIZ.getClass();
                    PreLoadUtils.LIZIZ(str);
                }
                if (list != null) {
                    for (String str5 : list) {
                        PreLoadUtils.LIZ.getClass();
                        PreLoadUtils.LIZIZ(str5);
                    }
                }
                forestLIZ.preload(preloadConfig, str2, str3);
                PreLoadUtils preLoadUtils = PreLoadUtils.LIZ;
                JSONObject jSONObject2 = new JSONObject();
                C319210CWm c319210CWm3 = (C319210CWm) pair.getFirst();
                if (c319210CWm3 != null && (map2 = c319210CWm3.LIZ) != null) {
                    list2 = map2.get("image");
                } else {
                    list2 = null;
                }
                List list3 = (List) pair.getSecond();
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                jSONObject2.put("image_count", size);
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Long l = ((ResourceConfig) it.next()).LJ;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        arrayList.add(Long.valueOf(jLongValue));
                    }
                    jSumOfLong = CollectionsKt___CollectionsKt.sumOfLong(arrayList);
                } else {
                    jSumOfLong = 0;
                }
                jSONObject2.put("image_size", jSumOfLong);
                if (list3 != null) {
                    size2 = list3.size();
                } else {
                    size2 = 0;
                }
                jSONObject2.put("video_count", size2);
                if (list3 != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Long.valueOf(((C939290aRQ) it2.next()).LIZIZ));
                    }
                    jSumOfLong2 = CollectionsKt___CollectionsKt.sumOfLong(arrayList2);
                } else {
                    jSumOfLong2 = 0;
                }
                jSONObject2.put("video_size", jSumOfLong2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("source", source);
                if (str != null) {
                    jSONObject3.put("url", str);
                }
                if (str2 != null) {
                    jSONObject3.put("container_trace_id", str2);
                }
                JSONObject jSONObject4 = new JSONObject();
                if (jSONObject != null) {
                    jSONObject4.put("preload_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                preLoadUtils.getClass();
                try {
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    JSONObject jSONObject5 = new JSONObject();
                    AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(bizKey);
                    if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str4 = c1429820nCb.LIZ) == null) {
                        str4 = "88888";
                    }
                    jSONObject5.put("virtual_aid", str4);
                    interfaceC1458630nx4LJZ.LIZIZ(null, "ttlive_container_preload_pv", str, jSONObject3, jSONObject2, jSONObject4, jSONObject5, 0, str2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return 0;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.se.pre1.PreLoadUtils", "reportPv", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return 0;
                }
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                return 302;
            }
            return -1;
        }
        return -1;
    }
}
