package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D4P, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4P extends BaseMetricsEvent {
    public String a;
    public String b;

    public C0D4P() {
        super("ec_goods_detail_page_exception");
        this.a = "";
        this.b = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        appendParam("message", str);
        String str3 = this.b;
        if (str3 != null) {
            str2 = str3;
        }
        appendParam("extra_message", str2);
    }
}
