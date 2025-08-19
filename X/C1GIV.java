package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GIV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIV {
    public final C1GIW LIZ;
    public final List<Object> LIZIZ;

    public C1GIV(C1GIW bytecode, List<? extends Object> constants) {
        Intrinsics.checkNotNullParameter(bytecode, "bytecode");
        Intrinsics.checkNotNullParameter(constants, "constants");
        this.LIZ = bytecode;
        this.LIZIZ = constants;
    }
}
