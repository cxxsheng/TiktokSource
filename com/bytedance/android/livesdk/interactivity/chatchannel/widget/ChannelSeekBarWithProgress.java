package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.C0XNL;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelSeekBarWithProgress;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class ChannelSeekBarWithProgress extends FrameLayout {
    public Map<Integer, View> a;
    public SeekBar.OnSeekBarChangeListener b;
    public Animator c;
    public Animator d;

    public final void LIZJ() {
        Animator animator = this.c;
        if (animator != null && animator.isRunning()) {
            animator.end();
        }
        Animator animator2 = this.d;
        if (animator2 != null && animator2.isRunning()) {
            animator2.end();
        }
    }

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.b = l;
    }

    public final void LIZLLL(int i) {
        ((ProgressBar) LIZ(R.id.xm2)).setProgress(i);
        LJ(i);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.w.ChannelSeekBarWithProgress", "com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelSeekBarWithProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        float fDip2Px = UIUtils.dip2Px(getContext(), 21.0f);
        LIZ(R.id.xmx).setX(((LIZ(R.id.xm2).getX() + fDip2Px) + ((LIZ(R.id.xm2).getWidth() - (2 * fDip2Px)) * (i / 100.0f))) - (LIZ(R.id.xmx).getWidth() / 2.0f));
    }

    public final void LJ(final int i) {
        if (i == 0) {
            ((TextView) LIZ(R.id.xmx)).setText(String.valueOf(i));
        } else {
            TextView textView = (TextView) LIZ(R.id.xmx);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        if (LIZ(R.id.xmx).getWidth() == 0) {
            TimonTransmit.android_view_View_post(LIZ(R.id.xmx), new Runnable() { // from class: X.0PsK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(i);
                }
            });
        } else {
            LIZIZ(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelSeekBarWithProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d42dd, this);
        ((SeekBar) LIZ(R.id.xm2)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0PsJ
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.b;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStartTrackingTouch(seekBar);
                }
                ChannelSeekBarWithProgress channelSeekBarWithProgress = this.a;
                channelSeekBarWithProgress.LIZJ();
                ObjectAnimator duration = ObjectAnimator.ofFloat(channelSeekBarWithProgress.LIZ(R.id.xmx), "alpha", 0.0f, 1.0f).setDuration(200L);
                AnimatorUtilsKt.doOnStart(duration, new ALambdaS899S0100000_15(channelSeekBarWithProgress, 405));
                channelSeekBarWithProgress.c = duration;
                if (duration != null) {
                    duration.start();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.b;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStopTrackingTouch(seekBar);
                }
                ChannelSeekBarWithProgress channelSeekBarWithProgress = this.a;
                channelSeekBarWithProgress.LIZJ();
                ObjectAnimator duration = ObjectAnimator.ofFloat(channelSeekBarWithProgress.LIZ(R.id.xmx), "alpha", 1.0f, 0.0f).setDuration(200L);
                AnimatorUtilsKt.doOnEnd(duration, new ALambdaS899S0100000_15(channelSeekBarWithProgress, 404));
                channelSeekBarWithProgress.d = duration;
                if (duration != null) {
                    duration.setStartDelay(2000L);
                }
                Animator animator = channelSeekBarWithProgress.d;
                if (animator != null) {
                    animator.start();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                this.a.LJ(i);
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.a.b;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(seekBar, i, z);
                }
            }
        });
        LIZLLL(((ProgressBar) LIZ(R.id.xm2)).getProgress());
    }
}
