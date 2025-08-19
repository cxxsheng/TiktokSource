package com.bytedance.android.ec.hybrid.list.holder;

import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECDefLoadMoreViewHolder extends ECLoadMoreViewHolder {
    public final FrameLayout p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECDefLoadMoreViewHolder(FrameLayout frameLayout) {
        super(frameLayout);
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        this.p = frameLayout;
    }
}
