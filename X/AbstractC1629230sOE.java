package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sOE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1629230sOE implements InterfaceC1629260sOH, Disposable {
    public final AtomicReference<Disposable> a = new AtomicReference<>();

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.dispose(this.a);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.a.get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
        C1630200sPn.LIZIZ(this.a, disposable, getClass());
    }
}
