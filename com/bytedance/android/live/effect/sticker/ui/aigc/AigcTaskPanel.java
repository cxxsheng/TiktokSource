package com.bytedance.android.live.effect.sticker.ui.aigc;

import X.C06W0;
import X.C0XNL;
import X.InterfaceC1661006Vp;
import Y.ACListenerS30S1100000_3;
import Y.ACListenerS41S0100000_3;
import Y.AUListenerS214S0100000_30;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.effect.sticker.ui.aigc.HorizontalScrollItemSelector;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class AigcTaskPanel extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5782m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public AigcTaskPanelStatus r;
    public final List<String> s;

    /* renamed from: t, reason: collision with root package name */
    public C06W0 f5783t;
    public ValueAnimator u;
    public long v;

    public final long getCurrentEffectID() {
        return this.v;
    }

    private final String getApplyBackgroundButtonText() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    private final int getApplyBackgroundButtonWidth() {
        return ((Number) this.f5782m.getValue()).intValue();
    }

    private final TextView getBlueButtonView() {
        return (TextView) this.f.getValue();
    }

    private final View getButtonContainerView() {
        return (View) this.d.getValue();
    }

    private final String getCommitTaskButtonText() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    private final int getCommitTaskButtonWidth() {
        return ((Number) this.i.getValue()).intValue();
    }

    private final int getDoneKeywordTitleTopMargin() {
        return ((Number) this.q.getValue()).intValue();
    }

    private final View getKeywordSelectorContainerView() {
        return (View) this.b.getValue();
    }

    private final TextView getKeywordTitleTextview() {
        return (TextView) this.a.getValue();
    }

    private final View getProgressView() {
        return (View) this.g.getValue();
    }

    private final String getReCommitTaskButtonText() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    private final int getReCommitTaskButtonWidth() {
        return ((Number) this.k.getValue()).intValue();
    }

    private final String getReSelectKeywordButtonText() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    private final int getReSelectKeywordButtonWidth() {
        return ((Number) this.o.getValue()).intValue();
    }

    private final int getRunningKeywordTitleTopMargin() {
        return ((Number) this.p.getValue()).intValue();
    }

    private final TextView getWhiteButtonView() {
        return (TextView) this.e.getValue();
    }

    public final HorizontalScrollItemSelector getKeywordSelectorContentView() {
        return (HorizontalScrollItemSelector) this.c.getValue();
    }

    public final void setCurrentEffectID(long j) {
        this.v = j;
    }

    public final void setListener(C06W0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f5783t = listener;
    }

    public final void setKeywordList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.s).clear();
        ((ArrayList) this.s).addAll(list);
        HorizontalScrollItemSelector keywordSelectorContentView = getKeywordSelectorContentView();
        if (keywordSelectorContentView != null) {
            keywordSelectorContentView.setKeywordList(list);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.aig.AigcTaskPanel", "com_bytedance_android_live_effect_sticker_ui_aigc_AigcTaskPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgressPercent(float f) {
        ViewGroup.LayoutParams layoutParams;
        View progressView = getProgressView();
        if (progressView != null) {
            View progressView2 = getProgressView();
            if (progressView2 != null && (layoutParams = progressView2.getLayoutParams()) != null) {
                layoutParams.width = (int) (getWidth() * f);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressView, layoutParams);
        }
    }

    public final void D1(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        AigcTaskPanelStatus aigcTaskPanelStatus = this.r;
        if (aigcTaskPanelStatus != AigcTaskPanelStatus.Running && aigcTaskPanelStatus != AigcTaskPanelStatus.Default) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.r.name());
            sb.append(" cannot convert to done");
            ALogger.e("AigcTaskPanekl", StringBuilderCache.release(sb));
            return;
        }
        this.r = AigcTaskPanelStatus.Done;
        TextView keywordTitleTextview = getKeywordTitleTextview();
        if (keywordTitleTextview != null) {
            keywordTitleTextview.setText(keyword);
            keywordTitleTextview.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = keywordTitleTextview.getLayoutParams();
            LayoutParamExtensionsKt.LJIILJJIL(getDoneKeywordTitleTopMargin(), keywordTitleTextview);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keywordTitleTextview, layoutParams);
        }
        View keywordSelectorContainerView = getKeywordSelectorContainerView();
        if (keywordSelectorContainerView != null) {
            keywordSelectorContainerView.setVisibility(8);
        }
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View progressView = getProgressView();
        if (progressView != null) {
            progressView.setVisibility(8);
        }
        View buttonContainerView = getButtonContainerView();
        if (buttonContainerView != null) {
            buttonContainerView.setVisibility(0);
        }
        TextView whiteButtonView = getWhiteButtonView();
        if (whiteButtonView != null) {
            whiteButtonView.setVisibility(0);
            whiteButtonView.setText(getReSelectKeywordButtonText());
            whiteButtonView.setWidth(getReSelectKeywordButtonWidth());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(whiteButtonView, new ACListenerS30S1100000_3(this, keyword, 2));
        }
        TextView blueButtonView = getBlueButtonView();
        if (blueButtonView != null) {
            blueButtonView.setVisibility(0);
            blueButtonView.setActivated(true);
            blueButtonView.setText(getReCommitTaskButtonText());
            blueButtonView.setWidth(getReCommitTaskButtonWidth());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(blueButtonView, new ACListenerS30S1100000_3(this, keyword, 3));
        }
        C06W0 c06w0 = this.f5783t;
        if (c06w0 == null) {
            return;
        }
        c06w0.LIZLLL(this.r);
    }

    public final void E1(boolean z) {
        AigcTaskPanelStatus aigcTaskPanelStatus = this.r;
        if (aigcTaskPanelStatus != AigcTaskPanelStatus.Done && aigcTaskPanelStatus != AigcTaskPanelStatus.Default && aigcTaskPanelStatus != AigcTaskPanelStatus.Running) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.r.name());
            sb.append(" cannot convert to ready");
            ALogger.e("AigcTaskPanekl", StringBuilderCache.release(sb));
            return;
        }
        this.r = AigcTaskPanelStatus.Ready;
        TextView keywordTitleTextview = getKeywordTitleTextview();
        int i = 8;
        if (keywordTitleTextview != null) {
            keywordTitleTextview.setVisibility(8);
        }
        View keywordSelectorContainerView = getKeywordSelectorContainerView();
        boolean z2 = false;
        if (keywordSelectorContainerView != null) {
            keywordSelectorContainerView.setVisibility(0);
        }
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View progressView = getProgressView();
        if (progressView != null) {
            progressView.setVisibility(8);
        }
        View buttonContainerView = getButtonContainerView();
        if (buttonContainerView != null) {
            buttonContainerView.setVisibility(0);
        }
        TextView whiteButtonView = getWhiteButtonView();
        if (whiteButtonView != null) {
            whiteButtonView.setText(getApplyBackgroundButtonText());
            whiteButtonView.setWidth(getApplyBackgroundButtonWidth());
            if (z) {
                i = 0;
            }
            whiteButtonView.setVisibility(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(whiteButtonView, new ACListenerS41S0100000_3(this, 40));
        }
        final TextView blueButtonView = getBlueButtonView();
        if (blueButtonView != null) {
            blueButtonView.setVisibility(0);
            blueButtonView.setText(getCommitTaskButtonText());
            blueButtonView.setWidth(getCommitTaskButtonWidth());
            HorizontalScrollItemSelector keywordSelectorContentView = getKeywordSelectorContentView();
            if (keywordSelectorContentView != null && keywordSelectorContentView.getCurrentSelectItemIndex() >= 0) {
                z2 = true;
            }
            blueButtonView.setActivated(z2);
            blueButtonView.setEnabled(blueButtonView.isActivated());
            LiveAccessibilityHelper.LIZLLL(blueButtonView, new AccessibilityDelegateCompat() { // from class: X.0Lx0
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
            HorizontalScrollItemSelector keywordSelectorContentView2 = getKeywordSelectorContentView();
            if (keywordSelectorContentView2 != null) {
                keywordSelectorContentView2.setItemSelectListener(new InterfaceC1661006Vp() { // from class: X.0nQ1
                    @Override // X.InterfaceC1661006Vp
                    public final void LIZ() {
                        boolean z3;
                        TextView textView = blueButtonView;
                        HorizontalScrollItemSelector keywordSelectorContentView3 = this.getKeywordSelectorContentView();
                        if (keywordSelectorContentView3 != null && keywordSelectorContentView3.getCurrentSelectItemIndex() >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        textView.setActivated(z3);
                        TextView textView2 = blueButtonView;
                        textView2.setEnabled(textView2.isActivated());
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(blueButtonView, new ACListenerS41S0100000_3(this, 41));
        }
        C06W0 c06w0 = this.f5783t;
        if (c06w0 == null) {
            return;
        }
        c06w0.LIZLLL(this.r);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AigcTaskPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void H1(String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        AigcTaskPanelStatus aigcTaskPanelStatus = this.r;
        AigcTaskPanelStatus aigcTaskPanelStatus2 = AigcTaskPanelStatus.Running;
        if (aigcTaskPanelStatus != aigcTaskPanelStatus2) {
            this.r = aigcTaskPanelStatus2;
            TextView keywordTitleTextview = getKeywordTitleTextview();
            if (keywordTitleTextview != null) {
                keywordTitleTextview.setText(keyword);
                keywordTitleTextview.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = keywordTitleTextview.getLayoutParams();
                LayoutParamExtensionsKt.LJIILJJIL(getRunningKeywordTitleTopMargin(), keywordTitleTextview);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keywordTitleTextview, layoutParams);
            }
            View keywordSelectorContainerView = getKeywordSelectorContainerView();
            if (keywordSelectorContainerView != null) {
                keywordSelectorContainerView.setVisibility(8);
            }
            if (z) {
                setProgressPercent(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 0.9f).setDuration(PageSessionHandleDelay.DEFAULT);
                this.u = duration;
                if (duration != null) {
                    duration.setInterpolator(new LinearInterpolator());
                }
                ValueAnimator valueAnimator = this.u;
                if (valueAnimator != null) {
                    valueAnimator.addUpdateListener(new AUListenerS214S0100000_30(this, 9));
                }
                ValueAnimator valueAnimator2 = this.u;
                if (valueAnimator2 != null) {
                    valueAnimator2.start();
                }
            } else {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0nQ2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.setProgressPercent(0.9f);
                    }
                });
            }
            View progressView = getProgressView();
            if (progressView != null) {
                progressView.setVisibility(0);
            }
            View buttonContainerView = getButtonContainerView();
            if (buttonContainerView != null) {
                buttonContainerView.setVisibility(8);
            }
            C06W0 c06w0 = this.f5783t;
            if (c06w0 != null) {
                c06w0.LIZLLL(this.r);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.r.name());
        sb.append(" cannot convert to running");
        ALogger.e("AigcTaskPanekl", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTaskPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 526));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 524));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 525));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 523));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 528));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 522));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 527));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(282));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(23));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(283));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(25));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(281));
        this.f5782m = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(22));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(284));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(26));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(27));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(24));
        this.r = AigcTaskPanelStatus.Default;
        this.s = new ArrayList();
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3aee, this);
    }
}
