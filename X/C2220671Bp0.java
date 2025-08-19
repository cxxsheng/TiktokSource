package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220671Bp0 extends LinearLayout implements InterfaceC1910530zhw {
    public final RoundHelper a;

    public final RoundHelper getRoundHelper() {
        return this.a;
    }

    @Override // X.InterfaceC1910530zhw
    public final void LJIIJJI() {
        this.a.LJIIL = false;
    }

    @Override // X.InterfaceC1910530zhw
    public void setRadius(List<Float> list) {
        C1910510zhu.LIZ(this, list);
    }

    public void setRadius(int i) {
        this.a.LIZLLL(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2220671Bp0(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RoundHelper roundHelper = new RoundHelper();
        this.a = roundHelper;
        if (getBackground() == null) {
            setBackgroundColor(RoundHelper.LJIILIIL);
        }
        roundHelper.LJII = this;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RoundHelper roundHelper = this.a;
        roundHelper.getClass();
        if (roundHelper.LJI || roundHelper.LJIIL) {
            canvas.saveLayer((RectF) roundHelper.LIZIZ.getValue(), null, 31);
        }
        super.draw(canvas);
        this.a.LIZ(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.baseview.RoundLinearLayout", "com_bytedance_ies_ugc_aweme_dito_baseview_RoundLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1910530zhw
    public final void LJIJJ(Integer num, Float f) {
        if (num != null && f != null) {
            RoundHelper roundHelper = this.a;
            int iIntValue = num.intValue();
            float fFloatValue = f.floatValue();
            roundHelper.LJIIIIZZ.setColor(iIntValue);
            roundHelper.LJIIIIZZ.setStrokeWidth(fFloatValue);
            roundHelper.LJIIJJI = fFloatValue;
            roundHelper.LJIIL = true;
        }
    }

    @Override // X.InterfaceC1910530zhw
    public final void setRadius(int i, int i2, int i3, int i4) {
        this.a.LJ(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RoundHelper roundHelper = this.a;
        float f = i;
        float f2 = i2;
        ((RectF) roundHelper.LIZIZ.getValue()).set(0.0f, 0.0f, f, f2);
        float f3 = roundHelper.LJIIJJI / 2.0f;
        roundHelper.LJIIIZ.set(f3, f3, f - f3, f2 - f3);
    }
}
