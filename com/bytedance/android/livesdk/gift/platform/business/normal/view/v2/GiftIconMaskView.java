package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import X.C0XNL;
import X.C1621630sBy;
import X.InterfaceC1603110ri6;
import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class GiftIconMaskView extends View {
    public final Paint a;
    public ValueAnimator b;
    public boolean c;
    public Bitmap d;
    public BitmapShader e;
    public int f;
    public int g;
    public InterfaceC1603110ri6 h;

    public final void LIZJ() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = this.b;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimator3 = this.b;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
            }
            ValueAnimator valueAnimator4 = this.b;
            if (valueAnimator4 != null) {
                valueAnimator4.removeAllUpdateListeners();
            }
        }
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator;
        if (this.e != null && getVisibility() != 8) {
            ValueAnimator valueAnimator2 = this.b;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                ValueAnimator valueAnimator3 = this.b;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                ValueAnimator valueAnimator4 = this.b;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                }
                ValueAnimator valueAnimator5 = this.b;
                if (valueAnimator5 != null) {
                    valueAnimator5.removeAllUpdateListeners();
                }
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, C1621630sBy.LIZIZ(40.0f) * 3);
            this.b = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(800L);
            }
            ValueAnimator valueAnimator6 = this.b;
            if (valueAnimator6 != null) {
                valueAnimator6.addUpdateListener(new AUListenerS216S0100000_32(this, 16));
            }
            int i = this.f;
            if (i > 0 && (valueAnimator = this.b) != null) {
                valueAnimator.setRepeatCount(i);
            }
            ValueAnimator valueAnimator7 = this.b;
            if (valueAnimator7 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator7, new AnimatorListenerAdapter() { // from class: X.0ri5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GiftIconMaskView giftIconMaskView = this.a;
                        giftIconMaskView.c = false;
                        InterfaceC1603110ri6 interfaceC1603110ri6 = giftIconMaskView.h;
                        if (interfaceC1603110ri6 != null) {
                            interfaceC1603110ri6.onAnimationEnd(animation);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GiftIconMaskView giftIconMaskView = this.a;
                        giftIconMaskView.c = true;
                        InterfaceC1603110ri6 interfaceC1603110ri6 = giftIconMaskView.h;
                        if (interfaceC1603110ri6 != null) {
                            interfaceC1603110ri6.onAnimationStart(animation);
                        }
                    }
                });
            }
            ValueAnimator valueAnimator8 = this.b;
            if (valueAnimator8 != null) {
                valueAnimator8.start();
            }
        }
    }

    public final void setRepeatCount(int i) {
        this.f = i;
    }

    public final void setShaderMode(int i) {
        this.g = i;
    }

    public final void setOnShaderAinmatorListener(InterfaceC1603110ri6 onShaderAinmatorListener) {
        Intrinsics.checkNotNullParameter(onShaderAinmatorListener, "onShaderAinmatorListener");
        this.h = onShaderAinmatorListener;
    }

    public final void LIZ(Bitmap bitmap) {
        if (bitmap != null) {
            this.d = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.e = new BitmapShader(bitmap, tileMode, tileMode);
            invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.gif40", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_GiftIconMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        try {
            Bitmap bitmap = this.d;
            if (bitmap != null) {
                Intrinsics.checkNotNull(bitmap);
                if (!bitmap.isRecycled()) {
                    if (this.c) {
                        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
                    } else {
                        this.a.setShader(this.e);
                        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.gif40", "odra", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftIconMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint();
    }
}
