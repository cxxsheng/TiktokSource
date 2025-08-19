package X;

import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelFpsMonitorManager;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0j8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273640j8h extends C1273620j8f implements InterfaceC1273540j8X {
    public static final C1273640j8h LIZ = new C1273640j8h();
    public static volatile boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    @Override // X.InterfaceC1273540j8X
    public final void LIZLLL(List<Object> perfInfoList, boolean z) {
        Intrinsics.checkNotNullParameter(perfInfoList, "perfInfoList");
    }

    @Override // X.InterfaceC1273570j8a
    public final void init() {
    }

    @Override // X.InterfaceC1273540j8X
    public final void start() {
        if (LIZIZ) {
            return;
        }
        C1273910j98 c1273910j98LIZ = C1273890j96.LIZ.LIZ();
        if (c1273910j98LIZ != null) {
            c1273910j98LIZ.LIZLLL(this);
        }
        LIZIZ = true;
    }

    @Override // X.C1273620j8f, X.InterfaceC1273920j99
    public final void LIZIZ(String str) {
        synchronized (ScalpelFpsMonitorManager.LIZ) {
            Iterator it = ((CopyOnWriteArrayList) ScalpelFpsMonitorManager.LIZIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1273650j8i) it.next()).LIZJ();
            }
        }
    }

    public static void LJ(long j, long j2) {
        String strValueOf;
        InterfaceC1273900j97 interfaceC1273900j97 = C1272820j7N.LIZ;
        if (interfaceC1273900j97 == null) {
            return;
        }
        int iLJ = interfaceC1273900j97.LJ();
        float frameIntervalMillis = interfaceC1273900j97.getFrameIntervalMillis();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) (j - j2), 0);
        float f = iCoerceAtLeast;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (f / frameIntervalMillis), iLJ - 1);
        if (!LIZLLL) {
            synchronized (ScalpelFpsMonitorManager.LIZ) {
                Iterator it = ((CopyOnWriteArrayList) ScalpelFpsMonitorManager.LIZIZ.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1273650j8i) it.next()).LIZ();
                }
            }
        }
        if (iCoerceAtMost >= 3 && iCoerceAtLeast >= 48) {
            if (LIZLLL && (iCoerceAtMost < 8 || iCoerceAtLeast < 128)) {
                return;
            }
            float fCoerceAtLeast = 1000.0f / RangesKt___RangesKt.coerceAtLeast(f, frameIntervalMillis);
            C1273690j8m c1273690j8m = new C1273690j8m(0L);
            c1273690j8m.LIZ = System.currentTimeMillis();
            c1273690j8m.LJ = iCoerceAtLeast;
            c1273690j8m.LJFF = iCoerceAtMost;
            c1273690j8m.LJI = iLJ;
            c1273690j8m.LIZLLL = fCoerceAtLeast;
            if (LIZLLL) {
                strValueOf = "";
            } else {
                C1273370j8G.LIZ.getClass();
                strValueOf = String.valueOf(C1273370j8G.LIZ());
            }
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c1273690j8m.LJII = strValueOf;
            PerfDataManager.LIZIZ(c1273690j8m.LIZ, PerfInfoType.TypeFps, c1273690j8m.LIZ());
        }
    }

    @Override // X.C1273620j8f, X.InterfaceC1273920j99
    public final void LIZJ(long j, long j2, String str) {
        LJ(j2, j);
        LIZJ = true;
    }

    @Override // X.InterfaceC1273920j99
    public final void LIZ(long j, long j2, long j3, long j4) {
        synchronized (ScalpelFpsMonitorManager.LIZ) {
            Iterator it = ((CopyOnWriteArrayList) ScalpelFpsMonitorManager.LIZIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1273650j8i) it.next()).LIZIZ();
            }
        }
        if (!LIZJ) {
            C1273370j8G.LIZ.getClass();
            C1273370j8G.LIZ();
            LJ(j3, j);
        }
        LIZJ = false;
    }
}
