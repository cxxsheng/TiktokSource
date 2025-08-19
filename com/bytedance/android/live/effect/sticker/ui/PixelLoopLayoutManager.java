package com.bytedance.android.live.effect.sticker.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes45.dex */
public final class PixelLoopLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void setMeasuredDimension(Rect rect, int i, int i2) {
        super.setMeasuredDimension(rect, View.MeasureSpec.makeMeasureSpec(0, Integer.MIN_VALUE), i2);
    }
}
