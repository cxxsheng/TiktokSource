package X;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0sxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1651150sxa implements Disposable {
    public final AtomicBoolean a = new AtomicBoolean(false);

    public abstract void LIZJ();

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.get();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.a.getAndSet(true)) {
            return;
        }
        LIZJ();
    }
}
