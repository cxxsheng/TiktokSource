package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Cvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250241Cvb {
    public static final /* synthetic */ int LIZ = 0;

    public static C2250231Cva LIZ(Object obj, C1025120cfr c1025120cfr) {
        LifecycleOwner lifecycleOwner;
        final Lifecycle lifecycle;
        final C2250231Cva c2250231Cva = new C2250231Cva(obj, c1025120cfr);
        Object obj2 = c2250231Cva.LIZIZ.get();
        if (obj2 != null && (lifecycleOwner = c2250231Cva.LIZ.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            if (c2250231Cva.LIZJ == null) {
                synchronized (c2250231Cva) {
                    if (c2250231Cva.LIZJ == null) {
                        c2250231Cva.LIZJ = new C818430Vws(obj2);
                        C537801wT.LIZIZ(new Runnable() { // from class: X.1Cvd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C818430Vws c818430Vws = c2250231Cva.LIZJ;
                                if (c818430Vws != null) {
                                    lifecycle.addObserver(c818430Vws);
                                }
                            }
                        });
                    }
                }
            }
            EventBusWrapper.register(obj2);
        }
        return c2250231Cva;
    }
}
