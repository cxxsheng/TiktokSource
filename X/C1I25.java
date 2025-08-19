package X;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I25, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1I25 {
    public final C1I24 LIZ;
    public C1I25 LIZIZ;

    public abstract Object LIZIZ(Continuation<? super Unit> continuation);

    public C1I25(C1I24 permissionContext) {
        Intrinsics.checkNotNullParameter(permissionContext, "permissionContext");
        this.LIZ = permissionContext;
    }

    public final Object LIZ(Continuation<? super Unit> continuation) {
        C1I25 c1i25 = this.LIZIZ;
        if (c1i25 != null) {
            Object objLIZIZ = c1i25.LIZIZ(continuation);
            if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZIZ;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
