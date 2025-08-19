package X;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881190Yao extends SearchHittingArea {
    public SearchStackLayoutManager j;
    public final Rect k;

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final int LJIJI() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final void LJIILLIIL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, LJIJJLI());
        this.f.left = LJIJJLI()[0];
        this.f.top = LJIJJLI()[1];
        this.f.right = LJIJJLI()[0] + this.a.getWidth();
        this.f.bottom = LJIJJLI()[1] + this.a.getHeight();
        Rect rect = this.e;
        Rect rect2 = this.f;
        int i = rect2.left;
        Rect rect3 = this.k;
        int i2 = rect3.left + i;
        int i3 = rect2.top;
        rect.set(i2, rect3.top + i3, i + rect3.right, i3 + rect3.bottom);
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        int iFindFirstVisibleItemPosition;
        ScrollStateObserver scrollStateObserver;
        Intrinsics.checkNotNullParameter(observers, "observers");
        if (!SearchMediaCenter.LJII) {
            return null;
        }
        this.f.set(0, 0, 0, 0);
        this.e.set(0, 0, 0, 0);
        ArrayList arrayList = new ArrayList();
        SearchStackLayoutManager searchStackLayoutManager = this.j;
        if (searchStackLayoutManager != null) {
            iFindFirstVisibleItemPosition = searchStackLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        for (ScrollStateObserver scrollStateObserver2 : observers) {
            if (scrollStateObserver2.LJIIJJI() != iFindFirstVisibleItemPosition) {
                if (LJIL(32, scrollStateObserver2)) {
                    scrollStateObserver2.LJIJ();
                }
            } else {
                arrayList.add(scrollStateObserver2);
            }
        }
        if (arrayList.size() == 1) {
            scrollStateObserver = (ScrollStateObserver) arrayList.get(0);
        } else {
            scrollStateObserver = null;
        }
        if (!LJIL(16, scrollStateObserver)) {
            return null;
        }
        return scrollStateObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881190Yao(RecyclerView view, SearchScrollStateManager manager) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.k = new Rect(0, 0, 0, 0);
    }
}
