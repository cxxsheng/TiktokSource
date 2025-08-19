package X;

import android.graphics.PointF;

/* renamed from: X.0SVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726590SVi implements InterfaceC726630SVm {
    public final /* synthetic */ C0SWB LIZ;

    public C726590SVi(C0SWB c0swb) {
        this.LIZ = c0swb;
    }

    @Override // X.InterfaceC726630SVm
    public final void LIZJ(C0SVZ c0svz) {
        InterfaceC726630SVm interfaceC726630SVm = this.LIZ.E;
        if (interfaceC726630SVm != null) {
            interfaceC726630SVm.LIZJ(c0svz);
        }
    }

    @Override // X.InterfaceC726630SVm
    public final Float LIZ(float f) {
        InterfaceC726650SVo interfaceC726650SVo = this.LIZ.C;
        if (interfaceC726650SVo != null) {
            return Float.valueOf(interfaceC726650SVo.LIZ(f));
        }
        return Float.valueOf(f);
    }

    @Override // X.InterfaceC726630SVm
    public final PointF LIZIZ(C0SVZ c0svz, float f, float f2) {
        if (this.LIZ.C != null && c0svz != null) {
            PointF[] pointFArrLIZ = c0svz.LIZ(r1.z);
            for (PointF pointF : pointFArrLIZ) {
                pointF.x += f;
                pointF.y += f2;
            }
            return this.LIZ.C.LIZLLL(pointFArrLIZ, f, f2);
        }
        return new PointF(0.0f, 0.0f);
    }

    @Override // X.InterfaceC726630SVm
    public final int LIZLLL(C0SVZ c0svz, boolean z, boolean z2) {
        C0SWB c0swb = this.LIZ;
        InterfaceC726650SVo interfaceC726650SVo = c0swb.C;
        if (interfaceC726650SVo == null) {
            return -1;
        }
        if (z) {
            interfaceC726650SVo.LIZIZ();
        } else if (c0svz != null && !c0swb.LJ() && !this.LIZ.LIZLLL()) {
            return this.LIZ.C.LIZJ(c0svz.LIZ(r0.z), z2);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0263  */
    @Override // X.InterfaceC726630SVm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C0SVZ r22, int r23, int r24, boolean r25, X.C726600SVj r26) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C726590SVi.LJ(X.0SVZ, int, int, boolean, X.0SVj):void");
    }
}
