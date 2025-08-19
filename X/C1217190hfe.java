package X;

import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217190hfe {
    public VelocityTracker LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public final float LJFF;
    public int LJI = -1;
    public final /* synthetic */ NestedAppbarLayout LJII;

    public final VelocityTracker LIZ() {
        VelocityTracker velocityTracker = this.LIZ;
        if (velocityTracker == null) {
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.LIZ = velocityTrackerObtain;
            return velocityTrackerObtain;
        }
        return velocityTracker;
    }

    public C1217190hfe(NestedAppbarLayout nestedAppbarLayout) {
        this.LJII = nestedAppbarLayout;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(nestedAppbarLayout.getContext());
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(...)");
        viewConfiguration.getScaledMinimumFlingVelocity();
        this.LJFF = viewConfiguration.getScaledMaximumFlingVelocity();
    }
}
