package X;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.RemoteException;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HSW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HSW implements InterfaceC1286960jUB {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public NetworkStatsManager LJIIIZ;
    public long LJII = -1;
    public volatile boolean LJIIIIZZ = true;
    public int LJIIJ = -1;

    @Override // X.InterfaceC1286960jUB
    public final long LIZIZ() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LJFF;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LIZJ() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LJI;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LIZLLL() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJ() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LJ;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJFF() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LJ + this.LIZLLL;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJI() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LIZLLL + this.LJFF;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJII() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LJI + this.LJFF;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJIIIIZZ() throws RemoteException, SecurityException {
        LJIIJJI();
        return this.LJ + this.LJI;
    }

    @Override // X.InterfaceC1286960jUB
    public final long getTotalBytes() {
        return LJIIIIZZ() + LJI();
    }

    @Override // X.InterfaceC1286960jUB
    public final void init() {
        if (AsyncEventManager.getInstance().inWorkThread()) {
            LJIIJ();
        } else {
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0HSY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIJ();
                }
            });
        }
    }

    public final void LJIIJ() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        this.LJII = SystemClock.elapsedRealtime();
        this.LIZIZ = LJIIIZ(1);
        this.LIZJ = LJIIIZ(0);
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initTrafficData: mTotalWifiBytes:");
            sb.append(this.LIZIZ);
            sb.append(" mTotalMobileBytes:");
            sb.append(this.LIZJ);
            C1284320jPv.LIZ("NewTrafficStatisticsImp", StringBuilderCache.release(sb));
        }
    }

    public final void LJIIJJI() throws RemoteException, SecurityException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.LJII;
        if (jElapsedRealtime - j >= 1000 && j != -1) {
            long jLJIIIZ = LJIIIZ(1);
            long jLJIIIZ2 = LJIIIZ(0);
            long j2 = jLJIIIZ2 - this.LIZJ;
            this.LIZJ = jLJIIIZ2;
            long j3 = jLJIIIZ - this.LIZIZ;
            this.LIZIZ = jLJIIIZ;
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mTotalMobileBytes:");
                sb.append(this.LIZJ);
                sb.append(" mTotalMobileBytes:");
                sb.append(this.LIZJ);
                C1284320jPv.LIZ("NewTrafficStatisticsImp", StringBuilderCache.release(sb));
            }
            if (this.LJIIIIZZ) {
                this.LJI += j2;
                this.LJFF += j3;
            } else {
                this.LJ += j2;
                this.LIZLLL += j3;
            }
            if (ApmContext.isDebugMode()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("periodWifiBytes:");
                sb2.append(j3);
                sb2.append(" periodMobileBytes:");
                sb2.append(j2);
                sb2.append(" mMobileBackBytes:");
                sb2.append(this.LJ);
                sb2.append(" mWifiBackBytes:");
                sb2.append(this.LIZLLL);
                C1284320jPv.LIZ("NewTrafficStatisticsImp", StringBuilderCache.release(sb2));
            }
            this.LJII = jElapsedRealtime;
        }
    }

    @Override // X.InterfaceC1286960jUB
    public final void LIZ(final boolean z) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0HSX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws RemoteException, SecurityException {
                this.b.LJIIJJI();
                this.b.LJIIIIZZ = !z;
            }
        });
    }

    public final long LJIIIZ(int i) throws RemoteException, SecurityException {
        NetworkStats networkStatsQuerySummary;
        if (!ApmContext.isTrafficQuerySummaryEnabled()) {
            if (ApmContext.isDebugMode()) {
                C1284320jPv.LIZLLL("APM-Traffic-Detail", "querySummary is disabled. returning -1");
            }
            return -1L;
        }
        Context context = ApmContext.getContext();
        if (this.LJIIIZ == null) {
            this.LJIIIZ = (NetworkStatsManager) context.getApplicationContext().getSystemService("netstats");
        }
        if (this.LJIIIZ == null) {
            return -1L;
        }
        NetworkStats.Bucket bucket = new NetworkStats.Bucket();
        try {
            networkStatsQuerySummary = this.LJIIIZ.querySummary(i, null, 0L, 4611686018427387903L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.stat.NewTrafficStatisticsImpl", "getPeriodNetBytesFromNetworkStatsManager", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            networkStatsQuerySummary = null;
        }
        long rxBytes = 0;
        long txBytes = 0;
        if (networkStatsQuerySummary != null) {
            while (networkStatsQuerySummary.hasNextBucket()) {
                networkStatsQuerySummary.getNextBucket(bucket);
                int uid = bucket.getUid();
                if (this.LJIIJ == -1) {
                    try {
                        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getApplicationContext().getPackageManager(), context.getApplicationContext().getPackageName(), 128);
                        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                            this.LJIIJ = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.uid;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.apm.per1.tra6.stat.NewTrafficStatisticsImpl", "getAppUid", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                if (this.LJIIJ == uid) {
                    rxBytes += bucket.getRxBytes();
                    txBytes += bucket.getTxBytes();
                }
            }
            networkStatsQuerySummary.close();
        }
        return rxBytes + txBytes;
    }
}
