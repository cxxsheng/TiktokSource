package X;

import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02GX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GX {
    public static final void LIZ(final Function0 action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!z) {
            action.invoke();
        } else {
            Single.fromCallable(new Callable() { // from class: X.01kp
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    action.invoke();
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.computation()).subscribe();
        }
    }
}
