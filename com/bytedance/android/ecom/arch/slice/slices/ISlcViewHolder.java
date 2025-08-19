package com.bytedance.android.ecom.arch.slice.slices;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.ISlice;

/* loaded from: classes53.dex */
public interface ISlcViewHolder extends ISlcRootView {
    void LLLZIIL(boolean z);

    void LLLZZ(ISlice iSlice, boolean z);

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcRootView
    View getSlcRootView();

    View getSlcView();

    void recycleViewHolder();
}
