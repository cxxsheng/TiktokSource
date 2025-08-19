package Y;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AUListenerS1S1320000_50 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;
    public boolean z5;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws Resources.NotFoundException, NumberFormatException {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS1S1320000_50 aUListenerS1S1320000_50, ValueAnimator animation) throws Resources.NotFoundException, NumberFormatException {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((AutoPlayLottieView) aUListenerS1S1320000_50.l2).removeUpdateListener(aUListenerS1S1320000_50);
        ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).getClass();
        if (HomeTopTabItemViewDelegate.LJIJI() != aUListenerS1S1320000_50.z5) {
            ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).getClass();
            if (!HomeTopTabItemViewDelegate.LJJ()) {
                return;
            }
        }
        ((AtomicBoolean) aUListenerS1S1320000_50.l3).set(true);
        if (aUListenerS1S1320000_50.z4) {
            if (((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJIJJ()) {
                ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(3, false);
                return;
            }
            if (Intrinsics.areEqual(((LinkedHashMap) ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).I).get(aUListenerS1S1320000_50.s0), Boolean.TRUE)) {
                return;
            }
            ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(0, true);
            return;
        }
        if (!((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJIJJ()) {
            ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(2, false);
            return;
        }
        if (Intrinsics.areEqual(((LinkedHashMap) ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).H).get(aUListenerS1S1320000_50.s0), Boolean.TRUE)) {
            return;
        }
        ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(0, true);
    }

    public static final void onAnimationUpdate$1(AUListenerS1S1320000_50 aUListenerS1S1320000_50, ValueAnimator animation) throws Resources.NotFoundException, NumberFormatException {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((AutoPlayLottieView) aUListenerS1S1320000_50.l2).removeUpdateListener(aUListenerS1S1320000_50);
        ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).getClass();
        if (HomeTopTabItemViewDelegate.LJIJI() != aUListenerS1S1320000_50.z5) {
            ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).getClass();
            if (!HomeTopTabItemViewDelegate.LJJ()) {
                return;
            }
        }
        ((AtomicBoolean) aUListenerS1S1320000_50.l3).set(true);
        if (aUListenerS1S1320000_50.z4) {
            if (((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJIJJ()) {
                ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(3, false);
                return;
            }
            if (Intrinsics.areEqual(((LinkedHashMap) ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).I).get(aUListenerS1S1320000_50.s0), Boolean.TRUE)) {
                return;
            }
            ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(0, true);
            return;
        }
        if (!((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJIJJ()) {
            ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(2, false);
            return;
        }
        if (Intrinsics.areEqual(((LinkedHashMap) ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).H).get(aUListenerS1S1320000_50.s0), Boolean.TRUE)) {
            return;
        }
        ((HomeTopTabItemViewDelegate) aUListenerS1S1320000_50.l1).LJJIJLIJ(0, true);
    }

    public AUListenerS1S1320000_50(HomeTopTabItemViewDelegate homeTopTabItemViewDelegate, boolean z, boolean z2, AutoPlayLottieView autoPlayLottieView, AtomicBoolean atomicBoolean, String str, int i) {
        this.$t = i;
        this.l1 = homeTopTabItemViewDelegate;
        this.z4 = z;
        this.z5 = z2;
        this.l2 = autoPlayLottieView;
        this.l3 = atomicBoolean;
        this.s0 = str;
    }
}
