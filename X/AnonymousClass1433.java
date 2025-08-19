package X;

import Y.ASListenerS28S0100000_40;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SkyLightRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1433, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1433 {
    public static final /* synthetic */ int LJ = 0;
    public final RecyclerView LIZ;
    public final LinearLayoutManager LIZIZ;
    public C143A LIZJ;
    public List<C143A> LIZLLL = new ArrayList();

    public final void LIZ() {
        int iFindFirstCompletelyVisibleItemPosition;
        int i;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        AbstractC202437142u abstractC202437142u;
        C141Y c141y;
        Object objFindViewHolderForAdapterPosition;
        C143A c143a;
        AbstractC202437142u abstractC202437142u2;
        C141Y c141y2;
        C143A c143a2 = null;
        if (AnonymousClass1438.LIZJ) {
            LinearLayoutManager linearLayoutManager = this.LIZIZ;
            if (linearLayoutManager != null) {
                int iFindFirstCompletelyVisibleItemPosition2 = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                RecyclerView recyclerView = this.LIZ;
                if (recyclerView != null) {
                    objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstCompletelyVisibleItemPosition2);
                } else {
                    objFindViewHolderForAdapterPosition = null;
                }
                if ((objFindViewHolderForAdapterPosition instanceof AbstractC202437142u) && (abstractC202437142u2 = (AbstractC202437142u) objFindViewHolderForAdapterPosition) != null && (c141y2 = abstractC202437142u2.c) != null && c141y2.LIZ == 1 && (objFindViewHolderForAdapterPosition instanceof C143A) && (c143a2 = (C143A) objFindViewHolderForAdapterPosition) != null) {
                    if (Intrinsics.areEqual(c143a2, this.LIZJ) && c143a2.isPlaying()) {
                        c143a2.show();
                    } else {
                        c143a2.LIZLLL();
                    }
                }
                if (!Intrinsics.areEqual(c143a2, this.LIZJ) && (c143a = this.LIZJ) != null) {
                    c143a.stopPlay();
                }
                this.LIZJ = c143a2;
                return;
            }
            return;
        }
        if (this.LIZIZ == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        LinearLayoutManager linearLayoutManager2 = this.LIZIZ;
        int iFindLastCompletelyVisibleItemPosition = -1;
        if (linearLayoutManager2 != null) {
            iFindFirstCompletelyVisibleItemPosition = linearLayoutManager2.findFirstCompletelyVisibleItemPosition();
        } else {
            iFindFirstCompletelyVisibleItemPosition = -1;
        }
        LinearLayoutManager linearLayoutManager3 = this.LIZIZ;
        if (linearLayoutManager3 != null) {
            iFindLastCompletelyVisibleItemPosition = linearLayoutManager3.findLastCompletelyVisibleItemPosition();
        }
        if (iFindFirstCompletelyVisibleItemPosition >= 0 && iFindLastCompletelyVisibleItemPosition >= 0 && iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
            while (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                RecyclerView recyclerView2 = this.LIZ;
                if (recyclerView2 != null) {
                    i = iFindFirstCompletelyVisibleItemPosition + 1;
                    viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindFirstCompletelyVisibleItemPosition);
                } else {
                    i = iFindFirstCompletelyVisibleItemPosition;
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractC202437142u) && (abstractC202437142u = (AbstractC202437142u) viewHolderFindViewHolderForAdapterPosition) != null && (c141y = abstractC202437142u.c) != null && c141y.LIZ == 1 && (viewHolderFindViewHolderForAdapterPosition instanceof C143A)) {
                    arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                }
                iFindFirstCompletelyVisibleItemPosition = i;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C143A c143a3 = (C143A) it.next();
            if (this.LIZLLL.contains(c143a3) && c143a3.isPlaying()) {
                c143a3.show();
            } else {
                c143a3.LIZLLL();
            }
        }
        for (C143A c143a4 : this.LIZLLL) {
            if (!arrayList.contains(c143a4)) {
                c143a4.stopPlay();
            }
        }
        this.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public AnonymousClass1433(SkyLightRecyclerView skyLightRecyclerView, LinearLayoutManager linearLayoutManager) {
        this.LIZ = skyLightRecyclerView;
        this.LIZIZ = linearLayoutManager;
        ASListenerS28S0100000_40 aSListenerS28S0100000_40 = new ASListenerS28S0100000_40(this, 4);
        if (skyLightRecyclerView != null) {
            skyLightRecyclerView.addOnScrollListener(aSListenerS28S0100000_40);
        }
    }
}
