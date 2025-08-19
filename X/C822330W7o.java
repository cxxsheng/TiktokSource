package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiLynxAutoPlayHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822330W7o extends FrameLayout implements NestedScrollingParent2, InterfaceC881840Ybr {
    public final NestedScrollingParentHelper a;
    public KiwiLynxAutoPlayHelper b;

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // X.InterfaceC881840Ybr
    public KiwiLynxAutoPlayHelper getAutoPlayHelper() {
        return this.b;
    }

    @Override // X.InterfaceC881840Ybr
    public void setAutoPlayHelper(KiwiLynxAutoPlayHelper kiwiLynxAutoPlayHelper) {
        this.b = kiwiLynxAutoPlayHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C822330W7o(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new NestedScrollingParentHelper(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.kiw1.w.KiwiLynxContainer", "com_ss_android_ugc_aweme_discover_commodity_kiwifruit_widget_KiwiLynxContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.a.onStopNestedScroll(target, i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.a.onNestedScrollAccepted(child, target, i, i2);
    }
}
