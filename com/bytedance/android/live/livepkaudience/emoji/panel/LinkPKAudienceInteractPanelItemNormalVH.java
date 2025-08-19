package com.bytedance.android.live.livepkaudience.emoji.panel;

import X.C05F0;
import X.C05F3;
import X.C05F4;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LinkPKAudienceInteractPanelItemNormalVH extends C05F0 {
    public final HSImageView a;
    public final TextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkPKAudienceInteractPanelItemNormalVH(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s1m);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s1n);
    }

    @Override // X.C05F0
    public final void h2(C05F4 panelItem) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        this.b.setText(panelItem.LIZLLL());
        if (panelItem.LIZJ() > 0) {
            this.a.setActualImageResource(panelItem.LIZJ());
        } else {
            HSImageView icon = this.a;
            Intrinsics.checkNotNullParameter(icon, "icon");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, C05F3.LIZ(500L, new ALambdaS886S0100000_2(panelItem, 47)));
    }
}
