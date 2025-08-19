package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS605S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369600ldT extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public final Lazy a;
    public final Lazy b;
    public final Function2<String, String, Unit> c;
    public final RunnableC1369610ldU d;

    public final TextView getMainTextView() {
        return (TextView) this.a.getValue();
    }

    public final TextView getSubTextView() {
        return (TextView) this.b.getValue();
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.cre.fi.v.w.CreativeStyleIndicatorView", "com_bytedance_creativex_filter_view_widget_CreativeStyleIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0ldU] */
    public C1369600ldT(Context context) {
        final C1369620ldV c1369620ldV = new C1369620ldV(0);
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, null, 0);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, c1369620ldV, 5));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, c1369620ldV, 6));
        this.c = new ALambdaS605S0200000_29(this, c1369620ldV, 0);
        this.d = new Runnable() { // from class: X.0ldU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator viewPropertyAnimatorAlpha = this.a.animate().alpha(0.0f);
                final C1369600ldT c1369600ldT = this.a;
                viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.0ldX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1369600ldT.setVisibility(8);
                    }
                }).setDuration(c1369620ldV.LJIIJ).start();
            }
        };
        setOrientation(1);
        TextView mainTextView = getMainTextView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(mainTextView, layoutParams);
        TextView subTextView = getSubTextView();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(subTextView, layoutParams2);
        setGravity(17);
        setVisibility(8);
    }

    public final void LIZ(String str, String str2) {
        this.c.invoke(str, str2);
    }
}
