package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.LocationSubmitNotification;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationExtraDataTraceLogger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.service.BDLocationExtraDataServer;
import com.bytedance.bdlocation.settings.LocationSettingUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21761619zP {
    public static void LIZJ(LocInfoRspData locInfoRspData) {
        if (locInfoRspData == null) {
            BDLocationConfig.setGpsScanInterval(BDLocationConfig.getDefaultGpsScanInterval());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResponseExecutor: setNextGpsScanInterval and interval:");
        sb.append(locInfoRspData.nextGPSScanInterval);
        Logger.i(StringBuilderCache.release(sb));
        BDLocationConfig.setGpsScanInterval(locInfoRspData.nextGPSScanInterval);
    }

    public static void LIZLLL(LocInfoRspData locInfoRspData, BDLocation bDLocation) {
        if (locInfoRspData == null) {
            return;
        }
        try {
            if (BDLocationConfig.getSubmitNotification() != null && BDLocationConfig.getSubmitNotification().size() > 0 && bDLocation != null) {
                BDLocation bDLocation2 = new BDLocation(bDLocation);
                bDLocation2.setSubmitLogId(locInfoRspData.submitLogId);
                for (LocationSubmitNotification locationSubmitNotification : BDLocationConfig.getSubmitNotification()) {
                    if (locationSubmitNotification != null) {
                        locationSubmitNotification.onSubmitListener(bDLocation2);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.resp.ResponseExecutor", "submitCallback", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("submitCallback error:", e.toString()));
        }
    }

    public static void LIZ(LocInfoRspData locInfoRspData, LocationOption locationOption) {
        boolean z;
        if (locInfoRspData != null) {
            long j = locInfoRspData.nextBleScanInterval;
            BDLocationConfig.setUploadBleImmediately(locInfoRspData.submitBleNow);
            BDLocationConfig.setDisableUuidList(locInfoRspData.disableUuidList);
            if (j > 0) {
                BDLocationConfig.setScanBleInterval(j);
            } else if (LocationSettingUtil.getLocationConfig() != null) {
                BDLocationConfig.setScanBleInterval(LocationSettingUtil.getLocationConfig().scanBleInterval);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectBleExtraData BLE_SCAN_INTERVAL：");
        sb.append(BDLocationConfig.getScanBleInterval());
        sb.append("SUBMIT_BLE_NOW:");
        sb.append(BDLocationConfig.isUploadBleImmediately());
        Logger.i(StringBuilderCache.release(sb));
        if (locationOption != null) {
            LocationExtraDataTraceLogger locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger();
            if (BDLocationConfig.getScanBleInterval() > 0) {
                z = true;
            } else {
                z = false;
            }
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "has_ble_scan_interval", Boolean.valueOf(z));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "ble_scan_interval", Long.valueOf(BDLocationConfig.getScanBleInterval()));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "submit_ble_now", Boolean.valueOf(BDLocationConfig.isUploadBleImmediately()));
            BDLocationExtraDataServer locationExtraDataServer = locationOption.getLocationExtraDataServer();
            if (locationExtraDataServer != null) {
                locationExtraDataServer.startCollectBluetoothData(locationOption);
            }
        }
    }

    public static void LIZIZ(LocInfoRspData locInfoRspData, BDLocation bDLocation, LocationOption locationOption) {
        if (locInfoRspData != null) {
            try {
                C21762019zT.LJFF = System.currentTimeMillis();
                long uploadInterval = locInfoRspData.nextPollingUploadInterval * 1000;
                if (uploadInterval == 0) {
                    uploadInterval = BDLocationConfig.getUploadInterval();
                }
                C21762019zT c21762019zTLIZ = C21762019zT.LIZ();
                if (c21762019zTLIZ.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BDLocation_UploadScheduleController_pollupload resetPollUploadSchedule:");
                    sb.append(c21762019zTLIZ.LIZIZ());
                    Logger.i(StringBuilderCache.release(sb));
                    c21762019zTLIZ.LJ(uploadInterval, "poll_cert");
                    if (uploadInterval >= 0) {
                        c21762019zTLIZ.LIZLLL = uploadInterval;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl2.resp.ResponseExecutor", "executeResponse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                Logger.e("The exception was occurred when the response data was convert to LocInfoRspData ");
                return;
            }
        }
        LIZLLL(locInfoRspData, bDLocation);
        LIZ(locInfoRspData, locationOption);
        BDLocationConfig.setFirstRequestLocation(false);
    }
}
