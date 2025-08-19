package com.bytedance.android.live.liveinteract.linkpanel.viewholder;

import X.AbstractC296050BcG;
import X.C05F3;
import X.C1621630sBy;
import X.C295910Bc2;
import X.C295930Bc4;
import X.C296060BcH;
import X.C296120BcN;
import X.InterfaceC295990BcA;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SimplePreApplyViewHolder extends RecyclerView.ViewHolder {
    public final Map<AbstractC296050BcG, View> a;
    public final TextView b;
    public final HSImageView c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SimplePreApplyViewHolder(View view, Map<AbstractC296050BcG, ? extends View> badgeTypeMap) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(badgeTypeMap, "badgeTypeMap");
        this.a = badgeTypeMap;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2s6_res_0x7f0abb0e);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j0l);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_desc);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rx5);
    }

    public final void h2(PrepareApplyUser prepareApplyUser, int i) {
        IBaseUser baseUser;
        String strValueOf;
        if (prepareApplyUser != null && (baseUser = prepareApplyUser.getBaseUser()) != null) {
            ImageUtil.LJIIL(this.c, baseUser.getAvatarThumb());
            TextView textView = this.b;
            if (i >= 99) {
                strValueOf = "99+";
            } else {
                strValueOf = String.valueOf(i);
            }
            textView.setText(strValueOf);
            this.d.setText(baseUser.getNickName());
            LinearLayout linearLayout = this.f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayout, 1, linearLayout.getChildCount() - 1);
            InterfaceC295990BcA[] interfaceC295990BcAArr = new InterfaceC295990BcA[3];
            C295910Bc2 c295910Bc2 = C295910Bc2.LIZ;
            c295910Bc2.LJFF(baseUser);
            if (!c295910Bc2.LJ()) {
                c295910Bc2 = null;
            }
            interfaceC295990BcAArr[0] = c295910Bc2;
            C295930Bc4 c295930Bc4 = C295930Bc4.LIZ;
            c295930Bc4.LJFF(baseUser);
            if (!c295930Bc4.LJ()) {
                c295930Bc4 = null;
            }
            interfaceC295990BcAArr[1] = c295930Bc4;
            C296120BcN c296120BcN = C296120BcN.LIZ;
            c296120BcN.LJI(C296120BcN.LJ(baseUser, null));
            if (!c296120BcN.LJFF()) {
                c296120BcN = null;
            }
            interfaceC295990BcAArr[2] = c296120BcN;
            for (InterfaceC295990BcA interfaceC295990BcA : C296060BcH.LIZLLL(CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt__CollectionsKt.mutableListOf(interfaceC295990BcAArr)), LinkPanelUtilKt.LJIJI())) {
                View view = this.a.get(interfaceC295990BcA.LIZIZ());
                if (view != null) {
                    interfaceC295990BcA.LIZJ(view, null);
                    this.f.addView(view);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(baseUser, 236)));
            TextView textView2 = this.e;
            if (textView2 != null) {
                long j = 1000;
                textView2.setText(TimeUtils.getTimeDescription(C1621630sBy.LJI(), prepareApplyUser.LIZ() * j, prepareApplyUser.LJI * j));
            }
        }
    }
}
