package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047280dFb extends RecyclerView.ViewCacheExtension {
    public final Map<Integer, RecyclerView.ViewHolder> LIZ;

    public C1047280dFb(Map<Integer, RecyclerView.ViewHolder> map) {
        this.LIZ = map;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
    public final View getViewForPositionAndType(RecyclerView.Recycler recycler, int i, int i2) {
        RecyclerView.ViewHolder viewHolderRemove;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        if (i2 != 2 && i2 != 11 && i2 != 1 && i2 != 0) {
            return null;
        }
        Map<Integer, RecyclerView.ViewHolder> map = this.LIZ;
        if (map != null) {
            viewHolderRemove = map.remove(Integer.valueOf(i));
        } else {
            viewHolderRemove = null;
        }
        if (i2 != 2 ? !(i2 != 11 ? i2 != 1 ? i2 != 0 || (viewHolderRemove instanceof ViewOnClickListenerC1040410d4W) : !(!(viewHolderRemove instanceof C1039480d31)) : (viewHolderRemove instanceof C1042300d7Z)) : (!(viewHolderRemove instanceof C1039490d32))) {
            return null;
        }
        if (viewHolderRemove == null) {
            return null;
        }
        return viewHolderRemove.itemView;
    }
}
