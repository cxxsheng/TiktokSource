package X;

import androidx.compose.ui.node.LayoutNode;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0FGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC391610FGy<T> implements C1IP8<T> {
    public final T LIZ;
    public final List<T> LIZIZ = new ArrayList();
    public T LIZJ;

    @Override // X.C1IP8
    public final /* synthetic */ void LJFF() {
    }

    @Override // X.C1IP8
    public final T getCurrent() {
        return this.LIZJ;
    }

    @Override // X.C1IP8
    public final void clear() {
        ((ArrayList) this.LIZIZ).clear();
        this.LIZJ = this.LIZ;
        ((LayoutNode) this.LIZ).LJJJIL();
    }

    @Override // X.C1IP8
    public final void LIZJ() {
        if (!this.LIZIZ.isEmpty()) {
            this.LIZJ = (T) ((ArrayList) this.LIZIZ).remove(((ArrayList) r1).size() - 1);
            return;
        }
        "empty stack".toString();
        throw new IllegalStateException("empty stack");
    }

    public AbstractC391610FGy(T t2) {
        this.LIZ = t2;
        this.LIZJ = t2;
    }

    @Override // X.C1IP8
    public final void LJ(T t2) {
        ((ArrayList) this.LIZIZ).add(this.LIZJ);
        this.LIZJ = t2;
    }
}
