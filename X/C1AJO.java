package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1AJO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AJO<T> extends AbstractList<T> {
    public static final List j = new ArrayList();
    public int a;
    public final ArrayList<List<T>> b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a + this.f + this.c;
    }

    public C1AJO() {
        this.b = new ArrayList<>();
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 1;
        this.h = 0;
        this.i = 0;
    }

    public final int LIZLLL() {
        int i = this.a;
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            List<T> list = this.b.get(i2);
            if (list != null && list != j) {
                break;
            }
            i += this.g;
        }
        return i;
    }

    public final int LJ() {
        int i = this.c;
        for (int size = this.b.size() - 1; size >= 0; size--) {
            List<T> list = this.b.get(size);
            if (list != null && list != j) {
                break;
            }
            i += this.g;
        }
        return i;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leading ");
        sb.append(this.a);
        sb.append(", storage ");
        sb.append(this.f);
        sb.append(", trailing ");
        sb.append(this.c);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        for (int i = 0; i < this.b.size(); i++) {
            sb2.append(" ");
            sb2.append(this.b.get(i));
        }
        return sb2.toString();
    }

    public C1AJO(C1AJO<T> c1ajo) {
        this.a = c1ajo.a;
        this.b = new ArrayList<>(c1ajo.b);
        this.c = c1ajo.c;
        this.d = c1ajo.d;
        this.e = c1ajo.e;
        this.f = c1ajo.f;
        this.g = c1ajo.g;
        this.h = c1ajo.h;
        this.i = c1ajo.i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i) {
        if (i >= 0 && i < size()) {
            int i2 = i - this.a;
            if (i2 >= 0 && i2 < this.f) {
                int i3 = this.g;
                int i4 = 0;
                if (i3 > 0) {
                    i4 = i2 / i3;
                    i2 %= i3;
                } else {
                    int size = this.b.size();
                    while (i4 < size) {
                        int size2 = this.b.get(i4).size();
                        if (size2 > i2) {
                            break;
                        }
                        i2 -= size2;
                        i4++;
                    }
                }
                List<T> list = this.b.get(i4);
                if (list != null && list.size() != 0) {
                    return list.get(i2);
                }
            }
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index: ");
        sb.append(i);
        sb.append(", Size: ");
        sb.append(size());
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final boolean LJI(int i, int i2) {
        List<T> list;
        int i3 = this.a / i;
        if (i2 < i3 || i2 >= this.b.size() + i3 || (list = this.b.get(i2 - i3)) == null || list == j) {
            return false;
        }
        return true;
    }

    public final void LIZ(int i, int i2) {
        int i3;
        int i4 = this.a / this.g;
        if (i < i4) {
            int i5 = 0;
            while (true) {
                i3 = i4 - i;
                if (i5 >= i3) {
                    break;
                }
                this.b.add(0, null);
                i5++;
            }
            int i6 = i3 * this.g;
            this.f += i6;
            this.a -= i6;
        } else {
            i = i4;
        }
        if (i2 >= this.b.size() + i) {
            int iMin = Math.min(this.c, ((i2 + 1) - (this.b.size() + i)) * this.g);
            for (int size = this.b.size(); size <= i2 - i; size++) {
                ArrayList<List<T>> arrayList = this.b;
                arrayList.add(arrayList.size(), null);
            }
            this.f += iMin;
            this.c -= iMin;
        }
    }

    public final void LJIIIIZZ(int i, List list, C1AJN c1ajn) {
        boolean z;
        int size = list.size();
        if (size != this.g) {
            int size2 = size();
            int i2 = this.g;
            if (i == size2 - (size2 % i2) && size < i2) {
                z = true;
            } else {
                z = false;
            }
            if (this.c == 0 && this.b.size() == 1 && size > this.g) {
                this.g = size;
            } else if (!z) {
                throw new IllegalArgumentException("page introduces incorrect tiling");
            }
        }
        int i3 = i / this.g;
        LIZ(i3, i3);
        int i4 = i3 - (this.a / this.g);
        List<T> list2 = this.b.get(i4);
        if (list2 != null && list2 != j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid position ");
            sb.append(i);
            sb.append(": data already loaded");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        this.b.set(i4, list);
        this.e += size;
        if (c1ajn != null) {
            c1ajn.LJIILLIIL(i, size);
        }
    }

    public final void LJII(int i, int i2, int i3, List list) {
        this.a = i;
        this.b.clear();
        this.b.add(list);
        this.c = i2;
        this.d = i3;
        int size = list.size();
        this.e = size;
        this.f = size;
        this.g = list.size();
        this.h = 0;
        this.i = 0;
    }
}
