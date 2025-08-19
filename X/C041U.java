package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041U, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C041U extends FrameLayout {
    public final View a;
    public final int[] b;
    public final Lazy c;

    private final int getScreenHeight() {
        return ((Number) this.c.getValue()).intValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.ui.v.ScreenVerticalCenterContainer", "com_ss_android_ugc_aweme_im_group_impl_common_ui_view_ScreenVerticalCenterContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C041U(Context context, View holderView) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = holderView;
        this.b = new int[]{0, 0};
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 314));
        addView(holderView, new ViewGroup.MarginLayoutParams(-1, -2));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int screenHeight;
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 <= 0 || i2 == i4 || this.a.getMeasuredHeight() <= 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.b);
        if (this.b[1] <= 0 || (screenHeight = ((getScreenHeight() - this.a.getMeasuredHeight()) / 2) - this.b[1]) <= 0) {
            return;
        }
        IMViewExtKt.LJII(this, screenHeight);
    }
}
