package com.bytedance.android.ec.core.address;

import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.host.api.location.IECLocateCallback;
import com.bytedance.android.ec.host.api.location.IECSubmitListener;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.callback.LightLocationSubmitNotification;
import com.bytedance.bdlocation.callback.LocationSubmitNotification;
import com.bytedance.bdlocation.client.BDLocationClient;
import com.bytedance.bdlocation.client.BDLocationClientOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.init.BDLocationAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes41.dex */
public final class DefaultLocationHostService implements IHostLocationService {
    public static Object b;
    public static final DefaultLocationHostService a = new DefaultLocationHostService();
    public static final Map<String, Method> c = new LinkedHashMap();
    public static final String[] d = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(1));

    public static BDLocation LIZ() {
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class)) {
            return BDLocationAgent.getLastKnownLocation(null);
        }
        Object[] objArr = {null};
        if (HeliosOptimize.shouldSkip(101327, BDLocationAgent.class, objArr)) {
            return BDLocationAgent.getLastKnownLocation(null);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)Lcom/bytedance/bdlocation/BDLocation;");
        extraInfo.setHashTokenValue(1276763002);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, "com.bytedance.bdlocation.BDLocation", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (BDLocation) resultPreInvoke.getReturnValue();
        }
        BDLocation lastKnownLocation = BDLocationAgent.getLastKnownLocation(null);
        heliosApiHook.postInvoke(101327, "com/bytedance/bdlocation/init/BDLocationAgent", "getLastKnownLocation", BDLocationAgent.class, objArr, lastKnownLocation, extraInfo, true);
        return lastKnownLocation;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void getLocationWithDialog(Context context, ECBaseBridgeMethod.IReturn cb, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cb, "cb");
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void getLocationWithoutDialog(Context context, ECBaseBridgeMethod.IReturn cb, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cb, "cb");
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void initInvokeStatus() {
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final boolean onActivityResult(int i, int i2, Intent intent, boolean z) {
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void release() {
        ((LinkedHashMap) c).clear();
    }

    static {
        Object objCreateFailure;
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdlocation.init.BDLocationAgent");
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.DefaultLocationHostService", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        b = objCreateFailure;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final boolean isLocationEnabled() {
        Object objCreateFailure;
        Object objCreateFailure2;
        Context applicationContext = ((IECHostAppInfo) e.getValue()).getApplicationContext();
        if (applicationContext == null) {
            return false;
        }
        for (String str : d) {
            if (ContextCompat.checkSelfPermission(applicationContext, str) == -1) {
                return false;
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Object obj = null;
            try {
                Object systemService = applicationContext.getSystemService("location");
                if (systemService instanceof LocationManager) {
                    objCreateFailure2 = (LocationManager) systemService;
                } else {
                    objCreateFailure2 = null;
                }
                kotlin.Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.DefaultLocationHostService", "isloc1serena2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!kotlin.Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            LocationManager locationManager = (LocationManager) obj;
            if (locationManager == null || !GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_LocationManagerLancet_isLocationEnabled(locationManager)) {
                return false;
            }
        } else {
            try {
                objCreateFailure = Integer.valueOf(Settings.Secure.getInt(applicationContext.getContentResolver(), "location_mode"));
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.e.co.add.DefaultLocationHostService", "isloc1serena2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            if (kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            if (((Number) objCreateFailure).intValue() == 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void addLightLocationSubmitNotification(IECSubmitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BDLocationAgent.addLightLocationSubmitNotification(new LightLocationSubmitNotification() { // from class: X.1A04
            @Override // com.bytedance.bdlocation.callback.LightLocationSubmitNotification
            public final void onSubmitListener() {
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final ECLocation getLocationFromCache(String tokenCert, String auth) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Object obj = null;
        if (!isLocationEnabled()) {
            return null;
        }
        try {
            BDLocation bDLocationLIZ = LIZ();
            if (bDLocationLIZ != null) {
                objCreateFailure = new ECLocation(bDLocationLIZ.getLatitude(), bDLocationLIZ.getLongitude());
            } else {
                objCreateFailure = null;
            }
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.DefaultLocationHostService", "gloc1fca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (!kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (ECLocation) obj;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void addSubmitNotification(String tokenCert, String auth, final IECSubmitListener listener) {
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BDLocationAgent.addSubmitNotification(null, new LocationSubmitNotification() { // from class: X.1A01
            @Override // com.bytedance.bdlocation.callback.LocationSubmitNotification
            public final void onSubmitListener(BDLocation bDLocation) {
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void tryToLocate(String tokenCert, String auth, final IECLocateCallback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BDLocationClient bDLocationClient = new BDLocationClient(((IECHostAppInfo) e.getValue()).getApplicationContext());
        BDLocationClientOption bDLocationClientOption = new BDLocationClientOption();
        bDLocationClientOption.setCert(true);
        bDLocationClientOption.setBpeaCert(null);
        bDLocationClientOption.setUploadSource("");
        bDLocationClientOption.setLocationTimeOut(30000L);
        bDLocationClientOption.setMaxCacheTime(600000L);
        bDLocationClientOption.setAccuracyLevel(4);
        bDLocationClientOption.setTriggerType(1);
        bDLocationClientOption.setLocationMode(2);
        bDLocationClientOption.setUpload(true);
        bDLocationClient.setClientOption(bDLocationClientOption);
        bDLocationClient.getLocation(new BDLocationCallback() { // from class: X.16EA
            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onError(BDLocationException bDLocationException) {
                if (bDLocationException != null) {
                    callback.onFailure(bDLocationException);
                }
            }

            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onLocationChanged(BDLocation bDLocation) {
                Object[] objArr = {bDLocation};
                if (!(HeliosOptimize.shouldSkip(101330, this, objArr) | HeliosOptimize.shouldSkip(101330, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/BDLocation;)V");
                    extraInfo.setHashTokenValue(1714821763);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(101330, "com/bytedance/android/ec/core/address/DefaultLocationHostService$tryToLocate$1", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                if (bDLocation == null) {
                    callback.onFailure(new Throwable("result is null"));
                } else {
                    callback.onSuccess(new ECLocation(bDLocation.getLatitude(), bDLocation.getLongitude()));
                }
            }
        });
    }
}
