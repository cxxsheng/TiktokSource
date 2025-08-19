package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiLynxAutoPlayHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822300W7l extends NestedScrollView implements InterfaceC881840Ybr {
    public KiwiLynxAutoPlayHelper a;

    @Override // X.InterfaceC881840Ybr
    public KiwiLynxAutoPlayHelper getAutoPlayHelper() {
        return this.a;
    }

    @Override // X.InterfaceC881840Ybr
    public void setAutoPlayHelper(KiwiLynxAutoPlayHelper kiwiLynxAutoPlayHelper) {
        this.a = kiwiLynxAutoPlayHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C822300W7l(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.kiw1.w.KiwiLynxScrollContainer", "com_ss_android_ugc_aweme_discover_commodity_kiwifruit_widget_KiwiLynxScrollContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
