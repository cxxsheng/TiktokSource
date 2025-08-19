package X;

import Y.ARunnableS14S0110000_17;
import Y.ARunnableS154S0200000_17;
import t.TimonTransmit;

/* renamed from: X.0SWU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SWU implements C0SWY {
    public final /* synthetic */ C0SWH LIZ;

    @Override // X.C0SWY
    public final void LIZIZ(C733480Sj9 c733480Sj9) {
    }

    @Override // X.C0SWY
    public final void LIZJ() {
        this.LIZ.LJIIIIZZ(false, null, true);
    }

    @Override // X.C0SWY
    public final void onError() {
        TimonTransmit.android_view_View_post(this.LIZ.c, new ARunnableS14S0110000_17(this, 0));
    }

    public C0SWU(C0SWH c0swh) {
        this.LIZ = c0swh;
    }

    @Override // X.C0SWY
    public final void LIZ(C0SVY c0svy) {
        TimonTransmit.android_view_View_post(this.LIZ.c, new ARunnableS154S0200000_17(this, c0svy, 1));
    }
}
