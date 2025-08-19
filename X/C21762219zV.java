package X;

import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.monitor.LBSLightLocationTraceLogger;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;

/* renamed from: X.19zV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21762219zV {
    public static BDLocation LIZ(LocationOption locationOption) {
        LocationTraceLogger locationTraceLogger = new LocationTraceLogger();
        locationTraceLogger.begin("total_duration");
        locationTraceLogger.begin("location_rule_check_duration");
        locationOption.setLocationTraceLogger(locationTraceLogger);
        LBSLightLocationTraceLogger lBSLightLocationTraceLogger = new LBSLightLocationTraceLogger();
        lBSLightLocationTraceLogger.begin("total");
        lBSLightLocationTraceLogger.begin("prepare");
        locationOption.setLBSLightLocationTraceLogger(lBSLightLocationTraceLogger);
        return C21761319zM.LJII().LJFF(locationOption);
    }

    public static void LIZIZ(LocationOption locationOption) {
        LocationTraceLogger locationTraceLogger = new LocationTraceLogger();
        locationTraceLogger.begin("total_duration");
        locationTraceLogger.begin("location_rule_check_duration");
        locationOption.setLocationTraceLogger(locationTraceLogger);
        LBSLightLocationTraceLogger lBSLightLocationTraceLogger = new LBSLightLocationTraceLogger();
        lBSLightLocationTraceLogger.begin("total");
        lBSLightLocationTraceLogger.begin("prepare");
        locationOption.setLBSLightLocationTraceLogger(lBSLightLocationTraceLogger);
        C21761319zM.LJII().LJIIZILJ(new BDLocationCallback() { // from class: X.19yK
            public final /* synthetic */ BDLocationCallback LIZ = null;

            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onError(BDLocationException bDLocationException) {
                BDLocationCallback bDLocationCallback = this.LIZ;
                if (bDLocationCallback != null) {
                    bDLocationCallback.onError(bDLocationException);
                }
            }

            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onLocationChanged(BDLocation bDLocation) {
                Object[] objArr = {bDLocation};
                if (!(HeliosOptimize.shouldSkip(101330, this, objArr) | HeliosOptimize.shouldSkip(101330, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/BDLocation;)V");
                    extraInfo.setHashTokenValue(2018150410);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(101330, "com/bytedance/bdlocation_impl/utils/LocationImplUtil$1", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                BDLocationCallback bDLocationCallback = this.LIZ;
                if (bDLocationCallback != null) {
                    bDLocationCallback.onLocationChanged(bDLocation);
                }
            }
        }, locationOption);
    }

    public static void LIZJ(String str, Object obj) {
        LocationOption locationOption = new LocationOption();
        locationOption.setUploadSource(str);
        locationOption.setMaxCacheTime(0L);
        locationOption.setTriggerType(1);
        locationOption.setUpload(true);
        locationOption.setLocationTimeOutMs(0L);
        locationOption.setLocateType(BDLocationConfig.getLocateType());
        locationOption.setBpeaCert(obj);
        locationOption.setBpeaAction("getLocation");
        LIZIZ(locationOption);
    }
}
