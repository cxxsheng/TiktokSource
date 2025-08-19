package X;

import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217140hfZ {
    public VelocityTracker LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public final float LJFF;
    public int LJI = -1;
    public final /* synthetic */ PhotoSearchAppbarLayout LJII;

    public final VelocityTracker LIZ() {
        VelocityTracker velocityTracker = this.LIZ;
        if (velocityTracker == null) {
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.LIZ = velocityTrackerObtain;
            return velocityTrackerObtain;
        }
        return velocityTracker;
    }

    public C1217140hfZ(PhotoSearchAppbarLayout photoSearchAppbarLayout) {
        this.LJII = photoSearchAppbarLayout;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(photoSearchAppbarLayout.getContext());
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(...)");
        viewConfiguration.getScaledMinimumFlingVelocity();
        this.LJFF = viewConfiguration.getScaledMaximumFlingVelocity();
    }
}
