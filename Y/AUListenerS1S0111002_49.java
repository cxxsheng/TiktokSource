package Y;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS1S0111002_49 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f3;
    public float f4;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static final void onAnimationUpdate$0(AUListenerS1S0111002_49 aUListenerS1S0111002_49, ValueAnimator it) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator = audioRecordAnimView.getArgbEvaluator();
        if (aUListenerS1S0111002_49.z1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = aUListenerS1S0111002_49.i2;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).b4);
        }
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f060ebc)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView.y = ((Integer) objEvaluate).intValue();
        AudioRecordAnimView audioRecordAnimView2 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator2 = audioRecordAnimView2.getArgbEvaluator();
        Context context = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f060ebc)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView2.z = ((Integer) objEvaluate2).intValue();
        AudioRecordAnimView audioRecordAnimView3 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator3 = audioRecordAnimView3.getArgbEvaluator();
        Context context2 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.ConstTextInverse)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView3.f10444J = ((Integer) objEvaluate3).intValue();
        if (!aUListenerS1S0111002_49.z1) {
            AudioRecordAnimView audioRecordAnimView4 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
            ArgbEvaluator argbEvaluator4 = audioRecordAnimView4.getArgbEvaluator();
            Context context3 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
            ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
            Object objEvaluate4 = argbEvaluator4.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060198)), Integer.valueOf(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).LJIILJJIL()));
            Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
            audioRecordAnimView4.M = ((Integer) objEvaluate4).intValue();
        }
        AudioRecordAnimView audioRecordAnimView5 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        Object objEvaluate5 = audioRecordAnimView5.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f060ebf)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f060ebc)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView5.N = ((Integer) objEvaluate5).intValue();
        AudioRecordAnimView audioRecordAnimView6 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        audioRecordAnimView6.b2 = ((audioRecordAnimView6.getCircleRadiusRed() - ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getCircleRadiusGray()) * fFloatValue) + ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getCircleRadiusGray();
        AudioRecordAnimView audioRecordAnimView7 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        float f = aUListenerS1S0111002_49.f3;
        audioRecordAnimView7.G4 = f + ((audioRecordAnimView7.I4 - f) * fFloatValue);
        if (aUListenerS1S0111002_49.z1) {
            audioRecordAnimView7.LJIIJJI(fFloatValue, aUListenerS1S0111002_49.f4);
        }
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0111002_49 aUListenerS1S0111002_49, ValueAnimator it) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator = audioRecordAnimView.getArgbEvaluator();
        if (aUListenerS1S0111002_49.z1) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = aUListenerS1S0111002_49.i2;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).b4);
        }
        Integer numValueOf = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Context context = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView.y = ((Integer) objEvaluate).intValue();
        AudioRecordAnimView audioRecordAnimView2 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator2 = audioRecordAnimView2.getArgbEvaluator();
        Context context2 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGInput)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f06002e)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView2.A = ((Integer) objEvaluate2).intValue();
        AudioRecordAnimView audioRecordAnimView3 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator3 = audioRecordAnimView3.getArgbEvaluator();
        Integer numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.ConstTextInverse));
        Context context3 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, numValueOf2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.TextPrimary)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView3.D = ((Integer) objEvaluate3).intValue();
        AudioRecordAnimView audioRecordAnimView4 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator4 = audioRecordAnimView4.getArgbEvaluator();
        Integer numValueOf3 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.ConstTextInverse));
        Context context4 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate4 = argbEvaluator4.evaluate(fFloatValue, numValueOf3, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.TextPrimary)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView4.E = ((Integer) objEvaluate4).intValue();
        AudioRecordAnimView audioRecordAnimView5 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator5 = audioRecordAnimView5.getArgbEvaluator();
        Integer numValueOf4 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f06008e));
        Context context5 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate5 = argbEvaluator5.evaluate(fFloatValue, numValueOf4, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context5, R.color.__res_0x7f060391)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView5.F = ((Integer) objEvaluate5).intValue();
        AudioRecordAnimView audioRecordAnimView6 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator6 = audioRecordAnimView6.getArgbEvaluator();
        Integer numValueOf5 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f060097));
        Context context6 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate6 = argbEvaluator6.evaluate(fFloatValue, numValueOf5, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context6, R.color.__res_0x7f060393)));
        Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView6.G = ((Integer) objEvaluate6).intValue();
        AudioRecordAnimView audioRecordAnimView7 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator7 = audioRecordAnimView7.getArgbEvaluator();
        Integer numValueOf6 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f060096));
        Context context7 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate7 = argbEvaluator7.evaluate(fFloatValue, numValueOf6, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context7, R.color.__res_0x7f060394)));
        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView7.H = ((Integer) objEvaluate7).intValue();
        AudioRecordAnimView audioRecordAnimView8 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator8 = audioRecordAnimView8.getArgbEvaluator();
        Integer numValueOf7 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.ConstTextInverse));
        Context context8 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate8 = argbEvaluator8.evaluate(fFloatValue, numValueOf7, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context8, R.color.__res_0x7f060390)));
        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView8.I = ((Integer) objEvaluate8).intValue();
        if (!aUListenerS1S0111002_49.z1) {
            AudioRecordAnimView audioRecordAnimView9 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
            ArgbEvaluator argbEvaluator9 = audioRecordAnimView9.getArgbEvaluator();
            Context context9 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
            ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
            Object objEvaluate9 = argbEvaluator9.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context9, R.color.__res_0x7f060198)), Integer.valueOf(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).LJIILJJIL()));
            Intrinsics.checkNotNull(objEvaluate9, "null cannot be cast to non-null type kotlin.Int");
            audioRecordAnimView9.M = ((Integer) objEvaluate9).intValue();
        }
        AudioRecordAnimView audioRecordAnimView10 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        ArgbEvaluator argbEvaluator10 = audioRecordAnimView10.getArgbEvaluator();
        Integer numValueOf8 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext(), R.color.__res_0x7f060ebf));
        Context context10 = ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getClass();
        Object objEvaluate10 = argbEvaluator10.evaluate(fFloatValue, numValueOf8, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context10, R.color.__res_0x7f060198)));
        Intrinsics.checkNotNull(objEvaluate10, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView10.f10445O = ((Integer) objEvaluate10).intValue();
        AudioRecordAnimView audioRecordAnimView11 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        audioRecordAnimView11.g2 = ((audioRecordAnimView11.getCircleRadiusRed() - ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getCircleRadiusGray()) * fFloatValue) + ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).getCircleRadiusGray();
        AudioRecordAnimView audioRecordAnimView12 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
        float f = aUListenerS1S0111002_49.f3;
        audioRecordAnimView12.J4 = f + ((audioRecordAnimView12.L4 - f) * fFloatValue);
        if (aUListenerS1S0111002_49.z1) {
            audioRecordAnimView12.LJIIL(fFloatValue);
            AudioRecordAnimView audioRecordAnimView13 = (AudioRecordAnimView) aUListenerS1S0111002_49.l0;
            float f2 = aUListenerS1S0111002_49.f4;
            audioRecordAnimView13.G4 = f2 + ((audioRecordAnimView13.H4 - f2) * fFloatValue);
        }
        ((AudioRecordAnimView) aUListenerS1S0111002_49.l0).invalidate();
    }

    public AUListenerS1S0111002_49(AudioRecordAnimView audioRecordAnimView, boolean z, int i, float f, float f2, int i2) {
        this.$t = i2;
        this.l0 = audioRecordAnimView;
        this.z1 = z;
        this.i2 = i;
        this.f3 = f;
        this.f4 = f2;
    }
}
