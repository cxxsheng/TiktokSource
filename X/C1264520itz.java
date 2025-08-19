package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.npth_repair.NpthRepair;
import com.bytedance.crash.npth_repair.monitor.SignalMonitor;
import com.bytedance.crash.npth_repair.nativeCrash.ArtDumpNativeStackFixer;
import com.bytedance.crash.npth_repair.nativeCrash.DvmSuspendTimeOpt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.0itz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264520itz {
    public static boolean LJI = false;
    public static boolean LJII = true;
    public static C1264510ity LJIIIIZZ;
    public static final C1264540iu1 LJIIIZ = new InterfaceC1264570iu4() { // from class: X.0iu1
        @Override // X.InterfaceC1264570iu4
        public final int LIZ(int i) {
            if (C1264520itz.LJI || (C1264520itz.LJII && (i & 1) != 0)) {
                return ArtDumpNativeStackFixer.LIZ();
            }
            return -1;
        }
    };
    public static final C1264560iu3 LJIIJ = new InterfaceC1264570iu4() { // from class: X.0iu3
        @Override // X.InterfaceC1264570iu4
        public final int LIZ(int i) {
            if ((i & 2) != 0) {
                return DvmSuspendTimeOpt.LIZ();
            }
            return -1;
        }
    };
    public static final C1264500itx LJIIJJI = new InterfaceC1264570iu4() { // from class: X.0itx
        @Override // X.InterfaceC1264570iu4
        public final int LIZ(int i) {
            if ((i & 4) != 0) {
                return SignalMonitor.LIZIZ().LIZLLL(C1264520itz.LJIIIIZZ.LIZLLL);
            }
            return -1;
        }
    };
    public boolean LIZ;
    public int LIZIZ = -1;
    public ArrayList<InterfaceC1264570iu4> LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;

    public final void LIZ() {
        int iLIZ;
        C1264510ity c1264510ity = LJIIIIZZ;
        this.LIZLLL = c1264510ity.LIZIZ;
        this.LJ = c1264510ity.LIZ;
        this.LJFF = c1264510ity.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(this.LIZLLL);
        sb.append(" debug: ");
        sb.append(this.LJFF);
        sb.append(" delayedTime: ");
        sb.append(this.LJ);
        StringBuilderCache.release(sb);
        if (this.LIZ) {
            if (this.LIZIZ != 0) {
                return;
            }
        } else {
            this.LIZ = true;
            boolean z = this.LJFF;
            Context contextLJ = C1264990iuk.LJ();
            if (contextLJ != null) {
                iLIZ = NpthRepair.LIZ(contextLJ, z);
            } else {
                iLIZ = -7;
            }
            this.LIZIZ = iLIZ;
            if (iLIZ != 0) {
                return;
            }
            ArrayList<InterfaceC1264570iu4> arrayList = new ArrayList<>();
            this.LIZJ = arrayList;
            arrayList.add(LJIIIZ);
            this.LIZJ.add(LJIIJ);
            this.LIZJ.add(LJIIJJI);
        }
        HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0iu0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i = 0;
                while (i < this.a.LIZJ.size()) {
                    try {
                        this.a.LIZJ.get(i).LIZ(this.a.LIZLLL);
                        i++;
                        if (i >= 3) {
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.rep6.RepairAdapter$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
            }
        }, this.LJ);
    }
}
