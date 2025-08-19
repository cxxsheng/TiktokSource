package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18RZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RZ implements InterfaceC21325918Ra {
    public final Function0<Long> LIZ;
    public final Function1<Long, Unit> LIZIZ;

    @Override // X.InterfaceC21325918Ra
    public final C18RX LIZ() {
        return new C18RX(this.LIZ, this.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18RZ(Function0<Long> showTime, Function1<? super Long, Unit> task) {
        Intrinsics.checkNotNullParameter(showTime, "showTime");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = showTime;
        this.LIZIZ = task;
    }
}
