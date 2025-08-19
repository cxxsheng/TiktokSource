package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.06zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1831406zd extends View {
    public final Paint a;
    public final Paint b;
    public int c;
    public int d;
    public int e;

    public void setFillAlpha(int i) {
        this.c = i;
        invalidate();
    }

    public void setStrokeAlpha(int i) {
        this.d = i;
        invalidate();
    }

    public void setSolidColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.b.setColor(i);
        invalidate();
    }

    public void setStrokeWidth(int i) {
        this.e = i;
        this.b.setStrokeWidth(i);
        invalidate();
    }

    public C1831406zd(Context context) {
        super(context);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth() / 2;
        this.a.setAlpha(this.c);
        float f = width;
        canvas.drawCircle(f, f, f, this.a);
        this.b.setAlpha(this.d);
        canvas.drawCircle(f, f, width - (this.e / 2), this.b);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.MusicUIPackViewPagerIndicatorLayout$CircleIndicatorItemView", "com_ss_android_ugc_aweme_music_uipack_view_MusicUIPackViewPagerIndicatorLayout$CircleIndicatorItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
