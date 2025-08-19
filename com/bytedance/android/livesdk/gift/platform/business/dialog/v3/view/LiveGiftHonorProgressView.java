package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view;

import X.C05NF;
import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveGiftHonorProgressView extends View {
    public float a;
    public GradientDrawable b;
    public GradientDrawable c;
    public GradientDrawable d;
    public ClipDrawable e;

    public final void setHonorProgressCallBack(C05NF c05nf) {
    }

    public final float getMProgress() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final int getHighlightHeight() {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bcf);
    }

    private final int getHighlightMargin() {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd0);
    }

    private final int getHighlightWidth() {
        return getWidth() - (C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd0) * 2);
    }

    public final void setMProgress(float f) {
        this.a = f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.LiveGiftHonorProgressView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_view_LiveGiftHonorProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        GradientDrawable gradientDrawable = this.b;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(getHeight() / 2);
        }
        GradientDrawable gradientDrawable2 = this.b;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setBounds(0, 0, getWidth(), getHeight());
        }
        int highlightWidth = (int) (getHighlightWidth() * 0.0f);
        GradientDrawable gradientDrawable3 = this.c;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setBounds(getHighlightMargin(), getHighlightMargin(), highlightWidth + getHighlightMargin(), getHighlightMargin() + getHighlightHeight());
        }
        GradientDrawable gradientDrawable4 = this.c;
        if (gradientDrawable4 != null) {
            gradientDrawable4.setCornerRadius(getHighlightHeight() / 2);
        }
        GradientDrawable gradientDrawable5 = this.d;
        if (gradientDrawable5 != null) {
            gradientDrawable5.setBounds(0, 0, (int) (getWidth() * 0.0f), getHeight());
        }
        GradientDrawable gradientDrawable6 = this.d;
        if (gradientDrawable6 != null) {
            gradientDrawable6.setCornerRadius(getHeight() / 2);
        }
        ClipDrawable clipDrawable = this.e;
        if (clipDrawable != null) {
            clipDrawable.setBounds(getHighlightMargin(), getHighlightMargin(), getHighlightWidth() + getHighlightMargin(), getHighlightMargin() + getHighlightHeight());
            ClipDrawable clipDrawable2 = this.e;
            if (clipDrawable2 != null) {
                clipDrawable2.setLevel((int) (0.0f * 10000));
            }
        }
        GradientDrawable gradientDrawable7 = this.b;
        if (gradientDrawable7 != null) {
            gradientDrawable7.draw(canvas);
        }
        GradientDrawable gradientDrawable8 = this.c;
        if (gradientDrawable8 != null) {
            gradientDrawable8.draw(canvas);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGiftHonorProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        new ArrayList();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setShape(0);
        if (getContext() != null && getContext().getResources() != null && getContext().getResources().getConfiguration() != null && getContext().getResources().getConfiguration().orientation == 2) {
            GradientDrawable gradientDrawable2 = this.b;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            }
        } else {
            GradientDrawable gradientDrawable3 = this.b;
            if (gradientDrawable3 != null) {
                gradientDrawable3.setColor(C1621630sBy.LJ(R.color.__res_0x7f06205b));
            }
        }
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        this.d = gradientDrawable4;
        gradientDrawable4.setShape(0);
        GradientDrawable gradientDrawable5 = this.d;
        if (gradientDrawable5 != null) {
            gradientDrawable5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#55ffffff"));
        }
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08624b);
        if (drawableLJIIJJI instanceof ClipDrawable) {
            this.e = (ClipDrawable) drawableLJIIJJI;
        }
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086250);
        if (drawableLJIIJJI2 instanceof GradientDrawable) {
            this.c = (GradientDrawable) drawableLJIIJJI2;
            return;
        }
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        this.c = gradientDrawable6;
        gradientDrawable6.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#face15"));
        GradientDrawable gradientDrawable7 = this.c;
        if (gradientDrawable7 == null) {
            return;
        }
        gradientDrawable7.setShape(0);
    }
}
