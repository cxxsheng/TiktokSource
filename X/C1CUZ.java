package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* renamed from: X.1CUZ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CUZ {
    public final TabLayout LIZ;
    public final ViewPager2 LIZIZ;
    public final boolean LIZJ = true;
    public final boolean LIZLLL = true;
    public final InterfaceC2235311CUc LJ;
    public RecyclerView.Adapter<?> LJFF;
    public boolean LJI;
    public C2235291CUa LJII;
    public C2235301CUb LJIIIIZZ;
    public C2235321CUd LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1CUd, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1CUa, androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1CUb, com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener] */
    public final void LIZ() {
        if (!this.LJI) {
            RecyclerView.Adapter<?> adapter = this.LIZIZ.getAdapter();
            this.LJFF = adapter;
            if (adapter != null) {
                this.LJI = true;
                final TabLayout tabLayout = this.LIZ;
                final InterfaceC2235311CUc interfaceC2235311CUc = this.LJ;
                ?? r2 = new ViewPager2.OnPageChangeCallback(tabLayout, interfaceC2235311CUc) { // from class: X.1CUa
                    public final WeakReference<TabLayout> a;
                    public final InterfaceC2235311CUc b;
                    public int d = 0;
                    public int c = 0;

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageScrollStateChanged(int i) {
                        this.c = this.d;
                        this.d = i;
                    }

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageSelected(int i) {
                        TabLayout tabLayout2 = this.a.get();
                        if (tabLayout2 != null && tabLayout2.getSelectedTabPosition() != i && i < tabLayout2.getTabCount()) {
                            int i2 = this.d;
                            TabLayout.Tab tabAt = tabLayout2.getTabAt(i);
                            if (tabAt != null) {
                                tabAt.select();
                            }
                        }
                        this.b.LIZIZ(i);
                    }

                    {
                        this.a = new WeakReference<>(tabLayout);
                        this.b = interfaceC2235311CUc;
                    }

                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void onPageScrolled(int i, float f, int i2) {
                        TabLayout tabLayout2 = this.a.get();
                        if (tabLayout2 != null) {
                            boolean z = true;
                            if (this.d == 2 && this.c != 1) {
                                z = false;
                            }
                            tabLayout2.setScrollPosition(i, f, z);
                        }
                    }
                };
                this.LJII = r2;
                this.LIZIZ.registerOnPageChangeCallback(r2);
                final ViewPager2 viewPager2 = this.LIZIZ;
                final boolean z = this.LIZLLL;
                ?? r22 = new TabLayout.OnTabSelectedListener(viewPager2, z) { // from class: X.1CUb
                    public final ViewPager2 a;
                    public final boolean b;

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) {
                        this.a.setCurrentItem(tab.getPosition(), this.b);
                    }

                    {
                        this.a = viewPager2;
                        this.b = z;
                    }
                };
                this.LJIIIIZZ = r22;
                this.LIZ.addOnTabSelectedListener(r22);
                if (this.LIZJ) {
                    ?? r1 = new RecyclerView.AdapterDataObserver() { // from class: X.1CUd
                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onChanged() {
                            this.LIZ.LIZIZ();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onItemRangeChanged(int i, int i2) {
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
                        public final void onItemRangeMoved(int i, int i2, int i3) {
                            this.LIZ.LIZIZ();
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                        public final void onItemRangeChanged(int i, int i2, Object obj) {
                            this.LIZ.LIZIZ();
                        }
                    };
                    this.LJIIIZ = r1;
                    this.LJFF.registerAdapterDataObserver(r1);
                }
                LIZIZ();
                int iLIZ = this.LJ.LIZ();
                if (iLIZ >= 0) {
                    this.LIZIZ.setCurrentItem(iLIZ, false);
                }
                this.LIZ.setScrollPosition(this.LIZIZ.getCurrentItem(), 0.0f, true);
                return;
            }
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        throw new IllegalStateException("TabLayoutMediator is already attached");
    }

    public final void LIZIZ() {
        TabLayout.Tab tabAt;
        this.LIZ.removeAllTabs();
        RecyclerView.Adapter<?> adapter = this.LJFF;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                TabLayout.Tab tabNewTab = this.LIZ.newTab();
                this.LJ.onConfigureTab(tabNewTab, i);
                this.LIZ.addTab(tabNewTab, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.LIZIZ.getCurrentItem(), this.LIZ.getTabCount() - 1);
                if (iMin != this.LIZ.getSelectedTabPosition() && (tabAt = this.LIZ.getTabAt(iMin)) != null) {
                    tabAt.select();
                }
            }
        }
    }

    public C1CUZ(TabLayout tabLayout, ViewPager2 viewPager2, C956010asO c956010asO) {
        this.LIZ = tabLayout;
        this.LIZIZ = viewPager2;
        this.LJ = c956010asO;
    }
}
