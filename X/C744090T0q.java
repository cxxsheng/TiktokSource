package X;

import android.graphics.PointF;
import android.graphics.RectF;

/* renamed from: X.0T0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C744090T0q implements InterfaceC744190T1a {
    public final /* synthetic */ C744010T0i LIZ;

    public C744090T0q(C744010T0i c744010T0i) {
        this.LIZ = c744010T0i;
    }

    public final void LIZ(boolean z, boolean z2, boolean z3) {
        if (z) {
            this.LIZ.getClass();
        }
        C744010T0i c744010T0i = this.LIZ;
        C1FXB c1fxb = c744010T0i.u;
        if (c1fxb == null) {
            return;
        }
        if (z) {
            if (c1fxb instanceof C0RNW) {
                ((C0RNW) c1fxb).LJIIL = c744010T0i.x;
            }
            C742340SxR c742340SxR = new C742340SxR();
            c742340SxR.LIZ = c744010T0i.k.getDeletable();
            C744010T0i c744010T0i2 = this.LIZ;
            C1FXB c1fxb2 = c744010T0i2.u;
            RectF bubbleShowLimitRect = c744010T0i2.getBubbleShowLimitRect();
            C744010T0i c744010T0i3 = this.LIZ;
            PointF pointF = c744010T0i3.v;
            c1fxb2.LJFF(bubbleShowLimitRect, (int) pointF.x, (int) pointF.y, c744010T0i3.d.LIZIZ, c742340SxR);
            return;
        }
        if (z2) {
            c1fxb.LJ(false);
        } else {
            c1fxb.LJ(true);
        }
    }
}
