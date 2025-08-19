package X;

import com.amap.api.location.CoordinateConverter;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.160J, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160J {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final C160F c160f) {
        if (c160f == null || c160f.d != null) {
            return;
        }
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-poi_map_request_permission");
        tokenCertWith.auth("wwac");
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.160K
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                C160F c160f2 = c160f;
                c160f2.d = locationResult;
                c160f2.n.setValue(Boolean.TRUE);
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                LocationCallback.DefaultImpls.onLocationError(this, locationException);
                c160f.d = null;
                EnsureManager.ensureNotReachHere(locationException.getDetailMessage());
                c160f.q.setValue(null);
            }
        });
    }

    public static String LIZJ(Double d) {
        if (d != null && d.doubleValue() >= 0.0d) {
            if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                return String.valueOf((int) (d.doubleValue() * 1000));
            }
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (!Intrinsics.areEqual(d, -1.0d)) {
            return "-2";
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    public static double LIZ(double d, double d2, LocationResult locationResult) {
        if (!C207494161h.LIZIZ(d, d2)) {
            return -2.0d;
        }
        if (locationResult == null) {
            return -1.0d;
        }
        CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
        C1489510oks c1489510oks = new C1489510oks();
        c1489510oks.LIZ = d;
        c1489510oks.LIZIZ = d2;
        c1489510oks.LIZJ = PoiCoordinate.CoordinateType.WGS84;
        PoiCoordinate poiCoordinateLIZ = c1489510oks.LIZ().LIZ();
        C1489510oks c1489510oks2 = new C1489510oks();
        c1489510oks2.LIZ = poiCoordinateLIZ.LIZ;
        c1489510oks2.LIZIZ = poiCoordinateLIZ.LIZIZ;
        PoiCoordinate.CoordinateType coordinateType = PoiCoordinate.CoordinateType.GCJ02;
        c1489510oks2.LIZJ = coordinateType;
        PoiCoordinate poiCoordinateLIZ2 = c1489510oks2.LIZ();
        C1489510oks c1489510oks3 = new C1489510oks();
        c1489510oks3.LIZIZ = locationResult.getLongitude();
        c1489510oks3.LIZ = locationResult.getLatitude();
        c1489510oks3.LIZJ = coordinateType;
        return poiCoordinateLIZ2.LIZIZ(c1489510oks3.LIZ());
    }
}
