package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1895050zIy implements InterfaceC671790QGo {
    public final String LIZ;
    public final int LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC1895150zJ8> LIZJ;

    @Override // X.InterfaceC671790QGo
    public final String getTaskID() {
        return this.LIZ;
    }

    @Override // X.InterfaceC671790QGo
    public final int getType() {
        return this.LIZIZ;
    }

    public final void LJII() {
        Iterator<InterfaceC1895150zJ8> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    public final void LJIIIIZZ() {
        Iterator<InterfaceC1895150zJ8> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    public final void LJIIIZ() {
        Iterator<InterfaceC1895150zJ8> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    public final void LJIIJ() {
        Iterator<InterfaceC1895150zJ8> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJI();
        }
    }

    @Override // X.InterfaceC671790QGo
    public final void LJFF(InterfaceC1895150zJ8 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!this.LIZJ.contains(callBack)) {
            this.LIZJ.add(callBack);
        }
    }

    public final void LJI(InterfaceC671790QGo task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Iterator<InterfaceC1895150zJ8> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZLLL(task);
        }
    }

    public AbstractC1895050zIy(String taskId, int i) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ = taskId;
        this.LIZIZ = i;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }
}
