package com.amap.api.mapcore2d;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationListener;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationListener;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;

/* loaded from: classes41.dex */
public final class fz implements AMapLocationListener {
    public Inner_3dMap_locationListener a;

    public final void a(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        this.a = inner_3dMap_locationListener;
    }

    @Override // com.amap.api.location.AMapLocationListener
    public final void onLocationChanged(AMapLocation aMapLocation) {
        Object[] objArr = {aMapLocation};
        if (!(HeliosOptimize.shouldSkip(101329, this, objArr) | HeliosOptimize.shouldSkip(101329, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/amap/api/location/AMapLocation;)V");
            extraInfo.setHashTokenValue(282078694);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(101329, "com/amap/api/mapcore2d/fz", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        try {
            Inner_3dMap_location inner_3dMap_locationA = gb.a(aMapLocation);
            if (gk.a(inner_3dMap_locationA)) {
                gb.a = inner_3dMap_locationA;
            }
            Inner_3dMap_locationListener inner_3dMap_locationListener = this.a;
            if (inner_3dMap_locationListener != null) {
                inner_3dMap_locationListener.onLocationChanged(inner_3dMap_locationA);
            }
        } catch (Throwable th) {
            gu.a(th, "LocationListener", "onLocationChanged");
        }
    }
}
