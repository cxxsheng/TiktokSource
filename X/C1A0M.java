package X;

import android.content.Context;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.byted.mgl.merge.service.api.location.Locator;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationInitializer;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.1A0M, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A0M implements Locator {
    public final Context LIZ;
    public BdpLocation LIZIZ;
    public BdpLocator.ILocationListener LIZJ;
    public volatile boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public final void stopLocate() {
        SimpleLocationHelper.Companion.getINSTANCE().stopContiLocation();
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public final BdpLocation getLastKnownLocation() {
        String strOptString;
        BdpLocation bdpLocationLIZ = null;
        if (!this.LIZLLL) {
            return null;
        }
        if (this.LIZIZ == null) {
            JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
            if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.location.cache")) == null) {
                strOptString = "";
            }
            LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with(strOptString));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get cache location: ");
            sb.append(locationFromCache);
            BdpLogger.i("BpeaLoationImpl", StringBuilderCache.release(sb));
            if (locationFromCache != null) {
                bdpLocationLIZ = LIZ(locationFromCache);
            }
            this.LIZIZ = bdpLocationLIZ;
        }
        return this.LIZIZ;
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public final void setLocationChangeListener(BdpLocator.ILocationListener iLocationListener) {
        this.LIZJ = iLocationListener;
    }

    public C1A0M(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        if (ProcessUtil.isMiniGameProcess(context)) {
            EventBusWrapper.register(this);
            LocationInitializer.LIZIZ().LIZ(context, false);
        }
    }

    @Subscribe
    public final void onInitEvent(C1A0R event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BdpLogger.i("BpeaLoationImpl", "onInitEvent");
        if (ProcessUtil.isMiniGameProcess(this.LIZ)) {
            this.LIZLLL = true;
            EventBusWrapper.unregister(this);
            LocationInitializer.LIZIZ().LIZ(this.LIZ, false).appBackGroundSwitch(false);
            if (this.LJ) {
                startLocate(this.LJFF);
            }
        }
    }

    public final BdpLocation LIZ(LocationResult locationResult) {
        String str;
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
        bdpLocation.setLocType(3);
        bdpLocation.setStatusCode(0);
        this.LIZIZ = bdpLocation;
        return bdpLocation;
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public final void startLocate(boolean z) {
        String strOptString;
        if (!this.LIZLLL) {
            this.LJ = true;
            this.LJFF = z;
            return;
        }
        LocationInitializer.LIZIZ().LIZ(this.LIZ, false).appBackGroundSwitch(false);
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null || (strOptString = specialConfig.optString("host.privacy.token.location_aweme")) == null) {
            strOptString = "";
        }
        SimpleLocationHelper.Companion.getINSTANCE().contiLocation(new LocationCallback() { // from class: X.1A0L
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                if (locationResult == null) {
                    BdpLogger.i("BpeaLoationImpl", "get location success but latestLocationResult is null");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\"get location success:");
                sb.append(locationResult);
                BdpLogger.i("BpeaLoationImpl", StringBuilderCache.release(sb));
                C1A0M c1a0m = this.a;
                BdpLocator.ILocationListener iLocationListener = c1a0m.LIZJ;
                if (iLocationListener != null) {
                    iLocationListener.onLocationChanged(c1a0m.LIZ(locationResult));
                }
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get location error:");
                sb.append(locationException.getDetailMessage());
                BdpLogger.i("BpeaLoationImpl", StringBuilderCache.release(sb));
                BdpLocator.ILocationListener iLocationListener = this.a.LIZJ;
                if (iLocationListener != null) {
                    BdpLocation bdpLocation = new BdpLocation("default");
                    bdpLocation.setLocType(3);
                    bdpLocation.setStatusCode(1);
                    bdpLocation.setRawImplStatusCode(0);
                    bdpLocation.setErrorCode(locationException.getCode());
                    String detailMessage = locationException.getDetailMessage();
                    if (detailMessage == null) {
                        detailMessage = "unknown error";
                    }
                    bdpLocation.setErrorMsg(detailMessage);
                    iLocationListener.onLocationChanged(bdpLocation);
                }
            }
        }, TokenCert.Companion.with(strOptString));
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public final BdpLocator.ISearchTask searchPoiListByLatLng(Context context, BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (bdpLatLng != null) {
            return new C2176581A0f(this, bdpLatLng, i, i2, i3, callback);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.location.Locator
    public final BdpLocator.ISearchTask searchPoiListByKeyword(Context context, BdpLatLng bdpLatLng, String keyword, String str, int i, int i2, BdpLocator.PoiResultCallback callback) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new C2176571A0e(this, bdpLatLng, keyword, str, i, i2, callback);
    }
}
