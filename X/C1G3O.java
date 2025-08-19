package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.1G3O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3O {
    public final /* synthetic */ C1G3W LIZ;
    public final /* synthetic */ C2179881ACx LIZIZ;
    public final CoroutineScope LIZJ;

    public C1G3O() {
        this(0);
    }

    public C1G3O(int i) {
        GlobalScope taskScope = GlobalScope.INSTANCE;
        Intrinsics.checkNotNullParameter(taskScope, "taskScope");
        this.LIZ = new C1G3W();
        this.LIZIZ = new C2179881ACx();
        this.LIZJ = taskScope;
    }

    public final void LIZ(C1G3F<?, ?> node, C1G3F<?, ?> nextNode) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nextNode, "nextNode");
        C1G3W c1g3w = this.LIZ;
        c1g3w.getClass();
        Iterator<C1G3V> it = c1g3w.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(node, nextNode);
        }
    }

    public final void LIZIZ(C1G3F<?, ?> node, C1G3F<?, ?> nextNode) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nextNode, "nextNode");
        C1G3W c1g3w = this.LIZ;
        c1g3w.getClass();
        Iterator<C1G3V> it = c1g3w.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(node, nextNode);
        }
    }
}
