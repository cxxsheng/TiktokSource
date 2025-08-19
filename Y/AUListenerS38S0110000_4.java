package Y;

import android.animation.ValueAnimator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.vision.result.tab.PhotoSearchWaveIndicatorView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS38S0110000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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

    public static final void onAnimationUpdate$0(AUListenerS38S0110000_4 aUListenerS38S0110000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = aUListenerS38S0110000_4.z1;
        PhotoSearchWaveIndicatorView photoSearchWaveIndicatorView = (PhotoSearchWaveIndicatorView) aUListenerS38S0110000_4.l0;
        try {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            if (z) {
                photoSearchWaveIndicatorView.c = iIntValue;
            } else {
                photoSearchWaveIndicatorView.b = iIntValue;
            }
            photoSearchWaveIndicatorView.invalidate();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.tab.PhotoSearchWaveIndicatorView$hideAnim$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS38S0110000_4 aUListenerS38S0110000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = aUListenerS38S0110000_4.z1;
        PhotoSearchWaveIndicatorView photoSearchWaveIndicatorView = (PhotoSearchWaveIndicatorView) aUListenerS38S0110000_4.l0;
        try {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            if (z) {
                photoSearchWaveIndicatorView.b = iIntValue;
            } else {
                photoSearchWaveIndicatorView.c = iIntValue;
            }
            photoSearchWaveIndicatorView.invalidate();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.tab.PhotoSearchWaveIndicatorView$startAnim$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public AUListenerS38S0110000_4(boolean z, PhotoSearchWaveIndicatorView photoSearchWaveIndicatorView, int i) {
        this.$t = i;
        this.z1 = z;
        this.l0 = photoSearchWaveIndicatorView;
    }
}
