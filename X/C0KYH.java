package X;

import Y.ACallableS50S0300000_12;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.BrowseHistoryOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hybrid.monitor.ApiRequest;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0KYH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYH extends AbstractC522460KUf {
    public final C964550b6A d = new InterfaceC964560b6B() { // from class: X.0b6A
        @Override // X.InterfaceC964560b6B
        public final void LIZ(C964540b69 c964540b69) {
            String str = c964540b69.LIZIZ;
            if (str == null) {
                str = "";
            }
            String str2 = c964540b69.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            new ApiRequest(str, str2, "");
            this.LIZ.getClass();
        }
    };

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final <T> T provideContext(Class<T> clz) {
        ContextProviderFactory contextProviderFactory;
        T t2;
        Intrinsics.checkNotNullParameter(clz, "clz");
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (t2 = (T) contextProviderFactory.provideInstance(clz)) != null) {
            return t2;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (T) contextProviderFactory3.provideInstance(clz);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    public static void LIZJ(Map resp, InterfaceC522490KUi interfaceC522490KUi) {
        String containerID;
        String path;
        if (interfaceC522490KUi != null && (containerID = interfaceC522490KUi.getContainerID()) != null && !StringsKt__StringsKt.isBlank(containerID) && (path = interfaceC522490KUi.getPath()) != null && !StringsKt__StringsKt.isBlank(path)) {
            String path2 = interfaceC522490KUi.getPath();
            Intrinsics.checkNotNullParameter(path2, "path");
            Intrinsics.checkNotNullParameter(resp, "resp");
            if (!StringsKt__StringsKt.isBlank(path2) && !resp.isEmpty()) {
                for (String str : StringsKt__StringsKt.split$default((CharSequence) path2, new String[]{"."}, false, 0, 6, (Object) null)) {
                    if (resp != 0) {
                        if (!StringsKt__StringsKt.isBlank(str)) {
                            if (resp instanceof Map) {
                                resp = ((Map) resp).get(str);
                            } else if (resp instanceof JSONObject) {
                                resp = ((JSONObject) resp).opt(str);
                            }
                        }
                        resp = 0;
                    } else {
                        return;
                    }
                }
                if (resp != 0) {
                    String containerID2 = interfaceC522490KUi.getContainerID();
                    String domain = interfaceC522490KUi.getDomain();
                    Intrinsics.checkNotNullParameter(containerID2, "containerID");
                    if (!(resp instanceof JSONArray)) {
                        C2318031Fhe.LIZ.getClass();
                        C2318031Fhe.LIZIZ("PDARequestCacheManager", "cacheResponse, Only JSONArray Can be cached", null);
                        return;
                    }
                    Map mapLIZ = C0KO1.LIZ(containerID2, domain);
                    if (mapLIZ != null) {
                        JSONArray jSONArray = (JSONArray) resp;
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                            Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                            String strOptString = jSONObject.optString("aweme_id");
                            if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                                mapLIZ.put(jSONObject.optString("aweme_id"), GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Aweme.class));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LIZLLL(C0KYG c0kyg, InterfaceC522480KUh interfaceC522480KUh, CompletionBlock completionBlock) {
        Map<String, ? extends Object> map = c0kyg.LJFF;
        if (map != null) {
            if (((Boolean) BrowseHistoryOpt.LIZ.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS50S0300000_12(interfaceC522480KUh, this, map, 10));
            } else {
                LIZJ(map, interfaceC522480KUh.getAwemeCacheConfig());
            }
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, c0kyg, null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    public static C0KYG LJ(PrefetchResult prefetchResult, Number number, Map map) {
        Integer numValueOf;
        Integer numValueOf2;
        ?? linkedHashMap;
        C0KYI c0kyi = new C0KYI();
        c0kyi.LIZIZ = prefetchResult.LIZIZ;
        try {
            JSONObject body = prefetchResult.getBody();
            if (body == null) {
                linkedHashMap = MapsKt__MapsKt.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = body.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, body.opt(next));
                }
            }
            c0kyi.LIZJ = linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.hy.js.awe62.pda", "tresmod", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[toResultModel] parse response body failed : ");
            sb.append(th.getMessage());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
        if (prefetchResult.LIZ == -1) {
            JSONObject body2 = prefetchResult.getBody();
            if (body2 != null) {
                numValueOf = Integer.valueOf(body2.optInt("status_code", -1));
            }
            numValueOf2 = prefetchResult.LIZ;
            c0kyi.LIZ = numValueOf2;
            return new C0KYG(c0kyi, map, number, 252);
        }
        numValueOf = prefetchResult.LIZ;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            numValueOf2 = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        } else {
            numValueOf2 = prefetchResult.LIZ;
        }
        c0kyi.LIZ = numValueOf2;
        return new C0KYG(c0kyi, map, number, 252);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x017a  */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r19, final com.bytedance.ies.xbridge.model.idl.CompletionBlock r20, com.bytedance.ies.xbridge.XBridgePlatformType r21) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0KYH.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
