package com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UserViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public final ImageView h2() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 28));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 24));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 27));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 26));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 25));
    }
}
