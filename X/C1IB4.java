package X;

import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveScenario;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1IB4, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IB4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LowInteractiveScenario a;

    public C1IB4(LowInteractiveScenario lowInteractiveScenario) {
        this.a = lowInteractiveScenario;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LowInteractiveScenario lowInteractiveScenario = this.a;
        if (lowInteractiveScenario.c) {
            C1303060ju9.LIZ = false;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C1303060ju9.LIZIZ;
            if (copyOnWriteArrayList.contains(lowInteractiveScenario)) {
                copyOnWriteArrayList.remove(lowInteractiveScenario);
            }
            if (lowInteractiveScenario.d >= lowInteractiveScenario.a.LJI()) {
                lowInteractiveScenario.LJJJJ(false);
            }
            lowInteractiveScenario.c = false;
            lowInteractiveScenario.f.clear();
            lowInteractiveScenario.l = false;
            Disposable disposable = lowInteractiveScenario.j;
            if (disposable != null) {
                disposable.dispose();
            }
            ((ArrayList) lowInteractiveScenario.k).clear();
        }
    }
}
