package X;

import com.google.common.base.Predicate;
import com.google.common.collect.AbstractIterator;
import java.util.Iterator;

/* renamed from: X.186l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212724186l extends AbstractIterator<Object> {
    public final /* synthetic */ Iterator c;
    public final /* synthetic */ Predicate d;

    @Override // com.google.common.collect.AbstractIterator
    public final Object LIZ() {
        while (this.c.hasNext()) {
            Object next = this.c.next();
            if (this.d.apply(next)) {
                return next;
            }
        }
        this.a = AbstractIterator.State.DONE;
        return null;
    }

    public C212724186l(Iterator it, Predicate predicate) {
        this.c = it;
        this.d = predicate;
    }
}
