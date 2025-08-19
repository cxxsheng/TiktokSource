package com.bytedance.android.live.liveinteract.linkpanel.viewholder;

import X.AbstractC296050BcG;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SimpleGuestApplyViewHolder extends RecyclerView.ViewHolder {
    public final Map<AbstractC296050BcG, View> a;
    public final TextView b;
    public final HSImageView c;
    public final TextView d;
    public final TextView e;
    public final ConstraintLayout f;
    public final LinearLayout g;
    public final View h;
    public IWaitingListUser i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SimpleGuestApplyViewHolder(View view, Map<AbstractC296050BcG, ? extends View> badgeTypeMap) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(badgeTypeMap, "badgeTypeMap");
        this.a = badgeTypeMap;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2s6_res_0x7f0abb0e);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j0l);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_desc);
        this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rx5);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u6z);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h6d);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser r19, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser, java.lang.Integer> r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.viewholder.SimpleGuestApplyViewHolder.h2(com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser, kotlin.jvm.functions.Function1):void");
    }
}
