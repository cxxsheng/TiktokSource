package X;

import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.14mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20405714mC implements ITaskRunnable {
    public final /* synthetic */ IMPerfMonitor a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ String e;

    public /* synthetic */ C20405714mC(IMPerfMonitor iMPerfMonitor, String str, long j, long j2, String str2) {
        this.a = iMPerfMonitor;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = str2;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        IMPerfMonitor iMPerfMonitor = this.a;
        String str = this.b;
        long j = this.c;
        long j2 = this.d;
        String str2 = this.e;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
        teaEventMonitorBuilder.LIZ = "sdk_observer_time";
        teaEventMonitorBuilder.LIZ(str, "biz_tag");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j - j2), "cost_time");
        teaEventMonitorBuilder.LIZ(str2, MiPushCommandMessage.KEY_REASON);
        teaEventMonitorBuilder.LJ(0.3f);
        return null;
    }
}
