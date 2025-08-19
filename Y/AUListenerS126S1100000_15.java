package Y;

import X.AbstractC661840Pqt;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;

/* loaded from: classes8.dex */
public class AUListenerS126S1100000_15 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void onAnimationUpdate$1(AUListenerS126S1100000_15 aUListenerS126S1100000_15, ValueAnimator valueAnimator) {
        LiveDegradeFpsAnimator.lambda$ofFloat$0((View) aUListenerS126S1100000_15.l1, aUListenerS126S1100000_15.s0, valueAnimator);
    }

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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final void onAnimationUpdate$0(AUListenerS126S1100000_15 aUListenerS126S1100000_15, ValueAnimator valueAnimator) {
        AbstractC661840Pqt abstractC661840Pqt = (AbstractC661840Pqt) aUListenerS126S1100000_15.l1;
        String str = aUListenerS126S1100000_15.s0;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (abstractC661840Pqt != null) {
            str.getClass();
            switch (str.hashCode()) {
                case -1225497657:
                    if (str.equals("translationX")) {
                        abstractC661840Pqt.LIZLLL = fFloatValue;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        abstractC661840Pqt.LJ = fFloatValue;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        abstractC661840Pqt.LIZIZ = fFloatValue;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        abstractC661840Pqt.LIZJ = fFloatValue;
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        abstractC661840Pqt.LJFF = fFloatValue;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        abstractC661840Pqt.LIZ = fFloatValue;
                        break;
                    }
                    break;
            }
        }
    }

    public AUListenerS126S1100000_15(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
