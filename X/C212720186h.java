package X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Iterator;

/* renamed from: X.186h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212720186h extends AbstractC212719186g<Object> {
    public final /* synthetic */ Iterable b;
    public final /* synthetic */ Predicate c;

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        Iterator it = this.b.iterator();
        Predicate predicate = this.c;
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(predicate);
        return new C212724186l(it, predicate);
    }

    public C212720186h(Iterable iterable, Predicate predicate) {
        this.b = iterable;
        this.c = predicate;
    }
}
