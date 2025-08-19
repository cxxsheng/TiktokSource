package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.PadProfileMultiScreenExperiment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2385631IKg extends AbstractC2385671IKk {
    @Override // X.AbstractC2385611IKe
    public final ArrayList<C1IK4> LIZJ() {
        ArrayList<C1IK4> arrayList = this.LIZJ;
        if (arrayList.isEmpty()) {
            InterfaceC2385641IKh drawerLayoutHost = this.LIZ;
            final int i = (int) this.LIZLLL;
            Intrinsics.checkNotNullParameter(drawerLayoutHost, "drawerLayoutHost");
            final InterfaceC2385491IJs multiScreenListener = drawerLayoutHost.getMultiScreenListener();
            final int drawerLayoutWidth = drawerLayoutHost.getDrawerLayoutWidth();
            final int videoAreaBottom = drawerLayoutHost.getVideoAreaBottom();
            arrayList.add(new C1IK4(multiScreenListener, i, drawerLayoutWidth, videoAreaBottom) { // from class: X.1IK3
                public final InterfaceC2385491IJs LJIIIZ;

                @Override // X.C1IK4, X.C2385661IKj
                public final boolean LIZ() {
                    return PadProfileMultiScreenExperiment.LIZ();
                }

                @Override // X.C1IK4
                public final boolean LIZJ(MotionEvent ev) {
                    InterfaceC2385491IJs interfaceC2385491IJs;
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    InterfaceC2385491IJs interfaceC2385491IJs2 = this.LJIIIZ;
                    if (interfaceC2385491IJs2 == null || !interfaceC2385491IJs2.LJII()) {
                        return true;
                    }
                    super.LIZJ(ev);
                    float x = ev.getX();
                    float y = ev.getY();
                    float fAbs = Math.abs(x - this.LJFF);
                    float fAbs2 = Math.abs(y - this.LJI);
                    float f = this.LJFF;
                    float f2 = x - f;
                    float f3 = y - this.LJI;
                    if (x < f && 0.5f * fAbs > fAbs2 && fAbs > this.LJ && ((interfaceC2385491IJs = this.LJIIIZ) == null || !interfaceC2385491IJs.LJI(ev, f2, f3, x, y))) {
                        return false;
                    }
                    return true;
                }

                {
                    super(i, drawerLayoutWidth, videoAreaBottom);
                    this.LJIIIZ = multiScreenListener;
                }
            });
        }
        return arrayList;
    }

    @Override // X.AbstractC2385611IKe
    public final boolean LJFF(MotionEvent motionEvent) {
        return PadProfileMultiScreenExperiment.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2385631IKg(InterfaceC2385641IKh drawerLayoutHost) {
        super(drawerLayoutHost);
        Intrinsics.checkNotNullParameter(drawerLayoutHost, "drawerLayoutHost");
    }

    @Override // X.AbstractC2385611IKe
    public final boolean LIZLLL(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (PadProfileMultiScreenExperiment.LIZ()) {
            return super.LIZLLL(ev);
        }
        return false;
    }

    @Override // X.AbstractC2385611IKe
    public final boolean LJI(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int i;
        boolean z3 = false;
        if (PadProfileMultiScreenExperiment.LIZ()) {
            if (motionEvent == null) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i2 = (int) (x - this.LJI);
            float fAbs = Math.abs(x - this.LJ);
            float fAbs2 = Math.abs(y - this.LJFF);
            float f = this.LJ;
            if (x > f && 0.5f * fAbs > fAbs2 && fAbs > this.LIZLLL) {
                z = true;
            } else {
                z = false;
            }
            if (x < f && fAbs * 0.5d > fAbs2 && fAbs > this.LIZLLL) {
                z2 = true;
            } else {
                z2 = false;
                if (this.LJIIIIZZ) {
                }
                this.LJI = x;
                LJ(motionEvent);
            }
            this.LJIIIIZZ = true;
            if (z2) {
                i = 0;
            } else if (z) {
                i = 1;
            } else {
                i = -1;
            }
            this.LIZ.LIZIZ(i);
            this.LIZ.LLLLJI(i2, true);
            this.LIZ.LJIIJ(false);
            z3 = true;
            this.LJI = x;
            LJ(motionEvent);
        }
        return z3;
    }
}
