package X;

import Y.ASListenerS2S0100000_6;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0BVJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BVJ {
    public final RecyclerView LIZ;
    public final C0BVI LIZIZ;
    public final Set<Integer> LIZJ;

    public final void LIZ() {
        List listEmptyList;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            listEmptyList = CollectionsKt___CollectionsKt.toList(new IntRange(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()));
        } else if (layoutManager instanceof GridLayoutManager) {
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
            listEmptyList = CollectionsKt___CollectionsKt.toList(new IntRange(linearLayoutManager2.findFirstVisibleItemPosition(), linearLayoutManager2.findLastVisibleItemPosition()));
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != -1 && this.LIZJ.add(Integer.valueOf(iIntValue))) {
                this.LIZIZ.LIZ(iIntValue);
            }
        }
    }

    public C0BVJ(RecyclerView recyclerView, C0BVF tracker) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.LIZ = recyclerView;
        this.LIZIZ = tracker;
        this.LIZJ = new LinkedHashSet();
        recyclerView.addOnScrollListener(new ASListenerS2S0100000_6(this, 1));
        LIZ();
    }
}
