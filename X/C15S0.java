package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentTabTypeEnum;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15S0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15S0 {
    public final CommentParams LIZ;
    public final C15RP LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final List<String> LJ;

    public C15S0(CommentParams commentParams, C15RP viewModel) throws JSONException {
        Object obj;
        String string;
        String commentEntrance;
        String searchId;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        Set<Map.Entry<String, Object>> setEntrySet;
        String string2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectLJIJI2;
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = commentParams;
        this.LIZIZ = viewModel;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> baseLogParams = commentParams.getBaseLogParams();
        String str = "";
        if (baseLogParams != null && (setEntrySet = baseLogParams.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object value = entry.getValue();
                if (value != null && (string2 = value.toString()) != null && C337620D5h.LIZJ(string2)) {
                    if (Intrinsics.areEqual(entry.getKey(), "entrance_info")) {
                        Object key = entry.getKey();
                        Map<String, Object> baseLogParams2 = this.LIZ.getBaseLogParams();
                        if (baseLogParams2 == null || (jSONObjectLJIJI2 = C337620D5h.LJIJI(string2)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                            linkedHashMap.put(key, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else {
                            try {
                                if (baseLogParams2.containsKey("commodity_type")) {
                                    jSONObjectLJIJI2.put("commodity_type", String.valueOf(MapsKt__MapsKt.getValue(baseLogParams2, "commodity_type")));
                                }
                                if (baseLogParams2.containsKey("product_id")) {
                                    jSONObjectLJIJI2.put("product_id", String.valueOf(MapsKt__MapsKt.getValue(baseLogParams2, "product_id")));
                                }
                                if (baseLogParams2.containsKey("commodity_id")) {
                                    jSONObjectLJIJI2.put("commodity_id", String.valueOf(MapsKt__MapsKt.getValue(baseLogParams2, "commodity_id")));
                                }
                                if (baseLogParams2.containsKey("source_page")) {
                                    jSONObjectLJIJI2.put("source_page", String.valueOf(MapsKt__MapsKt.getValue(baseLogParams2, "source_page")));
                                }
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI2);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.act1.ha.tra8.CommentTracker", "getEntranceInfoData", "org/json/JSONException", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                                ECLogService.INSTANCE.tag("CommentTracker_getEntranceInfoData").e("getEntranceInfoData", e);
                                C20562315Ri c20562315Ri = this.LIZIZ.LIZIZ;
                                String event = EventName.ERROR.getEvent();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("class: CommentTracker, method: getEntranceInfoData, exception: ");
                                sb.append(e.getMessage());
                                C15S3.LIZ(c20562315Ri, event, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", StringBuilderCache.release(sb))), null, null, ReportExperiment.MASK_REPORT);
                            }
                            linkedHashMap.put(key, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    } else {
                        linkedHashMap.put(entry.getKey(), string2);
                    }
                }
            }
        }
        this.LIZJ.putAll(linkedHashMap);
        CommentLogParams logParams = this.LIZ.getLogParams();
        if (logParams != null && (entranceInfo = logParams.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            Iterator<String> itKeys = jSONObjectLJIJI.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Map<String, String> map = this.LIZJ;
                String strOptString = jSONObjectLJIJI.optString(next);
                if (strOptString == null) {
                    strOptString = "";
                }
                map.put(next, strOptString);
            }
        }
        CommentLogParams logParams2 = this.LIZ.getLogParams();
        this.LIZJ.put("search_id", (!Intrinsics.areEqual(logParams2 != null ? logParams2.getSourcePage() : null, "search_result_card") || (searchId = C2399551Ipq.LIZIZ.getSearchId("ecommerce")) == null) ? "" : searchId);
        this.LIZLLL.put("product_id", String.valueOf(this.LIZ.getProductId()));
        this.LIZLLL.put("page_name", "comment_card");
        this.LIZLLL.put("data_type", String.valueOf(this.LIZ.getDataType()));
        this.LIZLLL.put("business_type", String.valueOf(this.LIZ.getBusinessType()));
        Map<String, String> map2 = this.LIZLLL;
        C0DMN.LIZ.getClass();
        map2.put("comment_module", C0DMN.LIZIZ);
        this.LIZLLL.put("tab_id", String.valueOf(this.LIZIZ.LIZJ.LIZIZ.LIZLLL()));
        this.LIZLLL.put("tag_type", String.valueOf(C621002Np.LIZJ(CommentTabTypeEnum.STAT.getType(), "tag_type", this.LIZIZ.LIZJ.LIZIZ.LIZJ())));
        this.LIZLLL.put("shop_id", String.valueOf(this.LIZ.getShopId()));
        this.LIZLLL.put("author_id", String.valueOf(this.LIZ.getAuthorId()));
        this.LIZLLL.put("top_comment_ids", String.valueOf(this.LIZ.getTopCommentIds()));
        Map<String, String> map3 = this.LIZLLL;
        CommentLogParams logParams3 = this.LIZ.getLogParams();
        map3.put("comment_entrance", (logParams3 == null || (commentEntrance = logParams3.getCommentEntrance()) == null) ? "" : commentEntrance);
        if (this.LIZ.isFromProductDetail()) {
            Map<String, String> map4 = this.LIZLLL;
            Map<String, Object> extraParams = this.LIZ.getExtraParams();
            if (extraParams != null && (obj = extraParams.get("comment_entrance")) != null && (string = obj.toString()) != null) {
                str = string;
            }
            map4.put("comment_card_click_entrance", str);
        }
    }
}
