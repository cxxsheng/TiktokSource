package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308170Bvo extends LinearLayout {
    public final float a;
    public final float b;
    public final ImageView c;
    public String d;
    public boolean e;
    public Float f;
    public Float g;
    public Long h;

    public final Long getDuration() {
        return this.h;
    }

    public final Float getFromAlpha() {
        return this.f;
    }

    public final boolean getHasAnimation() {
        return this.e;
    }

    public final String getSrc() {
        return this.d;
    }

    public final Float getToAlpha() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.clearAnimation();
    }

    public final void setDuration(Long l) {
        this.h = l;
    }

    public final void setFromAlpha(Float f) {
        this.f = f;
    }

    public final void setHasAnimation(boolean z) {
        this.e = z;
    }

    public final void setSrc(String str) {
        this.d = str;
    }

    public final void setToAlpha(Float f) {
        this.g = f;
    }

    public C308170Bvo(Context context) throws Throwable {
        super(context, null, 0);
        this.a = 14.0f;
        this.b = 14.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d351d, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xxc);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "this.findViewById(R.id.skeleton)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.ly.hy.LynxSkeletonLoading", "com_bytedance_lynx_hybrid_LynxSkeletonLoading_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        Float f;
        super.setVisibility(i);
        if (i == 0) {
            if (this.e && (f = this.f) != null) {
                float fFloatValue = f.floatValue();
                Float f2 = this.g;
                if (f2 != null) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(fFloatValue, f2.floatValue());
                    alphaAnimation.setInterpolator(new LinearInterpolator());
                    alphaAnimation.setFillAfter(true);
                    alphaAnimation.setRepeatCount(-1);
                    alphaAnimation.setRepeatMode(2);
                    Long l = this.h;
                    if (l != null) {
                        l.longValue();
                        Long l2 = this.h;
                        if (l2 != null) {
                            alphaAnimation.setDuration(l2.longValue());
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                        }
                    }
                    this.c.startAnimation(alphaAnimation);
                    return;
                }
                return;
            }
            return;
        }
        this.c.clearAnimation();
    }
}
