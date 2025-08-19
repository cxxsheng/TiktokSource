package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1375405Jt extends LinearLayout {
    public final Integer[] a;
    public final RunnableC1375505Ju b;
    public ValueAnimator c;

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LinearLayout.LayoutParams(-2, -2);
    }

    public final void LIZ() {
        if (getChildCount() == 0) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.__res_0x7f081d62);
            addView(imageView);
        } else {
            View childAt = getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.ImageView");
            ((ImageView) childAt).setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.int111.NaviLightInteractNumberView", "com_bytedance_ies_ui_for_d_view_customView_InteractView_NaviLightInteractNumberView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.05Ju] */
    public C1375405Jt(Context context) {
        super(context, null);
        setOrientation(0);
        this.a = new Integer[]{Integer.valueOf(R.drawable.__res_0x7f081d4c), Integer.valueOf(R.drawable.__res_0x7f081d4e), Integer.valueOf(R.drawable.__res_0x7f081d50), Integer.valueOf(R.drawable.__res_0x7f081d52), Integer.valueOf(R.drawable.__res_0x7f081d54), Integer.valueOf(R.drawable.__res_0x7f081d56), Integer.valueOf(R.drawable.__res_0x7f081d58), Integer.valueOf(R.drawable.__res_0x7f081d5a), Integer.valueOf(R.drawable.__res_0x7f081d5c), Integer.valueOf(R.drawable.__res_0x7f081d5e)};
        this.b = new Runnable() { // from class: X.05Ju
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.animate().cancel();
                this.a.animate().alpha(0.0f).setDuration(80L).start();
            }
        };
    }
}
