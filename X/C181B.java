package X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181B, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181B<E> extends AbstractPersistentList<E> implements C0FR3<E> {
    public static final C181B b = new C181B(new Object[0]);
    public final Object[] a;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.a.length;
    }

    @Override // X.InterfaceC394220FQz
    public final PersistentVectorBuilder builder() {
        return new PersistentVectorBuilder(this, null, this.a, 0);
    }

    public C181B(Object[] objArr) {
        this.a = objArr;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        return ArraysKt___ArraysKt.indexOf(this.a, obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        return ArraysKt___ArraysKt.lastIndexOf(this.a, obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final E get(int i) {
        AnonymousClass1819.LIZ(i, size());
        return (E) this.a[i];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator<E> listIterator(final int i) {
        AnonymousClass1819.LIZIZ(i, size());
        final Object[] objArr = this.a;
        final int size = size();
        return new C181H<T>(objArr, i, size) { // from class: X.181I
            public final T[] c;

            @Override // java.util.ListIterator, java.util.Iterator
            public final T next() {
                if (hasNext()) {
                    T[] tArr = this.c;
                    int i2 = this.a;
                    this.a = i2 + 1;
                    return tArr[i2];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public final T previous() {
                if (hasPrevious()) {
                    T[] tArr = this.c;
                    int i2 = this.a - 1;
                    this.a = i2;
                    return tArr[i2];
                }
                throw new NoSuchElementException();
            }

            {
                super(i, size);
                this.c = objArr;
            }
        };
    }

    @Override // X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> LIZJ(int i) {
        AnonymousClass1819.LIZ(i, size());
        if (size() == 1) {
            return b;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.a, size() - 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        ArraysKt.copyInto(this.a, objArrCopyOf, i, i + 1, size());
        return new C181B(objArrCopyOf);
    }

    @Override // java.util.Collection, java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> add(E e) {
        if (size() < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.a, size() + 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[size()] = e;
            return new C181B(objArrCopyOf);
        }
        Object[] objArr = new Object[32];
        objArr[0] = e;
        return new C181C(size() + 1, 0, this.a, objArr);
    }

    @Override // X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> LJFF(Function1<? super E, Boolean> function1) {
        Object[] objArrCopyOf = this.a;
        int size = size();
        int size2 = size();
        boolean z = false;
        for (int i = 0; i < size2; i++) {
            Object obj = this.a[i];
            if (function1.invoke(obj).booleanValue()) {
                if (!z) {
                    Object[] objArr = this.a;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
                    z = true;
                    size = i;
                }
            } else if (z) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        if (size == 0) {
            return b;
        }
        return new C181B(ArraysKt___ArraysJvmKt.copyOfRange(objArrCopyOf, 0, size));
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList, java.util.Collection, java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> addAll(Collection<? extends E> collection) {
        if (size() + collection.size() <= 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.a, size() + collection.size());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            int size = size();
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                objArrCopyOf[size] = it.next();
                size++;
            }
            return new C181B(objArrCopyOf);
        }
        PersistentVectorBuilder persistentVectorBuilderBuilder = builder();
        persistentVectorBuilderBuilder.addAll(collection);
        return persistentVectorBuilderBuilder.LIZ();
    }

    @Override // kotlin.collections.AbstractList, java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> set(int i, E e) {
        AnonymousClass1819.LIZ(i, size());
        Object[] objArr = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = e;
        return new C181B(objArrCopyOf);
    }

    @Override // java.util.List, X.InterfaceC394220FQz
    public final InterfaceC394220FQz<E> add(int i, E e) {
        AnonymousClass1819.LIZIZ(i, size());
        if (i == size()) {
            return add((C181B<E>) e);
        }
        if (size() < 32) {
            Object[] objArr = new Object[size() + 1];
            ArraysKt.copyInto$default(this.a, objArr, 0, 0, i, 6, (Object) null);
            ArraysKt.copyInto(this.a, objArr, i + 1, i, size());
            objArr[i] = e;
            return new C181B(objArr);
        }
        Object[] objArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        ArraysKt.copyInto(this.a, objArrCopyOf, i + 1, i, size() - 1);
        objArrCopyOf[i] = e;
        Object[] objArr3 = new Object[32];
        objArr3[0] = this.a[31];
        return new C181C(size() + 1, 0, objArrCopyOf, objArr3);
    }
}
