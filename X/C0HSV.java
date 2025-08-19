package X;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.os.RemoteException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;

/* renamed from: X.0HSV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HSV {
    public static long LIZ(int i) throws RemoteException, SecurityException {
        try {
            NetworkStats.Bucket bucket = new NetworkStats.Bucket();
            NetworkStats networkStatsQuerySummary = ((NetworkStatsManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("netstats")).querySummary(0, null, 0L, System.currentTimeMillis());
            long rxBytes = 0;
            long txBytes = 0;
            do {
                networkStatsQuerySummary.getNextBucket(bucket);
                if (i == bucket.getUid()) {
                    rxBytes += bucket.getRxBytes();
                    txBytes += bucket.getTxBytes();
                }
            } while (networkStatsQuerySummary.hasNextBucket());
            return (rxBytes + txBytes) / Config.DEFAULT_MAX_FILE_LENGTH;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tra24", "gfsum2mobfouid", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static long LIZIZ(int i) throws RemoteException, SecurityException {
        try {
            NetworkStats.Bucket bucket = new NetworkStats.Bucket();
            NetworkStats networkStatsQuerySummary = ((NetworkStatsManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("netstats")).querySummary(1, null, 0L, System.currentTimeMillis());
            long rxBytes = 0;
            long txBytes = 0;
            do {
                networkStatsQuerySummary.getNextBucket(bucket);
                if (i == bucket.getUid()) {
                    rxBytes += bucket.getRxBytes();
                    txBytes += bucket.getTxBytes();
                }
            } while (networkStatsQuerySummary.hasNextBucket());
            return (rxBytes + txBytes) / Config.DEFAULT_MAX_FILE_LENGTH;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tra24", "gfsum2wiffouid", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }
}
