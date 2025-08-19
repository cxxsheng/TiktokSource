package X;

import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.ScrollState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STZ {
    public final TrackGroup LIZ;
    public float LIZIZ;
    public float LIZJ;
    public ScrollState LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;
    public VelocityTracker LJII;
    public final OverScroller LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public C0STZ(TrackGroup trackGroup) {
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        this.LIZ = trackGroup;
        this.LIZLLL = ScrollState.IDLE;
        this.LJ = ViewConfiguration.get(trackGroup.getContext()).getScaledTouchSlop();
        this.LJFF = r1.getScaledMinimumFlingVelocity();
        this.LJI = r1.getScaledMaximumFlingVelocity();
        this.LJIIIIZZ = new OverScroller(trackGroup.getContext());
        this.LJIIIZ = true;
    }
}
