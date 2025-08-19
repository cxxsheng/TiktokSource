package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sOD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1629220sOD<T, U> extends Observable<U> implements HasUpstreamObservableSource<T> {
    public final ObservableSource<T> a;

    @Override // io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public final ObservableSource<T> source() {
        return this.a;
    }

    public AbstractC1629220sOD(BehaviorSubject source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = source;
    }
}
