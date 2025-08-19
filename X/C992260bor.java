package X;

import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992260bor implements InterfaceC993180bqL {
    public final NearbySkylightDiamondPresenterV2 LIZ;
    public final NearbyPageType LIZIZ;
    public final NFNearbyDiamondPoiStatusHelper LIZJ;

    @Override // X.InterfaceC993180bqL
    public final JSONObject LIZIZ(C993090bqC element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.LIZ.LJIIIZ(element.LJI());
    }

    public C992260bor(NearbySkylightDiamondPresenterV2 presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.LIZ = presenter;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        this.LIZIZ = nearbyPageType;
        int i = NFNearbyDiamondPoiStatusHelper.LJ;
        this.LIZJ = C998670bzC.LIZ(nearbyPageType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018f  */
    @Override // X.InterfaceC993180bqL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C993090bqC r20, final X.C996690bw0 r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C992260bor.LIZ(X.0bqC, X.0bw0):void");
    }
}
