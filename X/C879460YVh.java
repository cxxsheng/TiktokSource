package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879460YVh extends SearchHittingArea implements C0YVV {
    public final View j;
    public final a0 k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f2604m;

    @Override // X.C0YVV
    public final void LJFF(int i) {
    }

    @Override // X.C0YVV
    public final void LJIIIZ() {
        this.l = -1;
    }

    @Override // X.C0YVV
    public final int LJIIJJI() {
        return this.l;
    }

    @Override // X.C0YVV
    public final Aweme LJIIL() {
        return this.f2604m;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final a0 LJIJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final View LJIJJ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
        ScrollStateObserver scrollStateObserver = null;
        if (this.l != -1) {
            Iterator<? extends ScrollStateObserver> it = observers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ScrollStateObserver next = it.next();
                Integer numValueOf = Integer.valueOf(next.LJIIJJI());
                int i = this.l;
                if (numValueOf != null && numValueOf.intValue() == i) {
                    scrollStateObserver = next;
                    break;
                }
            }
            ScrollStateObserver scrollStateObserver2 = scrollStateObserver;
            if (scrollStateObserver2 != null) {
                LJIL(16, scrollStateObserver2);
                return scrollStateObserver2;
            }
        }
        return super.LJIILJJIL(observers);
    }

    @Override // X.C0YVV
    public final void LIZ(int i, Aweme aweme) {
        this.l = i;
        this.f2604m = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C879460YVh(RecyclerView view, a0 manager) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.j = view;
        this.k = manager;
        this.l = -1;
    }
}
