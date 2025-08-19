package X;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286820jTx {
    public InterfaceC1286960jUB LIZ;
    public String LIZIZ;

    public C1286820jTx() {
        LIZIZ();
    }

    public final long LIZ() {
        return this.LIZ.getTotalBytes();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void LIZIZ() {
        String str;
        if (!ApmContext.isTrafficMetricEnabled()) {
            str = "dummy";
        } else if (Build.VERSION.SDK_INT < 28) {
            str = "old";
        } else if (ApmContext.isTrafficSocketEnabled() && C464340I2r.LIZ(256)) {
            str = "socket";
        } else {
            str = "new";
        }
        if (!TextUtils.equals(str, this.LIZIZ)) {
            this.LIZIZ = str;
            switch (str.hashCode()) {
                case -897048717:
                    if (str.equals("socket")) {
                        this.LIZ = new C1286850jU0();
                        break;
                    }
                    break;
                case 108960:
                    if (str.equals("new")) {
                        this.LIZ = new C0HSW();
                        break;
                    }
                    break;
                case 110119:
                    if (str.equals("old")) {
                        this.LIZ = new InterfaceC1286960jUB() { // from class: X.0H8p
                            public File LIZ;
                            public final List<String> LIZIZ = new CopyOnWriteArrayList();
                            public long LIZJ = -1;

                            @Override // X.InterfaceC1286960jUB
                            public final void LIZ(boolean z) {
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJFF() {
                                return LJ() + LIZLLL();
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJI() {
                                return LIZLLL() + LIZIZ();
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJII() {
                                return LIZJ() + LIZIZ();
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJIIIIZZ() {
                                return LJ() + LIZJ();
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long getTotalBytes() {
                                return LJIIIIZZ() + LJI();
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final void init() {
                                this.LIZ = new File("/proc/net/xt_qtaguid/stats");
                            }

                            public final void LJIIIZ() {
                                BufferedReader bufferedReader;
                                if (this.LIZ == null || System.currentTimeMillis() - this.LIZJ < 1000) {
                                    return;
                                }
                                this.LIZJ = System.currentTimeMillis();
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(this.LIZ), "utf-8"));
                                    int i = 1;
                                    while (true) {
                                        try {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            if (i >= 0) {
                                                arrayList.add(line);
                                            }
                                            i++;
                                        } catch (Throwable th) {
                                            th = th;
                                            try {
                                                CatcherTrace.reportThrowable(th, "c.b.apm.per1.tra6.stat.OldTrafficStatisticsImpl", "reafil4li", "java/lang/Throwable", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            } finally {
                                                C0HPT.LIZ(bufferedReader);
                                            }
                                        }
                                    }
                                    ((CopyOnWriteArrayList) this.LIZIZ).clear();
                                    ((CopyOnWriteArrayList) this.LIZIZ).addAll(arrayList);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader = null;
                                }
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LIZIZ() throws NumberFormatException {
                                int iMyUid = Process.myUid();
                                LJIIIZ();
                                if (ListUtils.isEmpty(this.LIZIZ)) {
                                    return -1L;
                                }
                                Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                                long j = 0;
                                long j2 = 0;
                                while (it.hasNext()) {
                                    String[] strArrSplit = ((String) it.next()).split(" ");
                                    try {
                                        if (!TextUtils.equals(strArrSplit[3], "uid_tag_int") && iMyUid == Integer.parseInt(strArrSplit[3])) {
                                            long j3 = Long.parseLong(strArrSplit[5]);
                                            long j4 = Long.parseLong(strArrSplit[7]);
                                            if (Long.valueOf(strArrSplit[4]).longValue() == 1 && strArrSplit[1].startsWith("wlan")) {
                                                j2 += j4;
                                                j += j3;
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.stat.OldTrafficStatisticsImpl", "getWifiFrontBytes", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                return j + j2;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LIZJ() throws NumberFormatException {
                                int iMyUid = Process.myUid();
                                LJIIIZ();
                                if (ListUtils.isEmpty(this.LIZIZ)) {
                                    return -1L;
                                }
                                Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                                long j = 0;
                                long j2 = 0;
                                while (it.hasNext()) {
                                    String[] strArrSplit = ((String) it.next()).split(" ");
                                    try {
                                        if (!TextUtils.equals(strArrSplit[3], "uid_tag_int") && iMyUid == Integer.parseInt(strArrSplit[3])) {
                                            long j3 = Long.parseLong(strArrSplit[5]);
                                            long j4 = Long.parseLong(strArrSplit[7]);
                                            if (Long.valueOf(strArrSplit[4]).longValue() == 1 && strArrSplit[1].startsWith("rmnet_data")) {
                                                j2 += j4;
                                                j += j3;
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.stat.OldTrafficStatisticsImpl", "getMobileFrontBytes", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                return j + j2;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LIZLLL() throws NumberFormatException {
                                int iMyUid = Process.myUid();
                                LJIIIZ();
                                if (ListUtils.isEmpty(this.LIZIZ)) {
                                    return -1L;
                                }
                                Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                                long j = 0;
                                long j2 = 0;
                                while (it.hasNext()) {
                                    String[] strArrSplit = ((String) it.next()).split(" ");
                                    try {
                                        if (!TextUtils.equals(strArrSplit[3], "uid_tag_int") && iMyUid == Integer.parseInt(strArrSplit[3])) {
                                            long j3 = Long.parseLong(strArrSplit[5]);
                                            long j4 = Long.parseLong(strArrSplit[7]);
                                            if (Long.valueOf(strArrSplit[4]).longValue() == 0 && strArrSplit[1].startsWith("wlan")) {
                                                j2 += j4;
                                                j += j3;
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.stat.OldTrafficStatisticsImpl", "getWifiBackBytes", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                return j + j2;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJ() throws NumberFormatException {
                                int iMyUid = Process.myUid();
                                LJIIIZ();
                                if (ListUtils.isEmpty(this.LIZIZ)) {
                                    return -1L;
                                }
                                Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
                                long j = 0;
                                long j2 = 0;
                                while (it.hasNext()) {
                                    String[] strArrSplit = ((String) it.next()).split(" ");
                                    try {
                                        if (!TextUtils.equals(strArrSplit[3], "uid_tag_int") && iMyUid == Integer.parseInt(strArrSplit[3])) {
                                            long j3 = Long.parseLong(strArrSplit[5]);
                                            long j4 = Long.parseLong(strArrSplit[7]);
                                            if (Long.valueOf(strArrSplit[4]).longValue() == 0 && strArrSplit[1].startsWith("rmnet_data")) {
                                                j2 += j4;
                                                j += j3;
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.stat.OldTrafficStatisticsImpl", "getMobileBackBytes", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                return j + j2;
                            }
                        };
                        break;
                    }
                    break;
                case 95945896:
                    if (str.equals("dummy")) {
                        this.LIZ = new InterfaceC1286960jUB() { // from class: X.0jUQ
                            @Override // X.InterfaceC1286960jUB
                            public final void LIZ(boolean z) {
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LIZIZ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LIZJ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LIZLLL() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJFF() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJI() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJII() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long LJIIIIZZ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final long getTotalBytes() {
                                return -1L;
                            }

                            @Override // X.InterfaceC1286960jUB
                            public final void init() {
                            }
                        };
                        break;
                    }
                    break;
            }
            this.LIZ.init();
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TrafficStatsImpl: ");
                sb.append(this.LIZ.getClass().getName());
                Logger.i("APM-Traffic-Detail", StringBuilderCache.release(sb));
            }
        }
    }
}
