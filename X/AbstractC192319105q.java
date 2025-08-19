package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC192319105q extends RecyclerView.ItemDecoration {
    public abstract void LIZLLL(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        InterfaceC192320105r interfaceC192320105r;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == -1 && (view instanceof InterfaceC192320105r)) {
            outRect.set(((InterfaceC192320105r) view).getCacheItemOffsets());
        } else {
            LIZLLL(outRect, view, parent, state, childAdapterPosition);
        }
        if ((view instanceof InterfaceC192320105r) && (interfaceC192320105r = (InterfaceC192320105r) view) != null) {
            interfaceC192320105r.setCacheItemOffsets(outRect);
        }
    }
}
