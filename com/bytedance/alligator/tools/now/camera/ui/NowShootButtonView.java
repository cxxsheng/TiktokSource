package com.bytedance.alligator.tools.now.camera.ui;

import X.C0XNL;
import X.C1795780wir;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NowShootButtonView extends View {
    public final Paint a;
    public final Paint b;
    public final float c;
    public final float d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        canvas.drawCircle(measuredWidth, measuredHeight, this.d, this.a);
        float f = this.c;
        if (f > 0.0f) {
            canvas.drawCircle(measuredWidth, measuredHeight, f, this.b);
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.NowShootButtonView", "com_bytedance_alligator_tools_now_camera_ui_NowShootButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowShootButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        float fDip2Px = UIUtils.dip2Px(context, 38.0f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060bd2);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(UIUtils.dip2Px(context, 4.0f));
        C1795780wir.LIZ().LJIIIIZZ().LJIILIIL();
        float f = 0.98f * fDip2Px;
        this.c = f;
        this.d = fDip2Px * 0.8f;
        this.c = f - (paint2.getStrokeWidth() / 2);
    }
}
