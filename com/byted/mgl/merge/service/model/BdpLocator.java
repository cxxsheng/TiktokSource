package com.byted.mgl.merge.service.model;

import java.util.List;

/* loaded from: classes30.dex */
public interface BdpLocator {

    public interface ILocationListener {
        void onLocationChanged(BdpLocation bdpLocation);
    }

    public interface ISearchTask {
        void cancel();
    }

    public static class LocateConfig {
        public boolean isUseGps;
        public long timeout;
    }

    public interface PoiResultCallback {
        void onFailed();

        void onSucceed(List<BdpPoiInfo> list);
    }

    BdpLocation getLastKnwonLocation();

    ISearchTask searchPoiListByKeyword(BdpLatLng bdpLatLng, String str, String str2, int i, int i2, PoiResultCallback poiResultCallback);

    ISearchTask searchPoiListByLatLng(BdpLatLng bdpLatLng, int i, int i2, int i3, PoiResultCallback poiResultCallback);

    void startLocate(LocateConfig locateConfig, ILocationListener iLocationListener);

    void stopLocate(ILocationListener iLocationListener);
}
