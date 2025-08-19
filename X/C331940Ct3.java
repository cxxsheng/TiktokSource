package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ct3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331940Ct3 extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public C331940Ct3() {
        super("livesdk_live_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("enter_from_merge", str, c330210CqG);
        appendParam("enter_method", this.b, c330210CqG);
        appendParam("action_type", this.c, c330210CqG);
        appendParam("video_id", this.d, c330210CqG);
        appendParam("room_id", null, c330210CqG);
        appendParam("anchor_id", null, c330210CqG);
        appendParam("follow_status", null, c330210CqG);
        appendParam("click_order", null, c330210CqG);
        appendParam("product_id", null, c330210CqG);
        appendParam("commodity_id", null, c330210CqG);
        appendParam("commodity_type", null, c330210CqG);
        appendParam("request_id", null, c330210CqG);
        appendParam("_param_live_platform", "live", c330210CqG);
        appendParam("action_type", "click", c330210CqG);
        appendParam("is_other_channel", null, c330210CqG);
        appendParam("creative_id", null, c330210CqG);
        appendParam("log_extra", null, c330210CqG);
        appendParam("outflow_order", null, c330210CqG);
        appendParam("btm_id", this.e, c330210CqG);
    }

    public final void LIZ(String str) {
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            String strOptString = jSONObject.optString(next);
            InterfaceC330220CqH.LIZ.getClass();
            appendParam(next, strOptString, C330200CqF.LIZIZ);
        }
    }
}
