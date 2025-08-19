package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;

/* renamed from: X.10UV, reason: invalid class name */
/* loaded from: classes33.dex */
public interface C10UV extends ViewPager.OnPageChangeListener {
    void Fl(InterfaceC1323930kRo interfaceC1323930kRo);

    void Kx();

    void LJJIIJZLJL(boolean z);

    int Pl(int i, int i2);

    void QE(DmtTabLayout dmtTabLayout);

    void Yk(InterfaceC1323930kRo interfaceC1323930kRo);

    void addView(View view, int i);

    void addView(View view, int i, ViewGroup.LayoutParams layoutParams);

    void aj();

    boolean ay();

    int getCurScrollY();

    C1323980kRt getHelper();

    int getMaxY();

    int getMinY();

    InterfaceC1323960kRr getMotionEventConsumer();

    int getTabsMarginTop();

    ViewParent getViewParent();

    boolean nx();

    void ql();

    void qz(long j, Runnable runnable);

    void scrollBy(int i, int i2);

    void scrollTo(int i, int i2);

    void setCanScrollUp(boolean z);

    void setChildViewPager(ViewPager viewPager);

    void setConflictScrollableView(ViewGroup viewGroup);

    void setMaxScrollHeight(int i);

    void setMinY(int i);

    void setMotionEventConsumer(InterfaceC1323960kRr interfaceC1323960kRr);

    void setOnScrollListener(InterfaceC1323930kRo interfaceC1323930kRo);

    void setPinOnSticked(boolean z);

    void setTabsMarginTop(int i);

    void settCardEntriesScrollView(CardEntriesScrollView cardEntriesScrollView);

    void settCardEntriesScrollViewV3(CardEntriesScrollView cardEntriesScrollView);

    void smoothScrollBy(int i, int i2);

    void tR();
}
