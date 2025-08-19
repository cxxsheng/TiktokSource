package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.location.CoordinateConverter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Locale;

/* renamed from: X.160M, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160M {
    public static boolean LIZIZ(PoiStruct poiStruct) {
        if (poiStruct != null && LIZJ(poiStruct.getCityCode())) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(C1006140cBF.LIZJ());
    }

    public static boolean LIZLLL(LocationResult locationResult, PoiStruct poiStruct) {
        if (!LIZ(locationResult, poiStruct) || poiStruct.getAddress() == null) {
            return false;
        }
        String district = locationResult.getDistrict();
        String district2 = poiStruct.getAddress().getDistrict();
        if (TextUtils.isEmpty(district) || TextUtils.isEmpty(district2)) {
            return false;
        }
        String lowerCase = district.toLowerCase(Locale.getDefault());
        String lowerCase2 = district2.toLowerCase(Locale.getDefault());
        if (lowerCase.length() > lowerCase2.length()) {
            return lowerCase.contains(lowerCase2);
        }
        return lowerCase2.contains(lowerCase);
    }

    public static boolean LIZ(LocationResult locationResult, PoiStruct poiStruct) {
        String city;
        if (poiStruct == null || locationResult == null || !locationResult.isValid()) {
            return false;
        }
        Address address = poiStruct.getAddress();
        String poiLatitude = poiStruct.getPoiLatitude();
        String poiLongitude = poiStruct.getPoiLongitude();
        if (address == null) {
            city = "";
        } else {
            city = address.getCity();
        }
        if (!SimpleLocationHelper.isLocationPermissionsGranted() || !locationResult.isValid()) {
            return false;
        }
        if (!TextUtils.isEmpty(locationResult.getCity()) && !TextUtils.isEmpty(city)) {
            String city2 = locationResult.getCity();
            if (TextUtils.isEmpty(city2) || TextUtils.isEmpty(city)) {
                return false;
            }
            String lowerCase = city2.toLowerCase(Locale.getDefault());
            String lowerCase2 = city.toLowerCase(Locale.getDefault());
            if (lowerCase.length() > lowerCase2.length()) {
                return lowerCase.contains(lowerCase2);
            }
            return lowerCase2.contains(lowerCase);
        }
        if (TextUtils.isEmpty(poiLatitude) || TextUtils.isEmpty(poiLongitude)) {
            return false;
        }
        try {
            double d = Double.parseDouble(poiLatitude);
            double d2 = Double.parseDouble(poiLongitude);
            CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
            C1489510oks c1489510oks = new C1489510oks();
            c1489510oks.LIZ = d;
            c1489510oks.LIZIZ = d2;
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
            if (poiCoordinateLIZ.LIZIZ(c1489510oks2.LIZ()) >= 50.0d) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.sam5", "issamci", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
