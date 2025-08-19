package X;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C881520YbL extends SearchHittingArea {
    public final Rect j;
    public C617840O5b k;
    public Integer l;

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public int LJIJI() {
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
        Rect rect3 = this.j;
        int i2 = rect3.left + i;
        int i3 = rect2.top;
        rect.set(i2, rect3.top + i3, i + rect3.right, i3 + rect3.bottom);
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(observers, "observers");
        ScrollStateObserver scrollStateObserverLJIILJJIL = super.LJIILJJIL(observers);
        if (scrollStateObserverLJIILJJIL == null) {
            return null;
        }
        int iLJIIJJI = scrollStateObserverLJIILJJIL.LJIIJJI();
        Integer num = this.l;
        if (num == null || iLJIIJJI != num.intValue()) {
            Integer numValueOf = Integer.valueOf(scrollStateObserverLJIILJJIL.LJIIJJI());
            this.l = numValueOf;
            C617840O5b c617840O5b = this.k;
            if (c617840O5b != null) {
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                c617840O5b.onEvent("scrolltoactive", MapsKt__MapsJVMKt.mapOf(new Pair("index", Integer.valueOf(iIntValue))), null);
            }
        }
        return scrollStateObserverLJIILJJIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881520YbL(RecyclerView view, SearchScrollStateManager manager) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.j = new Rect(0, 0, 0, 0);
    }

    public final void LJJI(float f, float f2, float f3, float f4) {
        this.j.set(C1102804Cx.LIZ(this.a.getContext(), f), C1102804Cx.LIZ(this.a.getContext(), f2), C1102804Cx.LIZ(this.a.getContext(), f + f3), C1102804Cx.LIZ(this.a.getContext(), f2 + f4));
    }
}
