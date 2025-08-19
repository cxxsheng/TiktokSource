package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461400o1X implements InterfaceC1461410o1Y {
    public final /* synthetic */ Function0<Unit> LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;

    @Override // X.InterfaceC1461410o1Y
    public final void LIZ(AbstractC1461350o1S task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1461410o1Y
    public final void LIZIZ(AbstractC1461350o1S task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ.invoke();
    }

    public C1461400o1X(Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZ = function0;
        this.LIZIZ = function02;
    }
}
