package androidx.collection;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MutableIntList extends IntList {
    public final void clear() {
        this._size = 0;
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public MutableIntList() {
        this(16);
    }

    public final void sort() {
        ArraysKt___ArraysJvmKt.sort(this.content, 0, this._size);
    }

    public final void sortDescending() {
        ArraysKt___ArraysKt.sortDescending(this.content, 0, this._size);
    }

    public MutableIntList(int i) {
        super(i);
    }

    public final void minusAssign(int i) {
        remove(i);
    }

    public final void plusAssign(int i) {
        add(i);
    }

    public final boolean addAll(int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return addAll(this._size, elements);
    }

    public final void plusAssign(int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean remove(int i) {
        int iIndexOf = indexOf(i);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
            return true;
        }
        return false;
    }

    public final boolean add(int i) {
        ensureCapacity(this._size + 1);
        int[] iArr = this.content;
        int i2 = this._size;
        iArr[i2] = i;
        this._size = i2 + 1;
        return true;
    }

    public final boolean addAll(IntList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return addAll(this._size, elements);
    }

    public final void ensureCapacity(int i) {
        int[] iArr = this.content;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.content = iArrCopyOf;
        }
    }

    public final void minusAssign(int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        for (int i : elements) {
            remove(i);
        }
    }

    public final void plusAssign(IntList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean removeAll(IntList elements) {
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

    public final void trim(int i) {
        int iMax = Math.max(i, this._size);
        int[] iArr = this.content;
        if (iArr.length > iMax) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.content = iArrCopyOf;
        }
    }

    public final void minusAssign(IntList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int[] iArr = elements.content;
        int i = elements._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(iArr[i2]);
        }
    }

    public final boolean removeAll(int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = this._size;
        for (int i2 : elements) {
            remove(i2);
        }
        if (i == this._size) {
            return false;
        }
        return true;
    }

    public final int removeAt(int i) {
        if (i >= 0 && i < this._size) {
            int[] iArr = this.content;
            int i2 = iArr[i];
            int i3 = this._size;
            if (i != i3 - 1) {
                ArraysKt.copyInto(iArr, iArr, i, i + 1, i3);
            }
            this._size--;
            return i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final boolean retainAll(IntList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = this._size;
        int[] iArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!elements.contains(iArr[i2])) {
                removeAt(i2);
            }
        }
        if (i != this._size) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        removeAt(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean retainAll(int[] r8) {
        /*
            r7 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r6 = r7._size
            int[] r5 = r7.content
            int r4 = r6 + (-1)
        Lb:
            r1 = 0
            r0 = -1
            if (r0 >= r4) goto L24
            r3 = r5[r4]
            int r2 = r8.length
            r1 = 0
        L13:
            if (r1 >= r2) goto L1b
            r0 = r8[r1]
            if (r0 != r3) goto L21
            if (r1 >= 0) goto L1e
        L1b:
            r7.removeAt(r4)
        L1e:
            int r4 = r4 + (-1)
            goto Lb
        L21:
            int r1 = r1 + 1
            goto L13
        L24:
            int r0 = r7._size
            if (r6 == r0) goto L29
            r1 = 1
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableIntList.retainAll(int[]):boolean");
    }

    public final int set(int i, int i2) {
        if (i >= 0 && i < this._size) {
            int[] iArr = this.content;
            int i3 = iArr[i];
            iArr[i] = i2;
            return i3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final void add(int i, int i2) {
        if (i >= 0 && i <= this._size) {
            ensureCapacity(this._size + 1);
            int[] iArr = this.content;
            int i3 = this._size;
            if (i != i3) {
                ArraysKt.copyInto(iArr, iArr, i + 1, i, i3);
            }
            iArr[i] = i2;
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

    public final boolean addAll(int i, int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (i >= 0 && i <= this._size) {
            if (elements.length == 0) {
                return false;
            }
            ensureCapacity(this._size + elements.length);
            int[] iArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(iArr, iArr, elements.length + i, i, i2);
            }
            ArraysKt.copyInto$default(elements, iArr, i, 0, 0, 12, (Object) null);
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
                        int[] iArr = this.content;
                        ArraysKt.copyInto(iArr, iArr, i, i2, i3);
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

    public final boolean addAll(int i, IntList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (i >= 0 && i <= this._size) {
            if (elements.isEmpty()) {
                return false;
            }
            ensureCapacity(this._size + elements._size);
            int[] iArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(iArr, iArr, elements._size + i, i, i2);
            }
            ArraysKt.copyInto(elements.content, iArr, i, 0, elements._size);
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
