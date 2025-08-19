package X;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import com.bytedance.api.location.ByteLocationClientOption;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.19zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21760519zE {
    public ByteLocationClientOption LIZ;
    public final C21760619zF LIZIZ;

    /* JADX WARN: Type inference failed for: r1v31, types: [X.19zB] */
    public final void LIZIZ() {
        boolean z;
        String strRelease;
        int i;
        Logger.i("ByteLocationClient: startLocation() is executed.");
        final C21760619zF c21760619zF = this.LIZIZ;
        ByteLocationClientOption byteLocationClientOption = this.LIZ;
        if (!PermissionManager.hasLocationPermissions(c21760619zF.LIZ)) {
            Logger.i("ByteLocationManagerImpl: startLocation() but has no location permission!");
            c21760619zF.LIZIZ.LIZLLL(new BDLocationException("No Location Permission", "ByteLocation", "30"));
            return;
        }
        Context context = c21760619zF.LIZ;
        ByteLocationClientOption.LocationMode locationMode = byteLocationClientOption.LJ;
        if (LocationUtil.isEnableLocationService(context) || ((i = C21760119zA.LIZ[locationMode.ordinal()]) == 1 ? Build.VERSION.SDK_INT < 26 : i != 2 && i != 3)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Logger.i("ByteLocationManagerImpl: startLocation() but need GPS location service!");
            c21760619zF.LIZIZ.LIZLLL(new BDLocationException("定位服务没有开启，请在设置中打开定位服务开关", "ByteLocation", "86"));
            return;
        }
        c21760619zF.LJ = byteLocationClientOption;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationManagerImpl: startLocation() and locationMode:");
        sb.append(byteLocationClientOption.LJ);
        sb.append("geocodeMode:");
        int i2 = byteLocationClientOption.LIZLLL;
        if (i2 != 0) {
            if (i2 != 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(byteLocationClientOption.LIZLLL);
                sb2.append("");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "default_accuracy";
            }
        } else {
            strRelease = "no";
        }
        sb.append(strRelease);
        sb.append("intervalMs:");
        sb.append(byteLocationClientOption.LIZ);
        Logger.i(StringBuilderCache.release(sb));
        int i3 = C21760119zA.LIZ[byteLocationClientOption.LJ.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                byteLocationClientOption.LIZJ = 1;
                C21760619zF.LIZ(byteLocationClientOption, new C21760919zI(c21760619zF, byteLocationClientOption));
                return;
            }
            if (!PermissionManager.hasAnyPermission(c21760619zF.LIZ, "android.permission.ACCESS_FINE_LOCATION")) {
                Logger.i("ByteLocationManagerImpl: startLocationInternalForDeviceSensors() but has no location permission!");
                c21760619zF.LIZIZ.LIZLLL(new BDLocationException("No Location Permission", "ByteLocation", "30"));
                return;
            }
            if (!LocationUtil.isGpsProviderEnabled(c21760619zF.LIZ)) {
                Logger.i("ByteLocationManagerImpl: startLocationInternalForDeviceSensors() but need GPS location service!");
                c21760619zF.LIZIZ.LIZLLL(new BDLocationException("定位服务没有开启，请在设置中打开定位服务开关", "ByteLocation", "86"));
                return;
            }
            byteLocationClientOption.LIZJ = 2;
            c21760619zF.LIZJ = (LocationManager) c21760619zF.LIZ.getSystemService("location");
            if (Build.VERSION.SDK_INT >= 24) {
                c21760619zF.LJII = new C21759919z8(c21760619zF, byteLocationClientOption.LJIIJJI);
                BDLocationExtrasService.getBPEAManager().registerGnssStatusCallback(c21760619zF.LIZJ, c21760619zF.LJII, byteLocationClientOption.LJIILIIL);
            } else {
                c21760619zF.LJI = new C21759819z7(c21760619zF, byteLocationClientOption.LJIIJJI);
                BDLocationExtrasService.getBPEAManager().addGpsStatusListener(c21760619zF.LIZJ, c21760619zF.LJI, byteLocationClientOption.LJIILIIL);
            }
            c21760619zF.LJFF = new AbstractC21760019z9() { // from class: X.19zB
                public AsyncContext _async_context;

                @Override // android.location.LocationListener
                public final void onLocationChanged(Location location) {
                    Object[] objArr = {location};
                    if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                        extraInfo.setHashTokenValue(259314696);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(100038, "com/bytedance/api/location/service/ByteLocationManagerImpl$DeviceSensorsLocationListener", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(location);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Location location) {
                    C21759919z8 c21759919z8;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ByteLocationManagerImpl: DeviceSensorsLocationListener onLocationChanged() and the location is ");
                    sb3.append(location);
                    Logger.i(StringBuilderCache.release(sb3));
                    C21759819z7 c21759819z7 = c21760619zF.LJI;
                    if (c21759819z7 != null && c21759819z7.LIZ != null) {
                        Logger.i("ByteLocationManagerImpl: LocationGpsStatusListener stopCountDownTimer() is executed.");
                        c21759819z7.LIZ.cancel();
                    }
                    if (Build.VERSION.SDK_INT >= 24 && (c21759919z8 = c21760619zF.LJII) != null && c21759919z8.LIZ != null) {
                        Logger.i("ByteLocationManagerImpl: LocationGpsStatusListener stopCountDownTimer() is executed.");
                        c21759919z8.LIZ.cancel();
                    }
                    if (location != null) {
                        c21760619zF.getClass();
                        BDLocation bDLocationLJ = C21760619zF.LJ(location);
                        c21760619zF.LIZIZ.LIZJ(bDLocationLJ);
                        bDLocationLJ.setRecommendWifiResults(true);
                        return;
                    }
                    c21760619zF.getClass();
                    c21760619zF.LIZIZ.LIZLLL(new BDLocationException("byte device location is null", "ByteLocation", "26"));
                }
            };
            if (!PermissionManager.hasAnyPermission(c21760619zF.LIZ, "android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            Logger.i("ByteLocationManagerImpl: startLocationInternalForDeviceSensors() is executed.");
            try {
                if (byteLocationClientOption.LJIIJJI) {
                    BDLocationExtrasService.getBPEAManager().requestSingleUpdate(c21760619zF.LIZJ, "gps", c21760619zF.LJFF, null, byteLocationClientOption.LJIILIIL);
                    return;
                } else {
                    BDLocationExtrasService.getBPEAManager().requestLocationUpdates(c21760619zF.LIZJ, "gps", Math.max(byteLocationClientOption.LIZ, 1000L), 0.0f, c21760619zF.LJFF, null, byteLocationClientOption.LJIILIIL);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.api.loc2.se.ByteLocationManagerImpl", "startLocationInternalForDeviceSensors", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ByteLocationManagerImpl startLocationInternalForDeviceSensors requestUpdate exception");
                sb3.append(e.toString());
                sb3.append(byteLocationClientOption.LJIIJJI);
                Logger.i(StringBuilderCache.release(sb3));
                return;
            }
        }
        Logger.i("ByteLocationManagerImpl: startLocationInternalForBatterySaving() is executed.");
        byteLocationClientOption.LIZJ = 1;
        C21760619zF.LIZ(byteLocationClientOption, new C21760819zH(c21760619zF, byteLocationClientOption, C21760619zF.LJ(null)));
    }

    public C21760519zE(Context context) {
        this.LIZIZ = new C21760619zF(context);
    }

    public final void LIZ(InterfaceC21761119zK interfaceC21761119zK) {
        C21761019zJ c21761019zJ = this.LIZIZ.LIZIZ;
        if (!((CopyOnWriteArrayList) c21761019zJ.LIZIZ).contains(interfaceC21761119zK)) {
            ((CopyOnWriteArrayList) c21761019zJ.LIZIZ).add(interfaceC21761119zK);
        }
    }
}
