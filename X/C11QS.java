package X;

import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11QS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11QS<T> implements C11QT<T> {
    public final Queue<C11QT<T>> LIZ = new LinkedList();

    public final void LIZIZ(C11QT<T> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ((LinkedList) this.LIZ).offer(task);
    }

    @Override // X.C11QT
    public final void LIZ(T t2, C11QR<T> scheduler) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        C11QT c11qt = (C11QT) ((LinkedList) this.LIZ).poll();
        if (c11qt == null) {
            scheduler.next(t2);
        } else {
            c11qt.LIZ(t2, new C11QO(this, scheduler));
        }
    }
}
