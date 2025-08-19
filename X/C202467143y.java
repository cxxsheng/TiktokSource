package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.143y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202467143y extends RecyclerView.OnScrollListener {
    public final Set<C144D> a;
    public Integer b;

    public C202467143y() {
        C144E.LIZIZ = this;
        this.a = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        C144D next;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
            Iterator<C144D> it = this.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.getPosition() == iFindFirstCompletelyVisibleItemPosition) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C144D c144d = next;
            if (c144d != null) {
                c144d.LIZIZ(0, true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        for (C144D c144d : this.a) {
            int position = c144d.getPosition();
            Integer num = this.b;
            if (num != null && position == num.intValue()) {
                this.b = null;
            } else {
                c144d.LIZ();
            }
        }
    }
}
