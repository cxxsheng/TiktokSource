package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvComponentChallengeResultView extends ConstraintLayout {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public View e;
    public View f;

    public final void E1() {
        ConstraintLayout.LayoutParams layoutParams;
        Object layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams4 = null;
        if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams3;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.rightToRight = 0;
            layoutParams.leftToLeft = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setTranslationX(0.0f);
        View view = this.e;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            layoutParams4.rightToRight = 0;
            layoutParams4.leftToLeft = -1;
        }
        View view2 = this.e;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams4);
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setBackgroundResource(R.drawable.__res_0x7f086dba);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setBackgroundResource(R.drawable.__res_0x7f086293);
        }
        View view4 = this.f;
        if (view4 != null) {
            view4.setBackgroundResource(R.drawable.__res_0x7f086293);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.ui.KtvComponentChallengeResultView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_ui_KtvComponentChallengeResultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgressBarRange(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("0");
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(i);
            textView2.setText(StringBuilderCache.release(sb));
        }
    }

    public final void setChallengeTypeText(int i) {
        if (i == KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue()) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText("");
            }
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086dae);
            drawableLJIIJJI.setBounds(0, 0, UtilityKotlinExtentionsKt.LJIIJ(11), UtilityKotlinExtentionsKt.LJIIJ(11));
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setCompoundDrawables(drawableLJIIJJI, null, null, null);
                return;
            }
            return;
        }
        if (i == KtvChallengeType.KTV_CHALLENGE_TYPE_MIDI.getValue()) {
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setCompoundDrawables(null, null, null, null);
            }
            TextView textView4 = this.c;
            if (textView4 == null) {
                return;
            }
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119da8));
            return;
        }
        if (i != KtvChallengeType.KTV_CHALLENGE_TYPE_LIKE.getValue()) {
            return;
        }
        TextView textView5 = this.c;
        if (textView5 != null) {
            textView5.setCompoundDrawables(null, null, null, null);
        }
        TextView textView6 = this.c;
        if (textView6 == null) {
            return;
        }
        textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119da7));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvComponentChallengeResultView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(int i, int i2, int i3) {
        int i4;
        if (i >= i2) {
            i4 = i2;
        } else {
            i4 = i;
        }
        int width = i3 - (getWidth() / 2);
        int width2 = getWidth() / 2;
        float f = (i4 / i2) * i3;
        float f2 = width;
        if (f < f2) {
            f2 = f;
        }
        float f3 = width2;
        if (f < f3) {
            setTranslationX(0.0f);
        } else if (i >= i2) {
            setTranslationX(0.0f);
            E1();
        } else {
            setTranslationX(f2 - f3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvComponentChallengeResultView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3d83, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_5_res_0x7f0a19db);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_7_res_0x7f0a19b5);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_6_res_0x7f0a19b4);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_3_res_0x7f0a19d9);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nys);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_v_res_0x7f0a19d1);
    }
}
