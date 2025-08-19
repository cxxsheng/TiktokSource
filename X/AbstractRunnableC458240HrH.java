package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC458240HrH<T> implements Runnable {
    public CallbackRunnable _d_p;
    public final T a;

    public abstract void LIZ(T t2);

    @Override // java.lang.Runnable
    public final void run() {
        LIZ(this.a);
    }

    public AbstractRunnableC458240HrH(T t2) {
        this.a = t2;
    }
}
