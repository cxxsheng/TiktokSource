package X;

import androidx.paging.PageResult;
import androidx.paging.PagedList;
import androidx.paging.PositionalDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.1AJN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AJN<T> extends PagedList<T> {
    public final PositionalDataSource<T> p;
    public final C1AJL q;

    @Override // androidx.paging.PagedList
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // androidx.paging.PagedList
    public final C1AJ8<?, T> LJII() {
        return this.p;
    }

    @Override // androidx.paging.PagedList
    public final Object LJIIIIZZ() {
        return Integer.valueOf(this.f);
    }

    public final void LJIL(final int i) {
        this.b.execute(new Runnable() { // from class: X.1AJQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.LJIIJ()) {
                    return;
                }
                C1AJN c1ajn = this.b;
                int i2 = c1ajn.d.LIZ;
                if (c1ajn.p.LJII()) {
                    this.b.LJ();
                    return;
                }
                int i3 = i * i2;
                int iMin = Math.min(i2, this.b.e.size() - i3);
                C1AJN c1ajn2 = this.b;
                c1ajn2.p.LJIIIZ(3, i3, iMin, c1ajn2.a, c1ajn2.q);
            }
        });
    }

    @Override // androidx.paging.PagedList
    public final void LJIILJJIL(int i) {
        C1AJO<T> c1ajo = this.e;
        C1AJW c1ajw = this.d;
        int i2 = c1ajw.LIZIZ;
        int i3 = c1ajw.LIZ;
        int i4 = c1ajo.g;
        if (i3 != i4) {
            if (i3 >= i4) {
                if (c1ajo.b.size() == 1 && c1ajo.c == 0) {
                    c1ajo.g = i3;
                } else {
                    throw new IllegalArgumentException("Page size can change only if last page is only one present");
                }
            } else {
                throw new IllegalArgumentException("Page size cannot be reduced");
            }
        }
        int size = c1ajo.size();
        int i5 = c1ajo.g;
        int iMax = Math.max((i - i2) / i5, 0);
        int iMin = Math.min((i + i2) / c1ajo.g, (((size + i5) - 1) / i5) - 1);
        c1ajo.LIZ(iMax, iMin);
        int i6 = c1ajo.a / c1ajo.g;
        while (iMax <= iMin) {
            int i7 = iMax - i6;
            if (c1ajo.b.get(i7) == null) {
                c1ajo.b.set(i7, C1AJO.j);
                LJIL(iMax);
            }
            iMax++;
        }
    }

    @Override // androidx.paging.PagedList
    public final void LJI(PagedList<T> pagedList, C1AJX c1ajx) {
        C1AJO<T> c1ajo = pagedList.e;
        if (!c1ajo.isEmpty() && this.e.size() == c1ajo.size()) {
            int i = this.d.LIZ;
            C1AJO<T> c1ajo2 = this.e;
            int i2 = c1ajo2.a / i;
            int size = c1ajo2.b.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + i2;
                int i5 = 0;
                while (i5 < this.e.b.size()) {
                    int i6 = i4 + i5;
                    if (!this.e.LJI(i, i6) || c1ajo.LJI(i, i6)) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 > 0) {
                    c1ajx.LIZ(i4 * i, i * i5);
                    i3 += i5 - 1;
                }
                i3++;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid snapshot provided - doesn't appear to be a snapshot of this PagedList");
    }

    public C1AJN(PositionalDataSource<T> positionalDataSource, Executor executor, Executor executor2, C1AJV<T> c1ajv, C1AJW c1ajw, int i) {
        super(new C1AJO(), executor, executor2, c1ajv, c1ajw);
        C1AJF<T> c1ajf = new C1AJF<T>() { // from class: X.1AJL
            @Override // X.C1AJF
            public final void LIZ(int i2, PageResult<T> pageResult) {
                boolean z;
                boolean z2;
                pageResult.getClass();
                boolean z3 = false;
                if (pageResult == PageResult.LJFF) {
                    this.LIZ.LJ();
                    return;
                }
                if (this.LIZ.LJIIJ()) {
                    return;
                }
                if (i2 != 0 && i2 != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unexpected resultType");
                    sb.append(i2);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                List<T> list = pageResult.LIZ;
                if (this.LIZ.e.b.size() == 0) {
                    C1AJN c1ajn = this.LIZ;
                    C1AJO<T> c1ajo = c1ajn.e;
                    int i3 = pageResult.LIZIZ;
                    int i4 = pageResult.LIZJ;
                    int i5 = pageResult.LIZLLL;
                    int i6 = c1ajn.d.LIZ;
                    c1ajo.getClass();
                    int size = (list.size() + (i6 - 1)) / i6;
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 * i6;
                        int i9 = i7 + 1;
                        List<T> listSubList = list.subList(i8, Math.min(list.size(), i9 * i6));
                        if (i7 == 0) {
                            c1ajo.LJII(i3, (list.size() + i4) - listSubList.size(), i5, listSubList);
                        } else {
                            c1ajo.LJIIIIZZ(i8 + i3, listSubList, null);
                        }
                        i7 = i9;
                    }
                    c1ajn.LJIIZILJ(0, c1ajo.size());
                } else {
                    C1AJN c1ajn2 = this.LIZ;
                    C1AJO<T> c1ajo2 = c1ajn2.e;
                    int i10 = pageResult.LIZLLL;
                    c1ajn2.d.getClass();
                    C1AJN c1ajn3 = this.LIZ;
                    c1ajo2.getClass();
                    c1ajo2.LJIIIIZZ(i10, list, c1ajn3);
                }
                C1AJN c1ajn4 = this.LIZ;
                if (c1ajn4.c != null) {
                    if (c1ajn4.e.size() == 0) {
                        z = true;
                    } else {
                        z = false;
                        if (pageResult.LIZIZ == 0 && pageResult.LIZLLL == 0) {
                            z2 = true;
                        }
                        int size2 = this.LIZ.size();
                        if (!z && (i2 != 0 ? !(i2 != 3 || pageResult.LIZLLL + this.LIZ.d.LIZ < size2) : pageResult.LIZJ == 0)) {
                            z3 = true;
                        }
                        this.LIZ.LIZLLL(z, z2, z3);
                    }
                    z2 = false;
                    int size22 = this.LIZ.size();
                    if (!z) {
                    }
                    this.LIZ.LIZLLL(z, z2, z3);
                }
            }
        };
        this.q = c1ajf;
        this.p = positionalDataSource;
        int i2 = this.d.LIZ;
        this.f = i;
        if (positionalDataSource.LJII()) {
            LJ();
            return;
        }
        int iMax = Math.max(0, ((i - ((Math.max(this.d.LIZLLL / i2, 2) * i2) / 2)) / i2) * i2);
        Executor executor3 = this.a;
        C1AJG c1ajg = new C1AJG(positionalDataSource, true, i2, c1ajf);
        positionalDataSource.LJIIJ(new PositionalDataSource.LoadInitialParams(iMax, i2), c1ajg);
        C1AJD<T> c1ajd = c1ajg.LIZ;
        synchronized (c1ajd.LIZLLL) {
            c1ajd.LJ = executor3;
        }
    }
}
