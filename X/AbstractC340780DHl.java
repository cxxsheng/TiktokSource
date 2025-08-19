package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC340780DHl extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Map<String, String> f1499m;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("page_name", "product_flow_page", c330210CqG);
        appendParam("location", this.l, c330210CqG);
        appendParam("sim_product_id", this.a, c330210CqG);
        appendParam("product_id_group", this.b, c330210CqG);
        appendParam("author_id", this.c, c330210CqG);
        appendParam("ecom_entrance_form", this.d, c330210CqG);
        appendParam("source_page", this.e, c330210CqG);
        appendParam("previous_page", this.f, c330210CqG);
        appendParam("group_id", this.g, c330210CqG);
        appendParam("request_id", this.h, c330210CqG);
        appendParam("enter_from", this.i, c330210CqG);
        appendParam("module_label", this.j, c330210CqG);
        appendParam("chnid", this.k, c330210CqG);
        Map<String, String> map = this.f1499m;
        if (map != null) {
            appendParam(map);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC340780DHl(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
