package X;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [E] */
/* renamed from: X.185x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212710185x<E> extends AbstractC212709185w<E> {
    public final /* synthetic */ AbstractC212711185y a;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<InterfaceC212706185t<E>> iterator() {
        return this.a.entryIterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.distinctElements();
    }

    public C212710185x(AbstractC212711185y abstractC212711185y) {
        this.a = abstractC212711185y;
    }
}
