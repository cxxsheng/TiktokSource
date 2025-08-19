package X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257340iiP {
    public static final void LIZ(AtomicBoolean atomicBoolean, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (atomicBoolean.compareAndSet(false, true)) {
            block.invoke();
        }
    }
}
