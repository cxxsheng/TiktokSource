package com.bytedance.android.livesdk.interactivity.publicscreen.ui;

import X.C0XNL;
import X.C1610470rty;
import X.C1963307fo;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveMessageLoaderTip extends FrameLayout {
    public final TextView a;
    public final View b;
    public final ManyAnimator.Controller c;

    private final int getResourceLayout() {
        return R.layout.__res_0x7f0d3f1d;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ui.LiveMessageLoaderTip", "com_bytedance_android_livesdk_interactivity_publicscreen_ui_LiveMessageLoaderTip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setAlpha(0.0f);
            }
            this.c.LIZJ();
            return;
        }
        if (!this.c.LIZIZ()) {
            return;
        }
        this.c.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMessageLoaderTip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getResourceLayout(), this, true);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
        this.a = textView;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11a2ef);
            textView.setTextColor(-1);
            textView.setMinHeight((int) UtilityKotlinExtentionsKt.LJIIIZ(28));
        }
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 809);
        ManyAnimator.Companion.getClass();
        this.c = C1963307fo.LIZIZ(aLambdaS887S0100000_3, C1610470rty.LIZ());
    }
}
