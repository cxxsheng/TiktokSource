package com.bytedance.android.ec.yata.view.render.screenmanager.popup.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RoundFrameLayout extends FrameLayout {
    public Path a;
    public float b;
    public float c;
    public float d;
    public float e;

    private final Path getPath() {
        if (this.a == null) {
            this.a = new Path();
        }
        Path path = this.a;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.a;
        if (path2 != null) {
            Drawable background = getBackground();
            Intrinsics.checkExpressionValueIsNotNull(background, "background");
            RectF rectF = new RectF(background.getBounds());
            float f = this.b;
            float f2 = this.c;
            float f3 = this.d;
            float f4 = this.e;
            path2.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        }
        Path path3 = this.a;
        if (path3 == null) {
            Intrinsics.throwNpe();
        }
        return path3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iSave = canvas.save();
        canvas.clipPath(getPath());
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.v.RoundFrameLayout", "com_bytedance_android_ec_yata_view_render_screenmanager_popup_view_RoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
