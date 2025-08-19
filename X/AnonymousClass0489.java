package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0489, reason: invalid class name */
/* loaded from: classes12.dex */
public class AnonymousClass0489 extends FrameLayout implements InterfaceC1486820ogX {
    public final Path path;
    public float[] rounds;

    public boolean com_bytedance_android_annie_api_view_RadiusLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_annie_api_view_RadiusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0489(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.path = new Path();
    }

    @Override // X.InterfaceC1486820ogX
    public void setRadius(float f) {
        this.rounds = new float[]{f, f, f, f, f, f, f, f};
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float[] fArr = this.rounds;
        if (fArr != null) {
            RectF rectF = new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.path.reset();
            this.path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.path);
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0489(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.path = new Path();
    }

    public static boolean com_bytedance_android_annie_api_view_RadiusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AnonymousClass0489 anonymousClass0489, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(anonymousClass0489.com_bytedance_android_annie_api_view_RadiusLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, anonymousClass0489);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.api.v.RadiusLayout", "com_bytedance_android_annie_api_view_RadiusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0489(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.path = new Path();
    }

    @Override // X.InterfaceC1486820ogX
    public void setRadius(float f, float f2, float f3, float f4) {
        if (f > 0.0f || f2 > 0.0f || f4 > 0.0f || f3 > 0.0f) {
            this.rounds = new float[]{f, f, f2, f2, f3, f3, f4, f4};
            invalidate();
        }
    }
}
