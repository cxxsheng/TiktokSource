package com.bytedance.android.ec.hybrid.list.prebind;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridViewCacheExtension extends RecyclerView.ViewCacheExtension {
    public final ECHybridRecyclerViewPreBindHelper LIZ;

    public ECHybridViewCacheExtension(ECHybridRecyclerViewPreBindHelper preBindHelper) {
        Intrinsics.checkNotNullParameter(preBindHelper, "preBindHelper");
        this.LIZ = preBindHelper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
    public final View getViewForPositionAndType(RecyclerView.Recycler recycler, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((HashMap) this.LIZ.LIZIZ).remove(Integer.valueOf(i));
        if (viewHolder != null) {
            return viewHolder.itemView;
        }
        return null;
    }
}
