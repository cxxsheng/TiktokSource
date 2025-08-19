package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.ec.store.status.StructType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WO6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WO6 extends C0WH2 {
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    @Override // X.C0WH2
    public final C0WO9[][] LIZ() {
        StructType structType = StructType.SORT_BAR_LOADING;
        int i = this.b;
        StructType structType2 = StructType.PRODUCT_LOADING;
        int i2 = this.d;
        int i3 = this.d;
        int i4 = this.d;
        return new C0WO9[][]{new C0WO9[]{new C0WO9(structType, new C0WOA(i, this.c, i, 0), 2), new C0WO9(structType2, new C0WOA(i2, this.e, i2, 0), 2), new C0WO9(structType2, new C0WOA(i3, this.e, i3, 0), 2), new C0WO9(structType2, new C0WOA(i4, this.e, i4, 0), 2)}};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WO6(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = C357840Dtj.LIZIZ(8);
        this.c = C357840Dtj.LIZIZ(11);
        this.d = C357840Dtj.LIZIZ(8);
        this.e = C357840Dtj.LIZIZ(12);
    }

    @Override // X.C0WH2, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sta12.ECStoreTabLoadingView", "com_bytedance_android_ec_store_status_ECStoreTabLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
