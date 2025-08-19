package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ResolutionDowngradeView extends ConstraintLayout {
    public LayoutInflater a;
    public ViewGroup b;
    public TextView c;
    public boolean d;
    public Function0<Unit> e;
    public String f;

    public final boolean getEnableAnim() {
        return false;
    }

    public final boolean getAnimShowed() {
        return this.d;
    }

    public final LayoutInflater getLayoutInflater() {
        return this.a;
    }

    public Function0<Unit> getOnSelectResolutionDowngrade() {
        return this.e;
    }

    public String getResolutionText() {
        return this.f;
    }

    public final TextView getResolutionTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final ViewGroup getRootView() {
        return this.b;
    }

    public final void setAnimShowed(boolean z) {
        this.d = z;
    }

    public final void setLayoutInflater(LayoutInflater layoutInflater) {
        this.a = layoutInflater;
    }

    public final void setResolutionTextView(TextView textView) {
        this.c = textView;
    }

    public final void setRootView(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    public void setOnSelectResolutionDowngrade(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.e = function0;
    }

    public void setResolutionText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f = value;
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(value);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResolutionDowngradeView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.a = layoutInflaterFrom;
        this.e = AFLambdaS298S0000000_2.get$arr$(62);
        this.f = "";
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d4118, this, true), R.id.see);
        this.c = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 619));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ResolutionDowngradeView", "com_bytedance_android_livesdk_chatroom_ui_ResolutionDowngradeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
