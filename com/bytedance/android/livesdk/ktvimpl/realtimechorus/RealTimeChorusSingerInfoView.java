package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C05F3;
import X.C0XNL;
import X.C1621630sBy;
import X.C648980PQv;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RealTimeChorusSingerInfoView extends ConstraintLayout {
    public boolean a;
    public float b;
    public float c;
    public String d;
    public String e;
    public NumberScrollViewFlipper f;
    public View g;
    public TextView h;
    public ImageView i;
    public Function0<C648980PQv> j;

    public final Function0<C648980PQv> getGetCurUserChorusDataCB() {
        return this.j;
    }

    public final void setGetCurUserChorusDataCB(Function0<C648980PQv> function0) {
        this.j = function0;
    }

    public final void setSelfVisibility(int i) {
        setVisibility(i);
    }

    public final void E1(String chorusScore) {
        Intrinsics.checkNotNullParameter(chorusScore, "chorusScore");
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae65, chorusScore));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.rea34", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_RealTimeChorusSingerInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RealTimeChorusSingerInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if ((r6 - r1) > 0.1f) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r15.b = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r15.a != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        r15.a = true;
        r2.LIZ(r16, new kotlin.jvm.internal.ALambdaS846S0100000_15(r15, 488), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(java.lang.String r16, java.lang.String r17) {
        /*
            r15 = this;
            java.lang.String r4 = "w"
            java.lang.String r0 = "chorusNum"
            r9 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "colorString"
            r5 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r9.length()
            r11 = 0
            r3 = 1
            if (r0 != 0) goto L19
            return
        L19:
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.NumberScrollViewFlipper r2 = r15.f
            if (r2 == 0) goto L88
            r15.d = r9
            r15.e = r5
            boolean r0 = kotlin.text.StringsKt.contains(r9, r4, r3)     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L3e
            java.lang.String r10 = "w"
            r13 = 6
            r14 = 0
            r12 = r11
            int r0 = kotlin.text.StringsKt.indexOf$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L40
            java.lang.String r1 = r9.substring(r11, r0)     // Catch: java.lang.Exception -> L40
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L40
        L39:
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.Exception -> L40
            goto L4d
        L3e:
            r1 = r9
            goto L39
        L40:
            r8 = move-exception
            java.lang.String r7 = "c.b.a.li.ktv.rea5.rea34"
            java.lang.String r6 = "pacho2num1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r1, r0)
            r1 = 0
        L4d:
            r15.c = r1
            float r0 = r15.b
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L57
            r15.b = r1
        L57:
            boolean r0 = r15.a
            if (r0 == 0) goto L5c
            return
        L5c:
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.NumberScrollViewFlipper r0 = r15.f
            if (r0 == 0) goto L63
            r0.setTextColor(r5)
        L63:
            float r1 = r15.b
            float r6 = r15.c
            boolean r0 = kotlin.text.StringsKt.contains(r9, r4, r3)
            if (r0 == 0) goto L89
            float r1 = r6 - r1
            r0 = 1036831949(0x3dcccccd, float:0.1)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lae
        L76:
            r15.b = r6
            boolean r0 = r15.a
            if (r0 != 0) goto L88
            r15.a = r3
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 488(0x1e8, float:6.84E-43)
            r1.<init>(r15, r0)
            r2.LIZ(r9, r1, r3)
        L88:
            return
        L89:
            long r7 = com.bytedance.android.live.api.KtExtFunsKt.parseLong(r9)
            r4 = 100
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 > 0) goto La5
            r4 = 10001(0x2711, double:4.941E-320)
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 >= 0) goto La5
            r0 = 1
        L9a:
            float r1 = r6 - r1
            if (r0 == 0) goto La7
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lae
            goto L76
        La5:
            r0 = 0
            goto L9a
        La7:
            r0 = 1092616192(0x41200000, float:10.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lae
            goto L76
        Lae:
            r0 = 190(0xbe, float:2.66E-43)
            kotlin.jvm.internal.AFLambdaS312S0000000_15 r0 = kotlin.jvm.internal.AFLambdaS312S0000000_15.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS312S0000000_15 r0 = (kotlin.jvm.internal.AFLambdaS312S0000000_15) r0
            r2.LIZ(r9, r0, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusSingerInfoView.D1(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealTimeChorusSingerInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "0";
        this.e = "#ffffff";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d409a, this);
        this.f = (NumberScrollViewFlipper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dk0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dkz);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.evc);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dk9);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dkk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 698)));
        D1("0", "#00FFE0");
        E1("0");
    }
}
