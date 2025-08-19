package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qBQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544410qBQ extends View implements InterfaceC1544310qBG, ILoadingView {
    public static final String e = C1544410qBQ.class.getSimpleName();
    public int a;
    public int b;
    public final Paint c;
    public final Rect d;

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1544310qBG
    public int getProgress() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public final void hide() {
        String TAG = e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        SifLogger.d(TAG, "hide");
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public final void show() {
        String TAG = e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        SifLogger.d(TAG, "show");
    }

    public final void setMaxProgress(int i) {
        this.b = i;
        postInvalidate();
    }

    @Override // X.InterfaceC1544310qBG
    public void setProgress(int i) {
        this.a = i;
        postInvalidate();
    }

    public final void setColor(int i) {
        this.c.setColor(i);
        postInvalidate();
    }

    public C1544410qBQ(Context context) {
        new LinkedHashMap();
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sif.vie3.LoadingProgressBar", "com_bytedance_android_sif_views_LoadingProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
