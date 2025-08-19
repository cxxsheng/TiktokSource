package X;

import Y.ARunnableS17S0110000_27;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.jato.gc.GCMonitor;
import com.bytedance.common.jato.gc.SimpleGCListener;
import com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion;
import com.ss.android.ugc.aweme.memory.MemoryStateUtils;

/* renamed from: X.0iry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263270iry extends SimpleGCListener {
    public static final C1263270iry LIZ;
    public static InterfaceC1263220irt LIZIZ;
    public static volatile long LIZJ;
    public static volatile long LIZLLL;
    public static volatile long LJ;
    public static volatile long LJFF;
    public static volatile long LJI;
    public static volatile long LJII;
    public static volatile long LJIIIIZZ;
    public static volatile long LJIIIZ;
    public static volatile long LJIIJ;
    public static volatile long LJIIJJI;

    static {
        C1263270iry c1263270iry = new C1263270iry();
        LIZ = c1263270iry;
        GCMonitor.getInstance().addListener(c1263270iry);
    }

    @Override // com.bytedance.common.jato.gc.SimpleGCListener, com.bytedance.common.jato.gc.GCListener
    public final void onWaitGc(int i, int i2, int i3) {
        LJI++;
        InterfaceC1263220irt interfaceC1263220irt = LIZIZ;
        if (interfaceC1263220irt != null) {
            MemoryStateUtils.LIZ().post(new ARunnableS17S0110000_27(((C1263190irq) interfaceC1263220irt).LIZ, true, 3));
        }
    }

    @Override // com.bytedance.common.jato.gc.SimpleGCListener, com.bytedance.common.jato.gc.GCListener
    public final void onGCEnd(int i, int i2, int i3, long j, boolean z, long j2, long j3, long j4, long j5, long j6) {
        boolean z2;
        if (i3 != 1 && i3 != 4) {
            z2 = false;
        } else {
            LJ++;
            LJFF += j / 1000000;
            if (ThreadUtils.isMainThread()) {
                LJII++;
            }
            z2 = true;
        }
        LIZJ++;
        LIZLLL += j / 1000000;
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory();
        long j7 = runtime.totalMemory();
        long jMaxMemory = runtime.maxMemory();
        long j8 = j7 - jFreeMemory;
        long j9 = 100;
        long j10 = (j8 * j9) / jMaxMemory;
        long largeObjectAllocatedBytes = (HeapLargeObjectExclusion.getLargeObjectAllocatedBytes() * j9) / jMaxMemory;
        if (j10 > 90) {
            LJIIIIZZ++;
            z2 = true;
        }
        if (j10 > 80) {
            LJIIIZ++;
            z2 = true;
        }
        if (largeObjectAllocatedBytes > 90) {
            LJIIJ++;
            z2 = true;
        }
        if (largeObjectAllocatedBytes > 80) {
            LJIIJJI++;
        } else if (!z2) {
            return;
        }
        InterfaceC1263220irt interfaceC1263220irt = LIZIZ;
        if (interfaceC1263220irt != null) {
            MemoryStateUtils.LIZ().post(new ARunnableS17S0110000_27(((C1263190irq) interfaceC1263220irt).LIZ, false, 3));
        }
    }
}
