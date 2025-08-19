package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387791ISo extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("words_source", this.a);
        appendParam("words_content", this.b);
        appendParam("enter_from", this.c);
        appendParam("enter_from_second", this.d);
        appendParam("enter_group_id", this.e);
        appendParam("impr_id", this.f);
        appendParam("from_gid", this.g);
        appendParam(MiPushCommandMessage.KEY_REASON, this.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2387791ISo(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
