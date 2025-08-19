package com.amap.api.mapcore2d;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.LocationProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes41.dex */
public final class ga {
    public Context a;
    public LocationManager b;
    public volatile long c;
    public volatile boolean d;
    public boolean e;
    public volatile Inner_3dMap_location f;
    public Object g;
    public boolean h;
    public boolean i;
    public LocationListener j = new LocationListener() { // from class: com.amap.api.mapcore2d.ga.1
        public AsyncContext _async_context;

        public final void com_amap_api_mapcore2d_ga$1_fork_by_transmit_onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            try {
                Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location(location);
                inner_3dMap_location.setProvider("gps");
                inner_3dMap_location.setLocationType(1);
                Bundle extras = location.getExtras();
                inner_3dMap_location.setSatellites(extras != null ? extras.getInt("satellites") : 0);
                inner_3dMap_location.setTime(gv.a(inner_3dMap_location.getTime(), System.currentTimeMillis()));
                ga.this.f = inner_3dMap_location;
                ga.this.c = gy.b();
                ga.this.d = true;
            } catch (Throwable th) {
                gu.a(th, "MAPGPSLocation", "onLocationChanged");
            }
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            Object[] objArr = {location};
            if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                extraInfo.setHashTokenValue(380206049);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100038, "com/amap/api/mapcore2d/ga$1", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_amap_api_mapcore2d_ga$1_fork_by_transmit_onLocationChanged(location);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                if ("gps".equals(str)) {
                    ga.this.d = false;
                }
            } catch (Throwable th) {
                gu.a(th, "MAPGPSLocation", "onProviderDisabled");
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }
    };

    public ga(Context context) {
        if (context == null) {
            return;
        }
        this.a = context;
        e();
        try {
            if (this.g == null && !this.i) {
                this.g = this.h ? GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.maps.CoordinateConverter").getConstructor(Context.class).newInstance(context) : GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.maps2d.CoordinateConverter").getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused) {
        }
        if (this.b == null) {
            this.b = (LocationManager) this.a.getSystemService("location");
        }
    }

    private void e() {
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.maps.CoordinateConverter") != null) {
                this.h = true;
            }
        } catch (Throwable unused) {
        }
    }

    private void f() {
        try {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.a.getMainLooper();
            }
            try {
                this.b.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
            } catch (Throwable unused) {
            }
            LocationProxy.requestLocationUpdates(this.b, "gps", 800L, 0.0f, this.j, looperMyLooper, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_ga_f_android_location_LocationManager_requestLocationUpdates"));
        } catch (SecurityException unused2) {
        } catch (Throwable th) {
            gu.a(th, "MAPGPSLocation", "requestLocationUpdates");
        }
    }

    private void g() {
        this.d = false;
        this.c = 0L;
        this.f = null;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        f();
        this.e = true;
    }

    public final void b() {
        LocationListener locationListener;
        this.e = false;
        g();
        LocationManager locationManager = this.b;
        if (locationManager == null || (locationListener = this.j) == null) {
            return;
        }
        locationManager.removeUpdates(locationListener);
    }

    public final boolean c() {
        if (!this.d) {
            return false;
        }
        if (gy.b() - this.c <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return true;
        }
        this.f = null;
        return false;
    }

    public final Inner_3dMap_location d() {
        double[] dArrA;
        Object objA;
        Object objNewInstance;
        if (this.f == null) {
            return null;
        }
        Inner_3dMap_location inner_3dMap_locationM213clone = this.f.m213clone();
        if (inner_3dMap_locationM213clone != null && inner_3dMap_locationM213clone.getErrorCode() == 0) {
            try {
                if (this.g != null) {
                    if (gu.a(inner_3dMap_locationM213clone.getLatitude(), inner_3dMap_locationM213clone.getLongitude())) {
                        Object[] objArr = {"GPS"};
                        Class[] clsArr = {String.class};
                        if (this.h) {
                            objA = gw.a("com.amap.api.maps.CoordinateConverter$CoordType", "valueOf", objArr, (Class<?>[]) clsArr);
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.maps.model.LatLng");
                            Class<?> cls = Double.TYPE;
                            objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(cls, cls).newInstance(Double.valueOf(inner_3dMap_locationM213clone.getLatitude()), Double.valueOf(inner_3dMap_locationM213clone.getLongitude()));
                        } else {
                            objA = gw.a("com.amap.api.maps2d.CoordinateConverter$CoordType", "valueOf", objArr, (Class<?>[]) clsArr);
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.maps2d.model.LatLng");
                            Class<?> cls2 = Double.TYPE;
                            objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getConstructor(cls2, cls2).newInstance(Double.valueOf(inner_3dMap_locationM213clone.getLatitude()), Double.valueOf(inner_3dMap_locationM213clone.getLongitude()));
                        }
                        gw.a(this.g, "coord", objNewInstance);
                        gw.a(this.g, "from", objA);
                        Object objA2 = gw.a(this.g, "convert", new Object[0]);
                        double dDoubleValue = ((Double) objA2.getClass().getDeclaredField("latitude").get(objA2)).doubleValue();
                        double dDoubleValue2 = ((Double) objA2.getClass().getDeclaredField("longitude").get(objA2)).doubleValue();
                        inner_3dMap_locationM213clone.setLatitude(dDoubleValue);
                        inner_3dMap_locationM213clone.setLongitude(dDoubleValue2);
                        return inner_3dMap_locationM213clone;
                    }
                } else if (this.i && gu.a(inner_3dMap_locationM213clone.getLatitude(), inner_3dMap_locationM213clone.getLongitude()) && (dArrA = fy.a(inner_3dMap_locationM213clone.getLongitude(), inner_3dMap_locationM213clone.getLatitude())) != null) {
                    inner_3dMap_locationM213clone.setLatitude(dArrA[1]);
                    inner_3dMap_locationM213clone.setLongitude(dArrA[0]);
                }
            } catch (Throwable unused) {
            }
        }
        return inner_3dMap_locationM213clone;
    }
}
