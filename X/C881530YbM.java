package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881530YbM extends C881520YbL {

    /* renamed from: m, reason: collision with root package name */
    public StackCardLayoutManager f2609m;

    @Override // X.C881520YbL, com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final int LJIJI() {
        return 0;
    }

    @Override // X.C881520YbL, com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        Integer numValueOf;
        ScrollStateObserver scrollStateObserver;
        Intrinsics.checkNotNullParameter(observers, "observers");
        this.f.set(0, 0, 0, 0);
        this.e.set(0, 0, 0, 0);
        ArrayList arrayList = new ArrayList();
        StackCardLayoutManager stackCardLayoutManager = this.f2609m;
        if (stackCardLayoutManager != null) {
            numValueOf = Integer.valueOf(stackCardLayoutManager.LJIJI());
        } else {
            numValueOf = null;
        }
        for (ScrollStateObserver scrollStateObserver2 : observers) {
            int iLJIIJJI = scrollStateObserver2.LJIIJJI();
            if (numValueOf != null && iLJIIJJI == numValueOf.intValue()) {
                arrayList.add(scrollStateObserver2);
            } else if (LJIL(32, scrollStateObserver2)) {
                scrollStateObserver2.LJIJ();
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
    public C881530YbM(RecyclerView view, SearchScrollStateManager manager) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
    }
}
