package com.bytedance.android.gamecp.business.view;

import X.C05DN;
import X.C0XNL;
import X.C826900WPd;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.DouyinBallLoadingAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class GamePromoteBottomLoadingView extends FrameLayout {
    public final DouyinBallLoadingAnimationView a;
    public final TextView b;
    public final TextView c;
    public Function0<Unit> d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePromoteBottomLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ() {
        this.a.setVisibility(8);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
    }

    public final void LIZIZ() {
        this.b.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119827));
        this.b.setVisibility(0);
        this.a.setVisibility(8);
        this.c.setVisibility(8);
    }

    public final void LIZJ() {
        this.c.setVisibility(8);
        this.a.setVisibility(0);
        this.b.setVisibility(8);
    }

    private final CharSequence getLoadErrorContent() {
        int iIndexOf$default;
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113564);
        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f113565);
        if (strLJIIJ == null || strLJIIJ2 == null || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJIIJ, strLJIIJ2, 0, false, 6, (Object) null)) < 0) {
            return "";
        }
        int length = strLJIIJ2.length() + iIndexOf$default;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJIIJ);
        spannableStringBuilder.setSpan(new C05DN(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, new ALambdaS851S0100000_20(this, 23)), iIndexOf$default, length, 33);
        return spannableStringBuilder;
    }

    public final void setMessage(String str) {
        this.b.setText(str);
    }

    public final void setOnRetryClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.d = action;
    }

    public final void setErrorTextColor(int i) {
        this.c.setTextColor(C826900WPd.LIZJ(i));
    }

    public final void setMessageTextColor(int i) {
        this.b.setTextColor(C826900WPd.LIZJ(i));
    }

    public final void setTextSize(float f) {
        this.b.setTextSize(2, f);
        this.c.setTextSize(2, f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.v.GamePromoteBottomLoadingView", "com_bytedance_android_gamecp_business_view_GamePromoteBottomLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GamePromoteBottomLoadingView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        DouyinBallLoadingAnimationView douyinBallLoadingAnimationView = new DouyinBallLoadingAnimationView(context, null, 6);
        this.a = douyinBallLoadingAnimationView;
        TextView textView = new TextView(context);
        this.b = textView;
        TextView textView2 = new TextView(context);
        this.c = textView2;
        this.d = AFLambdaS318S0000000_20.get$arr$(9);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C826900WPd.LIZIZ(60.0f));
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        douyinBallLoadingAnimationView.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C826900WPd.LIZIZ(36.0f), C826900WPd.LIZIZ(36.0f));
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(douyinBallLoadingAnimationView, layoutParams2);
        textView.setVisibility(8);
        textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd1));
        textView.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119827));
        textView.setTextSize(2, 14.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        textView2.setVisibility(8);
        textView2.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd5));
        textView2.setText(getLoadErrorContent());
        textView2.setTextSize(2, 12.0f);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams4);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        addView(douyinBallLoadingAnimationView);
        addView(textView);
        addView(textView2);
    }
}
