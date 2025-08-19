package X;

import com.amap.api.location.CoordinateConverter;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;

/* renamed from: X.0oj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1488430oj8 {
    public static final C1488430oj8 LIZ = new C1488430oj8();

    public static double LIZ(LocationResult locationResult, PoiStruct poiStruct) {
        double dDoubleValue;
        if (locationResult == null || poiStruct == null || poiStruct.poiLatitude == null || poiStruct.poiLongitude == null) {
            return Double.MAX_VALUE;
        }
        CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
        C1489510oks c1489510oks = new C1489510oks();
        Double d = poiStruct.poiLatitude;
        double dDoubleValue2 = 0.0d;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        c1489510oks.LIZ = dDoubleValue;
        Double d2 = poiStruct.poiLongitude;
        if (d2 != null) {
            dDoubleValue2 = d2.doubleValue();
        }
        c1489510oks.LIZIZ = dDoubleValue2;
        PoiCoordinate.CoordinateType coordinateType = PoiCoordinate.CoordinateType.WGS84;
        c1489510oks.LIZJ = coordinateType;
        PoiCoordinate poiCoordinateLIZ = c1489510oks.LIZ();
        C1489510oks c1489510oks2 = new C1489510oks();
        c1489510oks2.LIZ = locationResult.getLatitude();
        c1489510oks2.LIZIZ = locationResult.getLongitude();
        if (locationResult.isGaode()) {
            coordinateType = PoiCoordinate.CoordinateType.GCJ02;
        }
        c1489510oks2.LIZJ = coordinateType;
        return poiCoordinateLIZ.LIZIZ(c1489510oks2.LIZ());
    }
}
