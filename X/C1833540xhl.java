package X;

import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentSelectPublicGroupOtherGroupItemView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833540xhl extends ConstraintLayout {
    public final C1056600dUd a;
    public final CommentSelectPublicGroupOtherGroupItemView b;
    public boolean c;

    public final C1056600dUd getP() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d A[PHI: r1
      0x001d: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:9:0x001b, B:7:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onShow() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentSelectPublicGroupOtherGroupItemView r0 = r3.b
            r1 = 1
            r0.f = r1
            r0.D1()
            boolean r0 = r3.c
            if (r0 != 0) goto L25
            r3.c = r1
            java.lang.String r0 = X.C1848800y6N.LIZ
            X.0dUd r0 = r3.a
            java.lang.String r2 = ""
            if (r0 == 0) goto L1a
            java.lang.String r1 = r0.LIZ
            if (r1 != 0) goto L1d
        L1a:
            r1 = r2
            if (r0 == 0) goto L22
        L1d:
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L22
            r2 = r0
        L22:
            X.C1848800y6N.LJJIL(r1, r2)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1833540xhl.onShow():void");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.com4.CommentSelectPublicGroupListEmptyView", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_comment_CommentSelectPublicGroupListEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1833540xhl(Context context, C1056600dUd c1056600dUd) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c1056600dUd;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d172c, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fej);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.srt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        CommentSelectPublicGroupOtherGroupItemView commentSelectPublicGroupOtherGroupItemView = (CommentSelectPublicGroupOtherGroupItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = commentSelectPublicGroupOtherGroupItemView;
        commentSelectPublicGroupOtherGroupItemView.setP(c1056600dUd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS73S0100000_36(this, 24));
    }
}
