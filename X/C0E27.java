package X;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.shopping.orderlist.list.slice.elements.tab.CustomHorizontalScrollView;
import com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayout;
import com.bytedance.android.ui.base.widget.round.RoundView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E27, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E27 {
    public final OrderListTabLayout LIZ;
    public final FrameLayout LIZIZ;
    public final CustomHorizontalScrollView LIZJ;
    public final RoundView LIZLLL;
    public final View LJ;
    public final long LJFF;

    public final float LIZ(int i) {
        C344860DXd c344860DXd;
        C0E2C lastViewInfo;
        C344860DXd c344860DXd2;
        C0E2C c0e2cLIZJ = this.LIZ.LIZJ(i);
        if (c0e2cLIZJ == null) {
            return 0.0f;
        }
        if (c0e2cLIZJ.LIZ.LJIIIIZZ) {
            return (c0e2cLIZJ.LIZIZ.getWidth() / 2.0f) - (this.LIZLLL.getWidth() / 2);
        }
        C0E2C firstViewInfo = this.LIZ.getFirstViewInfo();
        if (firstViewInfo == null || (c344860DXd = firstViewInfo.LIZIZ) == null || (lastViewInfo = this.LIZ.getLastViewInfo()) == null || (c344860DXd2 = lastViewInfo.LIZIZ) == null) {
            return 0.0f;
        }
        int left = c0e2cLIZJ.LIZIZ.getLeft() + (c0e2cLIZJ.LIZIZ.getWidth() / 2);
        int width = this.LIZJ.getWidth() / 2;
        if (left < 0 || left > width) {
            int right = c344860DXd2.getRight() - width;
            if (left <= c344860DXd2.getRight() && right <= left) {
                left = this.LIZJ.getWidth() - (c344860DXd2.getRight() - left);
            } else {
                left = width;
            }
        }
        return (left + c344860DXd.getWidth()) - (this.LIZLLL.getWidth() / 2);
    }

    public C0E27(OrderListTabLayout tabLayout, FrameLayout firstTabContainer, CustomHorizontalScrollView tabScrollContainer, RoundView indicator, View shadowView) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(firstTabContainer, "firstTabContainer");
        Intrinsics.checkNotNullParameter(tabScrollContainer, "tabScrollContainer");
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(shadowView, "shadowView");
        this.LIZ = tabLayout;
        this.LIZIZ = firstTabContainer;
        this.LIZJ = tabScrollContainer;
        this.LIZLLL = indicator;
        this.LJ = shadowView;
        this.LJFF = 200L;
        indicator.setVisibility(4);
        shadowView.setVisibility(8);
        tabScrollContainer.setScrollListener(new C0BFU() { // from class: X.0E2B
            @Override // X.C0BFU
            public final void LIZ() {
                if (this.LIZ.LIZJ.getScrollX() > 0) {
                    this.LIZ.LJ.setVisibility(0);
                } else {
                    this.LIZ.LJ.setVisibility(8);
                }
            }
        });
    }
}
