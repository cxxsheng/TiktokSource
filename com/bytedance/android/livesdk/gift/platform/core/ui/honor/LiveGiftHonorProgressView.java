package com.bytedance.android.livesdk.gift.platform.core.ui.honor;

import X.C05ND;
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

/* loaded from: classes23.dex */
public class LiveGiftHonorProgressView extends View {
    public GradientDrawable a;
    public GradientDrawable b;
    public GradientDrawable c;
    public ClipDrawable d;

    public void setHonorProgressCallBack(C05ND c05nd) {
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private int getHighlightHeight() {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bcf);
    }

    private int getHighlightMargin() {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd0);
    }

    private int getHighlightWidth() {
        return getWidth() - (C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd0) * 2);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.ui.honor.LiveGiftHonorProgressView", "com_bytedance_android_livesdk_gift_platform_core_ui_honor_LiveGiftHonorProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setCornerRadius(getHeight() / 2);
        this.a.setBounds(0, 0, getWidth(), getHeight());
        this.b.setBounds(getHighlightMargin(), getHighlightMargin(), ((int) (getHighlightWidth() * 0.0f)) + getHighlightMargin(), getHighlightMargin() + getHighlightHeight());
        this.b.setCornerRadius(getHighlightHeight() / 2);
        this.c.setBounds(0, 0, (int) (getWidth() * 0.0f), getHeight());
        this.c.setCornerRadius(getHeight() / 2);
        ClipDrawable clipDrawable = this.d;
        if (clipDrawable != null) {
            clipDrawable.setBounds(getHighlightMargin(), getHighlightMargin(), getHighlightWidth() + getHighlightMargin(), getHighlightMargin() + getHighlightHeight());
            this.d.setLevel((int) 0.0f);
        }
        this.a.draw(canvas);
        this.b.draw(canvas);
    }

    public LiveGiftHonorProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new ArrayList();
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.a = gradientDrawable;
        gradientDrawable.setShape(0);
        if (getContext() != null && getContext().getResources() != null && getContext().getResources().getConfiguration() != null && getContext().getResources().getConfiguration().orientation == 2) {
            this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        } else {
            this.a.setColor(C1621630sBy.LJ(R.color.__res_0x7f06205b));
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.c = gradientDrawable2;
        gradientDrawable2.setShape(0);
        this.c.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#55ffffff"));
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08624b);
        if (drawableLJIIJJI instanceof ClipDrawable) {
            this.d = (ClipDrawable) drawableLJIIJJI;
        }
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086250);
        if (drawableLJIIJJI2 instanceof GradientDrawable) {
            this.b = (GradientDrawable) drawableLJIIJJI2;
            return;
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.b = gradientDrawable3;
        gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#face15"));
        this.b.setShape(0);
    }
}
