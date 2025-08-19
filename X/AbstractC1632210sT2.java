package X;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1632210sT2<T, R> extends Flowable<R> {
    public final Flowable<T> b;

    public AbstractC1632210sT2(Flowable<T> flowable) {
        ObjectHelper.requireNonNull(flowable, "source is null");
        this.b = flowable;
    }
}
