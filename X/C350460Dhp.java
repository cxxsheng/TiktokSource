package X;

import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowFirstScreenNode;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS32S1100100_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Dhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350460Dhp {
    public final String LIZ;
    public final IBuyNowQuery LIZIZ;
    public final IChainMonitor LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public final ConcurrentHashMap<String, Long> LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final Map<String, String> LJIIIZ;

    public final String LIZLLL() {
        return (String) this.LJ.getValue();
    }

    public final void LIZ(BuyNowFirstScreenNode node, long j) {
        Intrinsics.checkNotNullParameter(node, "node");
        LIZJ(j, node.getValue());
    }

    public final void LIZJ(long j, String str) throws JSONException {
        JSONObject jSONObjectOrNull;
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        long jLongValue;
        Map mapLJFF;
        HashMap<ChainPoint, Long> checkedChainPointMap;
        Set<Map.Entry<ChainPoint, Long>> setEntrySet;
        Iterator<String> itKeys;
        if (this.LJII) {
            Lazy lazy = BuyNowLog.LIZ;
            String str2 = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addNode node:");
            sb.append(str);
            sb.append("  已经完成首屏埋点 直接返回");
            BuyNowLog.LIZ(str2, StringBuilderCache.release(sb));
            return;
        }
        if (this.LJI) {
            Lazy lazy2 = BuyNowLog.LIZ;
            String str3 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addNode node:");
            sb2.append(str);
            sb2.append("  首屏接口错误或者链路错误 丢弃此次埋点");
            BuyNowLog.LIZ(str3, StringBuilderCache.release(sb2));
            return;
        }
        if (this.LJFF.containsKey(str)) {
            Lazy lazy3 = BuyNowLog.LIZ;
            String str4 = this.LIZLLL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("addNode node:");
            sb3.append(str);
            sb3.append("  重复节点 丢弃此次埋点");
            BuyNowLog.LIZ(str4, StringBuilderCache.release(sb3));
            this.LJI = true;
            return;
        }
        this.LJFF.put(str, Long.valueOf(j));
        if (Intrinsics.areEqual(str, BuyNowFirstScreenNode.END.getValue())) {
            String queryParam = this.LIZIZ.getQueryParam("buynow_time");
            if (queryParam != null) {
                jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(queryParam);
                if (jSONObjectOrNull != null && (itKeys = jSONObjectOrNull.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(LIZLLL());
                        if (interfaceC338530D8u != null) {
                            Intrinsics.checkNotNull(next);
                            Object obj = jSONObjectOrNull.get(next);
                            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                            interfaceC338530D8u.LIZIZ(obj, next);
                        }
                    }
                }
            } else {
                jSONObjectOrNull = null;
            }
            String queryParam2 = this.LIZIZ.getQueryParam("page_init_timestamp");
            if (jSONObjectOrNull == null) {
                if (queryParam2 != null) {
                    InterfaceC338530D8u interfaceC338530D8u2 = C0E5M.LIZ.get(LIZLLL());
                    if (interfaceC338530D8u2 != null) {
                        interfaceC338530D8u2.LIZIZ(queryParam2, ChainPoint.PAGE_INIT.getValue());
                    }
                } else {
                    IChainMonitor iChainMonitor = this.LIZJ;
                    if (iChainMonitor != null && (checkedChainPointMap = iChainMonitor.getCheckedChainPointMap()) != null && (setEntrySet = checkedChainPointMap.entrySet()) != null) {
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Long l = (Long) entry.getValue();
                            if (l != null) {
                                long jLongValue2 = l.longValue();
                                InterfaceC338530D8u interfaceC338530D8u3 = C0E5M.LIZ.get(LIZLLL());
                                if (interfaceC338530D8u3 != null) {
                                    interfaceC338530D8u3.LIZIZ(Long.valueOf(jLongValue2), ((ChainPoint) entry.getKey()).getValue());
                                }
                            }
                        }
                    }
                }
            }
            C0E5M c0e5m = C0E5M.LIZ;
            InterfaceC338530D8u interfaceC338530D8u4 = c0e5m.get(LIZLLL());
            if (interfaceC338530D8u4 != null && (mapLJFF = BuyNowPerformanceOpt.LJFF()) != null) {
                JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(mapLJFF);
                jSONObject.put("experiment_cache_hit", BuyNowPerformanceOpt.LIZ);
                interfaceC338530D8u4.LIZIZ(jSONObject, "performance_opt");
            }
            InterfaceC338530D8u interfaceC338530D8u5 = c0e5m.get(LIZLLL());
            if (interfaceC338530D8u5 != null) {
                for (Map.Entry entry2 : ((LinkedHashMap) this.LJIIIZ).entrySet()) {
                    String str5 = (String) entry2.getKey();
                    Object value = entry2.getValue();
                    if (value == null) {
                        value = "";
                    }
                    interfaceC338530D8u5.LIZIZ(value, str5);
                }
            }
            if (C0E5M.LIZ.get(LIZLLL()) != null) {
                for (Map.Entry<String, String> entry3 : C346410DbI.LIZ.entrySet()) {
                    InterfaceC338530D8u interfaceC338530D8u6 = C0E5M.LIZ.get(LIZLLL());
                    if (interfaceC338530D8u6 != null) {
                        interfaceC338530D8u6.LIZIZ(entry3.getValue(), entry3.getKey());
                    }
                }
            }
            InterfaceC338530D8u interfaceC338530D8u7 = C0E5M.LIZ.get(LIZLLL());
            if (interfaceC338530D8u7 != null) {
                interfaceC338530D8u7.report();
            }
            this.LJII = true;
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                BuyNowFirstScreenNode buyNowFirstScreenNode = BuyNowFirstScreenNode.PAGE_START;
                BuyNowFirstScreenNode buyNowFirstScreenNode2 = BuyNowFirstScreenNode.CACHE_RENDER_END;
                String value2 = buyNowFirstScreenNode2.getValue();
                BuyNowFirstScreenNode buyNowFirstScreenNode3 = BuyNowFirstScreenNode.INITIAL;
                List<Pair> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("preloadTemplate", TuplesKt.to(BuyNowFirstScreenNode.PRELOAD_TEMPLATE_END.getValue(), BuyNowFirstScreenNode.PRELOAD_TEMPLATE_START.getValue())), TuplesKt.to("parseSchema", TuplesKt.to(BuyNowFirstScreenNode.PARSE_SCHEMA_END.getValue(), BuyNowFirstScreenNode.PARSE_SCHEMA_START.getValue())), TuplesKt.to("apiDuration", TuplesKt.to(BuyNowFirstScreenNode.REQUEST_END.getValue(), BuyNowFirstScreenNode.REQUEST_START.getValue())), TuplesKt.to("netDuration", TuplesKt.to(BuyNowFirstScreenNode.QUERY_PARAM_END.getValue(), BuyNowFirstScreenNode.QUERY_PARAM_START.getValue())), TuplesKt.to("parseResponse", TuplesKt.to(BuyNowFirstScreenNode.PARSE_RESPONSE_END.getValue(), BuyNowFirstScreenNode.PARSE_RESPONSE_START.getValue())), TuplesKt.to("initContainer", TuplesKt.to(buyNowFirstScreenNode.getValue(), BuyNowFirstScreenNode.CONTAINER_INIT_START.getValue())), TuplesKt.to("initPage", TuplesKt.to(BuyNowFirstScreenNode.PAGE_INIT_END.getValue(), buyNowFirstScreenNode.getValue())), TuplesKt.to("initYata", TuplesKt.to(BuyNowFirstScreenNode.YATA_INIT_END.getValue(), BuyNowFirstScreenNode.YATA_INIT_START.getValue())), TuplesKt.to("yataRender", TuplesKt.to(BuyNowFirstScreenNode.YATA_RENDER_END.getValue(), BuyNowFirstScreenNode.YATA_RENDER_START.getValue())), TuplesKt.to("renderDuration", TuplesKt.to(BuyNowFirstScreenNode.STANDARD_RENDER_END.getValue(), BuyNowFirstScreenNode.STANDARD_RENDER_START.getValue())), TuplesKt.to("cacheRenderDuration", TuplesKt.to(buyNowFirstScreenNode2.getValue(), BuyNowFirstScreenNode.CACHE_RENDER_START.getValue())), TuplesKt.to("cacheAllDuration", TuplesKt.to(value2, buyNowFirstScreenNode3.getValue())), TuplesKt.to("总耗时", TuplesKt.to(BuyNowFirstScreenNode.END.getValue(), buyNowFirstScreenNode3.getValue()))});
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Pair pair : listListOf) {
                    Long l2 = this.LJFF.get(((Pair) pair.getSecond()).getFirst());
                    long jLongValue3 = 0;
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long l3 = this.LJFF.get(((Pair) pair.getSecond()).getSecond());
                    if (l3 != null) {
                        jLongValue3 = l3.longValue();
                    }
                    linkedHashMap.put(pair.getFirst(), Long.valueOf(jLongValue - jLongValue3));
                }
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
                    iDebugShoppingServiceDebugShopping.LJIIIIZZ();
                }
                Lazy lazy4 = BuyNowLog.LIZ;
                BuyNowLog.LIZ(this.LIZLLL, linkedHashMap.toString());
                return;
            }
            return;
        }
        BuyNowFirstScreenNode buyNowFirstScreenNode4 = BuyNowFirstScreenNode.STANDARD_RENDER_END;
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{BuyNowFirstScreenNode.INITIAL.getValue(), BuyNowFirstScreenNode.REQUEST_START.getValue(), BuyNowFirstScreenNode.REQUEST_END.getValue(), BuyNowFirstScreenNode.STANDARD_RENDER_START.getValue(), buyNowFirstScreenNode4.getValue()}).contains(str)) {
            if (Intrinsics.areEqual(str, buyNowFirstScreenNode4.getValue())) {
                HandlerC361100Dyz handlerC361100Dyz = C350510Dhu.LIZ;
                C350510Dhu.LIZ(new ALambdaS32S1100100_7(this, str, j, 0));
                return;
            } else {
                InterfaceC338530D8u interfaceC338530D8u8 = C0E5M.LIZ.get(LIZLLL());
                if (interfaceC338530D8u8 == null) {
                    return;
                }
                interfaceC338530D8u8.LIZJ(j, str);
                return;
            }
        }
        if (Intrinsics.areEqual(str, BuyNowFirstScreenNode.RENDER_END.getValue())) {
            HandlerC361100Dyz handlerC361100Dyz2 = C350510Dhu.LIZ;
            C350510Dhu.LIZ(new ALambdaS32S1100100_7(this, str, j, 1));
        } else {
            InterfaceC338530D8u interfaceC338530D8u9 = C0E5M.LIZ.get(LIZLLL());
            if (interfaceC338530D8u9 == null) {
                return;
            }
            interfaceC338530D8u9.LIZIZ(Long.valueOf(j), str);
        }
    }

    public C350460Dhp(String bizCode, IBuyNowQuery schemaQuery, IChainMonitor iChainMonitor) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(schemaQuery, "schemaQuery");
        this.LIZ = "ies_ecommerce_fe_custom_log";
        this.LIZIZ = schemaQuery;
        this.LIZJ = iChainMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowCommonFirstScreenMonitor_");
        sb.append("ies_ecommerce_fe_custom_log");
        this.LIZLLL = StringBuilderCache.release(sb);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, LivePhotoEditExperiments.DEFAULT));
        this.LJFF = new ConcurrentHashMap<>();
        this.LJIIIZ = new LinkedHashMap();
    }
}
