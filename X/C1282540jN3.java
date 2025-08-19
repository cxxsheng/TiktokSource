package X;

import android.text.TextUtils;
import com.bytedance.apm6.perf.base.model.ThreadStatInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0jN3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282540jN3 {
    public static void LIZ(int i, Map<Integer, C1282530jN2> map) {
        for (File file : new File("/proc/" + i + "/task/").listFiles()) {
            try {
                int i2 = Integer.parseInt(file.getName());
                ThreadStatInfo threadStatInfoDumpThreadStatInfo = PerfMonitorManager.getInstance().dumpThreadStatInfo(i, i2);
                if (i2 != 0 && threadStatInfoDumpThreadStatInfo != null && !TextUtils.isEmpty(threadStatInfoDumpThreadStatInfo.threadName) && threadStatInfoDumpThreadStatInfo.threadCpuTime != 0) {
                    C1282530jN2 c1282530jN2 = new C1282530jN2();
                    c1282530jN2.LIZ = i2;
                    c1282530jN2.LIZIZ = threadStatInfoDumpThreadStatInfo.threadName;
                    c1282530jN2.LIZJ = threadStatInfoDumpThreadStatInfo.threadCpuTime;
                    ((HashMap) map).put(Integer.valueOf(i2), c1282530jN2);
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", "getThreadInfo", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
    }
}
