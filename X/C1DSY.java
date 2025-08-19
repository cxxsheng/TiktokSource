package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.EnablePIEMUseALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSY, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DSY {
    public static void LIZ(String str) {
        if (((Boolean) EnablePIEMUseALog.LIZ.getValue()).booleanValue()) {
            C0RK8 c0rk8 = C0RK8.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IPMDetail ");
            sb.append(str);
            C1G59.LJIILIIL(c0rk8, StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(String str) {
        if (((Boolean) EnablePIEMUseALog.LIZ.getValue()).booleanValue()) {
            C0RK8 c0rk8 = C0RK8.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IPMDetail ");
            sb.append(str);
            C1G59.LJI(c0rk8, StringBuilderCache.release(sb));
        }
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportError_IPMDetail_");
        sb.append(msg);
        String strRelease = StringBuilderCache.release(sb);
        C1G59.LJI(C0RK8.LIZIZ, strRelease);
        Throwable th = new Throwable(strRelease);
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, strRelease);
    }
}
