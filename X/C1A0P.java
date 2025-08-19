package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;

/* renamed from: X.1A0P, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A0P implements Function<LocationResult, AVLocationBundle> {
    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ AVLocationBundle apply(LocationResult locationResult) {
        return LIZ(locationResult);
    }

    public static AVLocationBundle LIZ(LocationResult locationResult) {
        boolean z;
        double[] dArr;
        if (locationResult == null) {
            return null;
        }
        double longitude = locationResult.getLongitude();
        double latitude = locationResult.getLatitude();
        if (longitude >= 72.004d && longitude <= 137.8347d && latitude >= 0.8293d && latitude <= 55.8271d) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            dArr = new double[]{longitude, latitude};
        } else {
            double d = longitude - 105.0d;
            double d2 = latitude - 35.0d;
            double d3 = d * 2.0d;
            double d4 = d * 0.1d;
            double d5 = d4 * d2;
            double dSqrt = (d3 - 100.0d) + (d2 * 3.0d) + (d2 * 0.2d * d2) + d5 + (Math.sqrt(Math.abs(d)) * 0.2d);
            double d6 = 6.0d * d * 3.141592653589793d;
            double d7 = d3 * 3.141592653589793d;
            double d8 = d2 * 3.141592653589793d;
            double dSin = dSqrt + ((((Math.sin(d6) * 20.0d) + (Math.sin(d7) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d8) * 20.0d) + (Math.sin((d2 / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * 3.141592653589793d) * 160.0d) + (Math.sin(d8 / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
            double dSqrt2 = d + 300.0d + (d2 * 2.0d) + (d4 * d) + d5 + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin(d6) * 20.0d) + (Math.sin(d7) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d * 3.141592653589793d) * 20.0d) + (Math.sin((d / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * 3.141592653589793d) * 150.0d) + (Math.sin((d / 30.0d) * 3.141592653589793d) * 300.0d)) * 2.0d) / 3.0d);
            double d9 = (latitude / 180.0d) * 3.141592653589793d;
            double dSin2 = Math.sin(d9);
            double d10 = 1.0d - ((0.006693421622965943d * dSin2) * dSin2);
            double dSqrt3 = Math.sqrt(d10);
            dArr = new double[]{(longitude * 2.0d) - (longitude + ((dSqrt2 * 180.0d) / (((6378245.0d / dSqrt3) * Math.cos(d9)) * 3.141592653589793d))), (latitude * 2.0d) - (latitude + ((dSin * 180.0d) / ((6335552.717000426d / (d10 * dSqrt3)) * 3.141592653589793d)))};
        }
        AVLocationBundle aVLocationBundle = new AVLocationBundle(dArr[1], dArr[0]);
        aVLocationBundle.setCity(locationResult.getCity());
        aVLocationBundle.setAccuracy(locationResult.getAccuracy());
        aVLocationBundle.setAdCode(locationResult.getAdCode());
        aVLocationBundle.setAddress(locationResult.getAddress());
        aVLocationBundle.setCityCode(locationResult.getCityCode());
        aVLocationBundle.setCountry(locationResult.getCountry());
        aVLocationBundle.setDistrict(locationResult.getDistrict());
        aVLocationBundle.setDistrictCode(locationResult.getDistrictCode());
        aVLocationBundle.setGaode(locationResult.isGaode());
        aVLocationBundle.setProvinceCode(locationResult.getProvinceCode());
        aVLocationBundle.setProvince(locationResult.getProvince());
        aVLocationBundle.setTime(locationResult.getTime());
        return aVLocationBundle;
    }
}
