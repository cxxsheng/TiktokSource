package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.viewholder;

import X.AbstractC1472480oJP;
import X.InterfaceC1472510oJS;
import X.ViewOnClickListenerC1274604s1;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BaseBusinessToolItemViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC1472510oJS a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public void h2(AbstractC1472480oJP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.setText(data.LIZJ());
        this.c.setText(data.LIZ);
        this.d.setImageResource(data.LIZ());
        this.a.w3(data);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ViewOnClickListenerC1274604s1(new ALambdaS503S0200000_30(this, data, 99), 500L));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBusinessToolItemViewHolder(View itemView, InterfaceC1472510oJS businessToolItemListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(businessToolItemListener, "businessToolItemListener");
        this.a = businessToolItemListener;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ctq);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ctl);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ctp);
    }
}
