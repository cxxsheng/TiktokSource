package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0NJ0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJ0 {
    public static C595980NIz LIZ(Class type, Function1 transformer) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(transformer, 1);
        return new C595980NIz(type, transformer);
    }
}
