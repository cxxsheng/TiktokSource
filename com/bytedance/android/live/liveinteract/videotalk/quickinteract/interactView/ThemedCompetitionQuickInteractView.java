package com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView;

import X.C05F3;
import X.C0C2Z;
import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C1643106Os;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C652210PbM;
import X.C665240PwN;
import X.C666980PzB;
import X.InterfaceC311380C2j;
import X.InterfaceC665050Pw4;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ThemedCompetitionQuickInteractView;
import com.bytedance.android.livesdk.chatroom.model.interact.SelectionType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ThemedCompetitionQuickInteractView extends FrameLayout {
    public final String a;
    public final View b;
    public final View c;
    public final HSImageView d;
    public final ViewGroup e;
    public final TextView f;
    public final TextView g;
    public final FrameLayout h;
    public final C665240PwN i;
    public String j;
    public boolean k;

    public final View getAnimationBg() {
        return this.c;
    }

    public final C665240PwN getAnimationHelper() {
        return this.i;
    }

    public final HSImageView getIcon() {
        return this.d;
    }

    public final ViewGroup getIconContainer() {
        return this.e;
    }

    public final TextView getScoreView() {
        return this.g;
    }

    public final View getStaticBg() {
        return this.b;
    }

    public final TextView getThankView() {
        return this.f;
    }

    public final int getState() {
        return this.i.LJIIJ;
    }

    public final void LIZJ() {
        this.d.setScaleX(1.0f);
        this.d.setScaleY(1.0f);
        LayoutParamExtensionsKt.LJIIL(this.d, C1621630sBy.LIZJ(0.0f));
        LayoutParamExtensionsKt.LJIILIIL(this.d, C1621630sBy.LIZJ(0.0f));
        C307130Bu8.e.getClass();
        if (C307120Bu7.LIZJ() == SelectionType.SCORING.getValue()) {
            setIconVisibility(false);
        }
    }

    public final void setBackground(int i) {
        this.b.setBackgroundResource(i);
    }

    public final void setState(int i) {
        this.i.LJIIJ = i;
    }

    public final void LIZIZ(String str) {
        this.j = str;
        if (((Boolean) C0Q6W.Z.getValue(null, C0Q6W.LIZ[283])).booleanValue()) {
            C665240PwN c665240PwN = this.i;
            if (c665240PwN.LJIIJ == 0) {
                c665240PwN.LJII(str, new ALambdaS899S0100000_15(this, 286));
                return;
            }
            return;
        }
        this.i.LJII(str, AFLambdaS369S0000000_15.get$arr$(80));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.qui.int20.the18", "com_bytedance_android_live_liveinteract_videotalk_quickinteract_interactView_ThemedCompetitionQuickInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIconVisibility(boolean z) {
        if (z) {
            this.e.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams);
            return;
        }
        this.e.setVisibility(8);
        ViewGroup.LayoutParams layoutParams2 = this.h.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, marginLayoutParams2);
    }

    public final void LIZ(QuickInteractTask task) {
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.LJIIIIZZ) {
            C665240PwN c665240PwN = this.i;
            c665240PwN.getClass();
            QuickInteractTask quickInteractTask = c665240PwN.LJIIJJI;
            if (quickInteractTask != null) {
                str = quickInteractTask.LIZLLL;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, task.LIZLLL)) {
                c665240PwN.LIZIZ();
                return;
            }
            return;
        }
        String str2 = task.LIZIZ;
        if (str2 != null && str2.length() != 0 && !TextUtils.equals(this.j, task.LIZIZ)) {
            this.j = task.LIZIZ;
            this.i.LIZ(task, new ALambdaS846S0100000_15(this, 188), new ALambdaS846S0100000_15(this, 189), null, null);
            return;
        }
        InterfaceC311380C2j.LJJJJJL.getClass();
        InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
        if (interfaceC311380C2jLIZ != null) {
            interfaceC311380C2jLIZ.w0(task);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedCompetitionQuickInteractView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "ThemedCompetitionQuickInteractView";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3ef9, this, true);
        setClipChildren(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l3m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l12);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l13);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l1c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0fn_res_0x7f0aac47);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sk__res_0x7f0a7ac5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.i = new C665240PwN(this, new InterfaceC665050Pw4() { // from class: X.0PwL
            @Override // X.InterfaceC665050Pw4
            public final void LIZ(String score) {
                Intrinsics.checkNotNullParameter(score, "score");
                ThemedCompetitionQuickInteractView themedCompetitionQuickInteractView = this.LIZ;
                if (!TextUtils.equals(score, themedCompetitionQuickInteractView.j)) {
                    themedCompetitionQuickInteractView.LIZIZ(themedCompetitionQuickInteractView.j);
                }
            }
        });
        this.j = "0";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 284)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 285)));
        C666980PzB.LIZ(hSImageView);
        LIZLLL(0, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004 A[Catch: Exception -> 0x00a4, TRY_ENTER, TryCatch #0 {Exception -> 0x00a4, blocks: (B:5:0x0004, B:9:0x0019, B:11:0x001f, B:12:0x003a, B:14:0x0040, B:16:0x0044, B:17:0x004b, B:19:0x004f, B:29:0x007a, B:31:0x00a0, B:21:0x0060, B:24:0x0066, B:25:0x006d, B:27:0x0071, B:20:0x0057, B:6:0x000a, B:8:0x0010), top: B:36:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r5 = this;
            r3 = 1
            if (r7 == 0) goto L4
            goto La
        L4:
            com.bytedance.android.live.core.widget.HSImageView r0 = r5.d     // Catch: java.lang.Exception -> La4
            X.C666980PzB.LIZ(r0)     // Catch: java.lang.Exception -> La4
            goto L19
        La:
            int r0 = r7.length()     // Catch: java.lang.Exception -> La4
            if (r0 <= 0) goto L4
            com.bytedance.android.live.core.widget.HSImageView r1 = r5.d     // Catch: java.lang.Exception -> La4
            android.net.Uri r0 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> La4
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIILJJIL(r1, r0)     // Catch: java.lang.Exception -> La4
        L19:
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> La4
            if (r0 != 0) goto L57
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable     // Catch: java.lang.Exception -> La4
            r1.<init>()     // Catch: java.lang.Exception -> La4
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r8)     // Catch: java.lang.Exception -> La4
            r1.setColor(r0)     // Catch: java.lang.Exception -> La4
            r0 = 30
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)     // Catch: java.lang.Exception -> La4
            float r0 = (float) r0     // Catch: java.lang.Exception -> La4
            r1.setCornerRadius(r0)     // Catch: java.lang.Exception -> La4
            android.view.View r0 = r5.b     // Catch: java.lang.Exception -> La4
            r0.setBackground(r1)     // Catch: java.lang.Exception -> La4
        L3a:
            boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Exception -> La4
            if (r0 != 0) goto L60
            android.widget.TextView r1 = r5.f     // Catch: java.lang.Exception -> La4
            if (r1 == 0) goto L4b
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r9)     // Catch: java.lang.Exception -> La4
            r1.setTextColor(r0)     // Catch: java.lang.Exception -> La4
        L4b:
            android.widget.TextView r1 = r5.g     // Catch: java.lang.Exception -> La4
            if (r1 == 0) goto L78
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r9)     // Catch: java.lang.Exception -> La4
            r1.setTextColor(r0)     // Catch: java.lang.Exception -> La4
            goto L78
        L57:
            android.view.View r1 = r5.b     // Catch: java.lang.Exception -> La4
            r0 = 2131257451(0x7f08686b, float:1.8131718E38)
            r1.setBackgroundResource(r0)     // Catch: java.lang.Exception -> La4
            goto L3a
        L60:
            android.widget.TextView r1 = r5.f     // Catch: java.lang.Exception -> La4
            java.lang.String r2 = "#FFFFFF"
            if (r1 == 0) goto L6d
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> La4
            r1.setTextColor(r0)     // Catch: java.lang.Exception -> La4
        L6d:
            android.widget.TextView r1 = r5.g     // Catch: java.lang.Exception -> La4
            if (r1 == 0) goto L78
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> La4
            r1.setTextColor(r0)     // Catch: java.lang.Exception -> La4
        L78:
            if (r6 != r3) goto La0
            com.bytedance.android.live.core.widget.HSImageView r0 = r5.d     // Catch: java.lang.Exception -> La4
            r1 = 1072315761(0x3fea3d71, float:1.83)
            r0.setScaleX(r1)     // Catch: java.lang.Exception -> La4
            com.bytedance.android.live.core.widget.HSImageView r0 = r5.d     // Catch: java.lang.Exception -> La4
            r0.setScaleY(r1)     // Catch: java.lang.Exception -> La4
            com.bytedance.android.live.core.widget.HSImageView r1 = r5.d     // Catch: java.lang.Exception -> La4
            r2 = 1082130432(0x40800000, float:4.0)
            int r0 = X.C1621630sBy.LIZJ(r2)     // Catch: java.lang.Exception -> La4
            int r0 = -r0
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIIL(r1, r0)     // Catch: java.lang.Exception -> La4
            com.bytedance.android.live.core.widget.HSImageView r1 = r5.d     // Catch: java.lang.Exception -> La4
            int r0 = X.C1621630sBy.LIZJ(r2)     // Catch: java.lang.Exception -> La4
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIILIIL(r1, r0)     // Catch: java.lang.Exception -> La4
            r5.setIconVisibility(r3)     // Catch: java.lang.Exception -> La4
            return
        La0:
            r5.LIZJ()     // Catch: java.lang.Exception -> La4
            return
        La4:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.liv1.vid5.qui.int20.the18"
            java.lang.String r2 = "uicbcomwid"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = r5.a
            java.lang.String r0 = "updateIconByCommonWidget error!"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ThemedCompetitionQuickInteractView.LIZLLL(int, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.k) {
            int iLIZ = C652210PbM.LIZ(((Number) C0Q6W.b0.getValue(null, C0Q6W.LIZ[285])).intValue());
            if (iLIZ > 0) {
                C1643106Os.LIZ(this, new int[]{iLIZ, iLIZ, iLIZ, iLIZ});
            }
            this.k = true;
        }
    }
}
