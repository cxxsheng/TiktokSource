package X;

import Y.ARunnableS90S0300000_40;
import com.bytedance.jarvis.experiencemap.grading.LoadLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.watcher.CpuWatcherAB;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20161513nu {
    public static final /* synthetic */ int LIZ = 0;

    public static LoadLevel LIZ() {
        LoadLevel loadLevel;
        if (CpuWatcherAB.LIZ().LIZIZ()) {
            C20159313nY c20159313nYLIZIZ = C20161613nv.LIZ().LIZIZ();
            if (c20159313nYLIZIZ == null || (loadLevel = c20159313nYLIZIZ.LIZ) == null) {
                return LoadLevel.UNKNOWN;
            }
            return loadLevel;
        }
        return LoadLevel.UNKNOWN;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.13nz] */
    static {
        C20158213nN.LIZ.compareAndSet(false, CpuWatcherAB.LIZ().LIZIZ());
        if (CpuWatcherAB.LIZ().LIZIZ()) {
            C1261340ior.LJIIJ.LJ(C1282220jMX.LIZJ, new InterfaceC1261290iom() { // from class: X.13nw
                @Override // X.InterfaceC1261290iom
                public final void onEventTriggered(C1261580ipF event) {
                    C1261480ip5 c1261480ip5;
                    C20161813nx c20161813nx;
                    Intrinsics.checkNotNullParameter(event, "event");
                    Object objLIZIZ = event.LIZIZ();
                    if ((objLIZIZ instanceof C1261480ip5) && (c1261480ip5 = (C1261480ip5) objLIZIZ) != null) {
                        double d = c1261480ip5.LIZIZ * 100;
                        C20161613nv c20161613nvLIZ = C20161613nv.LIZ();
                        Double dValueOf = Double.valueOf(d);
                        c20161613nvLIZ.getClass();
                        if (dValueOf != null && (c20161813nx = (C20161813nx) ((ConcurrentHashMap) c20161613nvLIZ.LIZ).get("CPU")) != null) {
                            synchronized (c20161813nx) {
                                Number numberLIZ = c20161813nx.LIZIZ.LIZ(dValueOf);
                                double dDoubleValue = dValueOf.doubleValue();
                                if (numberLIZ != null) {
                                    numberLIZ.doubleValue();
                                }
                                c20161813nx.LIZLLL.LIZ(dDoubleValue);
                                double value = c20161813nx.LIZLLL.getValue();
                                InterfaceC20162213o1<T> interfaceC20162213o1 = c20161813nx.LIZJ;
                                c20161813nx.LIZIZ.LIZIZ();
                                LoadLevel loadLevelLIZIZ = interfaceC20162213o1.LIZIZ(value);
                                if (System.currentTimeMillis() - c20161813nx.LJII >= 1000 && c20161813nx.LIZJ.LIZ(loadLevelLIZIZ, c20161813nx.LJFF)) {
                                    LoadLevel loadLevel = c20161813nx.LJFF;
                                    c20161813nx.LJII = System.currentTimeMillis();
                                    if (c20161813nx.LJ != null) {
                                        C440490H8y.LIZIZ().post(new ARunnableS90S0300000_40(c20161813nx, loadLevelLIZIZ, loadLevel, dDoubleValue, value, 4));
                                    }
                                }
                                c20161813nx.LJFF = loadLevelLIZIZ;
                                c20161813nx.LJI = value;
                                c20161813nx.getClass();
                                System.currentTimeMillis();
                                c20161813nx.getClass();
                            }
                        }
                        int i = C20161513nu.LIZ;
                    }
                }
            });
            C20161613nv c20161613nvLIZ = C20161613nv.LIZ();
            ?? r6 = new InterfaceC20162213o1<Double>() { // from class: X.13nz
                @Override // X.InterfaceC20162213o1
                public final boolean LIZ(LoadLevel loadLevel, LoadLevel loadLevel2) {
                    return loadLevel != loadLevel2;
                }

                @Override // X.InterfaceC20162213o1
                public final LoadLevel LIZIZ(double d) {
                    if (d < CpuWatcherAB.LIZ().LIZLLL()) {
                        return LoadLevel.LOW;
                    }
                    if (d < CpuWatcherAB.LIZ().LJ()) {
                        return LoadLevel.MEDIUM;
                    }
                    if (d < CpuWatcherAB.LIZ().LIZJ()) {
                        return LoadLevel.HIGH;
                    }
                    return LoadLevel.CRITICAL;
                }
            };
            C20162313o2 c20162313o2 = new C20162313o2(CpuWatcherAB.LIZ().LIZ());
            int iLJFF = CpuWatcherAB.LIZ().LJFF();
            c20161613nvLIZ.getClass();
            if (iLJFF > 0) {
                if (((ConcurrentHashMap) c20161613nvLIZ.LIZ).containsKey("CPU")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Indicator already registered: ");
                    sb.append("CPU");
                    C1261240ioh.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
                    return;
                }
                ((ConcurrentHashMap) c20161613nvLIZ.LIZ).put("CPU", new C20161813nx("CPU", Double.class, r6, c20162313o2, iLJFF));
            }
        }
    }
}
