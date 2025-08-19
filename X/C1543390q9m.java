package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543390q9m extends ProgressBar implements ILoadingView {
    public final C1544410qBQ a;
    public boolean b;
    public boolean c;
    public ValueAnimator d;
    public ValueAnimator e;

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public View getView() {
        C1544410qBQ c1544410qBQ = this.a;
        Intrinsics.checkNotNull(c1544410qBQ, "null cannot be cast to non-null type com.bytedance.android.sif.views.LoadingProgressBar");
        return c1544410qBQ;
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public final void show() {
        C1544410qBQ c1544410qBQ = this.a;
        if ((c1544410qBQ instanceof View) && c1544410qBQ != null) {
            c1544410qBQ.setVisibility(0);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.ILoadingView
    public final void hide() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.d = null;
        this.e = null;
        C1544410qBQ c1544410qBQ = this.a;
        if ((c1544410qBQ instanceof View) && c1544410qBQ != null) {
            c1544410qBQ.setVisibility(8);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sif.vie3.DefaultLoadingProgressBarView", "com_bytedance_android_sif_views_DefaultLoadingProgressBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1543390q9m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        C1544410qBQ c1544410qBQ = new C1544410qBQ(context);
        c1544410qBQ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFEBA825"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1544410qBQ, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 2.0f)));
        this.a = c1544410qBQ;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.9f);
        valueAnimatorOfFloat.setDuration(1200L);
        this.d = valueAnimatorOfFloat;
    }
}
