package X;

import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000590c2I<T> {
    public final LifecycleOwner LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<T, Boolean> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1000590c2I(LifecycleOwner lifecycleOwner, Function0<Unit> showAction, Function0<Unit> hideAction, Function1<? super T, Boolean> hidePredicate) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(showAction, "showAction");
        Intrinsics.checkNotNullParameter(hideAction, "hideAction");
        Intrinsics.checkNotNullParameter(hidePredicate, "hidePredicate");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = showAction;
        this.LIZJ = hideAction;
        this.LIZLLL = hidePredicate;
    }
}
