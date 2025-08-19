package X;

import Y.AFunctionS475S0100000_43;
import io.reactivex.Observable;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.17Om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class CallableC21064517Om<V> implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C21064317Ok<Object> b;

    public CallableC21064517Om(boolean z, C21064317Ok<Object> c21064317Ok) {
        this.a = z;
        this.b = c21064317Ok;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.a) {
            return Observable.concat(Observable.just(Unit.INSTANCE), this.b.LIZJ).flatMap(new AFunctionS475S0100000_43(this.b, 54));
        }
        return this.b.LIZJ;
    }
}
