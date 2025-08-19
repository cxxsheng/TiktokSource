package X;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C881420YbB extends SearchCommodityHittingArea {
    public final InterfaceC881440YbD u;
    public final Rect v;

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final void LJJIIJ(int i) {
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final int LJIILLIIL() {
        return this.u.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJI() {
        /*
            r7 = this;
            android.graphics.Rect r5 = r7.g
            androidx.fragment.app.FragmentActivity r0 = r7.a
            com.ss.android.ugc.aweme.discover.viewmodel.SearchRecyclerViewModel r6 = X.C0YZV.LIZ(r0)
            if (r6 == 0) goto L57
            android.graphics.Rect r4 = r6.b
            java.lang.ref.WeakReference<android.view.ViewGroup> r0 = r6.c
            if (r0 == 0) goto L5f
            java.lang.Object r3 = r0.get()
            android.view.View r3 = (android.view.View) r3
        L16:
            kotlin.Lazy r0 = r6.a
            java.lang.Object r0 = r0.getValue()
            int[] r0 = (int[]) r0
            r2 = 0
            r0 = r0[r2]
            r4.left = r0
            kotlin.Lazy r0 = r6.a
            java.lang.Object r1 = r0.getValue()
            int[] r1 = (int[]) r1
            r0 = 1
            r0 = r1[r0]
            r4.top = r0
            if (r3 == 0) goto L3d
            kotlin.Lazy r0 = r6.a
            java.lang.Object r0 = r0.getValue()
            int[] r0 = (int[]) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r3, r0)
        L3d:
            int r1 = r4.left
            if (r3 == 0) goto L5d
            int r0 = r3.getWidth()
        L45:
            int r1 = r1 + r0
            r4.right = r1
            int r0 = r4.top
            if (r3 == 0) goto L50
            int r2 = r3.getHeight()
        L50:
            int r0 = r0 + r2
            r4.bottom = r0
            android.graphics.Rect r0 = r6.b
            if (r0 != 0) goto L59
        L57:
            android.graphics.Rect r0 = r7.v
        L59:
            r5.set(r0)
            return
        L5d:
            r0 = 0
            goto L45
        L5f:
            r3 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C881420YbB.LJI():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final Set<ScrollStateObserver> LJIIZILJ(Set<? extends ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
        TreeSet treeSet = new TreeSet(new Comparator() { // from class: X.0YbC
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int iLJIIJJI;
                ScrollStateObserver scrollStateObserver = (ScrollStateObserver) obj;
                ScrollStateObserver scrollStateObserver2 = (ScrollStateObserver) obj2;
                int iLJIIJJI2 = 0;
                if (scrollStateObserver != null) {
                    iLJIIJJI = scrollStateObserver.LJIIJJI();
                } else {
                    iLJIIJJI = 0;
                }
                if (scrollStateObserver2 != null) {
                    iLJIIJJI2 = scrollStateObserver2.LJIIJJI();
                }
                return iLJIIJJI - iLJIIJJI2;
            }
        });
        for (ScrollStateObserver scrollStateObserver : observers) {
            View viewLJIILJJIL = scrollStateObserver.LJIILJJIL();
            if (viewLJIILJJIL != null && (viewLJIILJJIL.getParent() instanceof RecyclerView)) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJIILJJIL, iArr);
                int[] iArr2 = new int[2];
                Object parent = viewLJIILJJIL.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                View view = (View) parent;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
                if (iArr[1] + viewLJIILJJIL.getHeight() > iArr2[1] + view.getHeight()) {
                }
            }
            if (LJJ(scrollStateObserver)) {
                treeSet.add(scrollStateObserver);
            }
        }
        return treeSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881420YbB(FragmentActivity fragmentActivity, View view, SearchScrollStateManager manager, InterfaceC881440YbD backFromDetailPositionGetter) {
        super(fragmentActivity, view, manager, null);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(backFromDetailPositionGetter, "backFromDetailPositionGetter");
        this.u = backFromDetailPositionGetter;
        this.v = new Rect();
    }
}
