package com.bytedance.android.live.uikit.recyclerview;

import X.AbstractC21240117xU;
import X.C21240217xV;

/* loaded from: classes39.dex */
public abstract class LoadMoreRecyclerViewAdapter extends AbstractC21240117xU {
    public C21240217xV b;

    @Override // X.AbstractC21240117xU, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (getBasicItemCount() == 0) {
            return 0;
        }
        return super.getItemCount();
    }
}
