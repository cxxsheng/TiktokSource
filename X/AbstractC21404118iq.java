package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21404118iq implements InterfaceC21422818lr {
    public C146D LIZ;
    public Function0<Unit> LIZIZ;
    public Function0<Long> LIZJ;
    public InterfaceC951730alU LIZLLL;

    public abstract void LIZIZ(C146D c146d);

    @Override // X.InterfaceC21422818lr
    public final InterfaceC951730alU getParams() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21422818lr
    public void release() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public final void LIZJ() {
        Long lInvoke;
        Handler handlerLJIIIIZZ;
        Function0<Long> function0 = this.LIZJ;
        if (function0 != null && (lInvoke = function0.invoke()) != null && lInvoke.longValue() > 0) {
            C146D c146d = this.LIZ;
            if (c146d != null && (handlerLJIIIIZZ = c146d.LJIIIIZZ(0, null)) != null) {
                handlerLJIIIIZZ.postDelayed(new Runnable() { // from class: X.18ir
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function0<Unit> function02 = this.a.LIZIZ;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                }, lInvoke.longValue());
                return;
            }
            return;
        }
        Function0<Unit> function02 = this.LIZIZ;
        if (function02 == null) {
            return;
        }
        function02.invoke();
    }

    @Override // X.InterfaceC21422818lr
    public final void LIZ(C146D provider, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = provider;
        this.LIZIZ = task;
        LIZIZ(provider);
    }
}
