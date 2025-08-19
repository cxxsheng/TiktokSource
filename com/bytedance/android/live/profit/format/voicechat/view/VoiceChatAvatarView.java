package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0XNL;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.format.voicechat.view.CircleProgressView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class VoiceChatAvatarView extends FrameLayout {
    public static final String h;
    public static final String i;
    public static final float j;
    public final ImageView a;
    public final ImageView b;
    public final CircleProgressView c;
    public final HSImageView d;
    public Disposable e;
    public final ImageView f;
    public final HSImageView g;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/voice_chat_voice_wave_v2.webp");
        h = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/voice_chat_thinking.webp");
        i = StringBuilderCache.release(sb2);
        j = UtilityKotlinExtentionsKt.LJIIIZ(45.5f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.VoiceChatAvatarView", "com_bytedance_android_live_profit_format_voicechat_view_VoiceChatAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTagMargin(float f) {
        ImageView imageView = this.f;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            float f2 = j;
            layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(f2 * f);
            layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(f2 * f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceChatAvatarView(Context context, AttributeSet attributeSet) {
        Drawable drawableMutate;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ba0, this);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4yq_res_0x7f0ac88d);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4yr_res_0x7f0ac88e);
        this.c = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4y6_res_0x7f0ac89d);
        this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4y__res_0x7f0ac8a4);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4zd_res_0x7f0ac8a8);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4yp_res_0x7f0ac88c);
        this.f = imageView;
        if (imageView != null) {
            Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f0867f9);
            if (drawable != null) {
                drawableMutate = drawable.mutate();
            } else {
                drawableMutate = null;
            }
            imageView.setImageDrawable(drawableMutate);
            Drawable drawable2 = imageView.getDrawable();
            if (drawable2 != null) {
                drawable2.setAlpha(MathKt__MathJVMKt.roundToInt(0.5f * 255));
            }
        }
    }

    public final void LIZIZ(long j2, Function0<Unit> onCountDown) {
        Intrinsics.checkNotNullParameter(onCountDown, "onCountDown");
        CircleProgressView circleProgressView = this.c;
        if (circleProgressView != null) {
            circleProgressView.setProgressDirection(Path.Direction.CCW);
        }
        final long j3 = j2 * 10;
        Observable<R> map = Observable.intervalRange(0L, 1 + j3, 0L, 100L, TimeUnit.MILLISECONDS).map(new AFunctionS469S0100000_37((Function1) new Function1<Long, Float>() { // from class: com.bytedance.android.live.profit.format.voicechat.view.VoiceChatAvatarView$onChatStart$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                return Float.valueOf((j3 - it.longValue()) / j3);
            }
        }, 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.e = RxUtilKt.LJ(map).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, (VoiceChatAvatarView) onCountDown, (Function0<Unit>) 12), 14));
    }

    public final Animator LIZ(long j2, boolean z, final boolean z2) {
        ValueAnimator valueAnimatorOfFloat;
        if (z) {
            CircleProgressView circleProgressView = this.c;
            if (circleProgressView != null) {
                circleProgressView.setProgressDirection(Path.Direction.CW);
            }
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        } else {
            CircleProgressView circleProgressView2 = this.c;
            if (circleProgressView2 != null) {
                circleProgressView2.setProgressDirection(Path.Direction.CCW);
            }
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0zIk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator anim) {
                Drawable drawable;
                Intrinsics.checkNotNullParameter(anim, "anim");
                Object animatedValue = anim.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                float f = 1;
                float f2 = (0.40310073f * fFloatValue) + f;
                ImageView imageView = this.a.a;
                if (imageView != null) {
                    imageView.setAlpha(f - ((f - fFloatValue) * 0.2f));
                }
                ImageView imageView2 = this.a.f;
                if (imageView2 != null && (drawable = imageView2.getDrawable()) != null) {
                    drawable.setAlpha(MathKt__MathJVMKt.roundToInt((f - ((f - fFloatValue) * 0.5f)) * 255));
                }
                ImageView imageView3 = this.a.a;
                if (imageView3 != null) {
                    imageView3.setScaleX(f2);
                    imageView3.setScaleY(f2);
                }
                ImageView imageView4 = this.a.b;
                if (imageView4 != null) {
                    imageView4.setScaleX(f2);
                    imageView4.setScaleY(f2);
                }
                ImageView imageView5 = this.a.f;
                if (imageView5 != null) {
                    imageView5.setScaleX(f2);
                    imageView5.setScaleY(f2);
                }
                CircleProgressView circleProgressView3 = this.a.c;
                if (circleProgressView3 != null) {
                    circleProgressView3.setScaleX(f2);
                    circleProgressView3.setScaleY(f2);
                }
                this.a.setTagMargin(f2);
                if (z2) {
                    CircleProgressView circleProgressView4 = this.a.c;
                    if (circleProgressView4 != null) {
                        circleProgressView4.setProgress(fFloatValue);
                        return;
                    }
                    return;
                }
                ImageView imageView6 = this.a.a;
                if (imageView6 == null) {
                    return;
                }
                imageView6.invalidate();
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0zIj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                ImageView imageView = this.a.b;
                if (imageView != null) {
                    UtilityKotlinExtentionsKt.LJFF(imageView, 200L);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                ImageView imageView = this.a.b;
                if (imageView != null) {
                    imageView.setAlpha(0.0f);
                }
                ImageView imageView2 = this.a.b;
                if (imageView2 != null) {
                    UtilityKotlinExtentionsKt.LJ(200L, imageView2);
                }
            }
        });
        valueAnimatorOfFloat.setDuration(j2);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.5f, 0.0f, 0.5f, 1.0f));
        return valueAnimatorOfFloat;
    }
}
