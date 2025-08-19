package androidx.paging;

import X.C1AJ8;
import X.C1AJC;
import X.C1AJF;
import X.C1AJM;
import X.C1AJO;
import X.C1AJV;
import X.C1AJW;
import X.C1AJX;
import androidx.paging.ContiguousPagedList;
import androidx.paging.PageResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes42.dex */
public final class ContiguousPagedList<K, V> extends PagedList<V> {
    public final C1AJC<K, V> p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f5096t;
    public final C1AJM u;

    @Override // androidx.paging.PagedList
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // androidx.paging.PagedList
    public final C1AJ8<?, V> LJII() {
        return this.p;
    }

    @Override // androidx.paging.PagedList
    public final Object LJIIIIZZ() {
        return this.p.LJIIL(this.f);
    }

    public final void LJJIFFI() {
        if (this.r != 0) {
            return;
        }
        this.r = 1;
        C1AJO<T> c1ajo = this.e;
        final int i = ((c1ajo.a + c1ajo.f) - 1) + c1ajo.d;
        final Object obj = ((List) c1ajo.b.get(r1.size() - 1)).get(r1.size() - 1);
        this.b.execute(new Runnable() { // from class: X.1AJS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.LJIIJ()) {
                    return;
                }
                if (this.c.p.LJII()) {
                    this.c.LJ();
                } else {
                    ContiguousPagedList contiguousPagedList = this.c;
                    contiguousPagedList.p.LJIIIZ(i, contiguousPagedList.d.LIZ, contiguousPagedList.a, contiguousPagedList.u);
                }
            }
        });
    }

    public final void LJJII() {
        if (this.q != 0) {
            return;
        }
        this.q = 1;
        C1AJO<T> c1ajo = this.e;
        final int i = c1ajo.a + c1ajo.d;
        final Object obj = ((List) c1ajo.b.get(0)).get(0);
        this.b.execute(new Runnable() { // from class: X.1AJR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.LJIIJ()) {
                    return;
                }
                if (this.c.p.LJII()) {
                    this.c.LJ();
                } else {
                    ContiguousPagedList contiguousPagedList = this.c;
                    contiguousPagedList.p.LJIIJ(i, contiguousPagedList.d.LIZ, contiguousPagedList.a, contiguousPagedList.u);
                }
            }
        });
    }

    @Override // androidx.paging.PagedList
    public final void LJIILJJIL(int i) {
        int i2 = this.d.LIZIZ;
        C1AJO<T> c1ajo = this.e;
        int i3 = c1ajo.a;
        int i4 = i2 - (i - i3);
        int i5 = ((i + i2) + 1) - (i3 + c1ajo.f);
        int iMax = Math.max(i4, this.s);
        this.s = iMax;
        if (iMax > 0) {
            LJJII();
        }
        int iMax2 = Math.max(i5, this.f5096t);
        this.f5096t = iMax2;
        if (iMax2 > 0) {
            LJJIFFI();
        }
    }

    @Override // androidx.paging.PagedList
    public final void LJI(PagedList<V> pagedList, C1AJX c1ajx) {
        C1AJO<V> c1ajo = pagedList.e;
        C1AJO<T> c1ajo2 = this.e;
        int i = c1ajo2.i - c1ajo.i;
        int i2 = c1ajo2.h - c1ajo.h;
        int i3 = c1ajo.c;
        int i4 = c1ajo.a;
        if (!c1ajo.isEmpty() && i >= 0 && i2 >= 0 && this.e.c == Math.max(i3 - i, 0) && this.e.a == Math.max(i4 - i2, 0) && this.e.f == c1ajo.f + i + i2) {
            if (i != 0) {
                int iMin = Math.min(i3, i);
                int i5 = i - iMin;
                int i6 = c1ajo.a + c1ajo.f;
                if (iMin != 0) {
                    c1ajx.LIZ(i6, iMin);
                }
                if (i5 != 0) {
                    c1ajx.LIZIZ(i6 + iMin, i5);
                }
            }
            if (i2 != 0) {
                int iMin2 = Math.min(i4, i2);
                int i7 = i2 - iMin2;
                if (iMin2 != 0) {
                    c1ajx.LIZ(i4, iMin2);
                }
                if (i7 != 0) {
                    c1ajx.LIZIZ(0, i7);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid snapshot provided - doesn't appear to be a snapshot of this PagedList");
    }

    public final void LJIL(int i, int i2, int i3) {
        int i4 = (this.f5096t - i2) - i3;
        this.f5096t = i4;
        this.r = 0;
        if (i4 > 0) {
            LJJIFFI();
        }
        LJIILLIIL(i, i2);
        LJIIZILJ(i + i2, i3);
    }

    public final void LJJI(int i, int i2, int i3) {
        int i4 = (this.s - i2) - i3;
        this.s = i4;
        this.q = 0;
        if (i4 > 0) {
            LJJII();
        }
        LJIILLIIL(i, i2);
        LJIIZILJ(0, i3);
        this.f += i3;
        this.k += i3;
        this.l += i3;
    }

    public ContiguousPagedList(C1AJC<K, V> c1ajc, Executor executor, Executor executor2, C1AJV<V> c1ajv, C1AJW c1ajw, K k, int i) {
        super(new C1AJO(), executor, executor2, c1ajv, c1ajw);
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.f5096t = 0;
        C1AJF<V> c1ajf = new C1AJF<V>() { // from class: X.1AJM
            @Override // X.C1AJF
            public final void LIZ(int i2, PageResult<V> pageResult) {
                boolean z;
                boolean z2;
                pageResult.getClass();
                boolean z3 = true;
                if (pageResult == PageResult.LJFF) {
                    this.LIZ.LJ();
                    return;
                }
                if (this.LIZ.LJIIJ()) {
                    return;
                }
                List<V> list = pageResult.LIZ;
                if (i2 == 0) {
                    ContiguousPagedList contiguousPagedList = this.LIZ;
                    C1AJO<T> c1ajo = contiguousPagedList.e;
                    c1ajo.LJII(pageResult.LIZIZ, pageResult.LIZJ, pageResult.LIZLLL, list);
                    contiguousPagedList.LJIIZILJ(0, c1ajo.size());
                    int i3 = contiguousPagedList.e.a;
                    contiguousPagedList.getClass();
                    ContiguousPagedList contiguousPagedList2 = this.LIZ;
                    if (contiguousPagedList2.f == -1) {
                        contiguousPagedList2.f = pageResult.LIZIZ + pageResult.LIZLLL + (list.size() / 2);
                    }
                } else {
                    this.LIZ.getClass();
                    if (i2 == 1) {
                        ContiguousPagedList contiguousPagedList3 = this.LIZ;
                        C1AJO<T> c1ajo2 = contiguousPagedList3.e;
                        c1ajo2.getClass();
                        int size = list.size();
                        if (size == 0) {
                            contiguousPagedList3.r = 2;
                        } else {
                            if (c1ajo2.g > 0) {
                                int size2 = ((List) c1ajo2.b.get(r3.size() - 1)).size();
                                int i4 = c1ajo2.g;
                                if (size2 != i4 || size > i4) {
                                    c1ajo2.g = -1;
                                }
                            }
                            c1ajo2.b.add(list);
                            c1ajo2.e += size;
                            c1ajo2.f += size;
                            int iMin = Math.min(c1ajo2.c, size);
                            int i5 = size - iMin;
                            if (iMin != 0) {
                                c1ajo2.c -= iMin;
                            }
                            c1ajo2.i += size;
                            contiguousPagedList3.LJIL((c1ajo2.a + c1ajo2.f) - size, iMin, i5);
                        }
                    } else if (i2 == 2) {
                        ContiguousPagedList contiguousPagedList4 = this.LIZ;
                        C1AJO<T> c1ajo3 = contiguousPagedList4.e;
                        c1ajo3.getClass();
                        int size3 = list.size();
                        if (size3 == 0) {
                            contiguousPagedList4.q = 2;
                        } else {
                            int i6 = c1ajo3.g;
                            if (i6 > 0 && size3 != i6) {
                                if (c1ajo3.b.size() == 1 && size3 > c1ajo3.g) {
                                    c1ajo3.g = size3;
                                } else {
                                    c1ajo3.g = -1;
                                }
                            }
                            c1ajo3.b.add(0, list);
                            c1ajo3.e += size3;
                            c1ajo3.f += size3;
                            int iMin2 = Math.min(c1ajo3.a, size3);
                            int i7 = size3 - iMin2;
                            if (iMin2 != 0) {
                                c1ajo3.a -= iMin2;
                            }
                            c1ajo3.d -= i7;
                            c1ajo3.h += size3;
                            contiguousPagedList4.LJJI(c1ajo3.a, iMin2, i7);
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unexpected resultType ");
                        sb.append(i2);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    this.LIZ.getClass();
                }
                ContiguousPagedList contiguousPagedList5 = this.LIZ;
                if (contiguousPagedList5.c != null) {
                    if (contiguousPagedList5.e.size() == 0) {
                        z = true;
                    } else {
                        z = false;
                        if (i2 == 2 && pageResult.LIZ.size() == 0) {
                            z2 = true;
                        }
                        z3 = false;
                        this.LIZ.LIZLLL(z, z2, z3);
                    }
                    z2 = false;
                    if (z || i2 != 1 || pageResult.LIZ.size() != 0) {
                        z3 = false;
                    }
                    this.LIZ.LIZLLL(z, z2, z3);
                }
            }
        };
        this.u = c1ajf;
        this.p = c1ajc;
        this.f = i;
        if (c1ajc.LJII()) {
            LJ();
        } else {
            C1AJW c1ajw2 = this.d;
            c1ajc.LJIIJJI(k, c1ajw2.LIZLLL, c1ajw2.LIZ, c1ajw2.LIZJ, this.a, c1ajf);
        }
        if (c1ajc.LJIILIIL()) {
            this.d.getClass();
        }
    }
}
