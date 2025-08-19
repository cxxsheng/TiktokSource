package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC340810DHo extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public Map<String, String> f;
    public String g;
    public String h;
    public Map<String, String> i;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("page_name", "product_flow_page", c330210CqG);
        appendParam("product_id", this.a, c330210CqG);
        appendParam("author_id", this.c, c330210CqG);
        appendParam("group_id", this.b, c330210CqG);
        appendParam("enter_from", this.e, c330210CqG);
        appendParam("module_label", this.d, c330210CqG);
        appendParam("price_info", this.g, c330210CqG);
        appendParam("image_url", this.h, c330210CqG);
        Map<String, String> map = this.f;
        if (map != null) {
            appendParam(map);
        }
        Map<String, String> map2 = this.i;
        if (map2 != null) {
            appendParam(map2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC340810DHo(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
