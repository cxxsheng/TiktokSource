package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681040Qgl extends StyleTextView {
    public boolean b;
    public final String c;
    public final String d;
    public final RunnableC681050Qgm e;
    public final Function1<String, Unit> f;

    @Override // com.ss.android.ugc.tools.view.style.StyleTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv219.ComponentIndicator", "com_ss_android_ugc_aweme_livephoto_ComponentIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Qgm] */
    public C681040Qgl(C681030Qgk indicatorConfig, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(indicatorConfig, "indicatorConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = indicatorConfig.LIZ;
        this.c = str;
        this.d = indicatorConfig.LIZIZ;
        this.e = new Runnable() { // from class: X.0Qgm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator viewPropertyAnimatorAlpha = this.a.animate().alpha(0.0f);
                final C681040Qgl c681040Qgl = this.a;
                viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.0Qgn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c681040Qgl.setVisibility(8);
                    }
                }).setDuration(200L).start();
            }
        };
        this.f = new ALambdaS489S0200000_16(this, indicatorConfig, 88);
        setText(str);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061be9));
        setTextSize(1, indicatorConfig.LIZLLL);
        setGravity(17);
        setVisibility(4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
