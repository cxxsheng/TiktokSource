package X;

import com.amap.api.location.CoordinateConverter;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import java.util.Locale;

/* renamed from: X.160L, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160L {
    public static String[] LIZ(LocationResult locationResult) {
        String str;
        String str2;
        if (locationResult == null) {
            return null;
        }
        if (locationResult.isGaode()) {
            str = String.format(Locale.CHINA, "%.6f", Double.valueOf(locationResult.getLongitude()));
            str2 = String.format(Locale.CHINA, "%.6f", Double.valueOf(locationResult.getLatitude()));
        } else {
            CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
            C1489510oks c1489510oks = new C1489510oks();
            c1489510oks.LIZJ = PoiCoordinate.CoordinateType.WGS84;
            c1489510oks.LIZIZ = locationResult.getLongitude();
            c1489510oks.LIZ = locationResult.getLatitude();
            PoiCoordinate poiCoordinateLIZ = c1489510oks.LIZ().LIZ();
            Locale locale = Locale.US;
            str = String.format(locale, "%.6f", Double.valueOf(poiCoordinateLIZ.LIZIZ));
            str2 = String.format(locale, "%.6f", Double.valueOf(poiCoordinateLIZ.LIZ));
        }
        return new String[]{str2, str};
    }
}
