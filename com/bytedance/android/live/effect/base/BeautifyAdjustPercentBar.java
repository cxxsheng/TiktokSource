package com.bytedance.android.live.effect.base;

import X.C0XNL;
import X.C1436790nNq;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BeautifyAdjustPercentBar extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final int e;
    public final int f;
    public InterfaceC1394760mI3 g;
    public final C1436790nNq h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BeautifyAdjustPercentBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final TextView getBeautifyTitleTextView() {
        return (TextView) this.a.getValue();
    }

    public final AdjustPercentBar getAdjustPercentBar() {
        return (AdjustPercentBar) this.b.getValue();
    }

    public final ImageView getMinusIcon() {
        return (ImageView) this.c.getValue();
    }

    public final ImageView getPlusIcon() {
        return (ImageView) this.d.getValue();
    }

    public final void I1() {
        int percent;
        int maxPercent;
        int minPercent;
        boolean z;
        AdjustPercentBar adjustPercentBar = getAdjustPercentBar();
        boolean z2 = false;
        if (adjustPercentBar != null) {
            percent = adjustPercentBar.getPercent();
        } else {
            percent = 0;
        }
        ImageView minusIcon = getMinusIcon();
        if (minusIcon != null) {
            AdjustPercentBar adjustPercentBar2 = getAdjustPercentBar();
            if (adjustPercentBar2 != null) {
                minPercent = adjustPercentBar2.getMinPercent();
            } else {
                minPercent = 0;
            }
            if (percent > minPercent) {
                z = true;
            } else {
                z = false;
            }
            minusIcon.setEnabled(z);
        }
        ImageView plusIcon = getPlusIcon();
        if (plusIcon != null) {
            AdjustPercentBar adjustPercentBar3 = getAdjustPercentBar();
            if (adjustPercentBar3 != null) {
                maxPercent = adjustPercentBar3.getMaxPercent();
            } else {
                maxPercent = 0;
            }
            if (percent < maxPercent) {
                z2 = true;
            }
            plusIcon.setEnabled(z2);
        }
    }

    public final void setOnLevelChangeListener(InterfaceC1394760mI3 onLevelChangeListener) {
        Intrinsics.checkNotNullParameter(onLevelChangeListener, "onLevelChangeListener");
        this.g = onLevelChangeListener;
    }

    public final void setPercent(int i) {
        AdjustPercentBar adjustPercentBar = getAdjustPercentBar();
        if (adjustPercentBar != null) {
            adjustPercentBar.setPercent(i);
        }
        I1();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ba.BeautifyAdjustPercentBar", "com_bytedance_android_live_effect_base_BeautifyAdjustPercentBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEnableSingeAdjust(boolean z) {
        if (z) {
            ImageView minusIcon = getMinusIcon();
            if (minusIcon != null) {
                minusIcon.setVisibility(0);
            }
            ImageView plusIcon = getPlusIcon();
            if (plusIcon != null) {
                plusIcon.setVisibility(0);
                return;
            }
            return;
        }
        ImageView minusIcon2 = getMinusIcon();
        if (minusIcon2 != null) {
            minusIcon2.setVisibility(8);
        }
        ImageView plusIcon2 = getPlusIcon();
        if (plusIcon2 == null) {
            return;
        }
        plusIcon2.setVisibility(8);
    }

    public final void E1(String title, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (z) {
            TextView beautifyTitleTextView = getBeautifyTitleTextView();
            if (beautifyTitleTextView != null) {
                beautifyTitleTextView.setVisibility(0);
            }
            ImageView minusIcon = getMinusIcon();
            if (minusIcon != null) {
                LayoutParamExtensionsKt.LJIIL(minusIcon, this.e);
            }
            TextView beautifyTitleTextView2 = getBeautifyTitleTextView();
            if (beautifyTitleTextView2 != null) {
                beautifyTitleTextView2.setText(title);
                return;
            }
            return;
        }
        TextView beautifyTitleTextView3 = getBeautifyTitleTextView();
        if (beautifyTitleTextView3 != null) {
            beautifyTitleTextView3.setVisibility(8);
        }
        ImageView minusIcon2 = getMinusIcon();
        if (minusIcon2 == null) {
            return;
        }
        LayoutParamExtensionsKt.LJIIL(minusIcon2, this.f);
    }

    public final void D1(int i, int i2, int i3) {
        AdjustPercentBar adjustPercentBar = getAdjustPercentBar();
        if (adjustPercentBar != null) {
            adjustPercentBar.LIZIZ(i, i2, i3);
        }
        AdjustPercentBar adjustPercentBar2 = getAdjustPercentBar();
        if (adjustPercentBar2 != null) {
            adjustPercentBar2.setDefaultCircleConfig(R.color.white);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautifyAdjustPercentBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 471));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 470));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 472));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 473));
        this.e = C1621630sBy.LIZJ(7.0f);
        this.f = C1621630sBy.LIZJ(14.0f);
        this.h = new C1436790nNq(this);
        InterfaceC1394760mI3 interfaceC1394760mI3 = new InterfaceC1394760mI3() { // from class: X.0nNr
            @Override // X.InterfaceC1394760mI3
            public final void LIZIZ() {
                InterfaceC1394760mI3 interfaceC1394760mI32 = this.LIZ.g;
                if (interfaceC1394760mI32 != null) {
                    interfaceC1394760mI32.LIZIZ();
                }
                this.LIZ.h.getClass();
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZ(int i2) {
                InterfaceC1394760mI3 interfaceC1394760mI32 = this.LIZ.g;
                if (interfaceC1394760mI32 != null) {
                    interfaceC1394760mI32.LIZ(i2);
                }
                this.LIZ.h.getClass();
            }

            @Override // X.InterfaceC1394760mI3
            public final void LIZLLL(int i2) {
                InterfaceC1394760mI3 interfaceC1394760mI32 = this.LIZ.g;
                if (interfaceC1394760mI32 != null) {
                    interfaceC1394760mI32.LIZLLL(i2);
                }
                this.LIZ.h.LIZLLL(i2);
            }
        };
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3af2, this);
        ImageView minusIcon = getMinusIcon();
        if (minusIcon != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(minusIcon, new ACListenerS43S0100000_6(this, 98));
        }
        ImageView plusIcon = getPlusIcon();
        if (plusIcon != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(plusIcon, new ACListenerS43S0100000_6(this, 99));
        }
        I1();
        AdjustPercentBar adjustPercentBar = getAdjustPercentBar();
        if (adjustPercentBar != null) {
            adjustPercentBar.setOnLevelChangeListener(interfaceC1394760mI3);
        }
        AdjustPercentBar adjustPercentBar2 = getAdjustPercentBar();
        if (adjustPercentBar2 != null) {
            adjustPercentBar2.setDefaultCircleConfig(R.color.white);
        }
    }

    public /* synthetic */ BeautifyAdjustPercentBar(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public final void H1(int i, int i2, int i3, boolean z) {
        AdjustPercentBar adjustPercentBar = getAdjustPercentBar();
        if (adjustPercentBar != null) {
            adjustPercentBar.LIZLLL(i, i2, i3, z);
        }
        I1();
    }
}
