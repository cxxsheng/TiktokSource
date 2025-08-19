package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04EH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04EH extends View {
    public final Paint a;
    public int b;

    public final int getOrientation() {
        return this.b;
    }

    public final void setOrientation(int i) {
        this.b = i;
        invalidate();
    }

    public final void setDashThickness(float f) {
        this.a.setStrokeWidth(f);
        invalidate();
    }

    public final void setDividerLineColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b == 0) {
            float height = getHeight() * 0.5f;
            canvas.drawLine(0.0f, height, getWidth(), height, this.a);
        } else {
            float width = getWidth() * 0.5f;
            canvas.drawLine(width, 0.0f, width, getHeight(), this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea399", "com_ss_android_ugc_aweme_widget_SearchDividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04EH(Context context) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 1;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.__res_0x7f0404ac, R.attr.__res_0x7f0404af, R.attr.__res_0x7f0404b1, R.attr.__res_0x7f040504, R.attr.__res_0x7f040505}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            try {
                dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 1);
                try {
                    dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 1);
                    try {
                        dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 1);
                    } catch (Exception e) {
                        e = e;
                        dimensionPixelSize3 = 1;
                    }
                } catch (Exception e2) {
                    e = e2;
                    dimensionPixelSize2 = 1;
                    dimensionPixelSize3 = 1;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea399", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    typedArrayObtainStyledAttributes.recycle();
                    Paint paint = new Paint();
                    this.a = paint;
                    paint.setAntiAlias(true);
                    paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(dimensionPixelSize3);
                    paint.setPathEffect(new DashPathEffect(new float[]{dimensionPixelSize, dimensionPixelSize2}, 0.0f));
                }
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            dimensionPixelSize = 1;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = typedArrayObtainStyledAttributes.getColor(3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            setOrientation(typedArrayObtainStyledAttributes.getInt(4, 1));
        } catch (Exception e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea399", "<i", "java/lang/Exception", ProfileManager.VERSION);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint2 = new Paint();
            this.a = paint2;
            paint2.setAntiAlias(true);
            paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(dimensionPixelSize3);
            paint2.setPathEffect(new DashPathEffect(new float[]{dimensionPixelSize, dimensionPixelSize2}, 0.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint22 = new Paint();
        this.a = paint22;
        paint22.setAntiAlias(true);
        paint22.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint22.setStyle(Paint.Style.STROKE);
        paint22.setStrokeWidth(dimensionPixelSize3);
        paint22.setPathEffect(new DashPathEffect(new float[]{dimensionPixelSize, dimensionPixelSize2}, 0.0f));
    }
}
