package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* renamed from: X.1EAS, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EAS extends RecyclerView.OnScrollListener {
    public ViewPager2.OnPageChangeCallback a;
    public final ViewPager2 b;
    public final RecyclerView c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public final C1EAT g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4770m;

    public final void LLJJJJ() {
        this.e = 0;
        this.f = 0;
        C1EAT c1eat = this.g;
        c1eat.LIZ = -1;
        c1eat.LIZIZ = 0.0f;
        c1eat.LIZJ = 0;
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.f4770m = false;
        this.l = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJJLIIL() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EAS.LLJJJJLIIL():void");
    }

    public final void LLJJIJIL(int i) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageSelected(i);
        }
    }

    public C1EAS(ViewPager2 viewPager2) {
        this.b = viewPager2;
        RecyclerView recyclerView = viewPager2.mRecyclerView;
        this.c = recyclerView;
        this.d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.g = new C1EAT();
        LLJJJJ();
    }

    public final void LLJJJIL(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.a;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrollStateChanged(i);
        }
    }

    public final void LLJJJJJIL(boolean z) {
        int i;
        this.f4770m = z;
        if (z) {
            i = 4;
        } else {
            i = 1;
        }
        this.e = i;
        int i2 = this.i;
        if (i2 != -1) {
            this.h = i2;
            this.i = -1;
        } else if (this.h == -1) {
            this.h = this.d.findFirstVisibleItemPosition();
        }
        LLJJJIL(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        boolean z;
        boolean z2;
        ViewPager2.OnPageChangeCallback onPageChangeCallback;
        int i2 = this.e;
        if ((i2 != 1 || this.f != 1) && i == 1) {
            LLJJJJJIL(false);
            return;
        }
        if (i2 != 1 && i2 != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z && i == 2) {
            if (this.k) {
                LLJJJIL(2);
                this.j = true;
                return;
            }
            return;
        }
        if (i2 != 1 && i2 != 4) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && i == 0) {
            LLJJJJLIIL();
            if (!this.k) {
                int i3 = this.g.LIZ;
                if (i3 != -1 && (onPageChangeCallback = this.a) != null) {
                    onPageChangeCallback.onPageScrolled(i3, 0.0f, 0);
                }
            } else {
                C1EAT c1eat = this.g;
                if (c1eat.LIZJ == 0) {
                    int i4 = this.h;
                    int i5 = c1eat.LIZ;
                    if (i4 != i5) {
                        LLJJIJIL(i5);
                    }
                }
            }
            LLJJJIL(0);
            LLJJJJ();
        }
        if (this.e == 2 && i == 0 && this.l) {
            LLJJJJLIIL();
            C1EAT c1eat2 = this.g;
            if (c1eat2.LIZJ == 0) {
                int i6 = this.i;
                int i7 = c1eat2.LIZ;
                if (i6 != i7) {
                    if (i7 == -1) {
                        i7 = 0;
                    }
                    LLJJIJIL(i7);
                }
                LLJJJIL(0);
                LLJJJJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r8, int r9, int r10) {
        /*
            r7 = this;
            r4 = 1
            r7.k = r4
            r7.LLJJJJLIIL()
            boolean r0 = r7.j
            r5 = -1
            r3 = 0
            if (r0 == 0) goto L62
            r7.j = r3
            if (r10 > 0) goto L1d
            if (r10 != 0) goto L5d
            if (r9 >= 0) goto L5b
            r1 = 1
        L15:
            androidx.viewpager2.widget.ViewPager2 r0 = r7.b
            boolean r0 = r0.isRtl()
            if (r1 != r0) goto L5d
        L1d:
            X.1EAT r1 = r7.g
            int r0 = r1.LIZJ
            if (r0 == 0) goto L5d
            int r0 = r1.LIZ
            int r1 = r0 + 1
        L27:
            r7.i = r1
            int r0 = r7.h
            if (r0 == r1) goto L30
            r7.LLJJIJIL(r1)
        L30:
            X.1EAT r0 = r7.g
            int r6 = r0.LIZ
            if (r6 != r5) goto L37
            r6 = 0
        L37:
            float r2 = r0.LIZIZ
            int r1 = r0.LIZJ
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r0 = r7.a
            if (r0 == 0) goto L42
            r0.onPageScrolled(r6, r2, r1)
        L42:
            X.1EAT r2 = r7.g
            int r1 = r2.LIZ
            int r0 = r7.i
            if (r1 == r0) goto L4c
            if (r0 != r5) goto L5a
        L4c:
            int r0 = r2.LIZJ
            if (r0 != 0) goto L5a
            int r0 = r7.f
            if (r0 == r4) goto L5a
            r7.LLJJJIL(r3)
            r7.LLJJJJ()
        L5a:
            return
        L5b:
            r1 = 0
            goto L15
        L5d:
            X.1EAT r0 = r7.g
            int r1 = r0.LIZ
            goto L27
        L62:
            int r0 = r7.e
            if (r0 != 0) goto L30
            X.1EAT r0 = r7.g
            int r0 = r0.LIZ
            if (r0 != r5) goto L6d
            r0 = 0
        L6d:
            r7.LLJJIJIL(r0)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EAS.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
