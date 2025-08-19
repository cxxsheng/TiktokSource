package X;

import com.bytedance.android.live.revlink.api.service.IDegradeTask;
import com.bytedance.android.live.revlink.api.service.ILinkDegradeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21044817Gx implements ILinkDegradeManager {
    public boolean LIZJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final ConcurrentHashMap<Integer, IDegradeTask> LJII;
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;

    public static boolean LJIIIZ() {
        int currentPerformanceLevel = ((InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class)).getCurrentPerformanceLevel();
        if (currentPerformanceLevel == 1 || currentPerformanceLevel == 2 || currentPerformanceLevel == 3 || currentPerformanceLevel == 4 || currentPerformanceLevel == 5) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.revlink.api.service.ILinkDegradeManager
    public final void LIZ() {
        IDegradeTask iDegradeTaskRemove = this.LJII.remove(1);
        if (iDegradeTaskRemove != null) {
            iDegradeTaskRemove.onClear();
        }
    }

    public C21044817Gx() {
        boolean z;
        C21000516zw c21000516zw = C21000516zw.LIZ;
        if (c21000516zw.LIZJ().getDegradeEnable() && c21000516zw.LIZJ().getBasedDegradeEnable()) {
            z = true;
        } else {
            z = false;
        }
        this.LJFF = z;
        this.LJI = C210256179n.LIZ(c21000516zw.LIZJ());
        this.LJII = new ConcurrentHashMap<>();
    }

    public final void LJIIL() {
        this.LIZJ = true;
        this.LIZ = -1L;
        this.LIZIZ = -1L;
        if (this.LIZLLL < 0) {
            this.LIZLLL = System.currentTimeMillis();
            this.LJ = -1L;
        }
        ConcurrentHashMap<Integer, IDegradeTask> concurrentHashMap = this.LJII;
        if (concurrentHashMap != null) {
            for (Map.Entry<Integer, IDegradeTask> entry : concurrentHashMap.entrySet()) {
                try {
                    IDegradeTask value = entry.getValue();
                    if (value != null) {
                        value.onDegrade();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.per1.lin11", "trideg", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trigger degrade error：type = ");
                    sb.append(entry.getKey().intValue());
                    sb.append("; message = ");
                    sb.append(e.getMessage());
                    C21223317um.LIZJ(4, "LinkDegradeManager", StringBuilderCache.release(sb), null);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.api.service.ILinkDegradeManager
    public final void LIZIZ(C20953316sK degradeTask) {
        Intrinsics.checkNotNullParameter(degradeTask, "degradeTask");
        this.LJII.put(1, degradeTask);
    }

    public final void LJI(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.LIZJ) {
            LJIIL();
            C210268179z.LJ(-1, null, 1, source);
        }
    }

    public static long LJIIJ(int i) {
        C17H5 residentConfig;
        C17H5 residentConfig2;
        C17H1 c17h1LIZJ = C21000516zw.LIZ.LIZJ();
        if (i != 1) {
            if (i == 2 && c17h1LIZJ != null && (residentConfig2 = c17h1LIZJ.getResidentConfig()) != null) {
                long recoverDur = residentConfig2.getRecoverDur();
                if (recoverDur > 0) {
                    return recoverDur;
                }
                return 30000L;
            }
            return 30000L;
        }
        if (c17h1LIZJ != null && (residentConfig = c17h1LIZJ.getResidentConfig()) != null) {
            long dur = residentConfig.getDur();
            if (dur > 0) {
                return dur;
            }
            return 30000L;
        }
        return 30000L;
    }

    public static boolean LJIIJJI(double d, boolean z) {
        float fpsThreshold;
        if (!z) {
            fpsThreshold = C21000516zw.LIZ.LIZJ().getUiFpsThreshold();
            if (Float.compare(fpsThreshold, 0) <= 0) {
                fpsThreshold = 50.0f;
            }
        } else {
            fpsThreshold = C21000516zw.LIZ.LIZJ().getFpsThreshold();
            if (Float.compare(fpsThreshold, 0) <= 0) {
                fpsThreshold = 10.0f;
            }
        }
        if (Double.compare(d, fpsThreshold) >= 0) {
            return false;
        }
        return true;
    }
}
