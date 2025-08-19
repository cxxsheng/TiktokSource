package X;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.os.Process;
import android.os.RemoteException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.experiencemap.config.impl.TrafficConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HSZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HSZ extends AbstractC1261460ip3<C445450HSa, TrafficConfig> {
    public static final C0HSZ LIZLLL = new C0HSZ();

    @Override // X.AbstractC1261460ip3
    public final List<String> LIZLLL() {
        return Arrays.asList("TimedOccasion");
    }

    @Override // X.InterfaceC1094870eUM
    public final List<Long> getIdList() {
        return Arrays.asList(Long.valueOf(C1282220jMX.LJIIJ));
    }

    @Override // X.AbstractC1261460ip3
    public final C1261580ipF LIZ(AbstractC1261590ipG abstractC1261590ipG) {
        return new C1261580ipF(C1282220jMX.LJIIJ, abstractC1261590ipG.LIZ, abstractC1261590ipG, (Map<String, String>) null);
    }

    @Override // X.AbstractC1261460ip3
    public final AbstractC1261590ipG LJ(long j) throws RemoteException, SecurityException {
        long j2;
        long j3;
        Context contextLIZ = C1260390inK.LIZ();
        C445450HSa c445450HSa = new C445450HSa();
        c445450HSa.LIZ = j;
        int iMyUid = Process.myUid();
        try {
            NetworkStats.Bucket bucket = new NetworkStats.Bucket();
            NetworkStats networkStatsQuerySummary = ((NetworkStatsManager) contextLIZ.getSystemService("netstats")).querySummary(0, null, 0L, System.currentTimeMillis());
            long rxBytes = 0;
            long txBytes = 0;
            do {
                networkStatsQuerySummary.getNextBucket(bucket);
                if (iMyUid == bucket.getUid()) {
                    rxBytes += bucket.getRxBytes();
                    txBytes += bucket.getTxBytes();
                }
            } while (networkStatsQuerySummary.hasNextBucket());
            j2 = (rxBytes + txBytes) / 1024;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.ut.TrafficUtils", "getMobileSummaryForUid", "java/lang/Exception", ProfileManager.VERSION);
            j2 = 0;
        }
        c445450HSa.LIZIZ = j2;
        int iMyUid2 = Process.myUid();
        try {
            NetworkStats.Bucket bucket2 = new NetworkStats.Bucket();
            NetworkStats networkStatsQuerySummary2 = ((NetworkStatsManager) contextLIZ.getSystemService("netstats")).querySummary(1, null, 0L, System.currentTimeMillis());
            long rxBytes2 = 0;
            long txBytes2 = 0;
            do {
                networkStatsQuerySummary2.getNextBucket(bucket2);
                if (iMyUid2 == bucket2.getUid()) {
                    rxBytes2 += bucket2.getRxBytes();
                    txBytes2 += bucket2.getTxBytes();
                }
            } while (networkStatsQuerySummary2.hasNextBucket());
            j3 = (rxBytes2 + txBytes2) / 1024;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ja.exp9.ut.TrafficUtils", "getWifiSummaryForUid", "java/lang/Exception", ProfileManager.VERSION);
            j3 = 0;
        }
        c445450HSa.LIZJ = j3;
        return c445450HSa;
    }
}
