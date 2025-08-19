package com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view;

import X.C0B90;
import X.C291400BNn;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TuningButtonListViewHolder extends RecyclerView.ViewHolder {
    public final C0B90 a;
    public C291400BNn b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TuningButtonListViewHolder(View itemView, C0B90 tuningButtonCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(tuningButtonCallback, "tuningButtonCallback");
        this.a = tuningButtonCallback;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 68));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 67));
        this.d = lazy;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 66));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 65));
        View view = (View) lazy.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 102));
        }
    }
}
