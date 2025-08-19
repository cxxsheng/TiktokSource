package X;

import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;

/* renamed from: X.0c05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999220c05 implements InterfaceC999290c0C {
    public final /* synthetic */ AbstractC999230c06 a;

    @Override // X.InterfaceC999290c0C
    public final void LIZIZ() {
        boolean z;
        int i = NFNearbyDiamondPoiStatusHelper.LJ;
        NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.a.a);
        if (nFNearbyDiamondPoiStatusHelperLIZ != null && nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AbstractC999230c06 abstractC999230c06 = this.a;
            abstractC999230c06.getClass();
            NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ2 = C998670bzC.LIZ(abstractC999230c06.a);
            abstractC999230c06.LJFF();
            if (nFNearbyDiamondPoiStatusHelperLIZ2 != null) {
                nFNearbyDiamondPoiStatusHelperLIZ2.LIZ = 2;
                nFNearbyDiamondPoiStatusHelperLIZ2.LIZIZ = "4";
            }
            abstractC999230c06.LJIIIIZZ();
            return;
        }
        if (C998760bzL.LJ == 1 || C998760bzL.LIZ() != 2) {
            return;
        }
        C998760bzL.LJ(2, "status_error");
    }

    public C999220c05(AbstractC999230c06 abstractC999230c06) {
        this.a = abstractC999230c06;
    }
}
