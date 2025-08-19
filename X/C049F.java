package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.commonui.view.pullrefresh.FeedFlashMaskView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.049F, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049F extends LinearLayout implements Animatable {
    public static boolean b = true;
    public boolean a;

    public int getFlashEmptyLayoutResId() {
        return R.layout.__res_0x7f0d0a02;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.a;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (!this.a && b) {
            LIZ(this);
            this.a = true;
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.a && b) {
            LIZIZ(this);
            this.a = false;
        }
    }

    public static void setAnimateAble(boolean z) {
        b = z;
    }

    public C049F(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getFlashEmptyLayoutResId(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        setOrientation(1);
    }

    public static void LIZ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof FeedFlashMaskView) {
                ((FeedFlashMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZIZ();
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C049E) {
                ((C049E) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZ();
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                LIZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public static void LIZIZ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof FeedFlashMaskView) {
                ((FeedFlashMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZJ();
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C049E) {
                C049E c049e = (C049E) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                ValueAnimator valueAnimator = c049e.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    c049e.a.cancel();
                }
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                LIZIZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
