package androidx.collection;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MutableLongList extends LongList {
    public final void clear() {
        this._size = 0;
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public MutableLongList() {
        this(16);
    }

    public final void sort() {
        ArraysKt___ArraysJvmKt.sort(this.content, 0, this._size);
    }

    public final void sortDescending() {
        ArraysKt___ArraysKt.sortDescending(this.content, 0, this._size);
    }

    public MutableLongList(int i) {
        super(i);
    }

    public final void minusAssign(long j) {
        remove(j);
    }

    public final void plusAssign(long j) {
        add(j);
    }

    public final boolean addAll(LongList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return addAll(this._size, elements);
    }

    public final void plusAssign(LongList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean remove(long j) {
        int iIndexOf = indexOf(j);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
            return true;
        }
        return false;
    }

    public final boolean add(long j) {
        ensureCapacity(this._size + 1);
        long[] jArr = this.content;
        int i = this._size;
        jArr[i] = j;
        this._size = i + 1;
        return true;
    }

    public final boolean addAll(long[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return addAll(this._size, elements);
    }

    public final void ensureCapacity(int i) {
        long[] jArr = this.content;
        if (jArr.length < i) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i, (jArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.content = jArrCopyOf;
        }
    }

    public final void minusAssign(LongList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        long[] jArr = elements.content;
        int i = elements._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(jArr[i2]);
        }
    }

    public final void plusAssign(long[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean removeAll(long[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = this._size;
        for (long j : elements) {
            remove(j);
        }
        if (i == this._size) {
            return false;
        }
        return true;
    }

    public final void trim(int i) {
        int iMax = Math.max(i, this._size);
        long[] jArr = this.content;
        if (jArr.length > iMax) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.content = jArrCopyOf;
        }
    }

    public final void minusAssign(long[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        for (long j : elements) {
            remove(j);
        }
    }

    public final boolean removeAll(LongList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = this._size;
        int i2 = elements._size - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(elements.get(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        if (i != this._size) {
            return true;
        }
        return false;
    }

    public final long removeAt(int i) {
        if (i >= 0 && i < this._size) {
            long[] jArr = this.content;
            long j = jArr[i];
            int i2 = this._size;
            if (i != i2 - 1) {
                ArraysKt.copyInto(jArr, jArr, i, i + 1, i2);
            }
            this._size--;
            return j;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final boolean retainAll(LongList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = this._size;
        long[] jArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!elements.contains(jArr[i2])) {
                removeAt(i2);
            }
        }
        if (i != this._size) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        removeAt(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean retainAll(long[] r11) {
        /*
            r10 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r9 = r10._size
            long[] r8 = r10.content
            int r7 = r9 + (-1)
        Lb:
            r1 = 0
            r0 = -1
            if (r0 >= r7) goto L26
            r5 = r8[r7]
            int r4 = r11.length
            r3 = 0
        L13:
            if (r3 >= r4) goto L1d
            r1 = r11[r3]
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L23
            if (r3 >= 0) goto L20
        L1d:
            r10.removeAt(r7)
        L20:
            int r7 = r7 + (-1)
            goto Lb
        L23:
            int r3 = r3 + 1
            goto L13
        L26:
            int r0 = r10._size
            if (r9 == r0) goto L2b
            r1 = 1
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableLongList.retainAll(long[]):boolean");
    }

    public final long set(int i, long j) {
        if (i >= 0 && i < this._size) {
            long[] jArr = this.content;
            long j2 = jArr[i];
            jArr[i] = j;
            return j2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final void add(int i, long j) {
        if (i >= 0 && i <= this._size) {
            ensureCapacity(this._size + 1);
            long[] jArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(jArr, jArr, i + 1, i, i2);
            }
            jArr[i] = j;
            this._size++;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this._size);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final boolean addAll(int i, long[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (i >= 0 && i <= this._size) {
            if (elements.length == 0) {
                return false;
            }
            ensureCapacity(this._size + elements.length);
            long[] jArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(jArr, jArr, elements.length + i, i, i2);
            }
            ArraysKt.copyInto$default(elements, jArr, i, 0, 0, 12, (Object) null);
            this._size += elements.length;
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this._size);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final void removeRange(int i, int i2) {
        boolean z;
        if (i >= 0 && i <= this._size) {
            z = true;
        } else {
            z = false;
        }
        if (z && i2 >= 0 && i2 <= this._size) {
            if (i2 >= i) {
                if (i2 != i) {
                    int i3 = this._size;
                    if (i2 < i3) {
                        long[] jArr = this.content;
                        ArraysKt.copyInto(jArr, jArr, i, i2, i3);
                    }
                    this._size -= i2 - i;
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start (");
            sb.append(i);
            sb.append(") is more than end (");
            sb.append(i2);
            sb.append(')');
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Start (");
        sb2.append(i);
        sb2.append(") and end (");
        sb2.append(i2);
        sb2.append(") must be in 0..");
        sb2.append(this._size);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
    }

    public final boolean addAll(int i, LongList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (i >= 0 && i <= this._size) {
            if (elements.isEmpty()) {
                return false;
            }
            ensureCapacity(this._size + elements._size);
            long[] jArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(jArr, jArr, elements._size + i, i, i2);
            }
            ArraysKt.copyInto(elements.content, jArr, i, 0, elements._size);
            this._size += elements._size;
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this._size);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
