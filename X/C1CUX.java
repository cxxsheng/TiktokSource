package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* renamed from: X.1CUX, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CUX {
    public final DuxTabLayout LIZ;
    public final ViewPager2 LIZIZ;
    public final InterfaceC1229760hzv LIZJ;
    public RecyclerView.Adapter<?> LIZLLL;
    public boolean LJ;

    public final void LIZ() {
        if (!this.LJ) {
            RecyclerView.Adapter<?> adapter = this.LIZIZ.getAdapter();
            this.LIZLLL = adapter;
            if (adapter != null) {
                final boolean z = true;
                this.LJ = true;
                final DuxTabLayout duxTabLayout = this.LIZ;
                this.LIZIZ.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback(duxTabLayout) { // from class: X.1CUV
                    public final WeakReference<DuxTabLayout> a;
                    public int c = 0;
                    public int b = 0;

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageScrollStateChanged(int i) {
                        this.b = this.c;
                        this.c = i;
                    }

                    {
                        this.a = new WeakReference<>(duxTabLayout);
                    }

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageSelected(int i) {
                        boolean z2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPageSelected position : ");
                        sb.append(i);
                        C1EI9.LIZ("TabLayoutMediator", StringBuilderCache.release(sb));
                        DuxTabLayout duxTabLayout2 = this.a.get();
                        if (duxTabLayout2 != null && duxTabLayout2.getSelectedTabPosition() != i && i < duxTabLayout2.getTabCount()) {
                            int i2 = this.c;
                            if (i2 == 0 || (i2 == 2 && this.b == 0)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            duxTabLayout2.LJIILJJIL(duxTabLayout2.LJIIJ(i), z2);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:11:0x001a A[PHI: r1
                      0x001a: PHI (r1v3 boolean) = (r1v1 boolean), (r1v4 boolean) binds: [B:15:0x0020, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onPageScrolled(int r7, float r8, int r9) {
                        /*
                            r6 = this;
                            java.lang.ref.WeakReference<com.bytedance.dux.tabs.DuxTabLayout> r0 = r6.a
                            java.lang.Object r5 = r0.get()
                            com.bytedance.dux.tabs.DuxTabLayout r5 = (com.bytedance.dux.tabs.DuxTabLayout) r5
                            if (r5 == 0) goto L1e
                            int r4 = r6.c
                            r3 = 0
                            r2 = 2
                            r1 = 1
                            if (r4 != r2) goto L1f
                            int r0 = r6.b
                            if (r0 == r1) goto L1f
                            r1 = 0
                        L16:
                            int r0 = r6.b
                            if (r0 == 0) goto L1b
                        L1a:
                            r3 = 1
                        L1b:
                            r5.LJIILLIIL(r7, r8, r1, r3)
                        L1e:
                            return
                        L1f:
                            r1 = 1
                            if (r4 != r2) goto L1a
                            goto L16
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1CUV.onPageScrolled(int, float, int):void");
                    }
                });
                final ViewPager2 viewPager2 = this.LIZIZ;
                this.LIZ.LIZIZ(new C1CUO(viewPager2, z) { // from class: X.1CUW
                    public final ViewPager2 LIZ;
                    public final boolean LIZIZ;

                    @Override // X.C1CUO
                    public final void LIZIZ(DuxTabLayout.Tab tab) {
                    }

                    @Override // X.C1CUO
                    public final void LIZ(DuxTabLayout.Tab tab) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onTabUnselected position : ");
                        sb.append(tab.getPosition());
                        C1EI9.LIZ("TabLayoutMediator", StringBuilderCache.release(sb));
                    }

                    @Override // X.C1CUO
                    public final void LIZJ(DuxTabLayout.Tab tab) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onTabSelected position : ");
                        sb.append(tab.getPosition());
                        C1EI9.LIZ("TabLayoutMediator", StringBuilderCache.release(sb));
                        this.LIZ.setCurrentItem(tab.getPosition(), this.LIZIZ);
                    }

                    {
                        this.LIZ = viewPager2;
                        this.LIZIZ = z;
                    }
                });
                this.LIZLLL.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1CUY
                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onChanged() {
                        this.LIZ.LIZIZ();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeInserted(int i, int i2) {
                        this.LIZ.LIZIZ();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeRemoved(int i, int i2) {
                        this.LIZ.LIZIZ();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeChanged(int i, int i2) {
                        this.LIZ.LIZIZ();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeChanged(int i, int i2, Object obj) {
                        this.LIZ.LIZIZ();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeMoved(int i, int i2, int i3) {
                        this.LIZ.LIZIZ();
                    }
                });
                LIZIZ();
                this.LIZ.LJIILLIIL(this.LIZIZ.getCurrentItem(), 0.0f, true, true);
                return;
            }
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        throw new IllegalStateException("TabLayoutMediator is already attached");
    }

    public final void LIZIZ() {
        this.LIZ.LJIILIIL();
        RecyclerView.Adapter<?> adapter = this.LIZLLL;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                DuxTabLayout duxTabLayout = this.LIZ;
                DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(duxTabLayout.u);
                this.LIZJ.LIZ(tabLJIIJJI, i);
                this.LIZ.LIZLLL(tabLJIIJJI, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.LIZIZ.getCurrentItem(), this.LIZ.getTabCount() - 1);
                if (iMin != this.LIZ.getSelectedTabPosition()) {
                    DuxTabLayout duxTabLayout2 = this.LIZ;
                    duxTabLayout2.LJIILJJIL(duxTabLayout2.LJIIJ(iMin), true);
                }
            }
        }
    }

    public C1CUX(DuxTabLayout duxTabLayout, ViewPager2 viewPager2, InterfaceC1229760hzv interfaceC1229760hzv) {
        this.LIZ = duxTabLayout;
        this.LIZIZ = viewPager2;
        this.LIZJ = interfaceC1229760hzv;
    }
}
