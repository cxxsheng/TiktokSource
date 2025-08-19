package X;

import Y.AObjectS521S0100000_43;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17AP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AP implements Runnable, Disposable {
    public CallbackRunnable _d_p;
    public Function0<Unit> a;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a = null;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function0<Unit> function0 = this.a;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C17AP(AObjectS521S0100000_43 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = block;
    }
}
