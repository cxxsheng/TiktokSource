package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.IndependentCameraRecordSnapBoost;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314001Fb9 {
    public static List<AbstractC2314041FbD> LIZ;
    public static Executor LIZIZ;
    public static final int LIZJ;
    public static InterfaceC671402cv LIZLLL;
    public static final int LJ;
    public static boolean LJFF;
    public static final C2314031FbC LJI;
    public static volatile boolean LJII;

    static {
        int i;
        if (IndependentCameraRecordSnapBoost.LJFF) {
            i = 2;
        } else {
            i = 1;
        }
        LIZJ = i;
        LJ = ABManager.getInstance().getIntValue(true, "record_snap_boost_task_anr_opt_level", 31744, 1);
        LJI = C2314031FbC.a;
    }

    public static void LIZ() {
        List<AbstractC2314041FbD> list;
        if (LIZ != null) {
            return;
        }
        LIZ = new ArrayList();
        if (C671202ct.LIZ(InterfaceC151600bH.LIZ, "preload_camera") && (list = LIZ) != null) {
            ((ArrayList) list).add(new C0I2L());
        }
    }

    public static void LIZJ(int i) {
        List<AbstractC2314041FbD> list = LIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                AbstractC2314041FbD abstractC2314041FbD = (AbstractC2314041FbD) it.next();
                if (!abstractC2314041FbD.LIZIZ || !abstractC2314041FbD.LIZ) {
                    if (abstractC2314041FbD.LIZ() >= i) {
                        abstractC2314041FbD.LIZIZ = true;
                        abstractC2314041FbD.LIZIZ(i);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1FbB] */
    public static void LIZLLL(final int i) {
        if (LJII) {
            return;
        }
        if (LIZLLL != null) {
            LJII = true;
            LIZ();
            ?? r1 = new Runnable() { // from class: X.1FbB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<AbstractC2314041FbD> list = C2314001Fb9.LIZ;
                    C2314001Fb9.LIZJ(i);
                    C2314001Fb9.LJII = false;
                }
            };
            InterfaceC671402cv interfaceC671402cv = LIZLLL;
            Intrinsics.checkNotNull(interfaceC671402cv);
            interfaceC671402cv.LIZ(r1);
            return;
        }
        Executor executor = LIZIZ;
        if (executor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraPreloadTaskExecutor");
            executor = null;
        }
        executor.execute(new Runnable() { // from class: X.1FbA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<AbstractC2314041FbD> list = C2314001Fb9.LIZ;
                C2314001Fb9.LJII = true;
                C2314001Fb9.LIZ();
                C2314001Fb9.LIZJ(i);
                C2314001Fb9.LJII = false;
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(boolean z, int i, boolean z2, boolean z3, boolean z4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke playCounts:");
        sb.append(i);
        sb.append(" backEnd:");
        sb.append(z3);
        sb.append(" touchShoot:");
        sb.append(z4);
        sb.append(" clickShoot:");
        sb.append(false);
        StringBuilderCache.release(sb);
        if (C0I2L.LIZJ) {
            return;
        }
        if (z) {
            if (IndependentCameraRecordSnapBoost.LJI) {
                LIZLLL(4);
                return;
            }
            return;
        }
        if (i == LIZJ) {
            if (!IndependentCameraRecordSnapBoost.LJI) {
                LIZLLL(4);
            }
        } else {
            if (z3) {
                LIZLLL(3);
                return;
            }
            if (z4) {
                if (!IndependentCameraRecordSnapBoost.LJII) {
                    return;
                }
                LIZLLL(1);
            } else {
                if (!z2 || !IndependentCameraRecordSnapBoost.LJIIIIZZ) {
                    return;
                }
                LIZLLL(1);
            }
        }
    }
}
