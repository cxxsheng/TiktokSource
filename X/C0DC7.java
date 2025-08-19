package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DC7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DC7 {
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final C0DC8 LIZIZ = new IECJsEventSubscriber() { // from class: X.0DC8
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) throws JSONException {
            Intrinsics.checkNotNullParameter(params, "params");
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("tag_showed_product_info");
            Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
            List<Object> listLIZLLL = StringExtensionsKt.LIZLLL(jSONArrayOptJSONArray);
            Intrinsics.checkNotNull(listLIZLLL, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            EventBusWrapper.post(new C0DC9(listLIZLLL));
        }
    };

    public static String LIZ() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(next);
            if (i < LIZ.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZIZ(Context context, String schema, String str, List list, List list2, AnchorV3Param anchorV3Param) throws JSONException {
        String authorId;
        Integer followStatus;
        String videoId;
        String sourcePage;
        AnchorV3PromotionRequestParam requestParam;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (PluginHelper.getActivity(context) == null) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "product_flow_page");
        jSONObject.put("first_tag_id", str);
        jSONObject.put("filter_product_list", new JSONArray((Collection) list));
        ArrayList arrayList = new ArrayList();
        String eComEntranceFrom = null;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((TopicItemInfo) next).getId(), str)) {
                    if (next != null) {
                        arrayList.add(next);
                    }
                }
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                TopicItemInfo topicItemInfo = (TopicItemInfo) it2.next();
                if (!Intrinsics.areEqual(topicItemInfo.getId(), str)) {
                    arrayList.add(topicItemInfo);
                }
            }
        }
        jSONObject.put("tag_info_list", new JSONArray(GsonUtil.toJson(arrayList)));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        if (anchorV3Param != null) {
            authorId = anchorV3Param.getAuthorId();
        } else {
            authorId = null;
        }
        jSONObject2.put("author_id", authorId);
        if (anchorV3Param != null) {
            followStatus = anchorV3Param.getFollowStatus();
        } else {
            followStatus = null;
        }
        jSONObject2.put("follow_status", followStatus);
        if (anchorV3Param != null) {
            videoId = anchorV3Param.getVideoId();
        } else {
            videoId = null;
        }
        jSONObject2.put("group_id", videoId);
        if (anchorV3Param != null && (requestParam = anchorV3Param.getRequestParam()) != null) {
            sourcePage = requestParam.getSourcePage();
        } else {
            sourcePage = null;
        }
        jSONObject2.put("previous_page", sourcePage);
        if (anchorV3Param != null) {
            eComEntranceFrom = anchorV3Param.getEComEntranceFrom();
        }
        jSONObject2.put("ecom_entrance_form", eComEntranceFrom);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        jSONObject.put("log_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("ecom_product_feed_data", jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        builderBuildUpon.appendQueryParameter("mega_object", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        if (context != null) {
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ECLiveHybridUtil.LIZLLL(context, string, null, false, false);
        }
    }
}
