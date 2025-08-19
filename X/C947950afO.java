package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947950afO {
    public final Function3<? super String, ? super Function1<Object, Unit>, Object, ? extends Function0<Unit>> LIZ;
    public final Function2<? super String, Object, Unit> LIZIZ;

    public C947950afO(Function3<? super String, ? super Function1<Object, Unit>, Object, ? extends Function0<Unit>> on, Function2<? super String, Object, Unit> emit) {
        Intrinsics.checkNotNullParameter(on, "on");
        Intrinsics.checkNotNullParameter(emit, "emit");
        this.LIZ = on;
        this.LIZIZ = emit;
    }
}
