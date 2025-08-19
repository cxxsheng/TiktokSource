package Y;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS8S0100001_49 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS8S0100001_49 aUListenerS8S0100001_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aUListenerS8S0100001_49.l0;
        Object objEvaluate = audioRecordAnimView.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getContext(), R.color.__res_0x7f060ebc)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getContext(), ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).b4)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView.y = ((Integer) objEvaluate).intValue();
        AudioRecordAnimView audioRecordAnimView2 = (AudioRecordAnimView) aUListenerS8S0100001_49.l0;
        ArgbEvaluator argbEvaluator = audioRecordAnimView2.getArgbEvaluator();
        Integer numValueOf = Integer.valueOf(((AudioRecordAnimView) aUListenerS8S0100001_49.l0).LJIILJJIL());
        Context context = ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView2.M = ((Integer) objEvaluate2).intValue();
        ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).LJIIL(fFloatValue);
        AudioRecordAnimView audioRecordAnimView3 = (AudioRecordAnimView) aUListenerS8S0100001_49.l0;
        float f = aUListenerS8S0100001_49.f1;
        audioRecordAnimView3.G4 = f + ((audioRecordAnimView3.H4 - f) * fFloatValue);
        audioRecordAnimView3.invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS8S0100001_49 aUListenerS8S0100001_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aUListenerS8S0100001_49.l0;
        ArgbEvaluator argbEvaluator = audioRecordAnimView.getArgbEvaluator();
        Context context = ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getClass();
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getContext(), ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).b4)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView.y = ((Integer) objEvaluate).intValue();
        AudioRecordAnimView audioRecordAnimView2 = (AudioRecordAnimView) aUListenerS8S0100001_49.l0;
        ArgbEvaluator argbEvaluator2 = audioRecordAnimView2.getArgbEvaluator();
        Integer numValueOf = Integer.valueOf(((AudioRecordAnimView) aUListenerS8S0100001_49.l0).LJIILJJIL());
        Context context2 = ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060198)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView2.M = ((Integer) objEvaluate2).intValue();
        ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).LJIIJJI(fFloatValue, aUListenerS8S0100001_49.f1);
        ((AudioRecordAnimView) aUListenerS8S0100001_49.l0).invalidate();
    }

    public AUListenerS8S0100001_49(AudioRecordAnimView audioRecordAnimView, float f, int i) {
        this.$t = i;
        this.l0 = audioRecordAnimView;
        this.f1 = f;
    }
}
