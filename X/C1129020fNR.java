package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129020fNR {
    public final Handler LIZ;
    public final Function1<InterfaceC1128610fMm, Unit> LIZIZ;
    public final long LIZJ;
    public final AtomicBoolean LIZLLL;
    public final String LJ;
    public InterfaceC1128610fMm LJFF;
    public final RunnableC1129180fNh LJI;

    public final void LIZ(InterfaceC1128610fMm interfaceC1128610fMm) {
        C1127460fKv c1127460fKvLIZIZ;
        C1127460fKv c1127460fKvLIZJ;
        if (interfaceC1128610fMm != null) {
            c1127460fKvLIZIZ = interfaceC1128610fMm.LIZIZ();
            c1127460fKvLIZJ = interfaceC1128610fMm.LIZJ();
        } else {
            c1127460fKvLIZIZ = null;
            c1127460fKvLIZJ = null;
        }
        if (c1127460fKvLIZIZ != null && c1127460fKvLIZJ != null && C1127470fKw.LIZIZ(c1127460fKvLIZIZ, c1127460fKvLIZJ)) {
            QmiHandler.removeCallbacks2(this.LIZ, this.LJI);
            C1102220egD.LIZJ(this.LJ, "TriggerFloatLayerDebounce");
            if (this.LJFF == null) {
                this.LJFF = interfaceC1128610fMm;
            }
            this.LIZ.postDelayed(this.LJI, this.LIZJ);
            return;
        }
        C1102220egD.LIZJ(this.LJ, "TriggerFloatLayerWithThrottle scene not match");
        QmiHandler.removeCallbacks2(this.LIZ, this.LJI);
        this.LJFF = null;
        this.LIZLLL.set(false);
        this.LIZIZ.invoke(this.LJFF);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0fNh] */
    public C1129020fNR(TransmitHandler handler, Function1 action) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = handler;
        this.LIZIZ = action;
        this.LIZJ = 500L;
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = "LayerSchedulerDebounce";
        this.LJI = new Runnable() { // from class: X.0fNh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL.set(false);
                C1129020fNR c1129020fNR = this.a;
                InterfaceC1128610fMm interfaceC1128610fMm = c1129020fNR.LJFF;
                c1129020fNR.LJFF = null;
                c1129020fNR.LIZIZ.invoke(interfaceC1128610fMm);
            }
        };
    }
}
