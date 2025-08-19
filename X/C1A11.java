package X;

import com.ss.android.ugc.aweme.location.model.AVPoiInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A11, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A11 {
    public static final boolean LIZ(AVPoiInfo aVPoiInfo) {
        Intrinsics.checkNotNullParameter(aVPoiInfo, "<this>");
        String country = aVPoiInfo.getCountry();
        if (country != null && country.length() != 0) {
            return false;
        }
        String province = aVPoiInfo.getProvince();
        if (province != null && province.length() != 0) {
            return false;
        }
        String city = aVPoiInfo.getCity();
        if (city != null && city.length() != 0) {
            return false;
        }
        String cityCode = aVPoiInfo.getCityCode();
        if (cityCode != null && cityCode.length() != 0) {
            return false;
        }
        String district = aVPoiInfo.getDistrict();
        if (district != null && district.length() != 0) {
            return false;
        }
        String adCode = aVPoiInfo.getAdCode();
        if (adCode != null && adCode.length() != 0) {
            return false;
        }
        return true;
    }
}
