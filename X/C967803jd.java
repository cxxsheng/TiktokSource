package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.closefriends.camera.ui.PublishBottomActionLayout;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C967803jd {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentCameraAnim_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(boolean z, PublishBottomActionLayout publishActionLayout, View view) {
        Pair pair;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        Intrinsics.checkNotNullParameter(publishActionLayout, "publishActionLayout");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPublishTranslateAnim, enter:");
        sb.append(z);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        View view2 = (View) publishActionLayout.LIZLLL.getValue();
        if (view2 == null) {
            return;
        }
        if (!z) {
            pair = TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(0.5f));
        } else {
            pair = TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(1.0f));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view2, 327));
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
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0200000_1(publishActionLayout, view2, 50));
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setDuration(250L);
        if (z) {
            fValueOf3 = Float.valueOf(0.0f);
            fValueOf4 = Float.valueOf(1.0f);
        } else {
            fValueOf3 = Float.valueOf(1.0f);
            fValueOf4 = Float.valueOf(0.0f);
        }
        Pair pair3 = TuplesKt.to(fValueOf3, fValueOf4);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(((Number) pair3.getFirst()).floatValue(), ((Number) pair3.getSecond()).floatValue());
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(view, 326));
        valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat3.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        animatorSet.start();
    }
}
