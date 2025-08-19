package X;

import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.network.model.PlaceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16E8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16E8 {
    public static final LocationResult LIZ(BDLocation bDLocation) {
        String str;
        String str2;
        PlaceInfo[] placeInfoArr;
        PlaceInfo[] placeInfoArr2;
        PlaceInfo placeInfo;
        PlaceInfo placeInfo2;
        PlaceInfo placeInfo3;
        Intrinsics.checkNotNullParameter(bDLocation, "<this>");
        LocationResult locationResult = new LocationResult();
        locationResult.setBdLocation(bDLocation);
        locationResult.setGaode(true);
        locationResult.setLatitude(bDLocation.getLatitude());
        locationResult.setLongitude(bDLocation.getLongitude());
        locationResult.setCountry(bDLocation.getCountry());
        locationResult.setProvince(bDLocation.getAdministrativeArea());
        locationResult.setCity(bDLocation.getCity());
        locationResult.setDistrict(bDLocation.getDistrict());
        locationResult.setAddress(bDLocation.getAddress());
        locationResult.setTime(bDLocation.getLocationMs());
        locationResult.setAccuracy(bDLocation.getAccuracy());
        com.bytedance.bdlocation.network.model.LocationResult locationResult2 = bDLocation.getLocationResult();
        String str3 = null;
        if (locationResult2 != null && (placeInfo3 = locationResult2.city) != null) {
            str = placeInfo3.localID;
        } else {
            str = null;
        }
        locationResult.setCityCode(str);
        com.bytedance.bdlocation.network.model.LocationResult locationResult3 = bDLocation.getLocationResult();
        if (locationResult3 != null && (placeInfo2 = locationResult3.district) != null) {
            str2 = placeInfo2.localID;
        } else {
            str2 = null;
        }
        locationResult.setDistrictCode(str2);
        locationResult.setFromCache(bDLocation.isCache());
        com.bytedance.bdlocation.network.model.LocationResult locationResult4 = bDLocation.getLocationResult();
        boolean zAreEqual = false;
        if (locationResult4 != null && (placeInfoArr = locationResult4.subdivisions) != null && placeInfoArr.length != 0) {
            com.bytedance.bdlocation.network.model.LocationResult locationResult5 = bDLocation.getLocationResult();
            if (locationResult5 != null && (placeInfoArr2 = locationResult5.subdivisions) != null && (placeInfo = placeInfoArr2[0]) != null) {
                str3 = placeInfo.localID;
            }
            locationResult.setProvinceCode(str3);
        }
        locationResult.setLocationServerTime(bDLocation.getTime());
        locationResult.setLogId(bDLocation.getSubmitLogId());
        try {
            String extra = bDLocation.getExtra();
            if (extra != null) {
                zAreEqual = Intrinsics.areEqual(new JSONObject(extra).get("near_the_poi").toString(), ProfileManager.VERSION);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.uti.loc74", "isnea1poi", "java/lang/Exception", ProfileManager.VERSION);
        }
        locationResult.setReachingPoi(zAreEqual);
        locationResult.setLocateType(bDLocation.getLocationType());
        return locationResult;
    }
}
