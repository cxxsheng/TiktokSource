package X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSortedSet;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: X.186F, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C186F<E> extends C186E<E> {
    public final Comparator<? super E> LJFF;

    @Override // X.C186E
    public final C186E LJ(Iterator it) {
        throw null;
    }

    @Override // X.C186E
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedSet<E> LJFF() {
        ImmutableSortedSet<E> immutableSortedSetConstruct = ImmutableSortedSet.construct(this.LJFF, this.LIZIZ, this.LIZ);
        this.LIZIZ = immutableSortedSetConstruct.size();
        this.LIZJ = true;
        return immutableSortedSetConstruct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C186E
    public final C186E LIZLLL(Object obj) {
        super.LIZLLL(obj);
        return this;
    }

    public final void LJI(Iterator it) {
        super.LJ(it);
    }

    public C186F(Comparator<? super E> comparator) {
        Preconditions.checkNotNull(comparator);
        this.LJFF = comparator;
    }
}
