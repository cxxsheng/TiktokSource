package X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public interface InterfaceC394220FQz<E> extends C0FR3<E>, Collection, KMappedMarker {
    InterfaceC394220FQz<E> LIZJ(int i);

    InterfaceC394220FQz<E> LJFF(Function1<? super E, Boolean> function1);

    @Override // java.util.List
    InterfaceC394220FQz<E> add(int i, E e);

    @Override // java.util.List, java.util.Collection
    InterfaceC394220FQz<E> add(E e);

    @Override // java.util.List, java.util.Collection
    InterfaceC394220FQz<E> addAll(Collection<? extends E> collection);

    PersistentVectorBuilder builder();

    @Override // java.util.List, java.util.Collection
    InterfaceC394220FQz<E> remove(E e);

    @Override // java.util.List, java.util.Collection
    InterfaceC394220FQz<E> removeAll(Collection<? extends E> collection);

    @Override // java.util.List
    InterfaceC394220FQz<E> set(int i, E e);
}
