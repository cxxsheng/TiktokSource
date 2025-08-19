package X;

import Y.ARunnableS176S0200000_45;
import Y.ARunnableS381S0100000_45;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.callback.LocationUploadCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.entity.CacheConditionEntity;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.model.LocationUploadExtra;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.bdlocation.scan.networklistener.NetworkManager;
import com.bytedance.bdlocation.scan.wifi.WifiUtil;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonArray;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import org.json.JSONException;

/* renamed from: X.19zL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21761219zL implements BDLocationCallback, WifiUtil.WifiInfoJsonCallback {
    public final BDLocationCallback LIZ;
    public final C21762619zZ LIZIZ;
    public final LocationOption LIZJ;
    public Handler LIZLLL;
    public final Handler LJ;
    public volatile boolean LJII;
    public volatile boolean LJIIIIZZ;
    public volatile BDLocation LJIIIZ;
    public volatile JsonArray LJIIJ;
    public final Object LJI = new Object();
    public volatile boolean LJIIJJI = true;
    public volatile boolean LJIIL = true;
    public final long LJFF = SystemClock.elapsedRealtime();

    public final void LIZLLL() throws JSONException {
        long gpsScanInterval;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("location-trace-core LocationCallbackServer decideDownGradeLocationType:");
        sb.append(this.LIZJ.getLocateType());
        Logger.i(StringBuilderCache.release(sb));
        this.LIZJ.setLocateType(0);
        this.LIZJ.setDownGradeLocation(true);
        String strAllowUseLocation = LocationUtil.allowUseLocation(true);
        if (!ProfileManager.VERSION.equals(strAllowUseLocation)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("location-trace-core LocationCallbackServer decideDownGradeLocation error:");
            sb2.append(strAllowUseLocation);
            Logger.i(StringBuilderCache.release(sb2));
            onError(new BDLocationException("Positioning is not allowed", "bdlocation", strAllowUseLocation));
            return;
        }
        if (LocationUtil.isUseByteLocationPolicyV2(this.LIZJ.getUploadSource())) {
            if (this.LIZJ.getSysLocation() == null && this.LIZJ.getGpsLocation() == null) {
                gpsScanInterval = BDLocationConfig.getGpsScanInterval();
            } else {
                gpsScanInterval = 0;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("location-trace-core LocationCallbackServer decideByteLocationDownGradeLocation delayedTime:");
            sb3.append(gpsScanInterval);
            Logger.i(StringBuilderCache.release(sb3));
            TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getLocationWorker());
            QmiHandler.setName2(transmitHandler, "LocationCallBackServer_decideByteLocationDownGradeLocation");
            transmitHandler.postDelayed(new ARunnableS381S0100000_45(this, 6), gpsScanInterval);
            return;
        }
        this.LIZIZ.LIZ();
        Logger.i("location-trace-core LocationCallbackServer decideDownGradeLocation");
        C21761319zM.LJII().LJIIZILJ(this.LIZ, new LocationOption(this.LIZJ));
    }

    @Override // com.bytedance.bdlocation.scan.wifi.WifiUtil.WifiInfoJsonCallback
    public final void onFailed(BDLocationException bDLocationException) {
        synchronized (this.LJI) {
            this.LJII = true;
            if (this.LJIIIIZZ) {
                Logger.i("upLoadLocation from scan Wifi onFailed");
                LJII(this.LJIIIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.bdlocation.BDLocation r6) throws org.json.JSONException {
        /*
            r5 = this;
            X.19zZ r2 = r5.LIZIZ
            monitor-enter(r2)
            r4 = 0
            if (r6 == 0) goto L7
            goto L9
        L7:
            r0 = 0
            goto L16
        L9:
            X.19zZ r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L3d
            com.bytedance.bdlocation.client.LocationOption r1 = r5.LIZJ     // Catch: java.lang.Throwable -> L3d
            r0.LIZJ = r6     // Catch: java.lang.Throwable -> L3d
            boolean r0 = r1.alreadyCallback     // Catch: java.lang.Throwable -> L3d
            if (r0 != 0) goto L7
            r0 = 1
            r1.alreadyCallback = r0     // Catch: java.lang.Throwable -> L3d
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L37
            com.bytedance.bdlocation.client.LocationOption r0 = r5.LIZJ
            int r0 = r0.getAccuracyLevel()
            com.bytedance.bdlocation.BDLocation r3 = com.bytedance.bdlocation.LocationUtil.transformLocationForLevel(r6, r0)
            android.os.Handler r2 = r5.LJ
            Y.ARunnableS381S0100000_45 r1 = new Y.ARunnableS381S0100000_45
            r0 = 7
            r1.<init>(r3, r0)
            r2.post(r1)
            r5.LIZJ(r3, r4, r4)
            java.lang.String r0 = "location-trace-core callback at light location completion time."
            com.bytedance.bdlocation.log.Logger.i(r0)
            return
        L37:
            java.lang.String r0 = "location-trace-core not callback at light location completion time."
            com.bytedance.bdlocation.log.Logger.i(r0)
            return
        L3d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21761219zL.LIZ(com.bytedance.bdlocation.BDLocation):void");
    }

    public final void LJ(BDLocationException bDLocationException) throws JSONException {
        if (bDLocationException != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doMonitorLocationFail: errCode:");
            sb.append(bDLocationException.getCode());
            sb.append("--DetailMessage:");
            sb.append(bDLocationException.getDetailMessage());
            Logger.i(StringBuilderCache.release(sb));
        }
        if (this.LIZJ.isOnceLocation()) {
            LocationMonitor.locationTraceLogErrorReport(this.LIZJ, bDLocationException);
            LocationMonitor.doDesiredLocationFail(SystemClock.elapsedRealtime() - this.LJFF, bDLocationException, this.LIZJ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("locationmonitor location total duration is: ");
            sb2.append(SystemClock.elapsedRealtime() - this.LJFF);
            sb2.append("ms");
            Logger.i(StringBuilderCache.release(sb2));
        }
    }

    public final void LJFF(BDLocation bDLocation) throws JSONException {
        if (this.LIZJ.isOnceLocation()) {
            LocationMonitor.locationTraceLogEnd(this.LIZJ.getLocationTraceLogger(), "total_duration");
            LocationMonitor.locationTraceLogSuccessReport(bDLocation, this.LIZJ);
            LocationMonitor.doDesiredLocationSuccess(SystemClock.elapsedRealtime() - this.LJFF, bDLocation, this.LIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("locationmonitor location total duration is: ");
            sb.append(SystemClock.elapsedRealtime() - this.LJFF);
            sb.append("ms");
            Logger.i(StringBuilderCache.release(sb));
        }
    }

    public final synchronized void LJI(BDLocation bDLocation) {
        if (C21762019zT.LIZ().LIZJ()) {
            return;
        }
        if (bDLocation != null && BDLocationConfig.isUpload() && BDLocationConfig.isPollingUpload()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register UploadScheduleController isCache：");
            sb.append(bDLocation.isCache());
            Logger.i(StringBuilderCache.release(sb));
            NetworkManager.getInstance().registerObserver(BDLocationConfig.getContext());
            long uploadInterval = BDLocationConfig.getUploadInterval();
            if (bDLocation.isCache()) {
                uploadInterval = BDLocationConfig.getUploadInterval() - (System.currentTimeMillis() - bDLocation.getLocationMs());
                if (uploadInterval <= 0) {
                    uploadInterval = 5000;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("register UploadScheduleController interval:");
                sb2.append(uploadInterval);
                sb2.append("--cacheTime:");
                sb2.append(bDLocation.getLocationMs());
                Logger.d(StringBuilderCache.release(sb2));
            }
            C21762019zT.LIZ().LIZLLL(uploadInterval);
        }
    }

    public final void LJII(final BDLocation bDLocation) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LocationOption locationOption = this.LIZJ;
        LocationUploadCallback locationUploadCallback = new LocationUploadCallback() { // from class: X.19zW
            @Override // com.bytedance.bdlocation.callback.LocationUploadCallback
            public final void onError(String str) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocationCallbackServer upload interval:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.i(StringBuilderCache.release(sb));
                this.LIZJ.LIZIZ(bDLocation);
            }

            @Override // com.bytedance.bdlocation.callback.LocationUploadCallback
            public final void onSuccess(LocationResp locationResp, boolean z) throws JSONException {
                BDLocation bDLocationLocationResultToBDLocation;
                BDLocation bDLocation2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocationCallbackServer upload intervalTime:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.i(StringBuilderCache.release(sb));
                LocInfoRspData locInfoRsp = LocationUtil.parseLocInfoRsp(locationResp);
                if (locInfoRsp != null) {
                    if (locInfoRsp.disablePollingUpload == 1) {
                        Logger.i("disablePollingUpload == 1, disable polling upload.");
                        BDLocationConfig.setPollingUpload(false);
                        C21762019zT.LIZ().LJI();
                    }
                    bDLocationLocationResultToBDLocation = LocationUtil.locationResultToBDLocation(bDLocation, locInfoRsp.location);
                    if (bDLocationLocationResultToBDLocation != null) {
                        bDLocationLocationResultToBDLocation.setRecommendWifiResults(z);
                    }
                } else {
                    bDLocationLocationResultToBDLocation = null;
                }
                BDLocation bDLocation3 = bDLocation;
                if (bDLocation3 != null) {
                    bDLocation3.setRecommendWifiResults(z);
                }
                C21761619zP.LIZJ(locInfoRsp);
                C21761219zL c21761219zL = this.LIZJ;
                if (bDLocationLocationResultToBDLocation == null) {
                    bDLocation2 = bDLocation;
                } else {
                    bDLocation2 = bDLocationLocationResultToBDLocation;
                }
                c21761219zL.LIZIZ(bDLocation2);
                C21761619zP.LIZIZ(locInfoRsp, bDLocationLocationResultToBDLocation, this.LIZJ.LIZJ);
            }
        };
        LocationUploadExtra locationUploadExtra = new LocationUploadExtra();
        locationUploadExtra.locationOption = locationOption;
        locationUploadExtra.setUploadInterval(locationOption.getUploadInterval());
        locationUploadExtra.setLocateId(locationOption.getLocateId());
        if (BDLocationConfig.isMockEnable()) {
            locationUploadExtra.setUploadSource("mock");
        } else {
            locationUploadExtra.setUploadSource(locationOption.getUploadSource());
        }
        locationUploadExtra.setTriggerType(locationOption.getTriggerType());
        locationUploadExtra.setLatestAdminVersion(locationOption.isLatestAdminVersion());
        locationUploadExtra.setBpeaCert(locationOption.getBpeaCert());
        locationUploadExtra.setStartLocationTime(locationOption.getStartLocationTime());
        if (locationOption.getLocationExtraBean() != null) {
            locationUploadExtra.setLogIdCache(locationOption.getLocationExtraBean().getLogIdCacheEntity());
            locationUploadExtra.setBleList(locationOption.getLocationExtraBean().getBleInfoList());
        }
        locationUploadExtra.setExtra(locationOption.getExtra());
        locationUploadExtra.setWifiDate(this.LJIIJ);
        locationUploadExtra.setRecommendWifiResults(this.LJIIL);
        locationUploadExtra.setWifiCache(this.LJIIJJI);
        locationUploadExtra.setOnceLocation(locationOption.isOnceLocation());
        locationUploadExtra.setLocationTraceLogger(locationOption.getLocationTraceLogger());
        locationUploadExtra.setLocationExtraDataServer(locationOption.getLocationExtraDataServer());
        LocationUtil.startLocateUpload(bDLocation, locationUploadExtra, locationUploadCallback);
    }

    public final void LIZIZ(BDLocation bDLocation) throws JSONException {
        boolean z;
        synchronized (this.LIZIZ) {
            LocationOption locationOption = this.LIZJ;
            if (locationOption.alreadyCallback && locationOption.isOnceLocation()) {
                z = false;
            } else {
                this.LIZJ.alreadyCallback = true;
                z = true;
            }
        }
        LJI(bDLocation);
        CacheConditionEntity cacheConditionEntity = new CacheConditionEntity();
        if (bDLocation == null) {
            cacheConditionEntity.setConditionCode(1);
            LocationCache.getInstance().executeWithoutLocationCache(System.currentTimeMillis(), cacheConditionEntity, false);
        } else if (bDLocation.getLocationType() == 6) {
            Logger.i("IP location");
            cacheConditionEntity.setConditionCode(2);
            LocationCache.getInstance().executeWithoutLocationCache(bDLocation.getLocationMs(), cacheConditionEntity, !bDLocation.isCache());
        } else if (bDLocation.isMock()) {
            Logger.i("mock location");
            cacheConditionEntity.setConditionCode(3);
            LocationCache.getInstance().executeWithoutLocationCache(bDLocation.getLocationMs(), cacheConditionEntity, !bDLocation.isCache());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CheckNewLocation new location time:");
            sb.append(bDLocation.getLocationMs());
            Logger.i(StringBuilderCache.release(sb));
            BDLocation latestLocation = LocationCache.getInstance().getLocationCache().getLatestLocation();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LocationCallbackServer executeLocationCache isUseNewCacheStrategy: ");
            sb2.append(BDLocationConfig.isUseNewCacheStrategy());
            Logger.i(StringBuilderCache.release(sb2));
            if (BDLocationConfig.isUseCacheCondition()) {
                if (!bDLocation.isCache()) {
                    if (BDLocationConfig.isRestrictedModeOn()) {
                        cacheConditionEntity.setConditionCode(4);
                        LocationCache.getInstance().executeWithoutLocationCache(bDLocation.getLocationMs(), cacheConditionEntity, !bDLocation.isCache());
                    } else if (LocationUtil.isBetterLocation(bDLocation, latestLocation, cacheConditionEntity) || LocationUtil.isGoodLocation(bDLocation, cacheConditionEntity)) {
                        Logger.i("UseCacheCondition checkNewLocation executeLocationCache");
                        LocationCache.getInstance().executeLocationCache(bDLocation, cacheConditionEntity, !bDLocation.isCache(), z);
                    }
                }
            } else if ((LocationUtil.isBetterLocation(bDLocation, latestLocation) || LocationUtil.isGoodLocation(bDLocation)) && !BDLocationConfig.isRestrictedModeOn()) {
                Logger.i("CheckNewLocation executeLocationCache");
                LocationCache.getInstance().executeLocationCache(bDLocation, !bDLocation.isCache(), z);
            }
        }
        BDLocation bDLocationTransformLocationForLevel = LocationUtil.transformLocationForLevel(bDLocation, this.LIZJ.getAccuracyLevel());
        if (z) {
            LIZJ(bDLocationTransformLocationForLevel, true, true);
            Logger.i("location-trace-core callback at full location completion time.");
        } else {
            Logger.i("location-trace-core not callback at full location completion time.");
            Logger.i("location-trace-core LocationCallbackServer callbackLocationInfo LocateTrace.onLocateStop");
            this.LIZIZ.LIZ();
            LJFF(bDLocationTransformLocationForLevel);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    @Override // com.bytedance.bdlocation.callback.BDLocationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onError(com.bytedance.bdlocation.exception.BDLocationException r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21761219zL.onError(com.bytedance.bdlocation.exception.BDLocationException):void");
    }

    @Override // com.bytedance.bdlocation.callback.BDLocationCallback
    public final void onLocationChanged(BDLocation bDLocation) throws JSONException {
        LocInfoRspData locInfoRspData;
        Object[] objArr = {bDLocation};
        if (!(HeliosOptimize.shouldSkip(101330, this, objArr) | HeliosOptimize.shouldSkip(101330, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/BDLocation;)V");
            extraInfo.setHashTokenValue(-2123240705);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(101330, "com/bytedance/bdlocation_impl/service/LocationCallBackServer", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (LocationUtil.isEmpty(bDLocation)) {
            if (this.LIZJ.isOnceLocation() && this.LIZJ.getLocateType() != 0 && !this.LIZJ.isDownGradeLocation()) {
                LIZLLL();
                return;
            } else {
                onError(new BDLocationException("location callback null!", "UNKnown", "26"));
                return;
            }
        }
        boolean zIsCache = bDLocation.isCache();
        if (BDLocationConfig.isFirstLocation()) {
            LocationMonitor.doFirstLocationDuration(SystemClock.elapsedRealtime() - BDLocationConfig.getInitStartTime(), zIsCache);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("locationmonitor first location duration is: ");
            sb.append(SystemClock.elapsedRealtime() - BDLocationConfig.getInitStartTime());
            sb.append("ms");
            Logger.i(StringBuilderCache.release(sb));
            BDLocationConfig.setFirstLocation(false);
        }
        if (bDLocation.isCache()) {
            LIZIZ(bDLocation);
            return;
        }
        LocationUtil.convertLocation(bDLocation);
        if (this.LIZJ.isUpload() && LocationUtil.needUpload(bDLocation)) {
            if (this.LIZJ.isOnceLocation() && BDLocationConfig.isAsyncScanWifi()) {
                synchronized (this.LJI) {
                    if (this.LJII) {
                        Logger.i("upLoadLocation from onLocationChanged");
                        LJII(bDLocation);
                    }
                    this.LJIIIZ = bDLocation;
                    this.LJIIIIZZ = true;
                }
                return;
            }
            LJII(bDLocation);
            return;
        }
        LocInfoRspData locInfoRsp = bDLocation.getLocInfoRsp();
        if (locInfoRsp != null && locInfoRsp.disablePollingUpload == 1) {
            Logger.i("disablePollingUpload == 1, disable polling upload.");
            BDLocationConfig.setPollingUpload(false);
            C21762019zT.LIZ().LJI();
        }
        C21761619zP.LIZJ(locInfoRsp);
        LIZIZ(bDLocation);
        if (locInfoRsp != null) {
            locInfoRspData = new LocInfoRspData(locInfoRsp);
        } else {
            locInfoRspData = null;
        }
        C21761619zP.LIZIZ(locInfoRspData, bDLocation, this.LIZJ);
        bDLocation.setLocInfoRsp(null);
    }

    @Override // com.bytedance.bdlocation.scan.wifi.WifiUtil.WifiInfoJsonCallback
    public final void onWifiInfoJson(JsonArray jsonArray, boolean z, boolean z2) {
        this.LJIIJ = jsonArray;
        this.LJIIJJI = z;
        this.LJIIL = z2;
        synchronized (this.LJI) {
            this.LJII = true;
            if (this.LJIIIIZZ) {
                Logger.i("upLoadLocation from onWifiInfoJson");
                LJII(this.LJIIIZ);
            }
        }
    }

    public final void LIZJ(BDLocation bDLocation, boolean z, boolean z2) throws JSONException {
        ArrayList arrayList;
        if (this.LIZLLL == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LocationCallBackServer_callbackLocationInfoInner_mUIHandler");
            this.LIZLLL = transmitHandler;
        }
        synchronized (this.LIZIZ) {
            if (this.LIZJ.isCallbackThroughLocateTrace) {
                Logger.i("LocationCallbackServer callbackLocationInfoInner callback merge location.");
                C21762619zZ c21762619zZ = this.LIZIZ;
                c21762619zZ.getClass();
                arrayList = new ArrayList(c21762619zZ.LIZLLL);
                ((ArrayList) c21762619zZ.LIZLLL).clear();
            } else {
                arrayList = null;
            }
            if (z) {
                this.LIZIZ.LIZ();
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                BDLocationCallback bDLocationCallback = (BDLocationCallback) arrayList.get(i);
                if (bDLocationCallback != null) {
                    this.LIZLLL.post(new ARunnableS176S0200000_45(bDLocationCallback, bDLocation, 5));
                }
            }
            if (z2) {
                LJFF(bDLocation);
                return;
            }
            return;
        }
        this.LIZLLL.post(new ARunnableS176S0200000_45(this, bDLocation, 6));
        if (z2) {
            LJFF(bDLocation);
        }
    }

    public C21761219zL(BDLocationCallback bDLocationCallback, LocationOption locationOption, C21762619zZ c21762619zZ, TransmitHandler transmitHandler, TransmitHandler transmitHandler2) {
        this.LIZ = bDLocationCallback;
        this.LIZIZ = c21762619zZ;
        this.LIZJ = locationOption;
        this.LIZLLL = transmitHandler;
        if (transmitHandler2 != null) {
            this.LJ = transmitHandler2;
            return;
        }
        TransmitHandler transmitHandler3 = new TransmitHandler(ThreadLooperManager.getLocationWorker());
        QmiHandler.setName2(transmitHandler3, "LocationCallBackServer_<init>_mLocationHandler");
        this.LJ = transmitHandler3;
    }
}
