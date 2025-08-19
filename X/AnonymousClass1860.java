package X;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [E] */
/* renamed from: X.1860, reason: invalid class name */
/* loaded from: classes39.dex */
public class AnonymousClass1860<E> extends AbstractC212712185z<E> {
    public final /* synthetic */ AbstractC212711185y a;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return this.a.elementIterator();
    }

    public AnonymousClass1860(AbstractC212711185y abstractC212711185y) {
        this.a = abstractC212711185y;
    }
}
