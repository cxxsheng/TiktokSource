package androidx.collection;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MutableFloatList extends FloatList {
    public final void clear() {
        this._size = 0;
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public MutableFloatList() {
        this(16);
    }

    public final void sort() {
        ArraysKt___ArraysJvmKt.sort(this.content, 0, this._size);
    }

    public final void sortDescending() {
        ArraysKt___ArraysKt.sortDescending(this.content, 0, this._size);
    }

    public MutableFloatList(int i) {
        super(i);
    }

    public final void minusAssign(float f) {
        remove(f);
    }

    public final void plusAssign(float f) {
        add(f);
    }

    public final boolean addAll(float[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return addAll(this._size, elements);
    }

    public final void plusAssign(FloatList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean remove(float f) {
        int iIndexOf = indexOf(f);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
            return true;
        }
        return false;
    }

    public final boolean add(float f) {
        ensureCapacity(this._size + 1);
        float[] fArr = this.content;
        int i = this._size;
        fArr[i] = f;
        this._size = i + 1;
        return true;
    }

    public final boolean addAll(FloatList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return addAll(this._size, elements);
    }

    public final void ensureCapacity(int i) {
        float[] fArr = this.content;
        if (fArr.length < i) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Math.max(i, (fArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
            this.content = fArrCopyOf;
        }
    }

    public final void minusAssign(float[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        for (float f : elements) {
            remove(f);
        }
    }

    public final void plusAssign(float[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean removeAll(FloatList elements) {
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
        float[] fArr = this.content;
        if (fArr.length > iMax) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, iMax);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
            this.content = fArrCopyOf;
        }
    }

    public final void minusAssign(FloatList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        float[] fArr = elements.content;
        int i = elements._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(fArr[i2]);
        }
    }

    public final boolean removeAll(float[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = this._size;
        for (float f : elements) {
            remove(f);
        }
        if (i == this._size) {
            return false;
        }
        return true;
    }

    public final float removeAt(int i) {
        if (i >= 0 && i < this._size) {
            float[] fArr = this.content;
            float f = fArr[i];
            int i2 = this._size;
            if (i != i2 - 1) {
                ArraysKt.copyInto(fArr, fArr, i, i + 1, i2);
            }
            this._size--;
            return f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final boolean retainAll(FloatList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i = this._size;
        float[] fArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!elements.contains(fArr[i2])) {
                removeAt(i2);
            }
        }
        if (i != this._size) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        removeAt(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean retainAll(float[] r8) {
        /*
            r7 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r6 = r7._size
            float[] r5 = r7.content
            int r4 = r6 + (-1)
        Lb:
            r1 = 0
            r0 = -1
            if (r0 >= r4) goto L26
            r3 = r5[r4]
            int r2 = r8.length
            r1 = 0
        L13:
            if (r1 >= r2) goto L1d
            r0 = r8[r1]
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L23
            if (r1 >= 0) goto L20
        L1d:
            r7.removeAt(r4)
        L20:
            int r4 = r4 + (-1)
            goto Lb
        L23:
            int r1 = r1 + 1
            goto L13
        L26:
            int r0 = r7._size
            if (r6 == r0) goto L2b
            r1 = 1
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableFloatList.retainAll(float[]):boolean");
    }

    public final float set(int i, float f) {
        if (i >= 0 && i < this._size) {
            float[] fArr = this.content;
            float f2 = fArr[i];
            fArr[i] = f;
            return f2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this._size - 1);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final void add(int i, float f) {
        if (i >= 0 && i <= this._size) {
            ensureCapacity(this._size + 1);
            float[] fArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(fArr, fArr, i + 1, i, i2);
            }
            fArr[i] = f;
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

    public final boolean addAll(int i, float[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (i >= 0 && i <= this._size) {
            if (elements.length == 0) {
                return false;
            }
            ensureCapacity(this._size + elements.length);
            float[] fArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(fArr, fArr, elements.length + i, i, i2);
            }
            ArraysKt.copyInto$default(elements, fArr, i, 0, 0, 12, (Object) null);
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
                        float[] fArr = this.content;
                        ArraysKt.copyInto(fArr, fArr, i, i2, i3);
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

    public final boolean addAll(int i, FloatList elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (i >= 0 && i <= this._size) {
            if (elements.isEmpty()) {
                return false;
            }
            ensureCapacity(this._size + elements._size);
            float[] fArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                ArraysKt.copyInto(fArr, fArr, elements._size + i, i, i2);
            }
            ArraysKt.copyInto(elements.content, fArr, i, 0, elements._size);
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
