package X;

import com.bytedance.android.anya.MVIState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.17eA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21120317eA<T extends MVIState<?>> implements InterfaceC21120617eD<T>, List<T>, KMutableList {
    public Function0<Unit> a;
    public final List<T> b;
    public final List<AbstractC21114417dD> c;

    public C21120317eA() {
        this(null);
    }

    @Override // java.util.List
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final T get(int i) {
        T t2 = this.b.get(i);
        Intrinsics.checkExpressionValueIsNotNull(t2, "get(...)");
        return t2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        return this.b.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        return this.b.retainAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    /* renamed from: X.17eA$a */
    public class a<T extends MVIState<?>, ITR extends Iterator<? extends T>> implements Iterator<T>, KMutableIterator {
        public int a = -1;
        public final ITR b;
        public int c;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.c;
            this.a = i;
            this.c = i + 1;
            return this.b.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            C21120317eA.this.LJI(new C21120117e8(this.a));
            this.c = this.a;
            this.a = -1;
            this.b.remove();
        }

        public a(ITR itr, int i) {
            this.b = itr;
            this.c = i;
        }
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.b.size();
    }

    public final Function0<Unit> LIZLLL() {
        Function0<Unit> function0 = this.a;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onChange");
        }
        return function0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        LJI(C21115617dP.LIZJ);
        this.b.clear();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this.b.iterator(), 0);
    }

    public final void LJ(int i) {
        LJI(new C21115917dS(i));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof MVIState) {
            return this.b.contains(obj);
        }
        return false;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof MVIState) {
            return this.b.indexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof MVIState) {
            return this.b.lastIndexOf(obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new C21120517eC(this, this.b.listIterator(i), i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        LJI(new C21120117e8(i));
        return this.b.remove(i);
    }

    public C21120317eA(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf;
        if ((obj instanceof MVIState) && (iIndexOf = indexOf(obj)) >= 0) {
            LJI(new C21120117e8(iIndexOf));
            this.b.remove(iIndexOf);
            return true;
        }
        return false;
    }

    public final void LJI(AbstractC21114417dD abstractC21114417dD) {
        Function0<Unit> function0 = this.a;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onChange");
        }
        function0.invoke();
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) this.c);
        C21115617dP c21115617dP = C21115617dP.LIZJ;
        if (Intrinsics.areEqual(objFirstOrNull, c21115617dP)) {
            return;
        }
        if (Intrinsics.areEqual(abstractC21114417dD, c21115617dP)) {
            this.c.clear();
            this.c.add(c21115617dP);
        } else {
            this.c.add(abstractC21114417dD);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        MVIState mVIState = (MVIState) obj;
        Function0<Unit> function0 = this.a;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onChange");
        }
        mVIState.notifyParentNodeChange = function0;
        LJI(new C21120217e9(this.b.size()));
        return this.b.add(mVIState);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        Iterator it = CollectionsKt___CollectionsKt.toSet(collection).iterator();
        while (it.hasNext()) {
            int iIndexOf = this.b.indexOf(it.next());
            if (iIndexOf >= 0) {
                LJI(new C21120117e8(iIndexOf));
            }
        }
        return this.b.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            MVIState mVIState = (MVIState) it.next();
            Function0<Unit> function0 = this.a;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onChange");
            }
            mVIState.notifyParentNodeChange = function0;
        }
        LJI(new C21120217e9(this.b.size(), collection.size()));
        return this.b.addAll(collection);
    }

    @Override // X.InterfaceC21120617eD
    public final boolean LJJ(List<? extends T> list) {
        boolean z;
        if (this.b.size() != list.size()) {
            z = true;
        } else {
            z = false;
        }
        int iMin = Math.min(this.b.size(), list.size());
        for (int i = 0; i < iMin; i++) {
            C21117717dk.LIZ(this.b.get(i), list.get(i));
            LJI(new C21115917dS(i));
            if (!z && !(!this.b.get(i).modifiedProperties.isEmpty())) {
                z = false;
            } else {
                z = true;
            }
        }
        if (list.size() > this.b.size()) {
            addAll(list.subList(this.b.size(), list.size()));
        } else if (list.size() < this.b.size()) {
            ((C21120417eB) subList(list.size(), this.b.size())).clear();
            return z;
        }
        return z;
    }

    @Override // java.util.List
    public final List<T> subList(int i, int i2) {
        return new C21120417eB(this, this.b.subList(i, i2), i);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        MVIState mVIState = (MVIState) obj;
        Function0<Unit> function0 = this.a;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onChange");
        }
        mVIState.notifyParentNodeChange = function0;
        LJI(new C21120217e9(i));
        this.b.add(i, mVIState);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        MVIState mVIState = (MVIState) obj;
        Function0<Unit> function0 = this.a;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onChange");
        }
        mVIState.notifyParentNodeChange = function0;
        LJI(new C21119617e3(i));
        return this.b.set(i, mVIState);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            MVIState mVIState = (MVIState) it.next();
            Function0<Unit> function0 = this.a;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onChange");
            }
            mVIState.notifyParentNodeChange = function0;
        }
        LJI(new C21120217e9(i, collection.size()));
        return this.b.addAll(i, collection);
    }
}
