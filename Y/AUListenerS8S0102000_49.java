package Y;

import X.C2279631E4o;
import X.InterfaceC2279671E4s;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS8S0102000_49 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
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

    public static final void onAnimationUpdate$1(AUListenerS8S0102000_49 aUListenerS8S0102000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue == 0.0f && ((C2279631E4o) aUListenerS8S0102000_49.l0).LIZ.getVisibility() != 0) {
            IMLog iMLog = IMLog.LIZ;
            ((C2279631E4o) aUListenerS8S0102000_49.l0).LIZ.setVisibility(0);
        }
        ((C2279631E4o) aUListenerS8S0102000_49.l0).LIZ.setAlpha(fFloatValue);
        ((C2279631E4o) aUListenerS8S0102000_49.l0).LIZ.getLayoutParams().height = aUListenerS8S0102000_49.i2 + ((int) (fFloatValue * (aUListenerS8S0102000_49.i1 - aUListenerS8S0102000_49.i2)));
        ((C2279631E4o) aUListenerS8S0102000_49.l0).LIZ.requestLayout();
        InterfaceC2279671E4s interfaceC2279671E4s = ((C2279631E4o) aUListenerS8S0102000_49.l0).LJ;
        if (interfaceC2279671E4s != null) {
            interfaceC2279671E4s.onShowAnimUpdate();
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS8S0102000_49 aUListenerS8S0102000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = (AudioRecordAnimView) aUListenerS8S0102000_49.l0;
        audioRecordAnimView.T2 = fFloatValue;
        audioRecordAnimView.V2 = fFloatValue;
        ArgbEvaluator argbEvaluator = audioRecordAnimView.getArgbEvaluator();
        Integer numValueOf = Integer.valueOf(aUListenerS8S0102000_49.i1);
        Context context = ((AudioRecordAnimView) aUListenerS8S0102000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS8S0102000_49.l0).getClass();
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView.C = ((Integer) objEvaluate).intValue();
        AudioRecordAnimView audioRecordAnimView2 = (AudioRecordAnimView) aUListenerS8S0102000_49.l0;
        ArgbEvaluator argbEvaluator2 = audioRecordAnimView2.getArgbEvaluator();
        Integer numValueOf2 = Integer.valueOf(aUListenerS8S0102000_49.i2);
        Context context2 = ((AudioRecordAnimView) aUListenerS8S0102000_49.l0).getContext();
        ((AudioRecordAnimView) aUListenerS8S0102000_49.l0).getClass();
        Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        audioRecordAnimView2.L = ((Integer) objEvaluate2).intValue();
        ((AudioRecordAnimView) aUListenerS8S0102000_49.l0).invalidate();
    }

    public AUListenerS8S0102000_49(Object obj, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }
}
