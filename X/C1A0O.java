package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.bdp.serviceapi.hostimpl.location.BdpHostLocationService;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;

/* renamed from: X.1A0O, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A0O implements BdpHostLocationService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.location.BdpHostLocationService
    public final BdpLocation getLocation() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get location start,location enable=");
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        sb.append(companion.isLocationEnabled());
        BdpLogger.i("BdpHostLocationServiceImpl", StringBuilderCache.release(sb));
        LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache((Cert) TokenCert.with("bpea-miniapp_get_cache_location_from_host"), false);
        if (locationFromCache != null) {
            BdpLocation bdpLocation = new BdpLocation("");
            bdpLocation.setLatitude(locationFromCache.getLatitude());
            bdpLocation.setLongitude(locationFromCache.getLongitude());
            bdpLocation.setCountry(locationFromCache.getCountry());
            if (TextUtils.equals(locationFromCache.getCountry(), "中国")) {
                str = "CN";
            } else {
                str = "UNKNOWN";
            }
            bdpLocation.setCountryCode(str);
            bdpLocation.setProvince(locationFromCache.getProvince());
            bdpLocation.setProvinceCode(locationFromCache.getProvinceCode());
            bdpLocation.setCity(locationFromCache.getCity());
            bdpLocation.setCityCode(locationFromCache.getCityCode());
            bdpLocation.setDistrict(locationFromCache.getDistrict());
            bdpLocation.setDistrictCode(locationFromCache.getDistrictCode());
            bdpLocation.setAddress(locationFromCache.getAddress());
            bdpLocation.setTime(locationFromCache.getTime());
            bdpLocation.setAccuracy(locationFromCache.getAccuracy());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get location end ");
            sb2.append(bdpLocation.toString());
            BdpLogger.i("BdpHostLocationServiceImpl", StringBuilderCache.release(sb2));
            return bdpLocation;
        }
        BdpLogger.i("BdpHostLocationServiceImpl", "get location end null");
        return null;
    }
}
