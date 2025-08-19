package X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0NMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596800NMd {
    public static C596770NMa LIZ(Class type, Function2 transformer) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(transformer, 2);
        return new C596770NMa(type, transformer);
    }
}
