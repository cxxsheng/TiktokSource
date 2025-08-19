package androidx.paging;

import X.C1AJ8;
import X.C1AJC;
import X.C1AJN;
import X.C1AJO;
import X.C1AJV;
import X.C1AJW;
import X.C1AJX;
import androidx.paging.PagedList;
import androidx.paging.PositionalDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes42.dex */
public abstract class PagedList<T> extends AbstractList<T> {
    public static final /* synthetic */ int o = 0;
    public final Executor a;
    public final Executor b;
    public final C1AJV<T> c;
    public final C1AJW d;
    public final C1AJO<T> e;
    public int f;
    public T g;
    public final int h;
    public boolean i;
    public boolean j;
    public int k = UserPublishActiveness.INVALID_VALUE;
    public int l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f5097m = new AtomicBoolean(false);
    public final ArrayList<WeakReference<C1AJX>> n = new ArrayList<>();

    public abstract void LJI(PagedList<T> pagedList, C1AJX c1ajx);

    public abstract C1AJ8<?, T> LJII();

    public abstract Object LJIIIIZZ();

    public abstract boolean LJIIIZ();

    public abstract void LJIILJJIL(int i);

    public final void LJ() {
        this.f5097m.set(true);
    }

    public boolean LJIIJ() {
        return this.f5097m.get();
    }

    public boolean LJIIJJI() {
        return LJIIJ();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e.size();
    }

    public final PagedList LJIJI() {
        if (LJIIJJI()) {
            return this;
        }
        return new PagedList<T>(this) { // from class: X.1AJP
            public final boolean p;
            public final Object q;
            public final C1AJ8<?, T> r;

            @Override // androidx.paging.PagedList
            public final void LJI(PagedList<T> pagedList, C1AJX c1ajx) {
            }

            @Override // androidx.paging.PagedList
            public final boolean LJIIJ() {
                return true;
            }

            @Override // androidx.paging.PagedList
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // androidx.paging.PagedList
            public final void LJIILJJIL(int i) {
            }

            @Override // androidx.paging.PagedList
            public final C1AJ8<?, T> LJII() {
                return this.r;
            }

            @Override // androidx.paging.PagedList
            public final Object LJIIIIZZ() {
                return this.q;
            }

            @Override // androidx.paging.PagedList
            public final boolean LJIIIZ() {
                return this.p;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                C1AJO<T> c1ajo = this.e;
                c1ajo.getClass();
                super(new C1AJO(c1ajo), this.a, this.b, null, this.d);
                this.r = this.LJII();
                this.p = this.LJIIIZ();
                this.f = this.f;
                this.q = this.LJIIIIZZ();
            }
        };
    }

    public static final class Builder<Key, Value> {
        public final C1AJ8<Key, Value> LIZ;
        public final C1AJW LIZIZ;
        public Executor LIZJ;
        public Executor LIZLLL;
        public C1AJV LJ;
        public Key LJFF;

        public PagedList<Value> build() {
            int iIntValue;
            Executor executor = this.LIZJ;
            if (executor != null) {
                Executor executor2 = this.LIZLLL;
                if (executor2 != null) {
                    C1AJ8<Key, Value> c1aj8 = this.LIZ;
                    C1AJV c1ajv = this.LJ;
                    C1AJW c1ajw = this.LIZIZ;
                    Key key = this.LJFF;
                    if (!c1aj8.LJI() && c1ajw.LIZJ) {
                        PositionalDataSource positionalDataSource = (PositionalDataSource) c1aj8;
                        if (key != null) {
                            iIntValue = ((Integer) key).intValue();
                        } else {
                            iIntValue = 0;
                        }
                        return new C1AJN(positionalDataSource, executor, executor2, c1ajv, c1ajw, iIntValue);
                    }
                    int iIntValue2 = -1;
                    if (!c1aj8.LJI()) {
                        final PositionalDataSource positionalDataSource2 = (PositionalDataSource) c1aj8;
                        C1AJC<Integer, Value> c1ajc = new C1AJC<Integer, Value>(positionalDataSource2) { // from class: X.1AJH
                            public final PositionalDataSource<Value> LIZJ;

                            @Override // X.C1AJ8
                            public final void LJFF() {
                                this.LIZJ.LJFF();
                            }

                            @Override // X.C1AJ8
                            public final boolean LJII() {
                                return this.LIZJ.LJII();
                            }

                            {
                                this.LIZJ = positionalDataSource2;
                            }

                            @Override // X.C1AJ8
                            public final void LJ(InterfaceC2180871AGs interfaceC2180871AGs) {
                                this.LIZJ.LJ(interfaceC2180871AGs);
                            }

                            @Override // X.C1AJ8
                            public final void LJIIIIZZ(InterfaceC2180871AGs interfaceC2180871AGs) {
                                this.LIZJ.LJIIIIZZ(interfaceC2180871AGs);
                            }

                            @Override // X.C1AJC
                            public final Object LJIIL(int i) {
                                return Integer.valueOf(i);
                            }

                            @Override // X.C1AJC
                            public final void LJIIIZ(int i, int i2, Executor executor3, C1AJM c1ajm) {
                                this.LIZJ.LJIIIZ(1, i + 1, i2, executor3, c1ajm);
                            }

                            @Override // X.C1AJC
                            public final void LJIIJ(int i, int i2, Executor executor3, C1AJM c1ajm) {
                                int i3 = i - 1;
                                if (i3 < 0) {
                                    this.LIZJ.LJIIIZ(2, i3, 0, executor3, c1ajm);
                                    return;
                                }
                                int iMin = Math.min(i2, i3 + 1);
                                this.LIZJ.LJIIIZ(2, (i3 - iMin) + 1, iMin, executor3, c1ajm);
                            }

                            @Override // X.C1AJC
                            public final void LJIIJJI(Object obj, int i, int i2, boolean z, Executor executor3, C1AJM c1ajm) {
                                Integer numValueOf;
                                Integer num = (Integer) obj;
                                if (num == null) {
                                    numValueOf = 0;
                                } else {
                                    numValueOf = Integer.valueOf(Math.max(0, ((num.intValue() - ((Math.max(i / i2, 2) * i2) / 2)) / i2) * i2));
                                }
                                PositionalDataSource<Value> positionalDataSource3 = this.LIZJ;
                                int iIntValue3 = numValueOf.intValue();
                                positionalDataSource3.getClass();
                                C1AJG c1ajg = new C1AJG(positionalDataSource3, false, i2, c1ajm);
                                positionalDataSource3.LJIIJ(new PositionalDataSource.LoadInitialParams(iIntValue3, i2), c1ajg);
                                C1AJD<T> c1ajd = c1ajg.LIZ;
                                synchronized (c1ajd.LIZLLL) {
                                    c1ajd.LJ = executor3;
                                }
                            }
                        };
                        if (key != null) {
                            iIntValue2 = ((Integer) key).intValue();
                        }
                        c1aj8 = c1ajc;
                    }
                    return new ContiguousPagedList((C1AJC) c1aj8, executor, executor2, c1ajv, c1ajw, key, iIntValue2);
                }
                throw new IllegalArgumentException("BackgroundThreadExecutor required");
            }
            throw new IllegalArgumentException("MainThreadExecutor required");
        }

        public Builder<Key, Value> setBoundaryCallback(C1AJV c1ajv) {
            this.LJ = c1ajv;
            return this;
        }

        public Builder<Key, Value> setFetchExecutor(Executor executor) {
            this.LIZLLL = executor;
            return this;
        }

        public Builder<Key, Value> setInitialKey(Key key) {
            this.LJFF = key;
            return this;
        }

        public Builder<Key, Value> setNotifyExecutor(Executor executor) {
            this.LIZJ = executor;
            return this;
        }

        public Builder(C1AJ8<Key, Value> c1aj8, C1AJW c1ajw) {
            if (c1aj8 != null) {
                if (c1ajw != null) {
                    this.LIZ = c1aj8;
                    this.LIZIZ = c1ajw;
                    return;
                }
                throw new IllegalArgumentException("Config may not be null");
            }
            throw new IllegalArgumentException("DataSource may not be null");
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        T t2 = this.e.get(i);
        if (t2 != null) {
            this.g = t2;
        }
        return t2;
    }

    public final void LJIJ(C1AJX c1ajx) {
        for (int size = this.n.size() - 1; size >= 0; size--) {
            C1AJX c1ajx2 = this.n.get(size).get();
            if (c1ajx2 == null || c1ajx2 == c1ajx) {
                this.n.remove(size);
            }
        }
    }

    public final void LJIIL(int i) {
        if (i >= 0 && i < size()) {
            this.f = this.e.d + i;
            LJIILJJIL(i);
            this.k = Math.min(this.k, i);
            this.l = Math.max(this.l, i);
            LJIJJLI(true);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index: ");
        sb.append(i);
        sb.append(", Size: ");
        sb.append(size());
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.i
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L28
            int r1 = r6.k
            X.1AJW r0 = r6.d
            int r0 = r0.LIZIZ
            if (r1 > r0) goto L28
            r3 = 1
        Lf:
            boolean r0 = r6.j
            if (r0 == 0) goto L26
            int r2 = r6.l
            int r1 = r6.size()
            int r1 = r1 - r4
            X.1AJW r0 = r6.d
            int r0 = r0.LIZIZ
            int r1 = r1 - r0
            if (r2 < r1) goto L26
        L21:
            if (r3 != 0) goto L2a
            if (r4 != 0) goto L2e
            return
        L26:
            r4 = 0
            goto L21
        L28:
            r3 = 0
            goto Lf
        L2a:
            r6.i = r5
            if (r4 == 0) goto L30
        L2e:
            r6.j = r5
        L30:
            if (r7 == 0) goto L3d
            java.util.concurrent.Executor r1 = r6.a
            X.1AJT r0 = new X.1AJT
            r0.<init>()
            r1.execute(r0)
        L3c:
            return
        L3d:
            if (r3 == 0) goto L52
            X.1AJV<T> r1 = r6.c
            X.1AJO<T> r0 = r6.e
            java.util.ArrayList<java.util.List<T>> r0 = r0.b
            java.lang.Object r0 = r0.get(r5)
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r0.get(r5)
            r1.LIZIZ(r0)
        L52:
            if (r4 == 0) goto L3c
            X.1AJV<T> r2 = r6.c
            X.1AJO<T> r0 = r6.e
            java.util.ArrayList<java.util.List<T>> r1 = r0.b
            int r0 = r1.size()
            int r0 = r0 + (-1)
            java.lang.Object r1 = r1.get(r0)
            java.util.List r1 = (java.util.List) r1
            int r0 = r1.size()
            int r0 = r0 + (-1)
            r1.get(r0)
            r2.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagedList.LJIJJLI(boolean):void");
    }

    public final void LJIILLIIL(int i, int i2) {
        if (i2 != 0) {
            for (int size = this.n.size() - 1; size >= 0; size--) {
                C1AJX c1ajx = this.n.get(size).get();
                if (c1ajx != null) {
                    c1ajx.LIZ(i, i2);
                }
            }
        }
    }

    public final void LJIIZILJ(int i, int i2) {
        if (i2 != 0) {
            for (int size = this.n.size() - 1; size >= 0; size--) {
                C1AJX c1ajx = this.n.get(size).get();
                if (c1ajx != null) {
                    c1ajx.LIZIZ(i, i2);
                }
            }
        }
    }

    public final void LIZ(PagedList pagedList, C1AJX c1ajx) {
        if (pagedList != null && pagedList != this) {
            if (pagedList.isEmpty()) {
                if (!this.e.isEmpty()) {
                    c1ajx.LIZIZ(0, this.e.size());
                }
            } else {
                LJI(pagedList, c1ajx);
            }
        }
        int size = this.n.size();
        while (true) {
            size--;
            if (size >= 0) {
                if (this.n.get(size).get() == null) {
                    this.n.remove(size);
                }
            } else {
                this.n.add(new WeakReference<>(c1ajx));
                return;
            }
        }
    }

    public final void LIZLLL(final boolean z, final boolean z2, final boolean z3) {
        if (this.c != null) {
            if (this.k == Integer.MAX_VALUE) {
                this.k = this.e.size();
            }
            if (this.l == Integer.MIN_VALUE) {
                this.l = 0;
            }
            if (z || z2 || z3) {
                this.a.execute(new Runnable() { // from class: X.1AJU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            this.d.c.LIZJ();
                        }
                        if (z2) {
                            this.d.i = true;
                        }
                        if (z3) {
                            this.d.j = true;
                        }
                        this.d.LJIJJLI(false);
                    }
                });
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't defer BoundaryCallback, no instance");
    }

    public PagedList(C1AJO<T> c1ajo, Executor executor, Executor executor2, C1AJV<T> c1ajv, C1AJW c1ajw) {
        this.e = c1ajo;
        this.a = executor;
        this.b = executor2;
        this.c = c1ajv;
        this.d = c1ajw;
        this.h = (c1ajw.LIZIZ * 2) + c1ajw.LIZ;
    }
}
