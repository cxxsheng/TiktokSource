package com.bytedance.android.live.broadcast.alltoolbar.adapter;

import X.AbstractC1449890niy;
import X.C1449760nil;
import Y.ACListenerS17S0200000_3;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AllMoreItemViewHolder extends AbstractC1449890niy<C1449760nil> {
    public final Lazy a;
    public final Lazy b;

    @Override // X.AbstractC1449890niy
    public final void h2(C1449760nil itemConfig) {
        Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
        itemConfig.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllMoreItemViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.aj0);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(itemView, 8));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(itemView, 7));
        this.b = lazy;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy.getValue(), new ACListenerS17S0200000_3(itemView, this, 6));
    }
}
