package X;

import android.text.TextUtils;
import com.bytedance.common.push.BaseJson;
import com.bytedance.user.engagement.hw.search.donate.model.DonationType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463490Hzk extends BaseJson implements InterfaceC463500Hzl {
    public static final C463490Hzk a = new C463490Hzk();

    @Override // X.InterfaceC463500Hzl
    public void onRequestHwSearchDonationEvent(boolean z, String resultMsg, String requestSource, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "result", z);
        add(jSONObject, "msg", resultMsg);
        add(jSONObject, "request_source", requestSource);
        if (!TextUtils.isEmpty(str)) {
            add(jSONObject, "extra_str", str);
        }
        C463110Hz8.LIZJ().LIZ("user_engagement_hw_search_request_result", jSONObject);
    }

    @Override // X.InterfaceC463500Hzl
    public void onClickEvent(String itemId, String itemSource, boolean z, String schema, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemSource, "itemSource");
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject2 = new JSONObject();
        add(jSONObject2, "id", itemId);
        add(jSONObject2, "item_source", itemSource);
        add(jSONObject2, "schema", schema);
        add(jSONObject2, "install_from_search", z);
        if (jSONObject != null) {
            add(jSONObject2, jSONObject);
        }
        C463110Hz8.LIZJ().LIZ("user_engagement_hw_search_item_click", jSONObject2);
    }

    public final void LJJ(int i, String msg, DonationType donationType, List<String> idList, String extra, String donationSource) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(donationType, "donationType");
        Intrinsics.checkNotNullParameter(idList, "idList");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(donationSource, "donationSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i);
        add(jSONObject, "msg", msg);
        add(jSONObject, "donation_type", donationType.name());
        add(jSONObject, "extra_str", extra);
        add(jSONObject, "request_source", donationSource);
        add(jSONObject, "id_list", CollectionsKt___CollectionsKt.joinToString$default(idList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null));
        C463110Hz8.LIZJ().LIZ("user_engagement_hw_search_donate_result", jSONObject);
    }
}
