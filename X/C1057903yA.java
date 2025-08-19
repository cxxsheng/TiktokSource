package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1057903yA extends FrameLayout {
    public Integer a;

    public final void setFixedWidth(Integer num) {
        this.a = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057903yA(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.ECAnchorHeaderFrameLayout", "com_bytedance_android_shopping_anchorv3_detail_widget_ECAnchorHeaderFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num = this.a;
        if (num == null) {
            super.onMeasure(i, i2);
        } else {
            Intrinsics.checkNotNull(num);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824), i2);
        }
    }
}
