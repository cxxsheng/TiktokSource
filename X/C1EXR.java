package X;

import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EXR, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EXR implements Interpolator {
    public final Interpolator LIZ;
    public final Interpolator LIZIZ;
    public boolean LIZJ;

    public C1EXR(InterpolatorC2254311D5e autoScrollInterpolator) {
        C1EY5 manualInterpolator = MDVerticalViewPager.W;
        Intrinsics.checkNotNullParameter(manualInterpolator, "manualInterpolator");
        Intrinsics.checkNotNullParameter(autoScrollInterpolator, "autoScrollInterpolator");
        this.LIZ = manualInterpolator;
        this.LIZIZ = autoScrollInterpolator;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.LIZJ) {
            return this.LIZIZ.getInterpolation(f);
        }
        return this.LIZ.getInterpolation(f);
    }
}
