package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CH implements Runnable, Disposable {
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

    public C08CH(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = block;
    }
}
