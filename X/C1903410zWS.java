package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.aweme.poi.coi.model.PoiCoiResp;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcApi;
import com.ss.android.ugc.aweme.trade.goods.utils.GoodsMobUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zWS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903410zWS {
    public static final Map<String, InterfaceC1903100zVx> LIZ;

    static {
        String strLJIIJ;
        final String str = "/aweme/v1/poi/recommend/";
        final String str2 = "/aweme/v2/poi/user/trade/product/decision/update/";
        final String str3 = "/aweme/v2/namek/user/goods/agreement/info/";
        final String str4 = "/aweme/v2/namek/user/goods/agreement/confirm/";
        final String str5 = "/aweme/v1/poi_trade/spu/presale_entry/";
        final String str6 = "/aweme/v2/saiyan/coupon/activity/want/";
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1903100zVx() { // from class: X.0zWh
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v1/poi/detail/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00f7  */
            @Override // X.InterfaceC1903100zVx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0H2R r13, com.bytedance.retrofit2.client.Request r14, com.bytedance.retrofit2.SsResponse<java.lang.Object> r15) {
                /*
                    Method dump skipped, instructions count: 509
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1903560zWh.LIZJ(X.0H2R, com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse):void");
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zWg
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v1/poi/feed/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                String queryParameter = Uri.parse(request.getUrl()).getQueryParameter("cursor");
                if (queryParameter == null) {
                    return false;
                }
                return Intrinsics.areEqual(queryParameter, "0");
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
            @Override // X.InterfaceC1903100zVx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0H2R r12, com.bytedance.retrofit2.client.Request r13, com.bytedance.retrofit2.SsResponse<java.lang.Object> r14) {
                /*
                    Method dump skipped, instructions count: 395
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1903550zWg.LIZJ(X.0H2R, com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse):void");
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zWi
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v1/poi/relation_poi/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                PoiCoiResp poiCoiResp;
                String poiId;
                SimplePoiInfoStruct poiInfo;
                SimplePoiInfoStruct poiInfo2;
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                String poiBackendType = null;
                if ((objBody instanceof PoiCoiResp) && (poiCoiResp = (PoiCoiResp) objBody) != null) {
                    RelationPoiCommonItem relationPoiCommonItemLJJLIIIJLJLI = poiCoiResp.LJJLIIIJLJLI();
                    if (relationPoiCommonItemLJJLIIIJLJLI != null && (poiInfo2 = relationPoiCommonItemLJJLIIIJLJLI.getPoiInfo()) != null) {
                        poiId = poiInfo2.getPoiId();
                    } else {
                        poiId = null;
                    }
                    poiDurationMonitor.LIZIZ("poi_id", poiId);
                    RelationPoiCommonItem relationPoiCommonItemLJJLIIIJLJLI2 = poiCoiResp.LJJLIIIJLJLI();
                    if (relationPoiCommonItemLJJLIIIJLJLI2 != null && (poiInfo = relationPoiCommonItemLJJLIIIJLJLI2.getPoiInfo()) != null) {
                        poiBackendType = poiInfo.getPoiBackendType();
                    }
                    poiDurationMonitor.LIZIZ("poi_backend_type", poiBackendType);
                    C1489200okN.LIZ.getClass();
                }
            }
        }, new InterfaceC1903100zVx(str) { // from class: X.0zVw
            public final boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
            }

            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(str, "mUriPath");
                this.LIZ = true;
                this.LIZIZ = str;
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return this.LIZ;
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zW5
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v2/poi/user/trade/product/info/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Map<String, Object> linkedHashMap;
                Object objCreateFailure;
                Object objCreateFailure2;
                DitoPageInfo pageInfo;
                C1903140zW1 c1903140zW1;
                String str7;
                String strLIZJ;
                C1903140zW1 c1903140zW12;
                C1903140zW1 c1903140zW13;
                C1903140zW1 c1903140zW14;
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
                String str8 = C1903340zWL.LIZIZ.get();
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
                    String str9 = (String) next;
                    if (str9 != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str9, new String[]{"="}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() > 1) {
                        try {
                            objCreateFailure3 = Long.valueOf(Long.parseLong(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString()));
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mon.n.ha.goo26", "hexber", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                            objCreateFailure3 = obj2;
                        }
                        jLongValue = ((Number) objCreateFailure3).longValue();
                    }
                }
                GoodsMobUtils.LIZ.getClass();
                Object objBody = ssResponse.body();
                if ((objBody instanceof C1903140zW1) && (c1903140zW14 = (C1903140zW1) objBody) != null && (ditoPageLIZLLL = c1903140zW14.LIZLLL()) != null && (pageInfo2 = ditoPageLIZLLL.getPageInfo()) != null && (globalTrackParams = pageInfo2.getGlobalTrackParams()) != null && (obj = globalTrackParams.get("industry_biz_type")) != null) {
                    string = obj.toString();
                }
                Object objBody2 = ssResponse.body();
                if (!(objBody2 instanceof C1903140zW1) || (c1903140zW13 = (C1903140zW1) objBody2) == null || (linkedHashMap = c1903140zW13.LJ()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                if (!linkedHashMap.containsKey("log_id")) {
                    Object objBody3 = ssResponse.body();
                    if (!(objBody3 instanceof C1903140zW1) || (c1903140zW12 = (C1903140zW1) objBody3) == null || (strLIZJ = c1903140zW12.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    linkedHashMap.put("log_id", strLIZJ);
                }
                try {
                    if (!((HashMap) poiDurationMonitor.LIZLLL).containsKey("req_total") || (str7 = (String) ((HashMap) poiDurationMonitor.LIZLLL).get("req_total")) == null) {
                        str7 = "0";
                    }
                    objCreateFailure = Long.valueOf(Long.parseLong(str7));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mon.n.ha.goo26", "hexber", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj2 = objCreateFailure;
                }
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("server_task_duration", String.valueOf(jLongValue)), TuplesKt.to("network_duration", String.valueOf(((Number) obj2).longValue() - jLongValue)));
                if (string != null && C041T.LIZ(string)) {
                    mapHashMapOf.put("industry_biz_type", string);
                }
                C1903340zWL c1903340zWL = C1903340zWL.LIZ;
                GoodsMobUtils.LIZ.getClass();
                try {
                    Object objBody4 = ssResponse.body();
                    if ((objBody4 instanceof C1903140zW1) && (c1903140zW1 = (C1903140zW1) objBody4) != null) {
                        objCreateFailure2 = c1903140zW1.LIZLLL();
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.tra16.goo.ut.goo38", "gditpag", "java/lang/Throwable", ProfileManager.VERSION);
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
                synchronized (c1903340zWL) {
                    if (str8 != null) {
                        Map<String, PoiChainDurationMonitor> map = C1903340zWL.LIZJ;
                        if (map.containsKey(str8)) {
                            PoiChainDurationMonitor poiChainDurationMonitor = (PoiChainDurationMonitor) ((LinkedHashMap) map).get(str8);
                            if (poiChainDurationMonitor != null) {
                                if (strLIZJ2 != null) {
                                    ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("server_trace", strLIZJ2);
                                }
                                C1903340zWL.LIZ(str8, poiChainDurationMonitor, poiDurationMonitor, mapHashMapOf, pageInfo);
                            }
                        } else {
                            C1903340zWL.LIZLLL.put(str8, poiDurationMonitor);
                        }
                    }
                }
                C1903340zWL.LIZIZ.remove();
            }
        }, new InterfaceC1903100zVx(str2) { // from class: X.0zVw
            public final boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
            }

            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(str2, "mUriPath");
                this.LIZ = true;
                this.LIZIZ = str2;
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return this.LIZ;
            }
        }, new InterfaceC1903100zVx(str3) { // from class: X.0zVw
            public final boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
            }

            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(str3, "mUriPath");
                this.LIZ = true;
                this.LIZIZ = str3;
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return this.LIZ;
            }
        }, new InterfaceC1903100zVx(str4) { // from class: X.0zVw
            public final boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
            }

            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(str4, "mUriPath");
                this.LIZ = true;
                this.LIZIZ = str4;
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return this.LIZ;
            }
        }, new InterfaceC1903100zVx(str5) { // from class: X.0zVw
            public final boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
            }

            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(str5, "mUriPath");
                this.LIZ = true;
                this.LIZIZ = str5;
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return this.LIZ;
            }
        }, new InterfaceC1903100zVx(str6) { // from class: X.0zVw
            public final boolean LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
            }

            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(str6, "mUriPath");
                this.LIZ = true;
                this.LIZIZ = str6;
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return this.LIZ;
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zWP
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v1/life/rate/dito/feed/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                boolean z;
                String str7;
                String str8;
                String str9;
                String str10;
                DitoUgcApi.DitoResponse ditoResponse;
                DitoPageInfo pageInfo;
                Object extraInfo;
                BaseHttpRequestInfo baseHttpRequestInfo;
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                HashMap map = new HashMap();
                Object objBody = ssResponse.body();
                PoiChainDurationMonitor poiChainDurationMonitor = null;
                if ((objBody instanceof DitoUgcApi.DitoResponse) && (ditoResponse = (DitoUgcApi.DitoResponse) objBody) != null) {
                    map.put("server_task_duration", String.valueOf(ditoResponse.getTotalCost()));
                    int totalCost = ditoResponse.getTotalCost();
                    Response responseRaw = ssResponse.raw();
                    if (responseRaw != null && (extraInfo = responseRaw.getExtraInfo()) != null && (extraInfo instanceof BaseHttpRequestInfo) && (baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo) != null) {
                        long j = baseHttpRequestInfo.totalTime;
                        map.put("total_request_duration", String.valueOf(j));
                        map.put("network_duration", String.valueOf(j - totalCost));
                        map.put("network_total_received_bytes", String.valueOf(baseHttpRequestInfo.receivedByteCount));
                    }
                    DitoPage ditoPage = ditoResponse.getDitoPage();
                    if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null) {
                        pageInfo.getPageKey();
                    }
                }
                C1903390zWQ c1903390zWQ = C1903390zWQ.LIZ;
                String strLIZIZ = C1903390zWQ.LIZIZ();
                synchronized (c1903390zWQ) {
                    Map<String, PoiChainDurationMonitor> map2 = C1903390zWQ.LIZJ;
                    if (map2.containsKey(strLIZIZ)) {
                        poiChainDurationMonitor = (PoiChainDurationMonitor) ((LinkedHashMap) map2).get(strLIZIZ);
                    }
                }
                if (poiChainDurationMonitor != null) {
                    Map<String, String> map3 = poiDurationMonitor.LIZLLL;
                    if (map3 != null && ((HashMap) map3).containsKey("req_total")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z || (str7 = (String) ((HashMap) poiDurationMonitor.LIZLLL).get("req_total")) == null) {
                        str7 = "";
                    }
                    Map<String, String> map4 = poiDurationMonitor.LIZLLL;
                    if (map4 == null || !((HashMap) map4).containsKey("response_content_length") || (str8 = (String) ((HashMap) poiDurationMonitor.LIZLLL).get("response_content_length")) == null) {
                        str8 = "";
                    }
                    Map<String, String> map5 = poiDurationMonitor.LIZLLL;
                    if (map5 == null || !((HashMap) map5).containsKey("before_req") || (str9 = (String) ((HashMap) poiDurationMonitor.LIZLLL).get("before_req")) == null) {
                        str9 = "";
                    }
                    Map<String, String> map6 = poiDurationMonitor.LIZLLL;
                    if (map6 == null || !((HashMap) map6).containsKey("after_req") || (str10 = (String) ((HashMap) poiDurationMonitor.LIZLLL).get("after_req")) == null) {
                        str10 = "";
                    }
                    C1906320zb9.LJIIIZ(poiChainDurationMonitor, str7, str8, str9, str10, map);
                }
                C1903390zWQ.LIZ();
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zWR
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v1/life/rate/feed/v2/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                JsonObject jsonObject;
                int asInt;
                Object extraInfo;
                BaseHttpRequestInfo baseHttpRequestInfo;
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                HashMap<String, String> map = new HashMap<>();
                Object objBody = ssResponse.body();
                if ((objBody instanceof JsonObject) && (jsonObject = (JsonObject) objBody) != null) {
                    if (jsonObject.has("total_cost")) {
                        asInt = jsonObject.get("total_cost").getAsInt();
                    } else {
                        asInt = 0;
                    }
                    map.put("server_task_duration", String.valueOf(asInt));
                    Response responseRaw = ssResponse.raw();
                    if (responseRaw != null && (extraInfo = responseRaw.getExtraInfo()) != null && (extraInfo instanceof BaseHttpRequestInfo) && (baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo) != null) {
                        long j = baseHttpRequestInfo.totalTime;
                        map.put("total_request_duration", String.valueOf(j));
                        map.put("network_duration", String.valueOf(j - asInt));
                        map.put("network_total_received_bytes", String.valueOf(baseHttpRequestInfo.receivedByteCount));
                    }
                }
                synchronized (C1903390zWQ.LIZ) {
                    String strLIZIZ = C1903390zWQ.LIZIZ();
                    if (strLIZIZ == null) {
                        return;
                    }
                    C1903390zWQ.LJ.put(strLIZIZ, map);
                    Map<String, PoiChainDurationMonitor> map2 = C1903390zWQ.LIZJ;
                    if (map2.containsKey(strLIZIZ)) {
                        PoiChainDurationMonitor poiChainDurationMonitor = (PoiChainDurationMonitor) ((LinkedHashMap) map2).get(strLIZIZ);
                        if (poiChainDurationMonitor != null) {
                            C1903390zWQ.LIZJ(poiChainDurationMonitor, poiDurationMonitor);
                        }
                    } else {
                        C1903390zWQ.LIZLLL.put(strLIZIZ, poiDurationMonitor);
                    }
                }
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zWj
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v1/poi/search/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Object extraInfo;
                BaseHttpRequestInfo baseHttpRequestInfo;
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                HashMap map = new HashMap();
                Response responseRaw = ssResponse.raw();
                if (responseRaw != null && (extraInfo = responseRaw.getExtraInfo()) != null && (extraInfo instanceof BaseHttpRequestInfo) && (baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo) != null) {
                    map.put("total_request_duration", String.valueOf(baseHttpRequestInfo.totalTime));
                    map.put("network_total_received_bytes", String.valueOf(baseHttpRequestInfo.receivedByteCount));
                }
                Object obj = ((HashMap) poiDurationMonitor.LIZLLL).get("before_req");
                if (obj == null) {
                    obj = "";
                }
                map.put("client_pre_network_duration", obj);
                Object obj2 = ((HashMap) poiDurationMonitor.LIZLLL).get("after_req");
                if (obj2 == null) {
                    obj2 = "";
                }
                map.put("client_after_network_duration", obj2);
                synchronized (C1903590zWk.LIZ) {
                    C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
                    if (c1906470zbO != null) {
                        if (c1906470zbO.LJ) {
                            return;
                        }
                        PoiChainDurationMonitor poiChainDurationMonitor = c1906470zbO.LIZIZ;
                        C1015760cQl c1015760cQl = new C1015760cQl("poi_request_cost");
                        c1015760cQl.LIZIZ(map);
                        c1015760cQl.LIZLLL = true;
                        poiChainDurationMonitor.LIZLLL(c1015760cQl.LIZJ());
                    }
                }
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zWH
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/aweme/v1/poi_api/poi_collect/list/";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:82:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.InterfaceC1903100zVx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0H2R r22, com.bytedance.retrofit2.client.Request r23, com.bytedance.retrofit2.SsResponse<java.lang.Object> r24) {
                /*
                    Method dump skipped, instructions count: 481
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1903300zWH.LIZJ(X.0H2R, com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse):void");
            }
        }, new InterfaceC1903100zVx() { // from class: X.0zVu
            @Override // X.InterfaceC1903100zVx
            public final String LIZ() {
                return "/data/v2/life/trade_prepare/prepare_page_init/in_product_detail";
            }

            @Override // X.InterfaceC1903100zVx
            public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return true;
            }

            @Override // X.InterfaceC1903100zVx
            public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                Header firstHeader;
                String value;
                List listSplit$default;
                Object obj;
                List listSplit$default2;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                try {
                    Response responseRaw = ssResponse.raw();
                    long jLongValue = 0;
                    if (responseRaw != null && (firstHeader = responseRaw.getFirstHeader("server-timing")) != null && (value = firstHeader.getValue()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                        Iterator it = listSplit$default.iterator();
                        while (true) {
                            obj = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (StringsKt__StringsJVMKt.startsWith$default(StringsKt__StringsKt.trim((CharSequence) next).toString(), "inner;", false, 2, null)) {
                                obj = next;
                                break;
                            }
                        }
                        String str7 = (String) obj;
                        if (str7 != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str7, new String[]{"="}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() > 1) {
                            try {
                                objCreateFailure = Long.valueOf(Long.parseLong(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString()));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mon.n.ha.GoodsDetailPrepareInitApiMonitorHandler", "hexber", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = 0L;
                            }
                            jLongValue = ((Number) objCreateFailure).longValue();
                        }
                    }
                    C1511770pKm.LIZ = Long.valueOf(jLongValue);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mon.n.ha.GoodsDetailPrepareInitApiMonitorHandler", "hexber", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        for (C16OE c16oe : C16PJ.LJII()) {
            if (c16oe != null && (strLJIIJ = c16oe.LJIIJ()) != null && !StringsKt__StringsKt.isBlank(strLJIIJ)) {
                arrayList.add(strLJIIJ);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final String str7 = (String) it.next();
            if (!Intrinsics.areEqual(str7, "/data/v2/life/trade_prepare/prepare_page_init/in_product_detail")) {
                listMutableListOf.add(new InterfaceC1903100zVx(str7) { // from class: X.0zVw
                    public final boolean LIZ;
                    public final String LIZIZ;

                    @Override // X.InterfaceC1903100zVx
                    public final void LIZJ(C0H2R poiDurationMonitor, Request request, SsResponse<Object> ssResponse) {
                        Intrinsics.checkNotNullParameter(poiDurationMonitor, "poiDurationMonitor");
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                    }

                    @Override // X.InterfaceC1903100zVx
                    public final String LIZ() {
                        return this.LIZIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(str7, "mUriPath");
                        this.LIZ = true;
                        this.LIZIZ = str7;
                    }

                    @Override // X.InterfaceC1903100zVx
                    public final boolean LIZIZ(Request request, SsResponse<Object> ssResponse) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                        return this.LIZ;
                    }
                });
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMutableListOf, 10)), 16));
        for (Object obj : listMutableListOf) {
            linkedHashMap.put(((InterfaceC1903100zVx) obj).LIZ(), obj);
        }
        LIZ = linkedHashMap;
    }
}
