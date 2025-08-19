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

/* renamed from: X.0DUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344240DUt extends FrameLayout {
    public final InterfaceC344280DUx a;
    public C344260DUv b;
    public InterfaceC344250DUu c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344240DUt(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.fra1.com.v.CommonLynxCardView", "com_bytedance_android_shopping_feed_cardlist_framework_common_view_CommonLynxCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer numLIZIZ;
        C344270DUw c344270DUwLIZ;
        C344270DUw c344270DUwLIZ2;
        int size = View.MeasureSpec.getSize(i);
        C344260DUv c344260DUv = this.b;
        Integer numLIZ = null;
        if (c344260DUv != null && (c344270DUwLIZ2 = c344260DUv.LIZ()) != null) {
            numLIZIZ = c344270DUwLIZ2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        C344260DUv c344260DUv2 = this.b;
        if (c344260DUv2 != null && (c344270DUwLIZ = c344260DUv2.LIZ()) != null) {
            numLIZ = c344270DUwLIZ.LIZ();
        }
        if (numLIZIZ != null && numLIZIZ.intValue() > 0 && numLIZ != null && numLIZ.intValue() > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) Math.ceil((numLIZ.intValue() / numLIZIZ.intValue()) * size), 1073741824));
        } else {
            super.onMeasure(i, i2);
        }
    }
}
