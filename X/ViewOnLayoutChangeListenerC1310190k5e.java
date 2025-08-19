package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.teen.search.general.ui.util.RecyclerViewExKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnLayoutChangeListenerC1310190k5e extends RecyclerView.OnScrollListener implements InterfaceC1309980k5J, View.OnLayoutChangeListener {
    public final C1310450k64 a;
    public RecyclerView b;
    public final C1310220k5h c;
    public int d = -1;
    public final List<InterfaceC1309980k5J> e = new ArrayList();

    @Override // X.InterfaceC1309980k5J
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC1309980k5J
    public final void LJJIIJZLJL(String oldId, String newId) {
        Intrinsics.checkNotNullParameter(oldId, "oldId");
        Intrinsics.checkNotNullParameter(newId, "newId");
    }

    @Override // X.InterfaceC1309980k5J
    public final void LLILL() {
        int i = 0;
        for (InterfaceC1309980k5J interfaceC1309980k5J : this.e) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            interfaceC1309980k5J.LLILL();
            i = i2;
        }
    }

    public ViewOnLayoutChangeListenerC1310190k5e(C1310450k64 c1310450k64) {
        this.a = c1310450k64;
        this.c = new C1310220k5h(c1310450k64);
    }

    public final void LLJJIJIL(RecyclerView recyclerView) {
        List<View> listLIZJ = RecyclerViewExKt.LIZJ(recyclerView);
        ((ArrayList) this.e).clear();
        int i = 0;
        for (Object obj : listLIZJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder((View) obj);
            if (viewHolderFindContainingViewHolder instanceof AbstractC1310200k5f) {
                ((ArrayList) this.e).add(((AbstractC1310200k5f) viewHolderFindContainingViewHolder).W());
            }
            i = i2;
        }
    }

    public final void LLJJJIL(RecyclerView recyclerView) {
        View view;
        AbstractC1310200k5f abstractC1310200k5f;
        boolean zCanScrollHorizontally = true ^ recyclerView.canScrollHorizontally(1);
        List<View> listLIZ = RecyclerViewExKt.LIZ(recyclerView);
        if (zCanScrollHorizontally) {
            view = (View) CollectionsKt___CollectionsKt.lastOrNull((List) listLIZ);
        } else {
            view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
        }
        if (view == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(view);
        if ((viewHolderFindContainingViewHolder instanceof AbstractC1310200k5f) && (abstractC1310200k5f = (AbstractC1310200k5f) viewHolderFindContainingViewHolder) != null) {
            abstractC1310200k5f.k2(this.d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Object parent = recyclerView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        if (i == 0 && view.getScrollX() == 0) {
            LLJJJIL(recyclerView);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c5, code lost:
    
        r9.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010d, code lost:
    
        ((java.util.ArrayList) r6.d).add(new X.C1310310k5q(r7.LIZ, r7.LIZIZ, r7.LIZJ));
        ((java.util.ArrayList) r6.f).add(r7);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLayoutChangeListenerC1310190k5e.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    @Override // X.InterfaceC1309980k5J
    public final void LJJLIL(int i, int i2, String aid, boolean z) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        int i3 = 0;
        if (i == this.d && aid.length() == 0) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                return;
            }
            LLJJJIL(recyclerView);
            return;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((InterfaceC1309980k5J) next).LJJLIL(i, i2, aid, z);
            i3 = i4;
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null && recyclerView2.getScrollState() == 0 && (recyclerView = this.b) != null) {
            LLJJIJIL(recyclerView);
        }
    }
}
