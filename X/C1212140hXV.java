package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212140hXV extends AbstractGestureDetectorOnGestureListenerC1212220hXd {
    public boolean a;
    public boolean b;
    public final /* synthetic */ BasicFruitHandler c;

    @Override // X.AbstractGestureDetectorOnGestureListenerC1212220hXd
    public final void LIZ() {
        if (this.a) {
            C1212170hXY.LIZ(this.c.LIZ()).f = this.b;
        }
    }

    public C1212140hXV(BasicFruitHandler basicFruitHandler) {
        this.c = basicFruitHandler;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        boolean zLJIIL = this.c.LJIIL(e);
        this.a = zLJIIL;
        if (zLJIIL) {
            this.b = C1212170hXY.LIZ(this.c.LIZ()).f;
            C1212170hXY.LIZ(this.c.LIZ()).f = false;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (Math.abs(f2) > Math.abs(f)) {
            this.c.k.closeTipTask();
            if (this.a && Math.abs(f2) > 10.0f) {
                this.c.LJIIJ().LJFF(4, true);
                return false;
            }
            return false;
        }
        return false;
    }
}
