package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0CfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class CallableC323580CfZ<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        BaseMetricsEvent baseMetricsEvent = new BaseMetricsEvent() { // from class: X.0DAc
            public final String a = "0";
            public final String b = "0";

            @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
            public final void buildParams() {
                InterfaceC330220CqH.LIZ.getClass();
                C330210CqG c330210CqG = C330200CqF.LIZIZ;
                String string = null;
                appendParam("group_id", null, c330210CqG);
                appendParam("enter_method", null, c330210CqG);
                appendParam("author_id", null, c330210CqG);
                appendParam("commodity_id", null, c330210CqG);
                appendParam("commodity_type", null, c330210CqG);
                appendParam("carrier_type", null, c330210CqG);
                appendParam("source_page", null, c330210CqG);
                appendParam("order_type", null, c330210CqG);
                appendParam("follow_status", followStatus(null, null), c330210CqG);
                appendParam("is_self", null, c330210CqG);
                appendParam("search_keyword", null, c330210CqG);
                appendParam("button_status", null, c330210CqG);
                appendParam("log_pb", null, c330210CqG);
                appendParam("previous_page", null, c330210CqG);
                appendParam("product_id", null, c330210CqG);
                appendParam("search_id", null, c330210CqG);
                appendParam("entrance_info", null, c330210CqG);
                appendParam("room_id", null, c330210CqG);
                appendParam("live_group_id", null, c330210CqG);
                appendParam("source_method", null, c330210CqG);
                appendParam("carrier_source", null, c330210CqG);
                appendParam("page_name", null, c330210CqG);
                appendParam("virtual_commodity_flag", this.a, c330210CqG);
                appendParam("with_coupon", this.b, c330210CqG);
                appendParam("is_receptor", null, c330210CqG);
                appendParam("ecom_tag_activity_id", null, c330210CqG);
                appendParam("ecom_tag_activity_type", null, c330210CqG);
                appendParam("product_activity_type", null, c330210CqG);
                appendParam("live_list_channel", null, c330210CqG);
                appendParam("auto_coupon", String.valueOf(0), c330210CqG);
                appendParam("page_type", null, c330210CqG);
                appendParam("cash_rebate", null, c330210CqG);
                appendParam("cash_rebate_id", null, c330210CqG);
                appendParam("avl_discount", null, c330210CqG);
                appendParam("which_account", null, c330210CqG);
                appendParam("cid", null, c330210CqG);
                appendParam("params_for_special", "tppp", c330210CqG);
                appendParam("is_special", null, c330210CqG);
                appendParam("is_groupbuying", null, c330210CqG);
                ECAdInfo latestRecommendFeedAdInfo = C2399551Ipq.LIZIZ.getLatestRecommendFeedAdInfo(null);
                if (latestRecommendFeedAdInfo != null) {
                    Long cid = latestRecommendFeedAdInfo.getCid();
                    if (cid != null) {
                        string = cid.toString();
                    }
                    appendParam("cid", string, c330210CqG);
                    appendParam("log_extra", latestRecommendFeedAdInfo.getLogExtra(), c330210CqG);
                }
            }
        };
        C335970CzY.LIZJ(baseMetricsEvent, null);
        baseMetricsEvent.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        baseMetricsEvent.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return baseMetricsEvent;
    }
}
