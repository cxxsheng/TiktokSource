package X;

import io.reactivex.Observable;
import io.reactivex.Observer;

/* renamed from: X.0sUR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1633080sUR<T> extends Observable<T> implements Observer<T> {
    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasObservers();

    public abstract boolean hasThrowable();

    public final AbstractC1633080sUR<T> toSerialized() {
        if (this instanceof C1633060sUP) {
            return this;
        }
        return new C1633060sUP(this);
    }
}
