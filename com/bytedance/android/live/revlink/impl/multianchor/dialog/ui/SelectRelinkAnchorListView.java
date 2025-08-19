package com.bytedance.android.live.revlink.impl.multianchor.dialog.ui;

import X.C05F3;
import X.C0XNL;
import X.C1621630sBy;
import X.C20986716xi;
import X.InterfaceC1615890s2i;
import Y.AObjectS23S0210000_32;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SelectRelinkAnchorListView extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public final String a;
    public final ArrayList<String> b;
    public InterfaceC1615890s2i c;

    public final List<String> getSelectedAnchorList() {
        return this.b;
    }

    public final void setSelectCallback(InterfaceC1615890s2i callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.di.ui.SelectRelinkAnchorListView", "com_bytedance_android_live_revlink_impl_multianchor_dialog_ui_SelectRelinkAnchorListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.List<? extends com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "linkUsers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r6)
            java.util.Iterator r3 = r7.iterator()
        Lc:
            boolean r0 = r3.hasNext()
            r5 = 0
            if (r0 == 0) goto L7c
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo r0 = (com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L7a
            java.lang.String r1 = r0.getIdString()
        L24:
            java.lang.String r0 = r6.a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc
        L2c:
            com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo r2 = (com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo) r2
            if (r2 == 0) goto L36
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r2.getUser()
            if (r1 != 0) goto L40
        L36:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = X.C20986716xi.LIZ()
            if (r0 == 0) goto L4a
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r0.getOwner()
        L40:
            r0 = 1
            if (r1 == 0) goto L4a
            android.view.View r0 = r6.LIZ(r1, r0)
            r6.addView(r0)
        L4a:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r7.iterator()
        L53:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo r0 = (com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L78
            java.lang.String r1 = r0.getIdString()
        L6a:
            java.lang.String r0 = r6.a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L53
            r4.add(r2)
            goto L53
        L78:
            r1 = r5
            goto L6a
        L7a:
            r1 = r5
            goto L24
        L7c:
            r2 = r5
            goto L2c
        L7e:
            java.util.Iterator r2 = r4.iterator()
        L82:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r2.next()
            com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo r0 = (com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r0.getUser()
            if (r1 == 0) goto L82
            r0 = 0
            android.view.View r0 = r6.LIZ(r1, r0)
            r6.addView(r0)
            goto L82
        L9d:
            java.util.ArrayList<java.lang.String> r3 = r6.b
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r7.iterator()
        Lae:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r1.next()
            com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo r0 = (com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto Lc6
            java.lang.String r0 = r0.getIdString()
            if (r0 != 0) goto Lc8
        Lc6:
            java.lang.String r0 = ""
        Lc8:
            r2.add(r0)
            goto Lae
        Lcc:
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r2)
            java.util.Set r1 = kotlin.collections.CollectionsKt.subtract(r3, r0)
            java.util.ArrayList<java.lang.String> r0 = r6.b
            r0.removeAll(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.ui.SelectRelinkAnchorListView.LIZIZ(java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectRelinkAnchorListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C20986716xi.LIZJ();
        this.b = new ArrayList<>();
    }

    public final View LIZ(IBaseUser iBaseUser, boolean z) throws Throwable {
        boolean z2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d415d, this, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w0m);
        String nickName = iBaseUser.getNickName();
        if (nickName == null) {
            nickName = "";
        }
        textView.setText(nickName);
        ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lf6), iBaseUser.getAvatarThumb());
        if (!z && !this.b.contains(iBaseUser.getIdString())) {
            z2 = false;
        } else {
            z2 = true;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setSelected(z2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.leftMargin = C1621630sBy.LIZJ(4.0f);
        layoutParams.rightMargin = C1621630sBy.LIZJ(4.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, C05F3.LIZ(500L, new AObjectS23S0210000_32(this, iBaseUser, z, 2)));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(iBaseUser.getIdString());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
