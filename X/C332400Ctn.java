package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONObject;

/* renamed from: X.0Ctn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332400Ctn extends BaseMetricsEvent {
    public final JSONObject a;
    public final JSONObject b;
    public final List<String> c;
    public Integer d;
    public String e;
    public String f;

    public C332400Ctn() {
        super("commerce_api_feedback");
        this.a = new JSONObject();
        this.b = new JSONObject();
        this.c = new ArrayList();
    }

    public final void LIZ() {
        this.a.put("lost_keys", CollectionsKt___CollectionsKt.joinToString$default(this.c, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        MonitorUtils.monitorEvent("goods_api_feedback", this.a, this.b, null);
        post(null, null);
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.d);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("status_code", strValueOf, c330210CqG);
        appendParam("http_status_code", "null", c330210CqG);
        appendParam("type", this.f, c330210CqG);
        appendParam("api_path", this.e, c330210CqG);
        appendParam("lost_keys", CollectionsKt___CollectionsKt.joinToString$default(this.c, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), c330210CqG);
    }
}
