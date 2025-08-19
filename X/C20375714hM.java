package X;

import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.proto.ExtData;
import com.bytedance.im.core.report.IMPerfMonitor;
import java.util.List;

/* renamed from: X.14hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20375714hM implements ITaskRunnable {
    public final /* synthetic */ IMPerfMonitor a;
    public final /* synthetic */ List b;
    public final /* synthetic */ String c = "setting";
    public final /* synthetic */ String d;

    public /* synthetic */ C20375714hM(IMPerfMonitor iMPerfMonitor, List list, String str) {
        this.a = iMPerfMonitor;
        this.b = list;
        this.d = str;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        IMPerfMonitor iMPerfMonitor = this.a;
        List<ExtData> list = this.b;
        String str = this.c;
        String str2 = this.d;
        iMPerfMonitor.getClass();
        if (list != null && !list.isEmpty()) {
            for (ExtData extData : list) {
                long jCurrentTimeMillis = System.currentTimeMillis() - extData.version.longValue();
                if (extData.version.longValue() >= iMPerfMonitor.getOptions().appStartTime && jCurrentTimeMillis > 0 && jCurrentTimeMillis < 30000) {
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_ext_update_cost";
                    teaEventMonitorBuilder.LIZ(extData.key, "key");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(jCurrentTimeMillis), "cost");
                    teaEventMonitorBuilder.LIZ(extData.version, "version");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(System.currentTimeMillis()), "current_time");
                    teaEventMonitorBuilder.LIZ(str, "type");
                    teaEventMonitorBuilder.LIZ(str2, "conv_id");
                    teaEventMonitorBuilder.LJ(1.0E-5f);
                }
            }
            return null;
        }
        return null;
    }
}
