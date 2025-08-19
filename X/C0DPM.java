package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.Deprecated;

@Deprecated(message = "3D功能已下线, 请检查此埋点上报是否合理")
/* renamed from: X.0DPM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPM extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    public C0DPM() {
        super("3dmodel_click_product");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("author_id", str, c330210CqG);
        appendParam("product_id", this.b, c330210CqG);
        appendParam("enter_from", this.c, c330210CqG);
        appendParam("click_area", this.d, c330210CqG);
    }
}
