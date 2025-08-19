package X;

import Y.AActionS608S0100000_50;
import io.reactivex.subjects.MaybeSubject;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G9W, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1G9W<T> implements InterfaceC1780606rR<T> {
    public final C971000bGZ<T> LIZ;
    public T LIZIZ;
    public final C2321831Fnm LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1780606rR
    public final T getValue() {
        if (this.LIZJ.LIZIZ()) {
            return this.LIZIZ;
        }
        return this.LIZ.LIZLLL.invoke();
    }

    public C1G9W(C971000bGZ c971000bGZ) throws Throwable {
        this.LIZ = c971000bGZ;
        C2321781Fnh trace = C2321781Fnh.LIZ;
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LIZJ = new C2321831Fnm(trace);
        this.LIZLLL = true;
        c971000bGZ.LIZ.subscribe(new AActionS608S0100000_50(this, 0));
    }

    @Override // X.InterfaceC1780606rR
    public final boolean LIZJ(Function0<? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        if (this.LIZLLL) {
            if (!this.LIZJ.LIZ(false, true)) {
                return false;
            }
            T next = creator.invoke();
            this.LIZIZ = next;
            Intrinsics.checkNotNullParameter(next, "next");
            MaybeSubject<T> maybeSubject = ((C1G9X) this).LJ;
            if (maybeSubject != null) {
                maybeSubject.onSuccess(next);
            }
            return true;
        }
        C0PHG.LIZ.onNext(new IllegalStateException("member is not alive"));
        return false;
    }
}
