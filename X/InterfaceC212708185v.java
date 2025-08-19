package X;

import java.util.Collection;
import java.util.Set;

/* renamed from: X.185v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC212708185v<E> extends Collection<E> {
    int add(E e, int i);

    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    int count(Object obj);

    Set<E> elementSet();

    Set<InterfaceC212706185t<E>> entrySet();

    int remove(Object obj, int i);

    @Override // java.util.Collection
    boolean remove(Object obj);

    int setCount(E e, int i);

    boolean setCount(E e, int i, int i2);

    int size();
}
