package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.preload.Type;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917100zsX {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WholeProcessOptimization1_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static void LIZIZ(String timing, List templates) {
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(templates, "templates");
        if (templates.isEmpty()) {
            return;
        }
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJII(timing, templates, false, Type.DownloadIfNotExist);
    }

    public static void LIZJ(String timing, List templates) {
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(templates, "templates");
        if (templates.isEmpty()) {
            return;
        }
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJII(timing, templates, true, Type.FromLocal);
    }

    public static void LIZ(long j, final boolean z, final boolean z2, final boolean z3) {
        if (z) {
            C1916850zs8.LIZ("WholeProcessOptimization1");
        }
        if (z2) {
            C1916840zs7.LIZ();
        }
        if (z3) {
            C1917040zsR.LIZIZ(j);
        }
        if (z || z2 || z3) {
            LIZ.postDelayed(new Runnable() { // from class: X.0cNx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        C1916850zs8.LIZIZ("WholeProcessOptimization1");
                    }
                    if (z2) {
                        C1916840zs7.LIZIZ();
                    }
                    if (z3) {
                        C1917040zsR.LIZ();
                    }
                }
            }, j);
        }
    }
}
