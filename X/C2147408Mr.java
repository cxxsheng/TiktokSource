package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2147408Mr extends C15SV {
    public C2147308Mq g;
    public boolean h;
    public int i;
    public final int j;

    public final void setConfigParams(C2147308Mq params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = false;
        this.i = 0;
        this.g = params;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2147408Mr(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new C2147308Mq(null);
        this.j = 5;
    }

    @Override // X.C15SV, X.AnonymousClass0499, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.v.FilterCardSliceView", "com_bytedance_android_shopping_commentv3_view_FilterCardSliceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean z = true;
        if (getMeasuredHeight() > this.i || (getMeasuredHeight() > 0 && !this.h)) {
            this.h = true;
            this.i = getMeasuredHeight();
            if (Math.abs(getMeasuredHeight() - this.g.LIZ) <= this.j || getMeasuredHeight() <= this.g.LIZ) {
                z = false;
            }
            Function2<? super Boolean, ? super Integer, Unit> function2 = this.g.LIZIZ;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), Integer.valueOf(getMeasuredHeight()));
            }
        }
        Function0<Boolean> function0 = this.g.LIZJ;
        if (function0 != null && function0.invoke().booleanValue() && getMeasuredHeight() > this.g.LIZ + this.j) {
            setMeasuredDimension(getMeasuredWidth(), this.g.LIZ);
        }
    }
}
