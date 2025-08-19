package X;

import com.bytedance.apm6.cpu.collect.CpuCacheItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0jNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282850jNY extends C1282560jN5 {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public C1282920jNf LIZIZ;
    public InterfaceC1276120jCh LIZJ;
    public HashMap<String, CpuCacheItem> LIZLLL;
    public HashMap<String, CpuCacheItem> LJ;
    public HashMap<String, CpuCacheItem> LJFF;

    public C1282850jNY(InterfaceC1276120jCh interfaceC1276120jCh) {
        this.LIZJ = interfaceC1276120jCh;
    }

    public final void LJFF(C1282020jMD c1282020jMD) {
        if (!this.LIZ.get()) {
            return;
        }
        synchronized (C1282850jNY.class) {
            LIZIZ(CpuCacheItem.CpuDataType.FRONT, c1282020jMD);
            LIZIZ(CpuCacheItem.CpuDataType.BACK, c1282020jMD);
            LIZIZ(CpuCacheItem.CpuDataType.MIX, c1282020jMD);
        }
    }

    public final void LJ(C1282920jNf c1282920jNf) {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
        this.LIZIZ = c1282920jNf;
    }

    public final CpuCacheItem LIZJ(CpuCacheItem.CpuDataType cpuDataType, String str) {
        int i = C1282900jNd.LIZ[cpuDataType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return this.LJ.get(str);
            }
            return this.LJFF.get(str);
        }
        return this.LIZLLL.get(str);
    }

    public final void LIZIZ(CpuCacheItem.CpuDataType cpuDataType, C1282020jMD c1282020jMD) {
        Iterator<Map.Entry<String, CpuCacheItem>> it;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = C1282900jNd.LIZ[cpuDataType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    it = this.LJ.entrySet().iterator();
                } else {
                    return;
                }
            } else {
                it = this.LJFF.entrySet().iterator();
            }
        } else {
            it = this.LIZLLL.entrySet().iterator();
        }
        if (it == null) {
            return;
        }
        while (it.hasNext()) {
            CpuCacheItem value = it.next().getValue();
            if (jCurrentTimeMillis - value.LJI > this.LIZIZ.LJ * 1000) {
                it.remove();
                double d = value.LIZIZ;
                int i2 = value.LJII;
                double d2 = d / i2;
                double d3 = value.LIZJ;
                double d4 = value.LIZLLL / i2;
                double d5 = value.LJ;
                if (C1284350jPy.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cpu cache item: ");
                    sb.append(value);
                    C1284320jPv.LIZ("APM-CPU", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("assemble cpu data, type: ");
                    sb2.append(cpuDataType);
                    sb2.append(" rate: ");
                    sb2.append(d2);
                    sb2.append(" maxRate: ");
                    sb2.append(d3);
                    sb2.append(" speed: ");
                    sb2.append(d4);
                    sb2.append(" maxSpeed: ");
                    sb2.append(d5);
                    C1284320jPv.LIZ("APM-CPU", StringBuilderCache.release(sb2));
                }
                C1282860jNZ c1282860jNZ = new C1282860jNZ(cpuDataType, value.LJFF, d2, d3, d4, d5, c1282020jMD);
                c1282860jNZ.LJIIIIZZ = C20161313ns.LIZJ(C1284350jPy.LIZIZ);
                try {
                    c1282860jNZ.LJIIJ = this.LIZJ.LIZLLL();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuDataAssembler", "doReport", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C1283930jPI.LIZ(c1282860jNZ);
            }
        }
    }

    public final void LIZ(CpuCacheItem.CpuDataType cpuDataType, String str, CpuCacheItem cpuCacheItem) {
        int i = C1282900jNd.LIZ[cpuDataType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.LJ.put(str, cpuCacheItem);
                    return;
                }
                return;
            }
            this.LJFF.put(str, cpuCacheItem);
            return;
        }
        this.LIZLLL.put(str, cpuCacheItem);
    }

    public static CpuCacheItem LIZLLL(CpuCacheItem.CpuDataType cpuDataType, CpuCacheItem cpuCacheItem, double d, double d2) {
        if (cpuCacheItem == null) {
            cpuCacheItem = new CpuCacheItem(cpuDataType, System.currentTimeMillis());
            cpuCacheItem.LJFF = C0HTA.LIZ().LJ();
        }
        if (d >= 0.0d || d2 >= 0.0d) {
            cpuCacheItem.LJII++;
        }
        if (d2 >= 0.0d) {
            cpuCacheItem.LIZLLL += d2;
        }
        if (d >= 0.0d) {
            cpuCacheItem.LIZIZ += d;
        }
        if (cpuCacheItem.LIZJ < d) {
            cpuCacheItem.LIZJ = d;
        }
        if (cpuCacheItem.LJ < d2) {
            cpuCacheItem.LJ = d2;
        }
        return cpuCacheItem;
    }
}
