package androidx.collection;

import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes39.dex */
public final class SparseArrayKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: androidx.collection.SparseArrayKt$valueIterator$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2426671<T> implements Iterator<T>, KMappedMarker {
        public final /* synthetic */ RenamedSparseArrayCompat<T> $this_valueIterator;
        public int index;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.index < this.$this_valueIterator.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            RenamedSparseArrayCompat<T> renamedSparseArrayCompat = this.$this_valueIterator;
            int i = this.index;
            this.index = i + 1;
            return renamedSparseArrayCompat.valueAt(i);
        }

        public final void setIndex(int i) {
            this.index = i;
        }

        public C2426671(RenamedSparseArrayCompat<T> renamedSparseArrayCompat) {
            this.$this_valueIterator = renamedSparseArrayCompat;
        }
    }

    public static final <T> int getSize(RenamedSparseArrayCompat<T> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        return renamedSparseArrayCompat.size();
    }

    public static final <T> boolean isNotEmpty(RenamedSparseArrayCompat<T> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        return !renamedSparseArrayCompat.isEmpty();
    }

    public static final <T> IntIterator keyIterator(final RenamedSparseArrayCompat<T> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        return new IntIterator() { // from class: androidx.collection.SparseArrayKt.keyIterator.1
            public int index;

            public final int getIndex() {
                return this.index;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.index < renamedSparseArrayCompat.size()) {
                    return true;
                }
                return false;
            }

            @Override // kotlin.collections.IntIterator
            public int nextInt() {
                RenamedSparseArrayCompat<T> renamedSparseArrayCompat2 = renamedSparseArrayCompat;
                int i = this.index;
                this.index = i + 1;
                return renamedSparseArrayCompat2.keyAt(i);
            }

            public final void setIndex(int i) {
                this.index = i;
            }
        };
    }

    public static final <T> Iterator<T> valueIterator(RenamedSparseArrayCompat<T> renamedSparseArrayCompat) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        return new C2426671(renamedSparseArrayCompat);
    }

    public static final <T> boolean contains(RenamedSparseArrayCompat<T> renamedSparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        return renamedSparseArrayCompat.containsKey(i);
    }

    public static final <T> RenamedSparseArrayCompat<T> plus(RenamedSparseArrayCompat<T> renamedSparseArrayCompat, RenamedSparseArrayCompat<T> other) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        RenamedSparseArrayCompat<T> renamedSparseArrayCompat2 = new RenamedSparseArrayCompat<>(renamedSparseArrayCompat.size() + other.size());
        renamedSparseArrayCompat2.putAll(renamedSparseArrayCompat);
        renamedSparseArrayCompat2.putAll(other);
        return renamedSparseArrayCompat2;
    }

    public static final <T> void forEach(RenamedSparseArrayCompat<T> renamedSparseArrayCompat, Function2<? super Integer, ? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int size = renamedSparseArrayCompat.size();
        for (int i = 0; i < size; i++) {
            action.invoke(Integer.valueOf(renamedSparseArrayCompat.keyAt(i)), renamedSparseArrayCompat.valueAt(i));
        }
    }

    public static final <T> T getOrDefault(RenamedSparseArrayCompat<T> renamedSparseArrayCompat, int i, T t2) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        return renamedSparseArrayCompat.get(i, t2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean remove(RenamedSparseArrayCompat renamedSparseArrayCompat, int i, Object obj) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        return renamedSparseArrayCompat.remove(i, obj);
    }

    public static final <T> void set(RenamedSparseArrayCompat<T> renamedSparseArrayCompat, int i, T t2) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        renamedSparseArrayCompat.put(i, t2);
    }

    public static final <T> T getOrElse(RenamedSparseArrayCompat<T> renamedSparseArrayCompat, int i, Function0<? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter(renamedSparseArrayCompat, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t2 = renamedSparseArrayCompat.get(i);
        if (t2 == null) {
            return defaultValue.invoke();
        }
        return t2;
    }
}
