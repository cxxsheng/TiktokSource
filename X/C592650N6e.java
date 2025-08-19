package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592650N6e<T> {
    public final int LIZ;
    public final ArrayDeque<T> LIZIZ = new ArrayDeque<>();
    public final Set<T> LIZJ = new LinkedHashSet();

    public C592650N6e(int i) {
        this.LIZ = i;
    }

    public final void LIZ(T t2) {
        if (this.LIZJ.contains(t2)) {
            return;
        }
        this.LIZIZ.addFirst(t2);
        this.LIZJ.add(t2);
        if (this.LIZIZ.size() > this.LIZ) {
            this.LIZJ.remove(this.LIZIZ.removeLast());
        }
    }

    public final ArrayDeque LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C592650N6e c592650N6e = new C592650N6e(this.LIZ);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            c592650N6e.LIZ(it.next());
        }
        Iterator<T> it2 = this.LIZIZ.iterator();
        while (it2.hasNext()) {
            c592650N6e.LIZ(it2.next());
        }
        return c592650N6e.LIZIZ;
    }
}
