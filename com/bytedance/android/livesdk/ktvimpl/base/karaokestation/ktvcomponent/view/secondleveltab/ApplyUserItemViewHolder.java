package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab;

import X.InterfaceC655840PhD;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ApplyUserItemViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC655840PhD a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplyUserItemViewHolder(View itemView, InterfaceC655840PhD interfaceC655840PhD) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC655840PhD;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 280));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 282));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 287));
        this.d = lazy;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 283));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 284));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 289));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 285));
        this.h = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 286));
        this.i = lazy3;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 281));
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 288));
        this.k = lazy4;
        TextView textView = (TextView) lazy.getValue();
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJJIJ, textView);
        }
        TextView textView2 = (TextView) lazy3.getValue();
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJJIJIIJI, textView2);
        }
        View view = (View) lazy2.getValue();
        if (view != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJJIJIIJIL, view);
        }
        View view2 = (View) lazy4.getValue();
        if (view2 != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJJIJIL, view2);
        }
    }
}
