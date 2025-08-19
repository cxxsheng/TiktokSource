package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* renamed from: X.04ER, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04ER extends SimpleDraweeView {
    public static final Float f = Float.valueOf(9.0f);
    public static final Float g = Float.valueOf(4.5f);
    public Paint a;
    public RectF b;
    public boolean c;
    public float d;
    public float e;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public void setRightOffsetPercent(float f2) {
        this.e = f2;
    }

    public void setTopOffsetPercent(float f2) {
        this.d = f2;
    }

    public C04ER(Context context) {
        super(context);
        this.d = 1.0f / f.floatValue();
        this.e = 1.0f / g.floatValue();
        setBackgroundColor(0);
        setClip(true);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.RemoteGroupHeadImageView", "com_bytedance_android_livesdk_livecommerce_iron_widgets_RemoteGroupHeadImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setClip(boolean z) {
        this.c = z;
        if (z) {
            setLayerType(2, null);
            Paint paint = new Paint();
            this.a = paint;
            paint.setAntiAlias(true);
            this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060a1a));
            this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            this.b = new RectF();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c && this.a != null) {
            float f2 = (-getHeight()) * this.d;
            float width = getWidth() * this.e;
            float width2 = getWidth() + (getWidth() * this.d);
            float f3 = width - (width2 - f2);
            RectF rectF = this.b;
            if (rectF != null) {
                rectF.set(f3, f2, width, width2);
                canvas.drawArc(this.b, -90.0f, 180.0f, false, this.a);
            }
        }
    }
}
