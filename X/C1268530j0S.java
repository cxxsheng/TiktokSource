package X;

import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.legoImp.task.block.BlockReportFlags;
import com.ss.android.ugc.aweme.power.monitor.PowerMonitorService;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0j0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268530j0S {
    public static C1268540j0T LIZ() {
        C20156813n9 c20156813n9LIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1268540j0T c1268540j0T = new C1268540j0T();
        if (BlockReportFlags.LIZ(1)) {
            c1268540j0T.LIZJ = TTNetInit.getEffectiveConnectionType();
        }
        if (BlockReportFlags.LIZ(2) && (c20156813n9LIZIZ = PowerMonitorService.LIZJ().LIZIZ()) != null) {
            c1268540j0T.LIZLLL = c20156813n9LIZIZ.LJII;
            c1268540j0T.LJ = c20156813n9LIZIZ.LJFF;
            c1268540j0T.LJFF = c20156813n9LIZIZ.LIZLLL;
            c1268540j0T.LJI = c20156813n9LIZIZ.LJ ? 1 : 0;
            c1268540j0T.LJIIIIZZ = Process.getThreadPriority(Process.myPid());
        }
        if (BlockReportFlags.LIZ(4)) {
            String runtimeStat = Debug.getRuntimeStat("art.gc.blocking-gc-count-rate-histogram");
            int i = 0;
            if (!TextUtils.isEmpty(runtimeStat)) {
                int i2 = 0;
                for (String str : runtimeStat.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit.length == 2) {
                        try {
                            i2 += Integer.parseInt(strArrSplit[0]) * Integer.parseInt(strArrSplit[1]);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.blo.BlockUtils", "readGCRateHistogram", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        }
                    }
                }
                i = i2;
            }
            c1268540j0T.LJII = i;
        }
        if (BlockReportFlags.LIZ(8)) {
            c1268540j0T.LIZ = Runtime.getRuntime().maxMemory() / 1024;
        }
        if (BlockReportFlags.LIZ(16)) {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            c1268540j0T.LIZIZ = Long.parseLong(memoryInfo.getMemoryStats().get("summary.native-heap")) / 1024;
        }
        c1268540j0T.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        return c1268540j0T;
    }
}
