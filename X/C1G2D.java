package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G2D, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2D {
    public static <T, R> R LIZ(C1G2E<T> c1g2e, Function1<? super T, ? extends R> have, Function0<? extends R> not) {
        Intrinsics.checkNotNullParameter(have, "have");
        Intrinsics.checkNotNullParameter(not, "not");
        T proxy = c1g2e.getProxy();
        if (proxy == null) {
            return not.invoke();
        }
        return have.invoke(proxy);
    }
}
