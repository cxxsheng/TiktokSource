package Y;

import X.C1181340gjp;
import X.C21588719Uc;
import X.InterfaceC1058130dX6;
import X.InterfaceC1181410gjw;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AUListenerS168S0300000_26 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS168S0300000_26 aUListenerS168S0300000_26, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        float currentPlayTime = valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration();
        Float f = (Float) ((Queue) aUListenerS168S0300000_26.l0).peek();
        if (f != null && currentPlayTime >= f.floatValue()) {
            Iterator it = ((List) aUListenerS168S0300000_26.l1).iterator();
            while (it.hasNext()) {
                ((InterfaceC1181410gjw) it.next()).LIZ(currentPlayTime);
            }
            ((Queue) aUListenerS168S0300000_26.l0).poll();
        }
        if (currentPlayTime > 0.5f) {
            ((C1181340gjp) aUListenerS168S0300000_26.l2).LJIILJJIL.setAlpha(currentPlayTime);
            ((C1181340gjp) aUListenerS168S0300000_26.l2).LJIILIIL.setAlpha(currentPlayTime);
            ((C1181340gjp) aUListenerS168S0300000_26.l2).LJII.setAlpha(currentPlayTime);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS168S0300000_26 aUListenerS168S0300000_26, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            if (GeneralVideoScalingSettings.LIZ()) {
                C21588719Uc c21588719Uc = new C21588719Uc(((View) aUListenerS168S0300000_26.l0).getHeight() * fFloatValue, ((View) aUListenerS168S0300000_26.l0).getHeight(), PanelType.VIDEO_ANAL);
                InterfaceC1058130dX6 interfaceC1058130dX6 = (InterfaceC1058130dX6) aUListenerS168S0300000_26.l1;
                if (interfaceC1058130dX6 != null) {
                    interfaceC1058130dX6.LIZ(c21588719Uc);
                    return;
                }
                return;
            }
            OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) aUListenerS168S0300000_26.l2;
            if (onShowHeightChangeListener == null) {
                return;
            }
            onShowHeightChangeListener.onShowHeightChange(((View) aUListenerS168S0300000_26.l0).getHeight() * fFloatValue, ((View) aUListenerS168S0300000_26.l0).getHeight());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS168S0300000_26 aUListenerS168S0300000_26, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            if (GeneralVideoScalingSettings.LIZ()) {
                C21588719Uc c21588719Uc = new C21588719Uc(((View) aUListenerS168S0300000_26.l0).getHeight() * fFloatValue, ((View) aUListenerS168S0300000_26.l0).getHeight(), PanelType.VIDEO_ANAL);
                InterfaceC1058130dX6 interfaceC1058130dX6 = (InterfaceC1058130dX6) aUListenerS168S0300000_26.l1;
                if (interfaceC1058130dX6 != null) {
                    interfaceC1058130dX6.LIZ(c21588719Uc);
                    return;
                }
                return;
            }
            OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) aUListenerS168S0300000_26.l2;
            if (onShowHeightChangeListener == null) {
                return;
            }
            onShowHeightChangeListener.onShowHeightChange(((View) aUListenerS168S0300000_26.l0).getHeight() * fFloatValue, ((View) aUListenerS168S0300000_26.l0).getHeight());
        }
    }

    public AUListenerS168S0300000_26(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
