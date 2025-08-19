package X;

import android.app.Application;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.services.core.PoiItem;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationInitializer;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A0N, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A0N implements BdpLocator {
    public final Application LIZ;

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator
    public final void stopLocation() {
        SimpleLocationHelper.Companion.getINSTANCE().stopContiLocation();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator
    public final BdpLocation getLocationCache() {
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-miniapp_get_location_cache"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get cache location: ");
        sb.append(locationFromCache);
        BdpLogger.i("BdpLocatorAwemeImpl", StringBuilderCache.release(sb));
        if (locationFromCache != null) {
            return LIZ(locationFromCache);
        }
        return null;
    }

    public C1A0N(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.LIZ = application;
        AMapLocationClient.updatePrivacyAgree(application, true);
        AMapLocationClient.updatePrivacyShow(application, true, true);
        if (!ToolUtils.isMainProcess(application)) {
            LocationInitializer.LIZIZ().LIZ(application, true).appBackGroundSwitch(false);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator
    public final void onAppBackgroundSwitch(boolean z) {
        BdpLogger.i("BdpLocatorAwemeImpl", "onAppBackgroundSwitch");
        if (!ToolUtils.isMainProcess(this.LIZ)) {
            LocationInitializer.LIZIZ().LIZ(this.LIZ, false).appBackGroundSwitch(z);
        }
    }

    public static BdpLocation LIZ(LocationResult locationResult) {
        String str;
        String str2;
        BdpLocation bdpLocation = new BdpLocation("location");
        bdpLocation.setLatitude(locationResult.getLatitude());
        bdpLocation.setLongitude(locationResult.getLongitude());
        bdpLocation.setCountry(locationResult.getCountry());
        if (TextUtils.equals(locationResult.getCountry(), "中国")) {
            str = "CN";
        } else {
            str = "UNKNOWN";
        }
        bdpLocation.setCountryCode(str);
        bdpLocation.setProvince(locationResult.getProvince());
        bdpLocation.setProvinceCode(locationResult.getProvinceCode());
        bdpLocation.setCity(locationResult.getCity());
        bdpLocation.setCityCode(locationResult.getCityCode());
        bdpLocation.setDistrict(locationResult.getDistrict());
        bdpLocation.setDistrictCode(locationResult.getDistrictCode());
        bdpLocation.setAddress(locationResult.getAddress());
        bdpLocation.setTime(locationResult.getTime());
        bdpLocation.setAccuracy(locationResult.getAccuracy());
        if (locationResult.isFromCache()) {
            str2 = "cache";
        } else {
            str2 = "bdlocation";
        }
        bdpLocation.setFrom(str2);
        return bdpLocation;
    }

    public static String LIZIZ(PoiItem poiItem) {
        String provinceName = poiItem.getProvinceName();
        if (!Intrinsics.areEqual(poiItem.getProvinceName(), poiItem.getCityName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(provinceName);
            sb.append(poiItem.getCityName());
            provinceName = StringBuilderCache.release(sb);
        }
        if (!Intrinsics.areEqual(poiItem.getCityName(), poiItem.getAdName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(provinceName);
            sb2.append(poiItem.getAdName());
            provinceName = StringBuilderCache.release(sb2);
        }
        if (poiItem.getSnippet() != null && !Intrinsics.areEqual(poiItem.getSnippet(), poiItem.getAdName())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(provinceName);
            sb3.append(poiItem.getSnippet());
            provinceName = StringBuilderCache.release(sb3);
        }
        Intrinsics.checkNotNull(provinceName);
        return provinceName;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator
    public final void getLocation(BdpLocator.LocateConfig locateConfig, final BdpLocator.ILocationListener iLocationListener) {
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-miniapp_try_to_locate"), new LocationCallback() { // from class: X.12Z2
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                BdpLocator.ILocationListener iLocationListener2 = iLocationListener;
                if (iLocationListener2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(locationException.getDetailMessage());
                    sb.append(",code: ");
                    sb.append(locationException.getCode());
                    iLocationListener2.onError(new Exception(StringBuilderCache.release(sb)));
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                if (locationResult != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get location success: ");
                    sb.append(locationResult);
                    BdpLogger.i("BdpLocatorAwemeImpl", StringBuilderCache.release(sb));
                    BdpLocator.ILocationListener iLocationListener2 = iLocationListener;
                    if (iLocationListener2 != null) {
                        this.getClass();
                        iLocationListener2.onLocationChanged(C1A0N.LIZ(locationResult));
                        return;
                    }
                    return;
                }
                BdpLogger.e("BdpLocatorAwemeImpl", "get location error, location is null");
                BdpLocator.ILocationListener iLocationListener3 = iLocationListener;
                if (iLocationListener3 == null) {
                    return;
                }
                iLocationListener3.onError(new Exception("locate failed"));
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator
    public final void startLocation(BdpLocator.LocateConfig locateConfig, final BdpLocator.ILocationListener iLocationListener) {
        SimpleLocationHelper.Companion.getINSTANCE().contiLocation(new LocationCallback() { // from class: X.12Z3
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                BdpLocator.ILocationListener iLocationListener2 = iLocationListener;
                if (iLocationListener2 != null) {
                    String detailMessage = locationException.getDetailMessage();
                    if (detailMessage == null) {
                        detailMessage = "unknown error";
                    }
                    iLocationListener2.onError(new Exception(detailMessage));
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                if (locationResult != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get location success: ");
                    sb.append(locationResult);
                    BdpLogger.i("BdpLocatorAwemeImpl", StringBuilderCache.release(sb));
                    BdpLocator.ILocationListener iLocationListener2 = iLocationListener;
                    if (iLocationListener2 != null) {
                        this.getClass();
                        iLocationListener2.onLocationChanged(C1A0N.LIZ(locationResult));
                        return;
                    }
                    return;
                }
                BdpLogger.e("BdpLocatorAwemeImpl", "get location error, location is null");
            }
        }, TokenCert.Companion.with("bpea-miniapp_continue_loacte"));
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator
    public final BdpLocator.ISearchTask searchPoiListByLatLng(BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchPoiListByLatLng currentLocation:");
        sb.append(bdpLatLng);
        sb.append(" pageSize:");
        sb.append(i);
        sb.append(" page:");
        sb.append(i2);
        sb.append(" searchRadiusInMeters");
        sb.append(i3);
        BdpLogger.i("BdpLocatorAwemeImpl", StringBuilderCache.release(sb));
        if (bdpLatLng != null) {
            return new C2176561A0d(this, bdpLatLng, i, i2, i3, callback);
        }
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator
    public final BdpLocator.ISearchTask searchPoiListByKeyword(BdpLatLng bdpLatLng, String keyword, String str, int i, int i2, BdpLocator.PoiResultCallback callback) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new C2176551A0c(this, bdpLatLng, keyword, str, i, i2, callback);
    }
}
