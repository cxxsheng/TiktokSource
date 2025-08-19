package X;

import Y.ARunnableS176S0200000_45;
import android.content.Context;
import android.net.wifi.ScanResult;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.api.IBPEALocal;
import com.bytedance.bdlocation.api.ILocate;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.callback.IDYHostInfoProvider;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.entity.LocateReasonEntity;
import com.bytedance.bdlocation.entity.bpea.BPEACertCheckResult;
import com.bytedance.bdlocation.entity.gis.BdGisResult;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LBSLightLocationTraceLogger;
import com.bytedance.bdlocation.monitor.LocationExtraDataTraceLogger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.ServerApi;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.scan.wifi.LBSLightWifiUtils;
import com.bytedance.bdlocation.scan.wifi.WifiUtil;
import com.bytedance.bdlocation.sensor.SensorInfoManager;
import com.bytedance.bdlocation.service.BDLocationExtraDataServer;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.store.LocationCacheInfo;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19zM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21761319zM {
    public static final Looper LJIIJJI;
    public static final TransmitHandler LJIIL;
    public static volatile C21761319zM LJIILIIL;
    public final LocationCache LIZ;
    public final C21763219zf LIZIZ;
    public final Context LIZJ;
    public final TransmitHandler LIZLLL;
    public final TransmitHandler LJ;
    public ILocate LJFF;
    public final IBPEALocal LJI;
    public final AtomicInteger LJII = new AtomicInteger(1);
    public final C21762619zZ LJIIIIZZ = new C21762619zZ();
    public long LJIIIZ = -1;
    public final ArrayList<BDLocationExtraDataServer> LJIIJ;

    static {
        Looper locationWorker = ThreadLooperManager.getLocationWorker();
        LJIIJJI = locationWorker;
        TransmitHandler transmitHandler = new TransmitHandler(locationWorker);
        QmiHandler.setName2(transmitHandler, "BDLocationService_<clinit>_LOCATION_HANDLER");
        LJIIL = transmitHandler;
        LJIILIIL = null;
    }

    public static C21761319zM LJII() {
        if (LJIILIIL == null) {
            synchronized (C21761319zM.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new C21761319zM(BDLocationConfig.getContext());
                }
            }
        }
        return LJIILIIL;
    }

    public final boolean LIZIZ(Object obj) {
        if (obj != null && this.LJI != null) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(boolean z) throws BDLocationException {
        if (!BDLocationConfig.shouldRequestLocation() && !z) {
            throw new BDLocationException("Positioning non-compliance", "bdlocation", "54");
        }
    }

    public static boolean LJIIL(C21761219zL c21761219zL) {
        if (BDLocationConfig.initIfNeed()) {
            return true;
        }
        Logger.i("Must be called after BDLocation initialization!");
        if (c21761219zL != null) {
            LJIILIIL(c21761219zL, new BDLocationException("Must be called after BDLocation initialization", "bdlocation", "80"));
            return false;
        }
        return false;
    }

    public static BDLocation LJIIJ(int i) {
        Logger.i("getLastKnowLocation start");
        LocationCache locationCache = LJII().LIZ;
        if (locationCache == null) {
            return null;
        }
        BDLocation latestLocation = locationCache.getLocationCache().getLatestLocation();
        if (latestLocation != null) {
            latestLocation.setCache(true);
        }
        BDLocation bDLocationTransformLocationForLevel = LocationUtil.transformLocationForLevel(latestLocation, i);
        Logger.i("getLastKnowLocation end");
        return bDLocationTransformLocationForLevel;
    }

    public final BDLocation LJFF(LocationOption locationOption) throws InterruptedException, BDLocationException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final BDLocation[] bDLocationArr = new BDLocation[1];
        final BDLocationException[] bDLocationExceptionArr = new BDLocationException[1];
        LJIIZILJ(new BDLocationCallback() { // from class: X.16EB
            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onError(BDLocationException bDLocationException) {
                bDLocationExceptionArr[0] = bDLocationException;
                countDownLatch.countDown();
            }

            @Override // com.bytedance.bdlocation.callback.BDLocationCallback
            public final void onLocationChanged(BDLocation bDLocation) {
                Object[] objArr = {bDLocation};
                if (!(HeliosOptimize.shouldSkip(101330, this, objArr) | HeliosOptimize.shouldSkip(101330, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/BDLocation;)V");
                    extraInfo.setHashTokenValue(1210971815);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(101330, "com/bytedance/bdlocation_impl/service/BDLocationService$1", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                bDLocationArr[0] = bDLocation;
                countDownLatch.countDown();
            }
        }, locationOption);
        try {
            countDownLatch.await(locationOption.getLocationTimeOutMs(), TimeUnit.MILLISECONDS);
            BDLocationException bDLocationException = bDLocationExceptionArr[0];
            if (bDLocationException == null) {
                return bDLocationArr[0];
            }
            throw bDLocationException;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.se.bdl6", "exe1loc1", "java/lang/InterruptedException", ProfileManager.VERSION);
            throw new BDLocationException(e, "Android", "0");
        }
    }

    public C21761319zM(Context context) {
        this.LIZJ = context;
        TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getLBSLightLocationWorker());
        QmiHandler.setName2(transmitHandler, "BDLocationService_<init>_mLBSLightLocationHandler");
        this.LIZLLL = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "BDLocationService_<init>_mUIHandler");
        this.LJ = transmitHandler2;
        LocationCache locationCache = LocationCache.getInstance();
        this.LIZ = locationCache;
        locationCache.getLocationCache();
        if (C21763219zf.LIZIZ == null) {
            synchronized (C21761319zM.class) {
                if (C21763219zf.LIZIZ == null) {
                    C21763219zf.LIZIZ = new C21763219zf();
                }
            }
        }
        this.LIZIZ = C21763219zf.LIZIZ;
        this.LJI = BDLocationExtrasService.getBPEAManager();
        C21761519zO.LIZJ();
        ThreadLooperManager.getPollUploadWorker();
        this.LJIIJ = new ArrayList<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLocationService: trigger new BDLocationService instance, context: ");
        sb.append(context);
        Logger.i("passive-init", StringBuilderCache.release(sb));
    }

    public static void LJIILIIL(final C21761219zL c21761219zL, final BDLocationException bDLocationException) {
        if (c21761219zL == null) {
            return;
        }
        AppExecutors.getInstance().mainThread().execute(new Runnable() { // from class: X.19zj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c21761219zL.onError(bDLocationException);
            }
        });
    }

    public static void LJIILJJIL(String str, C21761219zL c21761219zL) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAbleLocation is not allowed, error code is:");
        sb.append(str);
        Logger.i(StringBuilderCache.release(sb));
        LJIILIIL(c21761219zL, new BDLocationException("Positioning is not allowed", "bdlocation", str));
    }

    public static void LJIILL(BDLocation bDLocation, LocationOption locationOption) {
        LocationMonitor.locationTraceLogBegin(locationOption.getLocationTraceLogger(), "location_reset_locate_type_duration");
        boolean zIsChineseRegion = LocationUtil.isChineseRegion(bDLocation);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocateType check region isChineseRegion:");
        sb.append(zIsChineseRegion);
        Logger.i(StringBuilderCache.release(sb));
        locationOption.setChineseRegion(zIsChineseRegion);
        if (!zIsChineseRegion) {
            locationOption.setLocateType(0);
        }
        LocationMonitor.locationTraceLogEnd(locationOption.getLocationTraceLogger(), "location_reset_locate_type_duration");
    }

    public final BDLocation LJIIIZ(Object obj, boolean z) throws BDLocationException {
        int iOptInt;
        JSONObject params;
        Logger.i("getLastKnowLocation start");
        String strAllowUseLocation = LocationUtil.allowUseLocation(z);
        Logger.i("getLastKnowLocation allowLocation");
        if (ProfileManager.VERSION.equals(strAllowUseLocation)) {
            if (LIZIZ(obj)) {
                BPEACertCheckResult bPEACertCheckResultCheckAndTranslateCert = BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "getLastKnowLocation");
                Logger.i("getLastKnowLocation checkAndTranslateCert");
                if (bPEACertCheckResultCheckAndTranslateCert != null && (params = bPEACertCheckResultCheckAndTranslateCert.getParams()) != null) {
                    iOptInt = params.optInt("accuracyLevel", 0);
                } else {
                    iOptInt = -1;
                }
                BDLocation bDLocationLJIIJ = LJIIJ(iOptInt);
                if (bDLocationLJIIJ != null) {
                    bDLocationLJIIJ.setCache(true);
                }
                Logger.i("getLastKnowLocation end");
                return bDLocationLJIIJ;
            }
            return null;
        }
        throw new BDLocationException("Positioning is not allowed", "bdlocation", strAllowUseLocation);
    }

    public final BDLocation LJIIJJI(LocationOption locationOption, LocationCacheInfo locationCacheInfo) {
        if (!locationOption.isOnceLocation()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationCache MaxCacheTime： ");
            sb.append(locationOption.getMaxCacheTime());
            Logger.i(StringBuilderCache.release(sb));
            return null;
        }
        if (locationCacheInfo == null && (locationCacheInfo = this.LIZ.fastGetLocationCacheUnsafe()) == null) {
            Logger.i("LocationCache cacheInfo is null");
            return null;
        }
        BDLocation latestLocation = locationCacheInfo.getLatestLocation();
        if (latestLocation != null && !LocationUtil.isEmpty(latestLocation)) {
            latestLocation.setCache(true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LocationCache: cache is ");
            sb2.append(latestLocation.getAddress());
            Logger.i(StringBuilderCache.release(sb2));
            return latestLocation;
        }
        Logger.i("LocationCache cache is null");
        return null;
    }

    public static LocationOption LJIILLIIL(JSONObject jSONObject, LocationOption locationOption) {
        long uploadInterval;
        if (jSONObject != null) {
            if (locationOption == null) {
                locationOption = new LocationOption();
            }
            locationOption.setUpload(jSONObject.optBoolean("single_is_upload", true));
            long jOptInt = jSONObject.optInt("cache_time", 300000);
            boolean zOptBoolean = jSONObject.optBoolean("use_cache_time", false);
            if (jOptInt > 0 && !zOptBoolean) {
                C21762019zT c21762019zTLIZ = C21762019zT.LIZ();
                if (c21762019zTLIZ.LIZLLL != 0) {
                    uploadInterval = c21762019zTLIZ.LIZLLL;
                } else {
                    uploadInterval = BDLocationConfig.getUploadInterval();
                }
                jOptInt = uploadInterval + 1000;
            }
            locationOption.setMaxCacheTime(jOptInt);
            locationOption.setLocationTimeOutMs(jSONObject.optLong("time_out", 30000L));
            locationOption.setTriggerType(jSONObject.optInt("trigger_type", 1));
            locationOption.setInterval(jSONObject.optInt("location_interval", 1000));
            locationOption.setGeocodeMode(jSONObject.optInt("geocode_mode", 1));
            locationOption.setAccuracyLevel(jSONObject.optInt("accuracy_level", 4));
            locationOption.setLocateType(jSONObject.optInt("locate_type", 3));
        }
        return locationOption;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.Object r23, com.bytedance.bdlocation.client.LocationOption r24) {
        /*
            r22 = this;
            long r7 = java.lang.System.currentTimeMillis()
            r0 = r22
            android.content.Context r1 = r0.LIZJ
            java.lang.String r0 = "location"
            java.lang.Object r5 = r1.getSystemService(r0)
            android.location.LocationManager r5 = (android.location.LocationManager) r5
            com.bytedance.bdlocation.api.IBPEALocal r1 = com.bytedance.bdlocation.service.BDLocationExtrasService.getBPEAManager()
            java.lang.String r0 = "gps"
            r6 = r23
            android.location.Location r10 = r1.getLastKnownLocation(r5, r0, r6)
            java.lang.String r4 = "wgs84"
            if (r10 == 0) goto L7d
            boolean r0 = com.bytedance.bdlocation.LocationUtil.convertLocationToGCJ_O2(r10, r4)
            if (r0 != 0) goto L7d
            java.lang.String r0 = "collectLastKnownLocation: lastGpsLocation convertLocationToGCJ_O2 error"
            com.bytedance.bdlocation.log.Logger.i(r0)
            r21 = 0
        L2d:
            long r19 = java.lang.System.currentTimeMillis()
            long r0 = r10.getTime()
            long r19 = r19 - r0
        L37:
            long r13 = java.lang.System.currentTimeMillis()
            long r13 = r13 - r7
            long r2 = java.lang.System.currentTimeMillis()
            com.bytedance.bdlocation.api.IBPEALocal r1 = com.bytedance.bdlocation.service.BDLocationExtrasService.getBPEAManager()
            java.lang.String r0 = "network"
            android.location.Location r9 = r1.getLastKnownLocation(r5, r0, r6)
            if (r9 == 0) goto L78
            boolean r0 = com.bytedance.bdlocation.LocationUtil.convertLocationToGCJ_O2(r9, r4)
            if (r0 != 0) goto L78
            java.lang.String r0 = "collectLastKnownLocation: lastNetworkLocation convertLocationToGCJ_O2 error"
            com.bytedance.bdlocation.log.Logger.i(r0)
            r21 = 0
        L59:
            long r17 = java.lang.System.currentTimeMillis()
            long r0 = r9.getTime()
            long r17 = r17 - r0
        L63:
            long r11 = java.lang.System.currentTimeMillis()
            long r11 = r11 - r2
            long r15 = java.lang.System.currentTimeMillis()
            long r15 = r15 - r7
            com.bytedance.bdlocation.entity.LastLocationEntity r8 = new com.bytedance.bdlocation.entity.LastLocationEntity
            r8.<init>(r9, r10, r11, r13, r15, r17, r19, r21)
            r0 = r24
            r0.setLastLocationEntity(r8)
            return
        L78:
            if (r9 != 0) goto L59
            r17 = -1
            goto L63
        L7d:
            r21 = 1
            if (r10 != 0) goto L2d
            r19 = -1
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21761319zM.LJ(java.lang.Object, com.bytedance.bdlocation.client.LocationOption):void");
    }

    public final void LJIIZILJ(BDLocationCallback bDLocationCallback, final LocationOption locationOption) {
        LocationOption locationOptionLJIILLIIL;
        LocationOption locationOption2;
        boolean z;
        boolean z2;
        Object[] objArr = {bDLocationCallback, locationOption};
        if (!(HeliosOptimize.shouldSkip(101331, this, objArr) | HeliosOptimize.shouldSkip(101331, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/bdlocation/callback/BDLocationCallback;Lcom/bytedance/bdlocation/client/LocationOption;)V");
            extraInfo.setHashTokenValue(1608799309);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(101331, "com/bytedance/bdlocation_impl/service/BDLocationService", "startLocation", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (locationOption == null) {
            Logger.e("BDLocationService.startLocation failed: mOption == null.");
            return;
        }
        locationOption.startLocationElapsedRealtimeMillis = SystemClock.elapsedRealtime();
        locationOption.startLocationTimestampInMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("location-trace-core set startLocationTimestampInMillis: ");
        sb.append(locationOption.startLocationTimestampInMillis);
        Logger.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("");
        sb2.append(this.LJII.incrementAndGet());
        locationOption.setLocateId(StringBuilderCache.release(sb2));
        if (locationOption.getLBSLightLocationTraceLogger() == null) {
            LBSLightLocationTraceLogger lBSLightLocationTraceLogger = new LBSLightLocationTraceLogger();
            lBSLightLocationTraceLogger.begin("total");
            lBSLightLocationTraceLogger.begin("prepare");
            lBSLightLocationTraceLogger.begin("sub_prepare");
            locationOption.setLBSLightLocationTraceLogger(lBSLightLocationTraceLogger);
        }
        final LBSLightLocationTraceLogger lBSLightLocationTraceLogger2 = locationOption.getLBSLightLocationTraceLogger();
        LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "sub_prepare");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BDLocationService.startLocation is DownGradeLocation:");
        sb3.append(locationOption.isDownGradeLocation());
        Logger.i(StringBuilderCache.release(sb3));
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "wrap_location_option");
        List<ScanResult> wifiScanResultsForLBSLightLocation = null;
        if (locationOption.isDownGradeLocation()) {
            locationOption2 = new LocationOption(locationOption);
        } else {
            LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "check_cert");
            try {
                if (LIZIZ(locationOption.getBpeaCert())) {
                    BPEACertCheckResult bPEACertCheckResultCheckAndTranslateCert = this.LJI.checkAndTranslateCert(locationOption.getBpeaCert(), locationOption.getBpeaAction());
                    if (bPEACertCheckResultCheckAndTranslateCert != null) {
                        locationOptionLJIILLIIL = LJIILLIIL(bPEACertCheckResultCheckAndTranslateCert.getParams(), locationOption);
                    } else {
                        locationOptionLJIILLIIL = locationOption;
                    }
                    String bpeaToken = this.LJI.getBpeaToken(locationOptionLJIILLIIL.getBpeaCert());
                    if (BDLocationConfig.getHotBootLocToken().equals(bpeaToken)) {
                        long hotBootCacheTime = BDLocationConfig.getHotBootCacheTime();
                        if (hotBootCacheTime != -1) {
                            locationOptionLJIILLIIL.setMaxCacheTime(hotBootCacheTime * 1000);
                        }
                    }
                    locationOptionLJIILLIIL.setUploadSource(bpeaToken);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("startLocation checkCert:");
                    sb4.append(bpeaToken);
                    Logger.i(StringBuilderCache.release(sb4));
                } else {
                    LIZLLL(locationOption.isCert());
                    locationOptionLJIILLIIL = locationOption;
                }
            } catch (BDLocationException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl2.se.bdl6", "chcer", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (bDLocationCallback != null) {
                    bDLocationCallback.onError(e);
                }
                locationOptionLJIILLIIL = null;
            }
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "check_cert");
            if (locationOptionLJIILLIIL == null) {
                Logger.i("cert check error");
                return;
            }
            locationOption2 = new LocationOption(locationOptionLJIILLIIL);
        }
        String uploadSource = locationOption2.getUploadSource();
        IDYHostInfoProvider dYHostInfoProvider = BDLocationConfig.getDYHostInfoProvider();
        if (dYHostInfoProvider == null) {
            Context context = BDLocationConfig.getContext();
            if (context != null && "com.ss.android.ugc.aweme".equals(context.getPackageName())) {
                Logger.e("refreshSearchLocationCacheTimeIfNeed returned: unexpected dyHostInfoProvider == null in DY.");
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("refreshSearchLocationCacheTimeIfNeed returned: dyHostInfoProvider == null, context == null: ");
                if (context == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb5.append(z2);
                Logger.i(StringBuilderCache.release(sb5));
            }
        } else if (!dYHostInfoProvider.isPersonalizedRecommendationEnable()) {
            Logger.i("refreshSearchLocationCacheTimeIfNeed returned: personalized recommendation not enabled.");
        } else if (!"bpea-search_requset_net_trytolocate_cache_first".equals(uploadSource)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("needn't refresh location cache time, bpea is ");
            sb6.append(uploadSource);
            Logger.i(StringBuilderCache.release(sb6));
        } else if (!locationOption2.isOnceLocation()) {
            Logger.i("needn't refresh location cache time: continuous location");
        } else {
            long searchLocationCacheTime = BDLocationConfig.getSearchLocationCacheTime();
            if (searchLocationCacheTime > 0) {
                locationOption2.setMaxCacheTime(searchLocationCacheTime);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("refresh search location cache time: ");
                sb7.append(searchLocationCacheTime);
                sb7.append(", bpea: ");
                sb7.append(uploadSource);
                Logger.i(StringBuilderCache.release(sb7));
            } else {
                Logger.i("needn't refresh location cache time: searchLocationMaxCacheTime <= 0");
            }
        }
        long hostSwitchThreadDuration = locationOption2.getHostSwitchThreadDuration();
        if (hostSwitchThreadDuration > 0) {
            LocationMonitor.lbsLightLocationTracePutMetricData(lBSLightLocationTraceLogger2, "host_switch_thread_duration", hostSwitchThreadDuration);
            LocationMonitor.locationTracePutMetricData(locationOption2.getLocationTraceLogger(), "host_switch_thread_duration", hostSwitchThreadDuration);
        }
        LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "wrap_location_option");
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "location_cache");
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "get_suitable_cache");
        final LocationCacheInfo locationCacheInfoFastGetLocationCacheUnsafe = this.LIZ.fastGetLocationCacheUnsafe();
        final BDLocation bDLocationLJIIJJI = LJIIJJI(locationOption2, locationCacheInfoFastGetLocationCacheUnsafe);
        LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "get_suitable_cache");
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "check_cache_validity");
        final LocateReasonEntity locateReasonEntity = new LocateReasonEntity();
        boolean zIsRecommendLocation = locationCacheInfoFastGetLocationCacheUnsafe.isRecommendLocation();
        final boolean zLIZJ = LIZJ(bDLocationLJIIJJI, locationOption2, locateReasonEntity, zIsRecommendLocation);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("BDLocationService.startLocation cacheLocationValidity:");
        sb8.append(zLIZJ);
        Logger.i(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("enableTailLocateOptimize:");
        sb9.append(BDLocationConfig.enableTailLocateOptimize());
        sb9.append(" isRecommendLocation:");
        sb9.append(zIsRecommendLocation);
        Logger.i(StringBuilderCache.release(sb9));
        LocationMonitor.locationTracePutCategoryData(locationOption2.getLocationTraceLogger(), "enable_tail_locate_optimize", Boolean.valueOf(BDLocationConfig.enableTailLocateOptimize()));
        LocationMonitor.locationTracePutCategoryData(locationOption2.getLocationTraceLogger(), "is_recommend_location", Boolean.valueOf(zIsRecommendLocation));
        LocationMonitor.locationTracePutCategoryData(locationOption2.getLocationTraceLogger(), "max_wait_gps_time_millis", Long.valueOf(BDLocationConfig.maxWaitGPSTimeMillis()));
        LocationMonitor.locationTracePutCategoryData(locationOption2.getLocationTraceLogger(), "pre_location_callback", Boolean.valueOf(BDLocationConfig.enablePreLocationCallback()));
        LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "check_cache_validity");
        LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "location_cache");
        final C21761219zL c21761219zL = new C21761219zL(bDLocationCallback, locationOption2, this.LJIIIIZZ, this.LJ, LJIIL);
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "location_merge");
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "location_merge_sync");
        synchronized (this.LJIIIIZZ) {
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "location_merge_sync");
            if (zLIZJ) {
                Logger.i("canMergeLocation: cacheLocationValidity is true, return false.");
            } else if (locationOption2.isDownGradeLocation()) {
                Logger.i("canMergeLocation: isDownGradeLocation is true, return false.");
            } else if (locationOption2.isOnceLocation()) {
                LocationOption locationOption3 = this.LJIIIIZZ.LIZIZ;
                if (locationOption3 != null && locationOption3.isLatestAdminVersion() != locationOption2.isLatestAdminVersion()) {
                    Logger.i("canMergeLocation: diff AdminVersion, return false.");
                    Logger.i("canMergeLocation: not merge, continuous location or not support, return false.");
                } else {
                    C21762619zZ c21762619zZ = this.LJIIIIZZ;
                    if (c21762619zZ.LIZ) {
                        Logger.i("location-trace-core location trace is start");
                        BDLocation bDLocation = this.LJIIIIZZ.LIZJ;
                        if (bDLocation != null) {
                            this.LJ.post(new ARunnableS176S0200000_45(bDLocationCallback, bDLocation, 4));
                            Logger.i("location-trace-core location trace is start and already has light location result, callback immediately.");
                        } else {
                            locationOption2.isCallbackThroughLocateTrace = true;
                            ((ArrayList) this.LJIIIIZZ.LIZLLL).add(bDLocationCallback);
                            Logger.i("location-trace-core location trace is start but not have light location result, merge.");
                        }
                        return;
                    }
                    c21762619zZ.LIZIZ = locationOption2;
                    c21762619zZ.LIZ = true;
                    c21762619zZ.LIZJ = null;
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("location-trace-core LocateTrace.onLocateStart: ");
                    sb10.append(locationOption2.getLocateId());
                    Logger.i(StringBuilderCache.release(sb10));
                    locationOption2.isCallbackThroughLocateTrace = true;
                    ((ArrayList) this.LJIIIIZZ.LIZLLL).add(bDLocationCallback);
                    Logger.i("no locating task, set locate start: true.");
                }
            } else {
                Logger.i("canMergeLocation: not merge, continuous location or not support, return false.");
            }
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "location_merge");
            if (BDLocationConfig.isMockEnable()) {
                Logger.i("needn't perform lbs light location: mock location.");
            } else if (zLIZJ) {
                Logger.i("needn't perform lbs light location: cache location is valid.");
            } else if (!locationOption2.isOnceLocation()) {
                Logger.i("lbs light location is disabled in continuous location.");
            } else if (locationOption2.isDownGradeLocation()) {
                Logger.i("lbs light location is disabled in downgrade location.");
            } else if (!LocationUtil.isUseByteLocationPolicy(uploadSource) && !BDLocationConfig.isEnableLocationOpt(uploadSource)) {
                Logger.i("not enable lbs light location with bpea: " + uploadSource);
            } else {
                Logger.i("lbs light location is enable, bpea: " + uploadSource);
                LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger2, "bpea", uploadSource);
                if (!LIZ(false, locationOption2, null)) {
                    Logger.i("RestrictedMode|background|LocationServer|permission unable");
                } else {
                    LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "get_wifi_module");
                    Logger.i("performLBSLightLocationFirstPart: before getWifiScanResultsForLBSLightLocation.");
                    try {
                        if (BDLocationConfig.enableUploadLastLocationInfo()) {
                            LJ(locationOption2.getBpeaCert(), locationOption2);
                        }
                        wifiScanResultsForLBSLightLocation = LBSLightWifiUtils.getWifiScanResultsForLBSLightLocation(lBSLightLocationTraceLogger2, locationOption2);
                        Logger.i("performLBSLightLocationFirstPart: after getWifiScanResultsForLBSLightLocation.");
                        LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "get_wifi_module");
                        LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger2, "is_get_wifi_success", Boolean.TRUE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bdl2.se.bdl6", "per1lbsligloc1firpar9ifnee", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        if (lBSLightLocationTraceLogger2 != null) {
                            Logger.e("lbs light location failed: get wifi scan results failed: " + th, th);
                            lBSLightLocationTraceLogger2.putCategoryData("is_get_wifi_success", Boolean.FALSE);
                            lBSLightLocationTraceLogger2.reportLBSLightLocationFailed("134", "lbs light location failed: get wifi scan results failed: " + th);
                        }
                    }
                }
            }
            LocationMonitor.locationTraceLogBegin(locationOption2.getLocationTraceLogger(), "location_thread_switch_duration");
            final LocationOption locationOption4 = locationOption2;
            LJIIL.post(new Runnable() { // from class: X.19zN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long j;
                    BDLocationExtraDataServer bDLocationExtraDataServerRemove;
                    int latestLocationCacheCondition;
                    long latestLocationCacheTime;
                    synchronized (C21761319zM.LJIILIIL) {
                        LocationMonitor.locationTraceLogEnd(locationOption4.getLocationTraceLogger(), "location_thread_switch_duration");
                        locationOption4.setBackground(LocationUtil.isBackground());
                        locationOption4.setUploadInterval(C21762019zT.LIZ().LIZIZ() / 1000);
                        C21761319zM c21761319zM = this.h;
                        LocationOption locationOption5 = locationOption4;
                        BDLocation bDLocation2 = bDLocationLJIIJJI;
                        c21761319zM.getClass();
                        C21761319zM.LJIILL(bDLocation2, locationOption5);
                        LocationMonitor.locationTraceLogBegin(locationOption4.getLocationTraceLogger(), "location_before_start_duration");
                        C21761319zM c21761319zM2 = this.h;
                        LocationOption locationOption6 = locationOption4;
                        C21761219zL c21761219zL2 = c21761219zL;
                        c21761319zM2.getClass();
                        if (!C21761319zM.LIZ(true, locationOption6, c21761219zL2)) {
                            Logger.i("RestrictedMode|background|LocationServer|permission unable");
                            return;
                        }
                        if (zLIZJ) {
                            if (!LocationUtil.isLocationEnabled()) {
                                Logger.i("check allowUseLocation ERROR_DEVICE_LOCATION_DISABLE");
                                C21761319zM c21761319zM3 = this.h;
                                C21761219zL c21761219zL3 = c21761219zL;
                                c21761319zM3.getClass();
                                C21761319zM.LJIILJJIL("86", c21761219zL3);
                                Logger.i("RestrictedMode|background|LocationServer|permission unable");
                                return;
                            }
                            Logger.i("location cache is validity, return cache location ");
                            LocationMonitor.locationTraceLogEnd(locationOption4.getLocationTraceLogger(), "location_rule_check_duration");
                            C21761319zM c21761319zM4 = this.h;
                            final BDLocation bDLocation3 = bDLocationLJIIJJI;
                            final C21761219zL c21761219zL4 = c21761219zL;
                            c21761319zM4.getClass();
                            AppExecutors.getInstance().mainThread().execute(new Runnable() { // from class: X.19zi
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c21761219zL4.onLocationChanged(bDLocation3);
                                }
                            });
                        } else {
                            if (!LocationUtil.isLocationEnabled()) {
                                Logger.i("check allowUseLocation ERROR_DEVICE_LOCATION_DISABLE");
                                C21761319zM c21761319zM5 = this.h;
                                C21761219zL c21761219zL5 = c21761219zL;
                                c21761319zM5.getClass();
                                C21761319zM.LJIILJJIL("86", c21761219zL5);
                                Logger.i("RestrictedMode|background|LocationServer|permission unable");
                                return;
                            }
                            C21761319zM c21761319zM6 = this.h;
                            LocationOption locationOption7 = locationOption4;
                            c21761319zM6.getClass();
                            int locateType = locationOption7.getLocateType();
                            if (locateType == -1) {
                                locateType = BDLocationConfig.getLocateType();
                            }
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("startLocation locateType:");
                            sb11.append(locateType);
                            Logger.i(StringBuilderCache.release(sb11));
                            if (locationOption4.isOnceLocation()) {
                                if ("v2".equals(BDLocationConfig.getByteLocationLibraParam()) && locateType != 0) {
                                    StringBuilder sb12 = StringBuilderCache.get();
                                    sb12.append("location-trace-core change locate type from ");
                                    sb12.append(locateType);
                                    sb12.append(" to LocationInfoConst.LOCATE_BYTE");
                                    Logger.i(StringBuilderCache.release(sb12));
                                    locateType = 3;
                                }
                                ILocate iLocateLIZ = this.h.LIZIZ.LIZ(locateType);
                                if (iLocateLIZ != null) {
                                    if (BDLocationConfig.isUseCacheCondition()) {
                                        LocationCacheInfo locationCacheInfo = locationCacheInfoFastGetLocationCacheUnsafe;
                                        long j2 = -1;
                                        if (locationCacheInfo != null) {
                                            latestLocationCacheTime = locationCacheInfo.getLatestLocationCacheTime();
                                            latestLocationCacheCondition = locationCacheInfoFastGetLocationCacheUnsafe.getLatestLocationCacheCondition();
                                        } else {
                                            latestLocationCacheCondition = -1;
                                            latestLocationCacheTime = -1;
                                        }
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        C21761319zM c21761319zM7 = this.h;
                                        long j3 = c21761319zM7.LJIIIZ;
                                        if (j3 != -1) {
                                            j2 = jCurrentTimeMillis - j3;
                                        }
                                        c21761319zM7.LJIIIZ = jCurrentTimeMillis;
                                        LocationMonitor.locationFrequencyMonitor(locationOption4, locateReasonEntity.getReasonCode(), jCurrentTimeMillis, j2, latestLocationCacheCondition, latestLocationCacheTime);
                                    }
                                    if (!locationOption.isDownGradeLocation() && !BDLocationConfig.isMockEnable()) {
                                        BDLocationExtraDataServer bDLocationExtraDataServer = new BDLocationExtraDataServer();
                                        C21761319zM c21761319zM8 = this.h;
                                        if (c21761319zM8.LJIIJ.size() > 20 && (bDLocationExtraDataServerRemove = c21761319zM8.LJIIJ.remove(0)) != null) {
                                            bDLocationExtraDataServerRemove.stopCollectExtraData();
                                        }
                                        c21761319zM8.LJIIJ.add(bDLocationExtraDataServer);
                                        locationOption4.setLocationExtraDataServer(bDLocationExtraDataServer);
                                        LocationExtraDataTraceLogger locationExtraDataTraceLogger = new LocationExtraDataTraceLogger();
                                        locationOption4.setLocationExtraDataTraceLogger(locationExtraDataTraceLogger);
                                        LocationMonitor.locationExtraDataTraceLogBegin(locationExtraDataTraceLogger, "collect_extra_data_duration");
                                        StringBuilder sb13 = StringBuilderCache.get();
                                        sb13.append("location-trace-core isFirstLocation: ");
                                        sb13.append(BDLocationConfig.isFirstLocation());
                                        sb13.append(", ColdBootCollectGps: ");
                                        sb13.append(BDLocationConfig.getColdBootCollectGps());
                                        Logger.i(StringBuilderCache.release(sb13));
                                        long defaultGpsScanInterval = BDLocationConfig.getDefaultGpsScanInterval();
                                        if (BDLocationConfig.isFirstLocation() && BDLocationConfig.getColdBootCollectGps()) {
                                            long nextGpsScanInterval = locationCacheInfoFastGetLocationCacheUnsafe.getNextGpsScanInterval();
                                            if (nextGpsScanInterval != 0) {
                                                j = nextGpsScanInterval;
                                            } else {
                                                j = defaultGpsScanInterval;
                                            }
                                            BDLocationConfig.setGpsScanInterval(j);
                                            StringBuilder sb14 = StringBuilderCache.get();
                                            sb14.append("location-trace-core startLocation: cache nextGpsScanInterval = ");
                                            sb14.append(nextGpsScanInterval);
                                            sb14.append(", defaultGpsScanInterval = ");
                                            sb14.append(defaultGpsScanInterval);
                                            Logger.i(StringBuilderCache.release(sb14));
                                        }
                                        LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "default_gps_scan_interval", Long.valueOf(defaultGpsScanInterval));
                                        LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "enable_background_upload_location", Boolean.valueOf(BDLocationConfig.enableBackgroundUploadLocation()));
                                        LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "enable_upload_last_location_info", Boolean.valueOf(BDLocationConfig.enableUploadLastLocationInfo()));
                                        Logger.i("location-trace-core locationExtraDataServer.startCollectGpsData.");
                                        bDLocationExtraDataServer.startCollectGpsData(locationOption4, C21761319zM.LJIIL, this.h.LJIIJ);
                                        SensorInfoManager.getInstance().registerListener(5);
                                    }
                                    LocationMonitor.locationTraceLogEnd(locationOption4.getLocationTraceLogger(), "location_before_start_duration");
                                    LocationMonitor.locationTraceLogEnd(locationOption4.getLocationTraceLogger(), "location_rule_check_duration");
                                    C21761319zM c21761319zM9 = this.h;
                                    LocationOption locationOption8 = locationOption4;
                                    C21761219zL c21761219zL6 = c21761219zL;
                                    c21761319zM9.getClass();
                                    if (locateType != 3 && locationOption8.isOnceLocation() && BDLocationConfig.isAsyncScanWifi() && (c21761219zL6 instanceof WifiUtil.WifiInfoJsonCallback)) {
                                        Logger.i("start scan wifi");
                                        WifiUtil.getWifiInfoJsonAsync(BDLocationConfig.getContext(), c21761219zL6, locationOption8.getBpeaCert(), locationOption8.getLocationTraceLogger());
                                    }
                                    iLocateLIZ.startLocation(c21761219zL, locationOption4, C21761319zM.LJIIJJI);
                                } else {
                                    BDLocationException bDLocationException = new BDLocationException("未获取到定位内核异常", "2.17.6-rc.46.1-bugfix", "60");
                                    C21761319zM c21761319zM10 = this.h;
                                    C21761219zL c21761219zL7 = c21761219zL;
                                    c21761319zM10.getClass();
                                    C21761319zM.LJIILIIL(c21761219zL7, bDLocationException);
                                }
                            } else {
                                C21761319zM c21761319zM11 = this.h;
                                c21761319zM11.LJFF = c21761319zM11.LIZIZ.LIZ(locateType);
                                if (this.h.LJFF != null) {
                                    LocationMonitor.locationTraceLogEnd(locationOption4.getLocationTraceLogger(), "location_rule_check_duration");
                                    this.h.LJFF.startLocation(c21761219zL, locationOption4, C21761319zM.LJIIJJI);
                                } else {
                                    BDLocationException bDLocationException2 = new BDLocationException("未获取到定位内核异常", "2.17.6-rc.46.1-bugfix", "60");
                                    C21761319zM c21761319zM12 = this.h;
                                    C21761219zL c21761219zL8 = c21761219zL;
                                    c21761319zM12.getClass();
                                    C21761319zM.LJIILIIL(c21761219zL8, bDLocationException2);
                                }
                            }
                            LocationMonitor.getLightLocationMonitor();
                        }
                        Logger.d("startLocation :");
                    }
                }
            });
            if (wifiScanResultsForLBSLightLocation != null && !wifiScanResultsForLBSLightLocation.isEmpty()) {
                LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "prepare");
                LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "network_total");
                if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    z = true;
                } else {
                    z = false;
                }
                LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger2, "switch_thread", Boolean.valueOf(!z));
                LocationMonitor.lbsLightLocationTracePutCategoryData(lBSLightLocationTraceLogger2, "thread_name", ThreadMethodProxy.currentThread().getName());
                LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger2, "switch_thread_second_time");
                final LocationOption locationOption5 = locationOption2;
                final List<ScanResult> list = wifiScanResultsForLBSLightLocation;
                Runnable runnable = new Runnable() { // from class: X.19zQ
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String message;
                        C21761319zM c21761319zM = this.a;
                        LBSLightLocationTraceLogger lBSLightLocationTraceLogger3 = lBSLightLocationTraceLogger2;
                        LocationOption locationOption6 = locationOption5;
                        List list2 = list;
                        C21761219zL c21761219zL2 = c21761219zL;
                        c21761319zM.getClass();
                        LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger3, "switch_thread_second_time");
                        Logger.i("performLBSLightSubmitV2 executed.");
                        LBSLightLocationTraceLogger lBSLightLocationTraceLogger4 = locationOption6.getLBSLightLocationTraceLogger();
                        try {
                            LocInfoRspData locInfoRspDataDoLightLocationSubmitV2 = ServerApi.doLightLocationSubmitV2(locationOption6.startLocationTimestampInMillis, locationOption6.getUploadSource(), locationOption6.getTriggerType(), BDLocationConfig.isEnableLocationOptEncrypt(), lBSLightLocationTraceLogger4, list2, locationOption6.getLocateId());
                            if (locInfoRspDataDoLightLocationSubmitV2 != null) {
                                BDLocation bDLocationLocationResultToBDLocation = LocationUtil.locationResultToBDLocation(new BDLocation("network", "LightLocation"), locInfoRspDataDoLightLocationSubmitV2.location);
                                locationOption6.setLightLocation(bDLocationLocationResultToBDLocation);
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("location-trace-core enablePreLocationCallback: ");
                                sb11.append(BDLocationConfig.enablePreLocationCallback());
                                Logger.i(StringBuilderCache.release(sb11));
                                if (BDLocationConfig.enablePreLocationCallback()) {
                                    c21761219zL2.LIZ(bDLocationLocationResultToBDLocation);
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.bdl2.se.bdl6", "per1lbsligsub3v2", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("doLightLocationSubmitV2 failed: ");
                            sb12.append(th2);
                            Logger.i(StringBuilderCache.release(sb12));
                            if (lBSLightLocationTraceLogger4 != null) {
                                if (th2.getMessage() == null) {
                                    message = "empty";
                                } else {
                                    message = th2.getMessage();
                                }
                                lBSLightLocationTraceLogger4.reportLBSLightLocationFailed("136", message);
                            }
                        }
                    }
                };
                if (z) {
                    runnable.run();
                    return;
                } else {
                    this.LIZLLL.post(runnable);
                    return;
                }
            }
            Logger.i("location-trace-core needn't perform lbs light location: lbsLightLocationScanResults is (null || empty).");
        }
    }

    public static BDLocation LJIIIIZZ(int i, boolean z, boolean z2) throws BDLocationException {
        LIZLLL(z);
        String strAllowUseLocation = LocationUtil.allowUseLocation(z2);
        if (ProfileManager.VERSION.equals(strAllowUseLocation)) {
            return LJIIJ(i);
        }
        throw new BDLocationException("Positioning is not allowed", "bdlocation", strAllowUseLocation);
    }

    public static boolean LIZ(boolean z, LocationOption locationOption, C21761219zL c21761219zL) {
        LBSLightLocationTraceLogger lBSLightLocationTraceLogger;
        LBSLightLocationTraceLogger lBSLightLocationTraceLogger2 = null;
        if (locationOption == null) {
            lBSLightLocationTraceLogger = null;
        } else {
            lBSLightLocationTraceLogger = locationOption.getLBSLightLocationTraceLogger();
        }
        LocationMonitor.lbsLightLocationTraceMetricBegin(lBSLightLocationTraceLogger, "check_able_location");
        try {
            if (!LJIIL(c21761219zL)) {
                Logger.i("Must be called after BDLocation initialization!");
                return false;
            }
            String strAllowUseLocation = LocationUtil.allowUseLocation(z, false, true);
            if (!ProfileManager.VERSION.equals(strAllowUseLocation)) {
                LJIILJJIL(strAllowUseLocation, c21761219zL);
                if (locationOption != null) {
                    lBSLightLocationTraceLogger2 = locationOption.getLBSLightLocationTraceLogger();
                }
                LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "check_able_location");
                return false;
            }
            if (locationOption != null) {
                lBSLightLocationTraceLogger2 = locationOption.getLBSLightLocationTraceLogger();
            }
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "check_able_location");
            return true;
        } finally {
            if (locationOption != null) {
                lBSLightLocationTraceLogger2 = locationOption.getLBSLightLocationTraceLogger();
            }
            LocationMonitor.lbsLightLocationTraceMetricEnd(lBSLightLocationTraceLogger2, "check_able_location");
        }
    }

    public static boolean LIZJ(BDLocation bDLocation, LocationOption locationOption, LocateReasonEntity locateReasonEntity, boolean z) {
        if (bDLocation == null) {
            Logger.i("LocationCache IS NULL");
            if (locateReasonEntity != null) {
                locateReasonEntity.setReasonCode(0);
            }
            return false;
        }
        if (locationOption.getGeocodeMode() != 0 && !bDLocation.hasAddress()) {
            Logger.i("LocationCache NO_GEOCODE");
            if (locateReasonEntity != null) {
                locateReasonEntity.setReasonCode(1);
            }
            return false;
        }
        if (!LocationUtil.checkCacheTime(bDLocation.getLocationMs(), locationOption.getMaxCacheTime(), TextUtils.isEmpty(locationOption.getExtra()))) {
            Logger.i("LocationCache checkCacheTime is false");
            if (locateReasonEntity != null) {
                locateReasonEntity.setReasonCode(2);
            }
            return false;
        }
        if (!BDLocationConfig.getDisableTailLocateOptimizeSource().contains(locationOption.getUploadSource()) && BDLocationConfig.enableTailLocateOptimize() && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationCache cache is not recommend, bpea:");
            sb.append(locationOption.getUploadSource());
            Logger.i(StringBuilderCache.release(sb));
            if (locateReasonEntity != null) {
                locateReasonEntity.setReasonCode(4);
            }
            return false;
        }
        if (locateReasonEntity != null) {
            locateReasonEntity.setReasonCode(3);
        }
        return true;
    }

    public final synchronized BdGisResult LJI(double d, double d2, int i, Object obj, int i2) {
        if (LIZIZ(obj)) {
            BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "geocode");
        }
        new LocationOption().setTriggerType(i);
        return LocationUtil.getGeocodeResult(d, d2, i, i2);
    }
}
