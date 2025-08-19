package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvComponentChallengeProgressView extends ConstraintLayout {
    public ProgressBar a;
    public KtvComponentChallengeResultView b;

    public final void setChallengeTypeText(int i) {
        KtvComponentChallengeResultView ktvComponentChallengeResultView = this.b;
        if (ktvComponentChallengeResultView != null) {
            ktvComponentChallengeResultView.setChallengeTypeText(i);
        }
    }

    public final void setProgressBarRange(int i) {
        ProgressBar progressBar = this.a;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        ProgressBar progressBar2 = this.a;
        if (progressBar2 != null) {
            progressBar2.setMax(i);
        }
        KtvComponentChallengeResultView ktvComponentChallengeResultView = this.b;
        if (ktvComponentChallengeResultView != null) {
            ktvComponentChallengeResultView.setProgressBarRange(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.ui.KtvComponentChallengeProgressView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_ui_KtvComponentChallengeProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(int i) {
        int max;
        ViewGroup.LayoutParams layoutParams;
        ProgressBar progressBar = this.a;
        if (progressBar != null) {
            progressBar.setProgress(i);
        }
        KtvComponentChallengeResultView ktvComponentChallengeResultView = this.b;
        if (ktvComponentChallengeResultView != null) {
            ProgressBar progressBar2 = this.a;
            if (progressBar2 != null) {
                max = progressBar2.getMax();
            } else {
                max = 0;
            }
            int width = getWidth();
            TextView textView = ktvComponentChallengeResultView.b;
            if (textView != null) {
                textView.setText(String.valueOf(i));
            }
            if (i > 0) {
                View view = ktvComponentChallengeResultView.e;
                ConstraintLayout.LayoutParams layoutParams2 = null;
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.rightToRight = R.id.nys;
                    layoutParams2.leftToLeft = R.id.nys;
                }
                View view2 = ktvComponentChallengeResultView.e;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                }
                View view3 = ktvComponentChallengeResultView.e;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.__res_0x7f086db9);
                }
                TextView textView2 = ktvComponentChallengeResultView.d;
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.drawable.__res_0x7f086291);
                }
                View view4 = ktvComponentChallengeResultView.f;
                if (view4 != null) {
                    view4.setBackgroundResource(R.drawable.__res_0x7f086291);
                }
                ktvComponentChallengeResultView.D1(i, max, width);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvComponentChallengeProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvComponentChallengeProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3d82, this);
        this.a = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ny0);
        this.b = (KtvComponentChallengeResultView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ny2);
    }
}
