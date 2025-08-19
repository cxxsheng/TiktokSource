package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.absettings.MixAutoPlayExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881560YbP extends SearchHittingArea implements InterfaceC883500YeX {
    public final RecyclerView j;
    public final a0 k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet<Integer> f2610m;
    public final C881570YbQ n;
    public final boolean o;
    public final List<Class<? extends ScrollStateObserver>> p;
    public Pair<? extends ScrollStateObserver, C776710USc> q;
    public final Set<Integer> r;

    @Override // X.InterfaceC883500YeX
    public final void LJ() {
    }

    @Override // X.InterfaceC883500YeX
    public final void onDestroy() {
    }

    @Override // X.InterfaceC883500YeX
    public final HashSet<Integer> LJII() {
        return this.f2610m;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final boolean LJIIZILJ() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final a0 LJIJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final View LJIJJ() {
        return this.j;
    }

    @Override // X.InterfaceC883500YeX
    public final Integer LIZIZ() {
        ScrollStateObserver first;
        Pair<? extends ScrollStateObserver, C776710USc> pair = this.q;
        if (pair != null && (first = pair.getFirst()) != null) {
            return Integer.valueOf(first.LJIIJJI());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final void LJIILLIIL() {
        this.j.getGlobalVisibleRect(this.f);
        float fHeight = this.f.height();
        Rect rect = this.e;
        Rect rect2 = this.f;
        int i = rect2.left;
        int i2 = rect2.top;
        rect.set(i, i2, rect2.right, (int) (i2 + (this.n.LIZ() * fHeight)));
    }

    @Override // X.InterfaceC883500YeX
    public final void LJI(int i) {
        this.f2610m.add(Integer.valueOf(i));
    }

    public final void LJJIFFI(Pair<? extends ScrollStateObserver, C776710USc> pair) {
        ScrollStateObserver first;
        ScrollStateObserver first2;
        View view;
        int iLIZJ;
        SearchPlayer searchPlayer;
        Pair<? extends ScrollStateObserver, C776710USc> pair2 = this.q;
        if (pair2 != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        if (pair != null) {
            first2 = pair.getFirst();
        } else {
            first2 = null;
        }
        if (first == first2) {
            return;
        }
        if (first != null && LJIL(32, first)) {
            first.LJIJ();
        }
        if (pair == null) {
            pair = null;
        } else {
            LJIL(16, pair.getFirst());
            ScrollStateObserver first3 = pair.getFirst();
            if (first3 != null) {
                boolean z = true;
                if (this.n.LJ() != 1) {
                    z = false;
                }
                int iIdentityHashCode = System.identityHashCode(first3);
                if (!this.r.contains(Integer.valueOf(iIdentityHashCode))) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.j.findViewHolderForAdapterPosition(first3.LJIIJJI());
                    if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null && (iLIZJ = C883290YeC.LIZJ(view)) != -2 && iLIZJ != -1 && (searchPlayer = (SearchPlayer) C0YN2.LIZIZ(view, SearchPlayer.class)) != null) {
                        searchPlayer.muteInCurrentPage(z);
                    }
                    this.r.add(Integer.valueOf(iIdentityHashCode));
                }
            }
        }
        this.q = pair;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        Object next;
        Object next2;
        C776710USc second;
        Intrinsics.checkNotNullParameter(observers, "observers");
        if (this.l && this.o && SearchMediaCenter.LJII) {
            this.f.set(0, 0, 0, 0);
            this.e.set(0, 0, 0, 0);
            LJIILLIIL();
            ArrayList arrayList = new ArrayList();
            for (ScrollStateObserver scrollStateObserver : observers) {
                if (this.f2610m.contains(Integer.valueOf(scrollStateObserver.LJIIJJI()))) {
                    arrayList.add(scrollStateObserver);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ScrollStateObserver scrollStateObserver2 = (ScrollStateObserver) it.next();
                Rect location = scrollStateObserver2.getLocation();
                Intrinsics.checkNotNullExpressionValue(location, "getLocation(...)");
                arrayList2.add(new Pair(scrollStateObserver2, new C776710USc(0.0f, LJJI(location, this.f))));
            }
            Iterator it2 = arrayList2.iterator();
            if (!it2.hasNext()) {
                next = null;
            } else {
                next = it2.next();
                if (it2.hasNext()) {
                    float f = ((C776710USc) ((Pair) next).getSecond()).LIZIZ;
                    do {
                        Object next3 = it2.next();
                        float f2 = ((C776710USc) ((Pair) next3).getSecond()).LIZIZ;
                        if (Float.compare(f, f2) < 0) {
                            next = next3;
                            f = f2;
                        }
                    } while (it2.hasNext());
                }
            }
            Pair<? extends ScrollStateObserver, C776710USc> pair = (Pair) next;
            if (pair != null) {
                ScrollStateObserver first = pair.getFirst();
                if (first != null) {
                    first.LJIIL();
                }
                pair.getSecond();
                if (pair.getSecond().LIZIZ >= this.n.LIZLLL()) {
                    LJJIFFI(pair);
                    return pair.getFirst();
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(observers, 10));
            for (ScrollStateObserver scrollStateObserver3 : observers) {
                Rect location2 = scrollStateObserver3.getLocation();
                Intrinsics.checkNotNullExpressionValue(location2, "getLocation(...)");
                float fLJJI = LJJI(location2, this.e);
                Rect location3 = scrollStateObserver3.getLocation();
                Intrinsics.checkNotNullExpressionValue(location3, "getLocation(...)");
                arrayList3.add(new Pair(scrollStateObserver3, new C776710USc(fLJJI, LJJI(location3, this.f))));
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Object next4 = it3.next();
                Pair pair2 = (Pair) next4;
                if (((C776710USc) pair2.getSecond()).LIZ >= this.n.LIZIZ() && ((C776710USc) pair2.getSecond()).LIZIZ >= 1 - this.n.LIZJ() && this.p.contains(pair2.getFirst().getClass())) {
                    arrayList4.add(next4);
                }
            }
            Iterator it4 = arrayList4.iterator();
            if (!it4.hasNext()) {
                next2 = null;
            } else {
                next2 = it4.next();
                if (it4.hasNext()) {
                    int i = ((ScrollStateObserver) ((Pair) next2).getFirst()).getLocation().left;
                    do {
                        Object next5 = it4.next();
                        int i2 = ((ScrollStateObserver) ((Pair) next5).getFirst()).getLocation().left;
                        if (i > i2) {
                            next2 = next5;
                            i = i2;
                        }
                    } while (it4.hasNext());
                }
            }
            Pair<? extends ScrollStateObserver, C776710USc> pair3 = (Pair) next2;
            if (pair3 != null) {
                ScrollStateObserver first2 = pair3.getFirst();
                if (first2 != null) {
                    first2.LJIIL();
                }
                second = pair3.getSecond();
            } else {
                second = null;
            }
            Objects.toString(second);
            LJJIFFI(pair3);
            if (pair3 != null) {
                return pair3.getFirst();
            }
        }
        return null;
    }

    public final float LJJI(Rect rect, Rect rect2) {
        int i = rect.right;
        int i2 = rect.left;
        int i3 = (i - i2) * (rect.bottom - rect.top);
        int iMax = Math.max(i2, rect2.left);
        int iMax2 = Math.max(rect.top, rect2.top);
        int iMin = Math.min(rect.right, rect2.right);
        int iMin2 = Math.min(rect.bottom, rect2.bottom);
        float f = (iMin - iMax) * (iMin2 - iMax2);
        if (iMax < iMin && iMax2 < iMin2) {
            return f / i3;
        }
        return 0.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881560YbP(RecyclerView view, a0 manager) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.j = view;
        this.k = manager;
        this.l = true;
        this.f2610m = new HashSet<>();
        C881570YbQ c881570YbQLIZLLL = C881600YbT.LIZJ.LIZLLL();
        this.n = c881570YbQLIZLLL == null ? new C881570YbQ(0.5f, 0, 0.5f, 0.5f, 0.2f, CollectionsKt__CollectionsKt.emptyList(), 0.5f) : c881570YbQLIZLLL;
        this.o = MixAutoPlayExperiment.LIZIZ;
        this.p = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C0Y9G.class, C0Y9W.class});
        this.r = new LinkedHashSet();
    }
}
