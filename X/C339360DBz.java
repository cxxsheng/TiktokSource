package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;

/* renamed from: X.0DBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339360DBz extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C339360DBz() {
        super("inflow_unused_monitor");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("type", this.a);
        appendParam(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, this.b);
        appendParam(UGCMonitor.EVENT_COMMENT, null);
        appendParam("extra_log", null);
        appendParam("request_id", this.c);
    }
}
