package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0JU3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JU3 extends View {
    public final Scroller a;
    public int b;
    public final Paint c;

    public int getColor() {
        return this.b;
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (this.a.computeScrollOffset()) {
            ((View) getParent()).scrollTo(this.a.getCurrX(), this.a.getCurrY());
            invalidate();
        }
    }

    public void setColor(int i) {
        this.b = i;
        invalidate();
    }

    public C0JU3(Context context) {
        super(context);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff000000");
        this.c = new Paint();
        this.a = new Scroller(context);
    }

    public final void LIZ(int i) {
        this.a.startScroll(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i, 0, 1);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.c.setColor(this.b);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, getWidth() / 2, this.c);
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.loa5.LoadingPoint", "com_minigame_merge_miniapp_view_loading_LoadingPoint_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
