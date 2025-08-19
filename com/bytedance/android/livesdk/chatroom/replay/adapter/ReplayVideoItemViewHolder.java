package com.bytedance.android.livesdk.chatroom.replay.adapter;

import X.C18389072a;
import X.C18456074p;
import X.InterfaceC1679906bC;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayVideoItemViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC1679906bC a;
    public final DataCenter b;
    public final Function1<C18389072a, Unit> c;
    public final Function1<C18389072a, Unit> d;
    public final View e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C18456074p f6286m;

    public final TextView h2() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView i2() {
        return (TextView) this.j.getValue();
    }

    public final TextView j2() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReplayVideoItemViewHolder(InterfaceC1679906bC interfaceC1679906bC, DataCenter dataCenter, Function1<? super C18389072a, Unit> selectedListener, Function1<? super C18389072a, Unit> actionListener, View rootView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(selectedListener, "selectedListener");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = interfaceC1679906bC;
        this.b = dataCenter;
        this.c = selectedListener;
        this.d = actionListener;
        this.e = rootView;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 109));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 111));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 110));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 114));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 112));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 113));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 108));
    }
}
