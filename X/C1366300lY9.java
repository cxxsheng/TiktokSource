package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.menu.DuxPopoverMenuView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: X.0lY9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366300lY9 extends DuxPopoverMenuView {
    public Lambda j;
    public ArrayList<C1366380lYH> k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366300lY9(Context context) {
        super(context, null, 0, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = AFLambdaS387S0000000_29.get$arr$(66);
        this.k = new ArrayList<>();
    }

    @Override // com.bytedance.dux.popover.menu.DuxPopoverMenuView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.w.ECPopoverEntranceMenuView", "com_ss_android_ugc_aweme_commerce_sdk_assistant_widget_ECPopoverEntranceMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
