package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17el, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21124017el<R> {
    public final Observable<R> LIZ;
    public final R LIZIZ;
    public final Exception LIZJ;

    public /* synthetic */ C21124017el(Observable observable, Object obj, int i) {
        this((Observable<Object>) observable, (i & 2) != 0 ? null : obj, (Exception) null);
    }

    public C21124017el(Observable<R> observable, R r, Exception exc) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        this.LIZ = observable;
        this.LIZIZ = r;
        this.LIZJ = exc;
    }
}
