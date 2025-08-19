package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.widget.ECStructView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2163708Sy extends ECStructView {
    @Override // com.bytedance.android.window.shop.widget.ECStructView
    public final ECStructView.StructType[][] LIZ() {
        ECStructView.StructType structType = ECStructView.StructType.D;
        return new ECStructView.StructType[][]{new ECStructView.StructType[]{structType, structType, structType, structType, structType}};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2163708Sy(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.window.shop.widget.ECStructView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.ECStructViewPlanC", "com_bytedance_android_window_shop_widget_ECStructViewPlanC_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
