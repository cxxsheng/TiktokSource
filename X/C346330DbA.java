package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.ViewOutlineProvider;
import com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346330DbA extends ECPredictHeightLayout {
    public float b;

    public C346330DbA() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C346330DbA(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = (this.b > 0.0f ? 1 : (this.b == 0.0f ? 0 : -1));
        super.dispatchDraw(canvas);
    }

    public final void setRadius(float f) {
        C346340DbB c346340DbB;
        this.b = f;
        if (f > 0.0f) {
            ViewOutlineProvider outlineProvider = getOutlineProvider();
            if ((outlineProvider instanceof C346340DbB) && (c346340DbB = (C346340DbB) outlineProvider) != null) {
                c346340DbB.LIZ = f;
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.wi.ECShopHybridRoundedLinearLayout", "com_bytedance_android_ec_store_window_ECShopHybridRoundedLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.b;
        int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (f > 0.0f) {
            setClipToOutline(true);
            setOutlineProvider(new C346340DbB(this.b, i, i2));
        }
    }
}
