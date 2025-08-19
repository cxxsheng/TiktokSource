package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.api.IImageModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvCommonStackAvatarViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public IImageModel c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvCommonStackAvatarViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 421));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 420));
    }
}
