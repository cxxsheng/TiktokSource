package com.bytedance.android.live.livepkaudience.list;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkPreApplyTitleViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkPreApplyTitleViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 155));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 156));
    }
}
