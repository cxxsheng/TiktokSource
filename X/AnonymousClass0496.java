package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0496, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0496 extends View implements AnonymousClass0498, ILoadingView {
    public int a;
    public int b;
    public final Paint c;
    public final Rect d;

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public View getView() {
        return this;
    }

    public int getProgress() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public final void show() {
        setVisibility(0);
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public final void hide() {
        setVisibility(8);
        this.a = 0;
    }

    public final void setMaxProgress(int i) {
        this.b = i;
        postInvalidate();
    }

    @Override // X.AnonymousClass0498
    public void setProgress(int i) {
        this.a = i;
        postInvalidate();
    }

    public final void setColor(int i) {
        this.c.setColor(i);
        postInvalidate();
    }

    public AnonymousClass0496(Context context) {
        super(context, null, 0);
        this.b = 100;
        this.c = new Paint(1);
        this.d = new Rect();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.d.set(0, 0, (getMeasuredWidth() * this.a) / this.b, getMeasuredHeight());
        canvas.drawRect(this.d, this.c);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.v.AdProgressBarView", "com_ss_android_ugc_aweme_ad_container_view_AdProgressBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
