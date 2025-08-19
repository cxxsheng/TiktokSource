package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05G7, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05G7 extends LinearLayout {
    public final Integer[] a;
    public final C05G8 b;
    public ValueAnimator c;

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LinearLayout.LayoutParams(-2, -2);
    }

    public final void LIZ() {
        if (getChildCount() == 0) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.__res_0x7f081d61);
            addView(imageView);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.ImageView");
            ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.LightInteractNumberView", "com_ss_android_ugc_aweme_interaction_clonex_compose_LightInteractNumberView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.05G8] */
    public C05G7(Context context) {
        super(context, null);
        setOrientation(0);
        this.a = new Integer[]{Integer.valueOf(R.drawable.__res_0x7f081d4b), Integer.valueOf(R.drawable.__res_0x7f081d4d), Integer.valueOf(R.drawable.__res_0x7f081d4f), Integer.valueOf(R.drawable.__res_0x7f081d51), Integer.valueOf(R.drawable.__res_0x7f081d53), Integer.valueOf(R.drawable.__res_0x7f081d55), Integer.valueOf(R.drawable.__res_0x7f081d57), Integer.valueOf(R.drawable.__res_0x7f081d59), Integer.valueOf(R.drawable.__res_0x7f081d5b), Integer.valueOf(R.drawable.__res_0x7f081d5d)};
        this.b = new Runnable() { // from class: X.05G8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.animate().cancel();
                this.a.animate().alpha(0.0f).setDuration(80L).start();
            }
        };
    }
}
