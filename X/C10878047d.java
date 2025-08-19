package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.overscroll.view.DoubleColorBallAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10878047d extends FrameLayout {
    public DoubleColorBallAnimationView a;
    public TextView b;

    public final float getTextAlpha() {
        TextView textView = this.b;
        if (textView != null) {
            return textView.getAlpha();
        }
        return 0.0f;
    }

    public final void setTextAlpha(float f) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setAlpha(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10878047d(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4007, this, true);
        this.a = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ga__res_0x7f0a2d31);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rsn);
        this.b = textView;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ac66));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.overscroll.v.OverScrollHeaderRefreshView", "com_bytedance_android_livesdk_overscroll_view_OverScrollHeaderRefreshView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRefreshing(boolean z) {
        if (z) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ac67));
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.setVisibility(0);
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.a;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.LIZ();
                doubleColorBallAnimationView2.i = true;
                doubleColorBallAnimationView2.f = true;
                doubleColorBallAnimationView2.postInvalidate();
                return;
            }
            return;
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.a;
        if (doubleColorBallAnimationView3 != null) {
            doubleColorBallAnimationView3.setVisibility(8);
        }
        TextView textView2 = this.b;
        if (textView2 == null) {
            return;
        }
        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ac66));
    }
}
