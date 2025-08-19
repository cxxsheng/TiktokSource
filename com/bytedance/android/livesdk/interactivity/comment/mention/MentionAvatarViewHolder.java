package com.bytedance.android.livesdk.interactivity.comment.mention;

import X.AbstractC1582200rAN;
import X.C1583150rBu;
import X.InterfaceC1583180rBx;
import X.InterfaceC777860UWn;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionAvatarViewHolder;
import com.bytedance.android.livesdk.widget.TransparentCircleIconView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MentionAvatarViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final InterfaceC1583180rBx b;
    public final AbstractC1582200rAN c;
    public final TransparentCircleIconView d;
    public final ImageView e;
    public final MentionCheckBoxWrapper f;
    public final TextView g;
    public C1583150rBu h;
    public int i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionAvatarViewHolder(View view, InterfaceC1583180rBx selectListener, AbstractC1582200rAN bridges) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(selectListener, "selectListener");
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        this.a = view;
        this.b = selectListener;
        this.c = bridges;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qqr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TransparentCircleIconView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qqq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qqu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        MentionCheckBoxWrapper mentionCheckBoxWrapper = new MentionCheckBoxWrapper(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        this.f = mentionCheckBoxWrapper;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qqt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.i = -1;
        ((List) mentionCheckBoxWrapper.LIZJ.getValue()).add(new InterfaceC777860UWn() { // from class: X.0rC9
            @Override // X.InterfaceC777860UWn
            public final void LIZ(boolean z) {
                MentionAvatarViewHolder mentionAvatarViewHolder = this.LIZ;
                C1583150rBu c1583150rBu = mentionAvatarViewHolder.h;
                if (c1583150rBu == null) {
                    return;
                }
                c1583150rBu.LIZIZ = z;
                if (z) {
                    mentionAvatarViewHolder.d.setCircleRadius(UtilityKotlinExtentionsKt.LJIIIZ(12));
                    UtilityKotlinExtentionsKt.LJIJI(this.LIZ.e);
                    this.LIZ.f.LIZ.setVisibility(0);
                } else {
                    mentionAvatarViewHolder.f.LIZ.setVisibility(8);
                    MentionAvatarViewHolder mentionAvatarViewHolder2 = this.LIZ;
                    if (mentionAvatarViewHolder2.j) {
                        mentionAvatarViewHolder2.d.setCircleRadius(UtilityKotlinExtentionsKt.LJIIIZ(12));
                        UtilityKotlinExtentionsKt.LJIL(this.LIZ.e);
                    } else {
                        mentionAvatarViewHolder2.d.setCircleRadius(0.0f);
                        UtilityKotlinExtentionsKt.LJIJI(this.LIZ.e);
                    }
                }
                this.LIZ.b.LIZ(c1583150rBu, z);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.mention.MentionAvatarViewHolder.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                    LIZ(this, view2);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x012b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.bytedance.android.livesdk.interactivity.comment.mention.MentionAvatarViewHolder.AnonymousClass2 r26, android.view.View r27) {
                /*
                    Method dump skipped, instructions count: 567
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.mention.MentionAvatarViewHolder.AnonymousClass2.LIZ(com.bytedance.android.livesdk.interactivity.comment.mention.MentionAvatarViewHolder$2, android.view.View):void");
            }
        });
    }
}
