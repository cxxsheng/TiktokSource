package X;

import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.lang.ref.WeakReference;

/* renamed from: X.1BRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209121BRj {
    public WeakReference<FlippableViewPager> LIZ;
    public long LIZJ;
    public int LIZIZ = -1;
    public final C2209141BRl LIZLLL = new InterfaceC21636319fC() { // from class: X.1BRl
        @Override // X.InterfaceC21636319fC
        public final void LIZ(int i) {
            this.LIZ.LIZJ = System.currentTimeMillis();
            this.LIZ.LIZIZ = i;
        }
    };
    public final C2209131BRk LJ = new ViewPager.OnPageChangeListener() { // from class: X.1BRk
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            int currentItem;
            String tabId;
            String tabId2;
            FlippableViewPager flippableViewPager;
            C2209121BRj c2209121BRj = this.a;
            if (c2209121BRj.LIZIZ != -1 && i == 0) {
                WeakReference<FlippableViewPager> weakReference = c2209121BRj.LIZ;
                if (weakReference != null && (flippableViewPager = weakReference.get()) != null) {
                    currentItem = flippableViewPager.getCurrentItem();
                } else {
                    currentItem = -1;
                }
                if (currentItem != this.a.LIZIZ) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("position", this.a.LIZIZ);
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    String str = "unknown";
                    if (topTabAbility == null || (tabId = topTabAbility.getTabId(this.a.LIZIZ, true)) == null) {
                        tabId = "unknown";
                    }
                    eventMapBuilderNewBuilder.appendParam("tabid", tabId);
                    eventMapBuilderNewBuilder.appendParam("from_position", currentItem);
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null && (tabId2 = topTabAbility2.getTabId(currentItem, true)) != null) {
                        str = tabId2;
                    }
                    eventMapBuilderNewBuilder.appendParam("from_tabid", str);
                    eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.a.LIZJ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_top_tab_frag_load_redundancy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.TopTabFragLoadMonitor", "com.ss.android.ugc.aweme.homepage.tab.TopTabFragLoadMonitor$topTabPageChangeListener$1", "onPageScrollStateChanged", "(I)V", "0");
                }
                this.a.LIZIZ = -1;
            }
        }
    };
}
