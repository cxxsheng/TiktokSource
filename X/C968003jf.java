package X;

import Y.AUListenerS189S0100000_1;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.ui.ShootBottomActionLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C968003jf {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NowCameraAnim_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(final Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ.postDelayed(new Runnable() { // from class: X.03jg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                callback.invoke();
            }
        }, 250L);
    }

    public static void LIZIZ(boolean z, ShootBottomActionLayout shootActionLayout) {
        Pair pair;
        Float fValueOf;
        Float fValueOf2;
        Intrinsics.checkNotNullParameter(shootActionLayout, "shootActionLayout");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showShootTranslateAnim, enter:");
        sb.append(z);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        View viewLIZIZ = shootActionLayout.LIZIZ();
        if (viewLIZIZ == null) {
            return;
        }
        if (z) {
            pair = TuplesKt.to(Float.valueOf(0.6f), Float.valueOf(1.0f));
        } else {
            pair = TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(0.6f));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewLIZIZ, 11));
        valueAnimatorOfFloat.setInterpolator(new C1773990w9i());
        valueAnimatorOfFloat.setDuration(250L);
        if (z) {
            fValueOf = Float.valueOf(0.0f);
            fValueOf2 = Float.valueOf(1.0f);
        } else {
            fValueOf = Float.valueOf(1.0f);
            fValueOf2 = Float.valueOf(0.0f);
        }
        Pair pair2 = TuplesKt.to(fValueOf, fValueOf2);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(shootActionLayout, 10));
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.start();
    }
}
