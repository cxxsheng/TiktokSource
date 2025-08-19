package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0N1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591490N1s {
    public final InterfaceC591520N1v LIZ;
    public final C591470N1q LIZIZ;
    public final C591500N1t LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public boolean LJFF;

    public final void LIZ() {
        String strOptString;
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("enter_from", this.LIZJ.LIZJ);
        jSONObject.put("page_name", this.LIZJ.LIZIZ);
        jSONObject.put("is_open", this.LIZLLL);
        jSONObject.put("is_reopen", false);
        jSONObject.put("is_special_reopen", false);
        jSONObject.put("is_visible", this.LIZ.w2());
        jSONObject.put("component", C591470N1q.LJ("component", this.LIZIZ.LIZIZ));
        jSONObject.put("plan_id", C591470N1q.LIZIZ("plan_id", this.LIZIZ.LIZIZ));
        JSONObject jSONObjectOptJSONObject = this.LIZIZ.LIZIZ.optJSONObject("track_extra");
        String str = "";
        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("interest", "")) != null) {
            str = strOptString;
        }
        jSONObject.put("interest", str);
        jSONObject.put("duration", System.currentTimeMillis() - this.LIZJ.LJ);
        jSONObject.put("api_key", "marketing_resource_get");
        jSONObject.put("break_reason", this.LJ);
        jSONObject.put("card_source", "native");
        jSONObject.put("is_first_screen_finished", this.LIZ.LIZ());
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_popup_result_stat", jSONObject, "com.bytedance.android.shopping.mall.dialog.MallPopupResultStat", "com.bytedance.android.shopping.mall.dialog.MallPopupResultStat", "report", "()V", "0");
    }

    public C591490N1s(C591470N1q apiDataHelper, C583160MnH mallAbility, C591500N1t queryMapHelper) {
        Intrinsics.checkNotNullParameter(mallAbility, "mallAbility");
        Intrinsics.checkNotNullParameter(apiDataHelper, "apiDataHelper");
        Intrinsics.checkNotNullParameter(queryMapHelper, "queryMapHelper");
        this.LIZ = mallAbility;
        this.LIZIZ = apiDataHelper;
        this.LIZJ = queryMapHelper;
        this.LJ = "";
    }
}
