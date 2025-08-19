package androidx.collection;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ObjectListKt {
    public static final Object[] EmptyArray = new Object[0];
    public static final ObjectList<Object> EmptyObjectList = new MutableObjectList(0);

    public static final <E> ObjectList<E> emptyObjectList() {
        ObjectList<E> objectList = (ObjectList<E>) EmptyObjectList;
        Intrinsics.checkNotNull(objectList, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
        return objectList;
    }

    public static final <E> MutableObjectList<E> mutableObjectListOf() {
        return new MutableObjectList<>(16);
    }

    public static final <E> ObjectList<E> objectListOf() {
        ObjectList<E> objectList = (ObjectList<E>) EmptyObjectList;
        Intrinsics.checkNotNull(objectList, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.objectListOf>");
        return objectList;
    }

    public static final <E> MutableObjectList<E> mutableObjectListOf(E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        MutableObjectList<E> mutableObjectList = new MutableObjectList<>(elements.length);
        mutableObjectList.plusAssign((Object[]) elements);
        return mutableObjectList;
    }

    public static final <E> MutableObjectList<E> mutableObjectListOf(E e) {
        MutableObjectList<E> mutableObjectList = new MutableObjectList<>(1);
        mutableObjectList.add(e);
        return mutableObjectList;
    }

    public static final <E> ObjectList<E> objectListOf(E e) {
        return mutableObjectListOf(e);
    }

    public static final <E> ObjectList<E> objectListOf(E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        MutableObjectList mutableObjectList = new MutableObjectList(elements.length);
        mutableObjectList.plusAssign((Object[]) elements);
        return mutableObjectList;
    }

    public static final <E> ObjectList<E> objectListOf(E e, E e2) {
        return mutableObjectListOf(e, e2);
    }

    public static final void checkIndex(List<?> list, int i) {
        int size = list.size();
        if (i >= 0 && i < size) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" is out of bounds. The list has ");
        sb.append(size);
        sb.append(" elements.");
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public static final <E> MutableObjectList<E> mutableObjectListOf(E e, E e2) {
        MutableObjectList<E> mutableObjectList = new MutableObjectList<>(2);
        mutableObjectList.add(e);
        mutableObjectList.add(e2);
        return mutableObjectList;
    }

    public static final <E> ObjectList<E> objectListOf(E e, E e2, E e3) {
        return mutableObjectListOf(e, e2, e3);
    }

    public static final void checkSubIndex(List<?> list, int i, int i2) {
        int size = list.size();
        if (i <= i2) {
            if (i >= 0) {
                if (i2 <= size) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toIndex (");
                sb.append(i2);
                sb.append(") is more than than the list size (");
                sb.append(size);
                sb.append(')');
                throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fromIndex (");
            sb2.append(i);
            sb2.append(") is less than 0.");
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Indices are out of order. fromIndex (");
        sb3.append(i);
        sb3.append(") is greater than toIndex (");
        sb3.append(i2);
        sb3.append(").");
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public static final <E> MutableObjectList<E> mutableObjectListOf(E e, E e2, E e3) {
        MutableObjectList<E> mutableObjectList = new MutableObjectList<>(3);
        mutableObjectList.add(e);
        mutableObjectList.add(e2);
        mutableObjectList.add(e3);
        return mutableObjectList;
    }
}
