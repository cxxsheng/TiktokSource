package X;

import android.view.View;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SSB, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SSB implements C0SSA {
    public final /* synthetic */ C0SSA a;

    @Override // X.C0SSA
    public void H(int i) {
        this.a.H(i);
    }

    public abstract void LIZIZ();

    public abstract Long LIZJ(long j, long j2);

    public abstract long LIZLLL(NLETrackSlot nLETrackSlot, HorizontallyState horizontallyState, long j, long j2, long j3, long j4);

    public abstract void LJ();

    public abstract void LJFF(NLETrackSlot nLETrackSlot, HorizontallyState horizontallyState);

    public abstract void LJI(NLETrackSlot nLETrackSlot);

    @Override // X.C0SSA
    public void LJJJ(int i, int i2, boolean z, boolean z2, boolean z3) {
        this.a.LJJJ(i, i2, z, z2, z3);
    }

    @Override // X.C0SSA
    public void LJJJLIIL(long j) {
        this.a.LJJJLIIL(j);
    }

    @Override // X.C0SSA
    public void LJLL(int i) {
        this.a.LJLL(i);
    }

    @Override // X.C0SSA
    public void setFingerStopListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.setFingerStopListener(listener);
    }

    @Override // X.C0SSA
    public void setOnBlankClickListener(View.OnClickListener onClickListener) {
        this.a.setOnBlankClickListener(onClickListener);
    }

    @Override // X.C0SSA
    public void setOnScrollStateChangeListener(InterfaceC727780SZx interfaceC727780SZx) {
        this.a.setOnScrollStateChangeListener(interfaceC727780SZx);
    }

    @Override // X.C0SSA
    public void setSacleGestureDetector(C2312451FWu c2312451FWu) {
        this.a.setSacleGestureDetector(c2312451FWu);
    }

    @Override // X.C0SSA
    public void setTimelineScale(float f) {
        this.a.setTimelineScale(f);
    }

    @Override // X.C0SSA
    public void w(int i) {
        this.a.w(i);
    }

    public C0SSB(C0SSA scrollHandler) {
        Intrinsics.checkNotNullParameter(scrollHandler, "scrollHandler");
        this.a = scrollHandler;
    }

    public final void LJII(TrackGroup trackGroup, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        if (i > 0) {
            w(trackGroup.getScrollX() + i);
        } else if (i < 0) {
            w(trackGroup.getScrollX() + C0SW1.LIZJ(C0SYK.LIZ()));
        }
        LJJJ(i, i2, z, false, false);
    }
}
