package X;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BRE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BRE extends FrameLayout {
    public final DoubleColorBallAnimationView a;

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.a.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BRE(FragmentActivity context) {
        float fDip2Px;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(context, null);
        this.a = doubleColorBallAnimationView;
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            fDip2Px = UIUtils.dip2Px(context, 32.0f) * c1fj4.s3();
        } else {
            fDip2Px = UIUtils.dip2Px(context, 32.0f);
        }
        int i = (int) fDip2Px;
        doubleColorBallAnimationView.setProgressBarInfo(i);
        doubleColorBallAnimationView.LIZIZ();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 17;
        addView(doubleColorBallAnimationView, layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.loa5.TabLoadingView", "com_ss_android_ugc_aweme_main_loading_TabLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
