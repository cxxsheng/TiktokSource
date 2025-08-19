package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04E2, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04E2 extends FrameLayout {
    public final ImageView a;
    public final ProgressBar b;
    public final int c;
    public Integer d;
    public float e;
    public final ObjectAnimator f;
    public final ObjectAnimator g;

    public final Integer getImageResource() {
        return this.d;
    }

    public final float getProgress() {
        return this.e;
    }

    public final void LIZIZ() {
        if (getAlpha() < 1.0f && !this.g.isRunning()) {
            this.f.cancel();
            this.g.setFloatValues(getAlpha(), 1.0f);
            this.g.start();
        }
    }

    public final void setProgress(float f) {
        this.e = f;
        this.b.setProgress((int) (f * this.c));
        LIZIZ();
    }

    public final void setImageResource(Integer num) {
        this.d = num;
        if (num == null) {
            this.a.setImageDrawable(null);
        } else {
            this.a.setImageResource(num.intValue());
        }
        LIZIZ();
    }

    public final void LIZ(boolean z) {
        long j;
        if (z || !this.f.isStarted()) {
            this.f.setFloatValues(getAlpha(), 0.0f);
            this.f.cancel();
            ObjectAnimator objectAnimator = this.f;
            if (z) {
                j = 0;
            } else {
                j = 1000;
            }
            objectAnimator.setStartDelay(j);
            this.f.start();
        }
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.ges.VideoGestureScreenIndicator", "com_minigame_merge_miniapp_video_plugin_feature_gesture_VideoGestureScreenIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04E2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 1000;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.f = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        this.g = objectAnimatorOfFloat2;
        addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d25ac, this, false));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nrw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.microapp_m_video_gesture_iv)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nrx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.microapp_m_video_gesture_pb)");
        ProgressBar progressBar = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = progressBar;
        progressBar.setMax(1000);
        progressBar.setIndeterminate(false);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        setAlpha(0.0f);
    }
}
