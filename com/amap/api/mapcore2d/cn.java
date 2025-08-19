package com.amap.api.mapcore2d;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocationClient;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;

/* loaded from: classes41.dex */
public class cn {
    public Context a;
    public Inner_3dMap_locationManagerBase b;
    public Object c;
    public boolean d;
    public gb e;
    public da f;

    public cn(Context context) {
        try {
            this.f = gk.a();
        } catch (Throwable unused) {
        }
        this.e = new gb();
        a(context);
    }

    private void a(Context context) {
        ServiceInfo serviceInfo;
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.a = context.getApplicationContext();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.location.AMapLocationClient");
                try {
                    serviceInfo = this.a.getPackageManager().getServiceInfo(new ComponentName(this.a, "com.amap.api.location.APSService"), 128);
                } catch (Throwable unused) {
                    serviceInfo = null;
                }
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && serviceInfo != null) {
                    this.d = true;
                }
            } catch (Throwable unused2) {
                this.d = false;
            }
            if (this.d) {
                this.c = new AMapLocationClient(this.a);
            } else {
                this.b = b(this.a);
            }
        } catch (Throwable th) {
            gu.a(th, "AMapLocationClient", "AMapLocationClient 1");
        }
    }

    private Inner_3dMap_locationManagerBase b(Context context) {
        try {
            Inner_3dMap_locationManagerBase inner_3dMap_locationManagerBase = (Inner_3dMap_locationManagerBase) ef.a(context, this.f, db.c("YY29tLmFtYXAuYXBpLndyYXBwZXIuSW5uZXJfM2RNYXBfbG9jYXRpb25NYW5hZ2VyV3JhcHBlcg=="), gd.class, new Class[]{Context.class}, new Object[]{context});
            return inner_3dMap_locationManagerBase == null ? new gd(context) : inner_3dMap_locationManagerBase;
        } catch (Throwable unused) {
            return new gd(context);
        }
    }

    public static void com_amap_api_mapcore2d_cn_907278558_com_amap_api_location_AMapLocationClient_startLocation(AMapLocationClient aMapLocationClient) {
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient)) {
            aMapLocationClient.startLocation();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient, objArr)) {
            aMapLocationClient.startLocation();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(907278558);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    public void a() {
        try {
            if (this.d) {
                com_amap_api_mapcore2d_cn_907278558_com_amap_api_location_AMapLocationClient_startLocation((AMapLocationClient) this.c);
            } else {
                this.b.startLocation();
            }
        } catch (Throwable th) {
            gu.a(th, "AMapLocationClient", "startLocation");
        }
    }

    public void a(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            if (inner_3dMap_locationListener == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            }
            if (this.d) {
                this.e.a(this.c, inner_3dMap_locationListener);
            } else {
                this.b.setLocationListener(inner_3dMap_locationListener);
            }
        } catch (Throwable th) {
            gu.a(th, "AMapLocationClient", "setLocationListener");
        }
    }

    public void a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        try {
            if (inner_3dMap_locationOption == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            }
            if (this.d) {
                gb.a(this.c, inner_3dMap_locationOption);
            } else {
                this.b.setLocationOption(inner_3dMap_locationOption);
            }
        } catch (Throwable th) {
            gu.a(th, "AMapLocationClient", "setLocationOption");
        }
    }

    public void b() {
        try {
            if (this.d) {
                ((AMapLocationClient) this.c).stopLocation();
            } else {
                this.b.stopLocation();
            }
        } catch (Throwable th) {
            gu.a(th, "AMapLocationClient", "stopLocation");
        }
    }

    public void c() {
        try {
            if (this.d) {
                ((AMapLocationClient) this.c).onDestroy();
            } else {
                this.b.destroy();
            }
            if (this.e != null) {
                this.e = null;
            }
        } catch (Throwable th) {
            gu.a(th, "AMapLocationClient", "onDestroy");
        }
    }
}
