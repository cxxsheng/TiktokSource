package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.request.CustomHeaderRequestInterceptor;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.pdp.net.GoodsDetailRequestApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908320zeN {
    public static final /* synthetic */ C1908320zeN LIZ = new C1908320zeN();
    public static GoodsDetailRequestApi LIZIZ;

    public final GoodsDetailRequestApi LIZ() {
        if (LIZIZ == null) {
            synchronized (this) {
                if (LIZIZ == null) {
                    LIZIZ = (GoodsDetailRequestApi) HostServiceUtilsKt.LJJIJLIJ().LIZJ(GoodsDetailRequestApi.class, HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), CollectionsKt__CollectionsKt.emptyList());
                }
            }
        }
        GoodsDetailRequestApi goodsDetailRequestApi = LIZIZ;
        Intrinsics.checkNotNull(goodsDetailRequestApi);
        return goodsDetailRequestApi;
    }

    public static GoodsDetailRequestApi LIZJ(Map map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && (!map.isEmpty())) {
            arrayList.add(new CustomHeaderRequestInterceptor(map));
        }
        return (GoodsDetailRequestApi) HostServiceUtilsKt.LJJIJLIJ().LIZJ(GoodsDetailRequestApi.class, HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), arrayList);
    }

    public static GoodsDetailRequestApi LIZIZ(final String uuid, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ = HostServiceUtilsKt.LJJIJLIJ();
        String strLIZIZ = HostServiceUtilsKt.LJJIJLIJ().LIZIZ();
        Interceptor[] interceptorArr = new Interceptor[4];
        boolean z2 = false;
        interceptorArr[0] = new Interceptor(uuid) { // from class: X.0zW7
            public final String a;

            {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                this.a = uuid;
            }

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse<?> intercept(Interceptor.Chain chain) {
                C1903330zWK.LIZIZ.set(this.a);
                if (chain != null) {
                    return chain.proceed(chain.request());
                }
                return null;
            }
        };
        interceptorArr[1] = new C1903540zWf(new InterfaceC1903050zVs() { // from class: X.0zVy
            @Override // X.InterfaceC1903050zVs
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            @Override // X.InterfaceC1903050zVs
            public final void LIZ(C1014760cP9 poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Map<String, Object> linkedHashMap;
                Object objCreateFailure;
                Object objCreateFailure2;
                DitoPageInfo pageInfo;
                C1903130zW0 c1903130zW0;
                String str;
                String strLIZJ;
                C1903130zW0 c1903130zW02;
                C1903130zW0 c1903130zW03;
                C1903130zW0 c1903130zW04;
                DitoPage ditoPageLIZLLL;
                DitoPageInfo pageInfo2;
                Map<String, Object> globalTrackParams;
                Object obj;
                Header firstHeader;
                String value;
                List listSplit$default;
                Object next;
                List listSplit$default2;
                Object objCreateFailure3;
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                String str2 = C1903330zWK.LIZIZ.get();
                Response responseRaw = ssResponse.raw();
                long jLongValue = 0;
                Object obj2 = 0L;
                String string = null;
                if (responseRaw != null && (firstHeader = responseRaw.getFirstHeader("server-timing")) != null && (value = firstHeader.getValue()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                    Iterator it = listSplit$default.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (StringsKt__StringsJVMKt.startsWith$default(StringsKt__StringsKt.trim((CharSequence) next).toString(), "inner;", false, 2, null)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str3 = (String) next;
                    if (str3 != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"="}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() > 1) {
                        try {
                            objCreateFailure3 = Long.valueOf(Long.parseLong(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString()));
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.pd.ne.goo26", "hexber", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                            objCreateFailure3 = obj2;
                        }
                        jLongValue = ((Number) objCreateFailure3).longValue();
                    }
                }
                Object objBody = ssResponse.body();
                if ((objBody instanceof C1903130zW0) && (c1903130zW04 = (C1903130zW0) objBody) != null && (ditoPageLIZLLL = c1903130zW04.LIZLLL()) != null && (pageInfo2 = ditoPageLIZLLL.getPageInfo()) != null && (globalTrackParams = pageInfo2.getGlobalTrackParams()) != null && (obj = globalTrackParams.get("industry_biz_type")) != null) {
                    string = obj.toString();
                }
                Object objBody2 = ssResponse.body();
                if (!(objBody2 instanceof C1903130zW0) || (c1903130zW03 = (C1903130zW0) objBody2) == null || (linkedHashMap = c1903130zW03.LJ()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                if (!linkedHashMap.containsKey("log_id")) {
                    Object objBody3 = ssResponse.body();
                    if (!(objBody3 instanceof C1903130zW0) || (c1903130zW02 = (C1903130zW0) objBody3) == null || (strLIZJ = c1903130zW02.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    linkedHashMap.put("log_id", strLIZJ);
                }
                try {
                    if (!((HashMap) poiDurationMonitor.LIZLLL).containsKey("req_total") || (str = (String) ((HashMap) poiDurationMonitor.LIZLLL).get("req_total")) == null) {
                        str = "0";
                    }
                    objCreateFailure = Long.valueOf(Long.parseLong(str));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.lo.pd.ne.goo26", "hexber", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj2 = objCreateFailure;
                }
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("server_task_duration", String.valueOf(jLongValue)), TuplesKt.to("network_duration", String.valueOf(((Number) obj2).longValue() - jLongValue)));
                if (string != null && C028N.LIZ(string)) {
                    mapHashMapOf.put("industry_biz_type", string);
                }
                C1903330zWK c1903330zWK = C1903330zWK.LIZ;
                try {
                    Object objBody4 = ssResponse.body();
                    if ((objBody4 instanceof C1903130zW0) && (c1903130zW0 = (C1903130zW0) objBody4) != null) {
                        objCreateFailure2 = c1903130zW0.LIZLLL();
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.lo.pd.ut.goo38", "gditpag", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                DitoPage ditoPage = (DitoPage) objCreateFailure2;
                if (ditoPage != null) {
                    pageInfo = ditoPage.getPageInfo();
                } else {
                    pageInfo = null;
                }
                String strLIZJ2 = C02A8.LIZJ(linkedHashMap);
                synchronized (c1903330zWK) {
                    if (str2 != null) {
                        Map<String, PoiChainDurationMonitor> map2 = C1903330zWK.LIZJ;
                        if (map2.containsKey(str2)) {
                            PoiChainDurationMonitor poiChainDurationMonitor = (PoiChainDurationMonitor) ((LinkedHashMap) map2).get(str2);
                            if (poiChainDurationMonitor != null) {
                                if (strLIZJ2 != null) {
                                    poiChainDurationMonitor.LIZ("server_trace", strLIZJ2);
                                }
                                C1903330zWK.LIZ(str2, poiChainDurationMonitor, poiDurationMonitor, mapHashMapOf, pageInfo);
                            }
                        } else {
                            C1903330zWK.LIZLLL.put(str2, poiDurationMonitor);
                        }
                    }
                }
                C1903330zWK.LIZIZ.remove();
            }
        });
        interceptorArr[2] = new CustomHeaderRequestInterceptor(map);
        Dito dito = Dito.LIZ;
        InterfaceC1007190cCw interfaceC1007190cCwLIZ = C1912680zlP.LIZ();
        if (interfaceC1007190cCwLIZ != null) {
            Integer num = (Integer) ((C1905200zZL) interfaceC1007190cCwLIZ).LIZ(Integer.TYPE, 0, "dito_compress_data_goods_detail");
            if (num != null && num.intValue() == 1) {
                z2 = true;
            }
        }
        interceptorArr[3] = new C1293770jfA(z2);
        return (GoodsDetailRequestApi) interfaceC1908420zeXLJJIJLIJ.LJIIIIZZ(strLIZIZ, z, GoodsDetailRequestApi.class, CollectionsKt__CollectionsKt.listOf((Object[]) interceptorArr), "goods_detail_page", null, uuid);
    }
}
