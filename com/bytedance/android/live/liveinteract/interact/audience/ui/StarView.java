package com.bytedance.android.live.liveinteract.interact.audience.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StarView extends View {
    public float a;
    public final Drawable b;
    public final Drawable c;

    public final float getPercent() {
        return this.a;
    }

    public final Drawable getStarImageBg() {
        return this.b;
    }

    public final Drawable getStarImageCover() {
        return this.c;
    }

    public final void setPercent(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            this.a = f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.ui.StarView", "com_bytedance_android_live_liveinteract_interact_audience_ui_StarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.b.setBounds(0, 0, getWidth(), getHeight());
        this.b.draw(canvas);
        int iSave = canvas.save();
        canvas.clipRect(0, 0, (int) (getWidth() * this.a), getHeight());
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.c.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f086d92);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        this.b = drawable;
        Drawable drawable2 = getContext().getResources().getDrawable(R.drawable.__res_0x7f086d93);
        Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
        this.c = drawable2;
    }
}
