package androidx.collection;

import kotlin.collections.ArraysKt;

/* loaded from: classes27.dex */
public final class RenamedCircularIntArray {
    public int capacityBitmask;
    public int[] elements;
    public int head;
    public int tail;

    public RenamedCircularIntArray() {
        this(8);
    }

    public final void clear() {
        this.tail = this.head;
    }

    public final boolean isEmpty() {
        if (this.head == this.tail) {
            return true;
        }
        return false;
    }

    public final int size() {
        return (this.tail - this.head) & this.capacityBitmask;
    }

    public final int getFirst() {
        int i = this.head;
        if (i != this.tail) {
            return this.elements[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int getLast() {
        int i = this.head;
        int i2 = this.tail;
        if (i != i2) {
            return this.elements[(i2 - 1) & this.capacityBitmask];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int popFirst() {
        int i = this.head;
        if (i != this.tail) {
            int i2 = this.elements[i];
            this.head = (i + 1) & this.capacityBitmask;
            return i2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int popLast() {
        int i = this.head;
        int i2 = this.tail;
        if (i != i2) {
            int i3 = this.capacityBitmask & (i2 - 1);
            int i4 = this.elements[i3];
            this.tail = i3;
            return i4;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private final void doubleCapacity() {
        int[] iArr = this.elements;
        int length = iArr.length;
        int i = this.head;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 >= 0) {
            int[] iArr2 = new int[i3];
            ArraysKt.copyInto(iArr, iArr2, 0, i, length);
            ArraysKt.copyInto(this.elements, iArr2, i2, 0, this.head);
            this.elements = iArr2;
            this.head = 0;
            this.tail = length;
            this.capacityBitmask = i3 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public final void addFirst(int i) {
        int i2 = (this.head - 1) & this.capacityBitmask;
        this.head = i2;
        this.elements[i2] = i;
        if (i2 == this.tail) {
            doubleCapacity();
        }
    }

    public final void addLast(int i) {
        int[] iArr = this.elements;
        int i2 = this.tail;
        iArr[i2] = i;
        int i3 = this.capacityBitmask & (i2 + 1);
        this.tail = i3;
        if (i3 == this.head) {
            doubleCapacity();
        }
    }

    public final int get(int i) {
        if (i >= 0 && i < size()) {
            return this.elements[this.capacityBitmask & (this.head + i)];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void removeFromEnd(int i) {
        if (i <= 0) {
            return;
        }
        if (i <= size()) {
            this.tail = this.capacityBitmask & (this.tail - i);
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void removeFromStart(int i) {
        if (i <= 0) {
            return;
        }
        if (i <= size()) {
            this.head = this.capacityBitmask & (this.head + i);
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public RenamedCircularIntArray(int i) {
        if (i >= 1) {
            if (i <= 1073741824) {
                i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
                this.capacityBitmask = i - 1;
                this.elements = new int[i];
                return;
            }
            "capacity must be <= 2^30".toString();
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        "capacity must be >= 1".toString();
        throw new IllegalArgumentException("capacity must be >= 1");
    }
}
