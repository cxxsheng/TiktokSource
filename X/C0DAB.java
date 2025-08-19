package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAB extends BaseMetricsEvent {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("location", this.a);
        appendParam("business", this.b);
        appendParam("in_schema", this.c);
        appendParam("out_schema", this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DAB(String location, String business, String str, String str2) {
        super("schema_report");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(business, "business");
        this.a = location;
        this.b = business;
        this.c = str;
        this.d = str2;
    }
}
