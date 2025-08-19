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

/* renamed from: X.0LYW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYW extends View implements InterfaceC1547790qGs, ILoadingView {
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
        setProgress(0);
    }

    public void setMaxProgress(int i) {
        this.b = i;
        postInvalidate();
    }

    @Override // X.InterfaceC1547790qGs
    public void setProgress(int i) {
        this.a = i;
        postInvalidate();
    }

    @Override // X.InterfaceC1547790qGs
    public void setColor(int i) {
        this.c.setColor(i);
        postInvalidate();
    }

    public C0LYW(Context context) {
        super(context);
        this.b = 100;
        this.c = new Paint(1);
        this.d = new Rect();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.pro35.AdProgressBarView", "com_ss_android_ugc_aweme_bullet_views_progressbar_AdProgressBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
