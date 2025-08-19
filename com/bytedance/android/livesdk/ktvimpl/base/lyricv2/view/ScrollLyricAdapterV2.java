package com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view;

import X.AbstractC656700Pib;
import X.C652880PcR;
import X.C653050Pci;
import X.C656670PiY;
import X.C656680PiZ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ScrollLyricAdapterV2 extends RecyclerView.Adapter<AbstractC656700Pib> {
    public final ScrollLyricConfigV2 a;
    public final C653050Pci b;
    public final ACListenerS40S0100000_2 c;

    static {
        new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.LIZIZ.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC656700Pib holder = (AbstractC656700Pib) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.i2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b.LIZIZ.get(i).LIZ == 2) {
            return 1;
        }
        if (this.b.LIZIZ.get(i).LIZ == 3) {
            return 2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC656700Pib vh = (AbstractC656700Pib) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        C652880PcR c652880PcR = this.b.LIZIZ.get(i);
        Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
        vh.h2(c652880PcR, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        int i2 = this.a.LIZ;
        if (i2 <= 0) {
            i2 = -2;
        }
        if (i == 2) {
            final View view = new View(p0.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(1, this.a.LJIIL));
            final ScrollLyricConfigV2 scrollLyricConfigV2 = this.a;
            return new AbstractC656700Pib(view, scrollLyricConfigV2) { // from class: X.0Pia
                public final View b;

                @Override // X.AbstractC656700Pib
                public final void i2() {
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view, scrollLyricConfigV2);
                    Intrinsics.checkNotNullParameter(view, "emptyView");
                    Intrinsics.checkNotNullParameter(scrollLyricConfigV2, "config");
                    this.b = view;
                }

                @Override // X.AbstractC656700Pib
                public final void h2(C652880PcR lyricLine, int i3) {
                    Intrinsics.checkNotNullParameter(lyricLine, "lyricLine");
                    View view2 = this.b;
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = this.a.LJIIL;
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
            };
        }
        FrameLayout frameLayout = new FrameLayout(p0.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, i2));
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C656670PiY c656670PiY = new C656670PiY(context, this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c656670PiY, this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c656670PiY, new ViewGroup.LayoutParams(-1, -1));
        return new C656680PiZ(frameLayout, c656670PiY, this.a);
    }

    public ScrollLyricAdapterV2(Context context, ScrollLyricConfigV2 config, C653050Pci model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = config;
        this.b = model;
        this.c = new ACListenerS40S0100000_2(this, 792);
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 483);
        model.getClass();
        model.LJFF.add(aLambdaS899S0100000_15);
    }
}
