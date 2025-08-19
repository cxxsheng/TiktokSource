package X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* renamed from: X.185H, reason: invalid class name */
/* loaded from: classes39.dex */
public class C185H<V> extends AbstractMapBasedMultimap<K, V>.k.a implements ListIterator<V> {
    public final /* synthetic */ AbstractMapBasedMultimap.l d;

    public final ListIterator<V> LIZIZ() {
        LIZ();
        return (ListIterator) this.a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return LIZIZ().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return LIZIZ().nextIndex();
    }

    @Override // java.util.ListIterator
    public final V previous() {
        return LIZIZ().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return LIZIZ().previousIndex();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C185H(AbstractMapBasedMultimap.l lVar) {
        super();
        this.d = lVar;
    }

    @Override // java.util.ListIterator
    public final void set(V v) {
        LIZIZ().set(v);
    }

    @Override // java.util.ListIterator
    public final void add(V v) {
        boolean zIsEmpty = this.d.isEmpty();
        LIZIZ().add(v);
        AbstractMapBasedMultimap.l lVar = this.d;
        AbstractMapBasedMultimap.this.totalSize++;
        if (zIsEmpty) {
            lVar.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C185H(AbstractMapBasedMultimap.l lVar, int i) {
        super(((List) lVar.b).listIterator(i));
        this.d = lVar;
    }
}
