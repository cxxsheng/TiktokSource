package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import X.AbstractC311080C1f;
import X.C05F3;
import X.C0C1L;
import X.C1621630sBy;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ChatRoomPanelItemNormalVH extends AbstractC311080C1f {
    public final HSImageView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    @Override // X.AbstractC311080C1f
    public final void i2(AbstractC311080C1f holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomPanelItemNormalVH(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s1m);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s1n);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.osx);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.red_dot);
    }

    @Override // X.AbstractC311080C1f
    public final void h2(C0C1L panelItem) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        this.b.setText(panelItem.LJIIIZ());
        if (panelItem.LIZLLL() > 0) {
            this.a.setActualImageResource(panelItem.LIZLLL());
        } else {
            panelItem.LIZ(this.a);
        }
        this.b.setTextColor(panelItem.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, C05F3.LIZ(500L, new ALambdaS890S0100000_6(panelItem, 427)));
        if (panelItem.LJIIJJI()) {
            this.d.setVisibility(0);
        }
        if (panelItem.LJFF().length() > 0) {
            this.c.setVisibility(0);
            this.c.setText(panelItem.LJFF());
            this.c.setTextColor(panelItem.LJI());
            this.c.setBackground(C1621630sBy.LJIIJJI(panelItem.LJII()));
        } else {
            this.c.setVisibility(8);
        }
        this.a.setClickable(!panelItem.LJIIIIZZ());
    }
}
