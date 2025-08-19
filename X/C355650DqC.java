package X;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0DqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355650DqC {
    public final InterfaceC356340DrJ LIZ;

    public C355650DqC(C356650Dro asyncScope) {
        Intrinsics.checkNotNullParameter(asyncScope, "asyncScope");
        this.LIZ = asyncScope;
    }

    public final InterfaceC356500DrZ LIZIZ(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.LIZ.LIZ(block);
    }

    public final InterfaceC356500DrZ LIZ(long j, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.LIZ.LIZIZ(j, block);
    }
}
