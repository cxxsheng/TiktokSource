package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import X.C0XNL;
import X.C1621630sBy;
import X.C1641050shI;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TrayContainerView extends ConstraintLayout {
    public boolean a;
    public float b;
    public boolean c;

    public TrayContainerView() {
        throw null;
    }

    public final boolean getDrawMask() {
        return this.a;
    }

    public final float getMaskWidth() {
        return this.b;
    }

    public final void setDrawMask(boolean z) {
        this.a = z;
    }

    public final void setMaskWidth(float f) {
        this.b = f;
    }

    public final void setPk(boolean z) {
        this.c = z;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.TrayContainerView", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_TrayContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a) {
            Path path = new Path();
            if (this.c) {
                path.addRoundRect(new RectF(0.0f, (C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c00) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070baa)) - C1641050shI.LIZ(4), this.b, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c00)), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c01), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c01), Path.Direction.CW);
            } else {
                path.addRoundRect(new RectF(0.0f, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bff) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ba9), this.b, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bff)), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c01), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c01), Path.Direction.CW);
            }
            canvas.clipPath(path);
            this.a = false;
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrayContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
