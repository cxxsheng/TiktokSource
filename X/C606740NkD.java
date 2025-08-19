package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606740NkD<T> {
    public final Function0<T> LIZ;
    public final CopyOnWriteArrayList<Function1<T, Unit>> LIZIZ;
    public final C606740NkD<T> LIZJ;
    public T LIZLLL;
    public boolean LJ;

    public C606740NkD() {
        throw null;
    }

    public final T LIZ() {
        synchronized (this.LIZJ) {
            if (this.LJ) {
                return this.LIZLLL;
            }
            T tInvoke = this.LIZ.invoke();
            this.LIZLLL = tInvoke;
            LIZIZ(tInvoke);
            return this.LIZLLL;
        }
    }

    public final void LIZIZ(T t2) {
        Iterator<Function1<T, Unit>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().invoke(t2);
        }
        this.LIZIZ.clear();
        this.LJ = true;
    }

    public C606740NkD(Function0 initializer) {
        Scheduler scheduler = Schedulers.computation();
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        this.LIZ = initializer;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = this;
        scheduler.scheduleDirect(new Runnable(this) { // from class: X.0NkG
            public CallbackRunnable _d_p;
            public final /* synthetic */ C606740NkD<Object> a;

            {
                this.a = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ?? Invoke = this.a.LIZ.invoke();
                    C606740NkD<Object> c606740NkD = this.a;
                    synchronized (c606740NkD.LIZJ) {
                        if (c606740NkD.LIZLLL == 0) {
                            c606740NkD.LIZLLL = Invoke;
                            c606740NkD.LIZIZ(Invoke);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.fac.uti.ECWindowHybridAsyncTransformer$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        });
    }
}
