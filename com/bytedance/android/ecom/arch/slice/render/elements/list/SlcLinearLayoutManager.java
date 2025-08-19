package com.bytedance.android.ecom.arch.slice.render.elements.list;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes53.dex */
public final class SlcLinearLayoutManager extends LinearLayoutManager {
    public final boolean a;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.a) {
            if (getOrientation() == 0) {
                return new RecyclerView.LayoutParams(-2, -1);
            }
            return new RecyclerView.LayoutParams(-1, -2);
        }
        return super.generateDefaultLayoutParams();
    }

    public SlcLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, false);
        this.a = z;
    }
}
