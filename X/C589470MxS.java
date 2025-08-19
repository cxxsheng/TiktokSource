package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589470MxS extends RecyclerView.ViewCacheExtension {
    public final Map<Integer, C10BO> LIZ = new LinkedHashMap();

    @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
    public final View getViewForPositionAndType(RecyclerView.Recycler recycler, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i2));
        if (viewHolder == null) {
            return null;
        }
        if (viewHolder.itemView.getParent() == null) {
            return viewHolder.itemView;
        }
        this.LIZ.remove(Integer.valueOf(i2));
        return null;
    }
}
