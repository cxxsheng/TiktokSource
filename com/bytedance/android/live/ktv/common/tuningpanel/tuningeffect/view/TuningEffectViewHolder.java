package com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.view;

import X.C05F3;
import X.InterfaceC654770PfU;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TuningEffectViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public TuningEffectItem e;

    public final HSImageView h2() {
        return (HSImageView) this.c.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TuningEffectViewHolder(View itemView, InterfaceC654770PfU tuningEffectInnerCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(tuningEffectInnerCallback, "tuningEffectInnerCallback");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 119));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 117));
        this.b = lazy;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 116));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 118));
        this.d = lazy2;
        HSImageView hSImageViewH2 = h2();
        if (hSImageViewH2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageViewH2, C05F3.LIZ(500L, new ALambdaS488S0200000_15(this, tuningEffectInnerCallback, 27)));
        }
        TextView textView = (TextView) lazy2.getValue();
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textView);
        }
        View view = (View) lazy.getValue();
        if (view != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJJ, view);
        }
    }
}
