package X;

import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.android.material.tabs.TabLayout;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458290nwW extends ViewPager2.OnPageChangeCallback implements TabLayout.OnTabSelectedListener {
    public final ViewPager2 a;
    public final TabLayout b;
    public final Function1<Integer, Unit> c;
    public int d;
    public int e;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        LIZIZ(i);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        this.d = this.e;
        this.e = i;
    }

    public final void LIZIZ(int i) {
        TabLayout.Tab tabAt;
        if (i != this.b.getSelectedTabPosition() && i < this.b.getTabCount() && (tabAt = this.b.getTabAt(i)) != null) {
            tabAt.select();
        }
        if (this.a.getCurrentItem() != i) {
            this.a.setCurrentItem(i, true);
            this.c.invoke(Integer.valueOf(i));
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        String str;
        if (tab != null) {
            tab.select();
        }
        int tabCount = this.b.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            if (Intrinsics.areEqual(this.b.getTabAt(i), tab)) {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                if (i == 0) {
                    str = PushMessageHelper.MESSAGE_TYPE;
                } else {
                    str = "profit_type";
                }
                iLiveLoggerLIZLLL.sendLog("livesdk_floating_window_tab_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_type", str)), Room.class);
                LIZIZ(i);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1458290nwW(ViewPager2 viewPager, TabLayout tabLayout, Function1<? super Integer, Unit> selectListener) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(selectListener, "selectListener");
        this.a = viewPager;
        this.b = tabLayout;
        this.c = selectListener;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        boolean z = true;
        if (this.e == 2 && this.d != 1) {
            z = false;
        }
        this.b.setScrollPosition(i, f, z);
    }
}
