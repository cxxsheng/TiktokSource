package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2145408Lx extends View {
    public WeakReference<View> a;

    public final WeakReference<View> getCloneRef() {
        return this.a;
    }

    public C2145408Lx(Context context) {
        super(context);
    }

    public void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setLayerType(1, null);
        this.a = new WeakReference<>(view);
    }

    public void LIZIZ(Canvas canvas) {
        View view;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        View view;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null && view.getVisibility() == 0) {
            LIZIZ(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.CloneView", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_CloneView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        View view;
        View view2;
        WeakReference<View> weakReference = this.a;
        int measuredHeight = 0;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            measuredWidth = view2.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        WeakReference<View> weakReference2 = this.a;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            measuredHeight = view.getMeasuredHeight();
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }
}
