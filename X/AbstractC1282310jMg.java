package X;

import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1282310jMg extends AbstractC1282450jMu {
    public C1282330jMi LIZIZ;
    public final C1282300jMf LIZJ;
    public boolean LIZLLL;

    public abstract long LJ();

    public abstract boolean LJFF(boolean z);

    public abstract boolean LJI();

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZJ() {
        super.LIZJ();
        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LIZJ(this.LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jMf] */
    public AbstractC1282310jMg(C1282520jN1 c1282520jN1) {
        super(c1282520jN1);
        final long jLJ = LJ();
        final long jLJ2 = LJ();
        this.LIZJ = new AbstractRunnableC1267520iyp(jLJ, jLJ2) { // from class: X.0jMf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zLIZ;
                C1281980jM9 c1281980jM9LJII;
                AbstractC1282310jMg abstractC1282310jMg = this.a;
                abstractC1282310jMg.getClass();
                String cpuSceneString = ApmCpuManager.getInstance().getCpuSceneString();
                boolean z = !cpuSceneString.equals(C1282320jMh.LIZ);
                C1282320jMh.LIZ = cpuSceneString;
                if (z) {
                    if (abstractC1282310jMg.LJI()) {
                        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LIZJ(abstractC1282310jMg.LIZJ);
                        return;
                    }
                    return;
                }
                double dLIZ = C1282680jNH.LIZ();
                C1281950jM6 c1281950jM6 = abstractC1282310jMg.LIZ.LJ;
                if (c1281950jM6 != null) {
                    float f = (float) dLIZ;
                    C1281870jLy c1281870jLy = c1281950jM6.LJ;
                    if (!c1281870jLy.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isAbnormalProcess false, cpuSpeed ");
                        sb.append(f);
                        sb.append(", not sample environment");
                        DebugLog.LIZJ(StringBuilderCache.release(sb));
                    } else {
                        C1282290jMe c1282290jMe = c1281870jLy.LIZ.getConfig().LJIIL;
                        if (c1282290jMe == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("isAbnormalProcess true, cpuSpeed ");
                            sb2.append(f);
                            sb2.append(", configSpeed:null");
                            DebugLog.LIZJ(StringBuilderCache.release(sb2));
                        } else {
                            float f2 = c1282290jMe.LIZJ;
                            float f3 = c1282290jMe.LJFF;
                            if (f >= f2) {
                                if (f3 > 0.0d && (c1281980jM9LJII = c1281870jLy.LIZ.LJII()) != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("isAbnormalProcess true, cpuSpeed ");
                                    sb3.append(f);
                                    sb3.append(", configSpeed:");
                                    sb3.append(f2);
                                    sb3.append(", bigCorePercent:");
                                    sb3.append(c1281980jM9LJII.LJIILJJIL);
                                    sb3.append(", config bigCorePercent:");
                                    sb3.append(f3);
                                    DebugLog.LIZJ(StringBuilderCache.release(sb3));
                                    if (c1281980jM9LJII.LJIILJJIL > f3) {
                                    }
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("isAbnormalProcess true, cpuSpeed ");
                                    sb4.append(f);
                                    sb4.append(", configSpeed:");
                                    sb4.append(f2);
                                    DebugLog.LIZJ(StringBuilderCache.release(sb4));
                                }
                            }
                        }
                        zLIZ = C1282320jMh.LIZ(abstractC1282310jMg.LIZIZ, dLIZ, abstractC1282310jMg.LIZLLL);
                    }
                    zLIZ = false;
                } else {
                    zLIZ = C1282320jMh.LIZ(abstractC1282310jMg.LIZIZ, dLIZ, abstractC1282310jMg.LIZLLL);
                }
                if (!abstractC1282310jMg.LJFF(zLIZ)) {
                    return;
                }
                C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LIZJ(abstractC1282310jMg.LIZJ);
            }
        };
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public void LIZ(boolean z) {
        super.LIZ(z);
        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LIZJ(this.LIZJ);
        C1282520jN1 c1282520jN1 = this.LIZ;
        synchronized (c1282520jN1) {
            c1282520jN1.LIZ(c1282520jN1.LJIIJJI);
        }
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZIZ(C1282330jMi c1282330jMi, boolean z) {
        super.LIZIZ(c1282330jMi, z);
        this.LIZIZ = c1282330jMi;
        this.LIZLLL = z;
        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LJ(this.LIZJ);
    }
}
