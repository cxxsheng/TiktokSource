package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;

/* renamed from: X.1IHZ, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IHZ implements InterfaceC2384821IHd {
    public final float a = 3.0f;
    public final float b = 1.0f;
    public final C1IH9 c;
    public int d;
    public final /* synthetic */ OverScrollBounceEffectDecoratorBase e;

    @Override // X.InterfaceC2384821IHd
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC2384821IHd
    public final int LIZIZ() {
        return this.d;
    }

    public C1IHZ(OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase) {
        this.e = overScrollBounceEffectDecoratorBase;
        this.c = overScrollBounceEffectDecoratorBase.LIZLLL();
    }

    @Override // X.InterfaceC2384821IHd
    public final void LIZLLL(InterfaceC2384821IHd interfaceC2384821IHd) {
        int i;
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.e;
        if (overScrollBounceEffectDecoratorBase.a.LIZJ) {
            i = 1;
        } else {
            i = 2;
        }
        this.d = i;
        overScrollBounceEffectDecoratorBase.f6884m.onOverScrollStateChange(overScrollBounceEffectDecoratorBase, interfaceC2384821IHd.LIZIZ(), this.d);
    }

    @Override // X.InterfaceC2384821IHd
    public final boolean LJFF(float f) {
        float translationY = this.e.LJ().getTranslationY();
        if (translationY > OverScrollBounceEffectDecoratorBase.B) {
            OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.e;
            if (overScrollBounceEffectDecoratorBase.z != null && overScrollBounceEffectDecoratorBase.x) {
                overScrollBounceEffectDecoratorBase.LJFF(overScrollBounceEffectDecoratorBase.f);
                return false;
            }
        }
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.e;
        if (overScrollBounceEffectDecoratorBase2.v && ((translationY < (-overScrollBounceEffectDecoratorBase2.f6885t) || f < (-overScrollBounceEffectDecoratorBase2.u)) && (overScrollBounceEffectDecoratorBase2.A instanceof OverScrollFooterView) && overScrollBounceEffectDecoratorBase2.l)) {
            C1IHX c1ihx = overScrollBounceEffectDecoratorBase2.g;
            c1ihx.b = true;
            overScrollBounceEffectDecoratorBase2.LJFF(c1ihx);
            return false;
        }
        if (translationY < (-overScrollBounceEffectDecoratorBase2.s) && (overScrollBounceEffectDecoratorBase2.A instanceof OverScrollFooterView) && overScrollBounceEffectDecoratorBase2.l) {
            overScrollBounceEffectDecoratorBase2.LJFF(overScrollBounceEffectDecoratorBase2.g);
            return false;
        }
        overScrollBounceEffectDecoratorBase2.LJFF(overScrollBounceEffectDecoratorBase2.e);
        return false;
    }

    @Override // X.InterfaceC2384821IHd
    public final boolean LIZ(MotionEvent motionEvent) {
        float f;
        if (this.e.a.LIZ != motionEvent.getPointerId(0)) {
            OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase = this.e;
            overScrollBounceEffectDecoratorBase.LJFF(overScrollBounceEffectDecoratorBase.e);
            return true;
        }
        View view = this.e.b.getView();
        if (!this.c.LIZ(motionEvent, view)) {
            return true;
        }
        C1IH9 c1ih9 = this.c;
        float f2 = c1ih9.LIZIZ;
        boolean z = c1ih9.LIZJ;
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase2 = this.e;
        C2384831IHe c2384831IHe = overScrollBounceEffectDecoratorBase2.a;
        boolean z2 = c2384831IHe.LIZJ;
        if (z == z2) {
            f = this.a;
        } else {
            f = this.b;
        }
        float f3 = f2 / f;
        float f4 = c1ih9.LIZ + f3;
        if (!z2 ? !z || f4 < c2384831IHe.LIZIZ : z || f4 > c2384831IHe.LIZIZ) {
            if (view.getParent() != null) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
            }
            long eventTime = motionEvent.getEventTime() - motionEvent.getHistoricalEventTime(0);
            if (eventTime > 0) {
                this.e.q = f3 / eventTime;
            }
            this.e.LJI(f4, view);
            OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase3 = this.e;
            overScrollBounceEffectDecoratorBase3.n.onOverScrollUpdate(overScrollBounceEffectDecoratorBase3, this.d, f4);
            return true;
        }
        overScrollBounceEffectDecoratorBase2.LJII(view, c2384831IHe.LIZIZ, motionEvent);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase4 = this.e;
        overScrollBounceEffectDecoratorBase4.n.onOverScrollUpdate(overScrollBounceEffectDecoratorBase4, this.d, 0.0f);
        OverScrollBounceEffectDecoratorBase overScrollBounceEffectDecoratorBase5 = this.e;
        overScrollBounceEffectDecoratorBase5.LJFF(overScrollBounceEffectDecoratorBase5.c);
        return true;
    }
}
