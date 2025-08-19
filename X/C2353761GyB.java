package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.OverScrollRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353761GyB implements InterfaceC2353801GyF {
    public final C2353781GyD a = new C2353781GyD();
    public final /* synthetic */ OverScrollRecyclerView b;

    @Override // X.InterfaceC2353801GyF
    public final boolean LIZIZ() {
        OverScrollRecyclerView overScrollRecyclerView = this.b;
        C2353741Gy9 c2353741Gy9 = overScrollRecyclerView.d;
        overScrollRecyclerView.a = c2353741Gy9;
        if (c2353741Gy9 != null) {
            c2353741Gy9.LIZLLL();
            return false;
        }
        return false;
    }

    public C2353761GyB(OverScrollRecyclerView overScrollRecyclerView) {
        this.b = overScrollRecyclerView;
    }

    @Override // X.InterfaceC2353801GyF
    public final boolean LIZ(MotionEvent event) {
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        C2353791GyE c2353791GyE = this.b.e;
        if (c2353791GyE.LIZ != event.getPointerId(0)) {
            OverScrollRecyclerView overScrollRecyclerView = this.b;
            C2353741Gy9 c2353741Gy9 = overScrollRecyclerView.d;
            overScrollRecyclerView.a = c2353741Gy9;
            if (c2353741Gy9 != null) {
                c2353741Gy9.LIZLLL();
            }
            return true;
        }
        OverScrollRecyclerView overScrollRecyclerView2 = this.b;
        OverScrollRecyclerView overScrollRecyclerView3 = overScrollRecyclerView2.f;
        if (!overScrollRecyclerView2.LJIJJLI(overScrollRecyclerView3, this.a, event)) {
            return true;
        }
        C2353781GyD c2353781GyD = this.a;
        float f2 = c2353781GyD.LIZIZ;
        boolean z = c2353781GyD.LIZJ;
        boolean z2 = c2353791GyE.LIZJ;
        if (z == z2) {
            f = 2.0f;
        } else {
            f = 1.0f;
        }
        float f3 = c2353781GyD.LIZ + (f2 / f);
        if (!z2 ? !z || f3 < c2353791GyE.LIZIZ : z || f3 > c2353791GyE.LIZIZ) {
            if (overScrollRecyclerView3.getParent() != null) {
                overScrollRecyclerView3.getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (event.getEventTime() - event.getHistoricalEventTime(0) > 0) {
                this.b.getClass();
            }
            this.b.getClass();
            overScrollRecyclerView3.setTranslationX(f3);
            return true;
        }
        OverScrollRecyclerView overScrollRecyclerView4 = this.b;
        float f4 = c2353791GyE.LIZIZ;
        overScrollRecyclerView4.getClass();
        overScrollRecyclerView3.setTranslationX(f4);
        event.offsetLocation(0.0f, f4 - event.getX(0));
        OverScrollRecyclerView overScrollRecyclerView5 = this.b;
        overScrollRecyclerView5.a = overScrollRecyclerView5.b;
        return true;
    }
}
