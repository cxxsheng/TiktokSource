package X;

import com.bytedance.android.ec.core.opt.monitor.ReportDuration;
import com.bytedance.android.ec.monitor.duration.DurationMonitorManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5M, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E5M implements C0E5P {
    public static final C0E5M LIZ = new C0E5M();

    @Override // X.C0E5P
    public final void LIZIZ(ReportDuration reportDuration) {
        Intrinsics.checkNotNullParameter(reportDuration, "reportDuration");
        DurationMonitorManager.LIZJ.getValue().LIZIZ(reportDuration);
    }

    @Override // X.C0E5P
    public final String create(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        return DurationMonitorManager.LIZJ.getValue().create(business);
    }

    @Override // X.C0E5P
    public final InterfaceC338530D8u get(String monitorKey) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        return DurationMonitorManager.LIZJ.getValue().get(monitorKey);
    }
}
