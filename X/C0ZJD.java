package X;

import bolts.Continuation;
import bolts.Task;
import java.util.concurrent.CancellationException;

/* renamed from: X.0ZJD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJD<T> implements InterfaceC897260Z1t, Continuation<T, Task<T>> {
    public boolean a;
    public boolean b;
    public String c;

    @Override // X.InterfaceC897260Z1t
    public final void cancel() {
        this.a = true;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        this.b = true;
        if (!this.a) {
            return task;
        }
        throw new CancellationException();
    }
}
