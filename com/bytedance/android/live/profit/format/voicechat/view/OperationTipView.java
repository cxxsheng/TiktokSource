package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0P9R;
import X.C0QE8;
import X.C0QE9;
import X.C0XNL;
import X.C834400WhX;
import Y.AConsumerS102S0100000_15;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatState;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class OperationTipView extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final ViewGroup c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final int g;
    public final int h;
    public Disposable i;

    private final String getStartTopic() {
        return (String) this.f.getValue();
    }

    public final String getThinking() {
        return (String) this.d.getValue();
    }

    public final String getThinkingContent() {
        return (String) this.e.getValue();
    }

    public final void LIZIZ(C834400WhX message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveTopicMsg, topics: ");
        sb.append(message.LIZIZ);
        C0P9R.LIZLLL(this, StringBuilderCache.release(sb), null);
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZLLL(this.h, getStartTopic(), message.LIZIZ);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.OperationTipView", "com_bytedance_android_live_profit_format_voicechat_view_OperationTipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Animator LIZ(final boolean z) {
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        PathInterpolator pathInterpolator = new PathInterpolator(0.76f, 0.0f, 0.24f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<OperationTipView, Float>) View.ALPHA, ((Number) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), fValueOf), fValueOf2)).floatValue(), ((Number) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), fValueOf2), fValueOf)).floatValue());
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(0L);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WSF
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ boolean b = true;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (z) {
                    UtilityKotlinExtentionsKt.LJIL(this);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (!z && this.b) {
                    C1638160scd.LIZLLL(this);
                }
            }
        });
        return objectAnimatorOfFloat;
    }

    public final void LIZJ(VoiceChatState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (C0QE8.LIZ[state.ordinal()] == 1) {
            C0P9R.LIZLLL(this, "开始 thinking 倒计时", null);
            Disposable disposable = this.i;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<Long> observableTimer = Observable.timer(((Number) C0QE9.LJII.getValue(null, C0QE9.LIZ[6])).longValue(), TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            this.i = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 309), 134));
            return;
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        if (getVisibility() != 0) {
            return;
        }
        LIZ(false).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(context, 199));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(context, CameraPositionSearchWaitTime.DEFAULT));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(context, 198));
        this.g = R.drawable.__res_0x7f08680b;
        this.h = R.drawable.__res_0x7f08680c;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ba3, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0k4_res_0x7f0aad24);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0k__res_0x7f0aad2c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0kz_res_0x7f0aad1f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LIZLLL(int i, String str, List<String> list) {
        this.a.setImageResource(i);
        this.b.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        List<String> listTake = CollectionsKt___CollectionsKt.take(list, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        for (String str2 : listTake) {
            TextView textView = new TextView(getContext(), null, 0, R.style.__res_0x7f120cdf);
            textView.setText(str2);
            ViewGroup viewGroup = this.c;
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(12);
            viewGroup.addView(textView, marginLayoutParams);
            arrayList.add(textView);
        }
        LIZ(true).start();
    }
}
