package Y;

import X.C11T5;
import X.C12UY;
import X.C19594711eg;
import X.C19630611kT;
import X.C19804912Ua;
import X.InterfaceC19595411en;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.view.WindowManager;
import android.widget.TextView;
import com.bytedance.android.gamecp.base.core.service.OnGameDetailPageHeightChangeListener;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstaller;
import com.bytedance.android.gamecp.business.gamedetail.PageVideoAndLiveProcessor;
import com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.DownloadButtonAnimation;
import com.bytedance.ies.ui_for_d.view.customView.SpinnerProgressDialog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class AUListenerS223S0100000_39 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
        }
    }

    public AUListenerS223S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$5(AUListenerS223S0100000_39 aUListenerS223S0100000_39, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<? super Integer, Unit> function1 = ((SpinnerProgressDialog) aUListenerS223S0100000_39.l0).mProgressListener;
        if (function1 != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            function1.invoke(animatedValue);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS223S0100000_39 aUListenerS223S0100000_39, ValueAnimator valueAnimator) {
        ((C12UY) aUListenerS223S0100000_39.l0).LIZ.LIZ(((Integer) valueAnimator.getAnimatedValue("x")).intValue(), ((Integer) valueAnimator.getAnimatedValue("y")).intValue());
        ((C12UY) aUListenerS223S0100000_39.l0).LIZIZ.getClass();
    }

    public static final void onAnimationUpdate$1(AUListenerS223S0100000_39 aUListenerS223S0100000_39, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        C19804912Ua c19804912Ua = ((C12UY) aUListenerS223S0100000_39.l0).LIZ;
        if (!c19804912Ua.LJFF) {
            WindowManager.LayoutParams layoutParams = c19804912Ua.LIZIZ;
            layoutParams.x = iIntValue;
            c19804912Ua.LIZLLL = iIntValue;
            c19804912Ua.LIZ.updateViewLayout(c19804912Ua.LIZJ, layoutParams);
        }
        ((C12UY) aUListenerS223S0100000_39.l0).LIZIZ.getClass();
    }

    public static final void onAnimationUpdate$2(AUListenerS223S0100000_39 aUListenerS223S0100000_39, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        OnGameDetailPageHeightChangeListener onGameDetailPageHeightChangeListener = ((PageVideoAndLiveProcessor) aUListenerS223S0100000_39.l0).LJIILIIL.get();
        if (onGameDetailPageHeightChangeListener != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            float f = ((PageVideoAndLiveProcessor) aUListenerS223S0100000_39.l0).LJIIIZ;
            onGameDetailPageHeightChangeListener.onShowHeightChange(fFloatValue * f, f);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS223S0100000_39 aUListenerS223S0100000_39, ValueAnimator animation) {
        Integer num;
        String strLIZ;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        String strSubstring = null;
        if (animatedValue instanceof Integer) {
            num = (Integer) animatedValue;
        } else {
            num = null;
        }
        DownloadButtonAnimation downloadButtonAnimation = (DownloadButtonAnimation) aUListenerS223S0100000_39.l0;
        TextView textView = downloadButtonAnimation.LJIIIZ;
        if (textView != null) {
            if (num != null) {
                int iIntValue = num.intValue();
                C19630611kT c19630611kT = downloadButtonAnimation.LJIIJJI;
                if (c19630611kT != null && (strLIZ = c19630611kT.LIZ()) != null) {
                    strSubstring = strLIZ.substring(0, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
            }
            textView.setText(strSubstring);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS223S0100000_39 aUListenerS223S0100000_39, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        OnGameDetailPageHeightChangeListener onGameDetailPageHeightChangeListener = ((PageVideoAndLiveProcessor) aUListenerS223S0100000_39.l0).LJIILIIL.get();
        if (onGameDetailPageHeightChangeListener != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            float f = ((PageVideoAndLiveProcessor) aUListenerS223S0100000_39.l0).LJIIIZ;
            onGameDetailPageHeightChangeListener.onShowHeightChange(fFloatValue * f, f);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS223S0100000_39 aUListenerS223S0100000_39, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            InterfaceC19595411en interfaceC19595411en = ((C19594711eg) aUListenerS223S0100000_39.l0).LIZJ;
            if (interfaceC19595411en != null) {
                interfaceC19595411en.LIZJ(iIntValue);
            }
            ConcurrentHashMap<String, Intent> concurrentHashMap = CustomInstaller.LIZ;
            C11T5 c11t5 = CustomInstaller.LIZLLL;
            if (c11t5 != null) {
                c11t5.LIZLLL = iIntValue;
            }
        }
    }
}
