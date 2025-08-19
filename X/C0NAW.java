package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAW, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NAW<T> implements C0NAF<T> {
    public int LIZIZ;
    public final C0NB9 LIZ = C0NB9.LIZIZ;
    public final int LIZJ = 10;

    @Override // X.C0NAF
    public boolean LIZ() {
        return false;
    }

    public static void LIZJ(final C0NAW c0naw, final Function0 method, final Function0 checkLynxInit, final ScheduledExecutorService scheduledExecutor) {
        c0naw.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(checkLynxInit, "checkLynxInit");
        Intrinsics.checkNotNullParameter(scheduledExecutor, "scheduledExecutor");
        int i = c0naw.LIZIZ + 1;
        c0naw.LIZIZ = i;
        if (i != c0naw.LIZJ) {
            if (((Boolean) checkLynxInit.invoke()).booleanValue()) {
                method.invoke();
            } else {
                scheduledExecutor.schedule(new Runnable(c0naw) { // from class: X.0NAb
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C0NAW<Object> a;

                    {
                        this.a = c0naw;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0NAW.LIZJ(this.a, method, checkLynxInit, scheduledExecutor);
                    }
                }, 5000L, TimeUnit.MILLISECONDS);
            }
        }
    }
}
