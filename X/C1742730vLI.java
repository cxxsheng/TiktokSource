package X;

import Y.ACListenerS43S0100000_6;
import Y.ATListenerS640S0100000_34;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742730vLI extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int j = 0;
    public final View a;
    public final C0BCD b;
    public final RemoteImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final View g;
    public Resources h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1742730vLI(View rootView, C0BCD listener) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = rootView;
        this.b = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v53);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v5x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sl6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.smd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.i = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS43S0100000_6(this, 657));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ATListenerS640S0100000_34(this, 26));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS43S0100000_6(this, 658));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r6, com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r7, boolean r8) {
        /*
            r5 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.h = r7
            r5.i = r6
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r5.d
            java.lang.String r0 = r7.getDisplayName()
            r1.setText(r0)
            java.lang.String r0 = r7.getDescription()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r3 = 0
            if (r0 == 0) goto Ldf
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r5.e
            r0 = 8
            r1.setVisibility(r0)
        L24:
            com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder r2 = new com.ss.android.ugc.aweme.emoji.utils.LoadParams$Builder
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.c
            r2.<init>(r0)
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r2.LIZIZ
            r4 = 1
            r0.LJI = r4
            java.lang.String r1 = r7.getIconUrl()
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r2.LIZIZ
            r0.LIZJ = r1
            boolean r0 = r7.isAdd()
            if (r0 == 0) goto Ldc
            X.0xzm r0 = com.ss.android.ugc.aweme.im.service.IIMInternalService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = X.C1844710xzm.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getImMainProxy()
            X.0vQm r0 = r0.userFrescoImCache()
            boolean r0 = r0.LIZ
            if (r0 == 0) goto Ldc
            r0 = 1
        L54:
            r2.LIZIZ(r0)
            com.ss.android.ugc.aweme.emoji.utils.LoadParams r0 = r2.LIZ()
            X.C1883590z0U.LIZIZ(r0)
            boolean r0 = r7.isAdd()
            if (r0 != 0) goto L72
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r5.h
            if (r0 == 0) goto La3
            int r1 = r0.getStickerType()
            r0 = 19
            if (r1 != r0) goto La3
            if (r8 == 0) goto La3
        L72:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r5.f
            android.view.View r0 = r5.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131100056(0x7f060198, float:1.7812483E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r5.f
            android.view.View r0 = r5.itemView
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131831576(0x7f112b18, float:1.9296181E38)
            java.lang.String r0 = r1.getString(r0)
            r2.setText(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.f
            r0.setSelected(r4)
            java.lang.String r1 = "取消添加"
        L9d:
            android.view.View r0 = r5.g
            X.C1474605jB.LIZJ(r0, r1)
            return
        La3:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r5.f
            android.view.View r0 = r5.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131099796(0x7f060094, float:1.7811955E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r5.f
            android.view.View r0 = r5.itemView
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131831574(0x7f112b16, float:1.9296177E38)
            java.lang.String r0 = r0.getString(r1)
            r2.setText(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.f
            r0.setSelected(r3)
            android.view.View r0 = r5.itemView
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L9d
        Ldc:
            r0 = 0
            goto L54
        Ldf:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r5.e
            r0.setVisibility(r3)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r5.e
            java.lang.String r0 = r7.getDescription()
            r1.setText(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1742730vLI.h2(int, com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources, boolean):void");
    }
}
