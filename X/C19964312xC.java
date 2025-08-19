package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.ab.DeviceInfoTrackerConfig;
import com.ss.android.ugc.aweme.feature.ab.PeriodicDataTrackerConfig;
import com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.ab.ClientAISmartServiceGlobalSettings;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal.DDPFSignalConfig;
import com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal.DDPFSignalListener;
import com.ss.android.ugc.aweme.ml.feature.producer.time_series.TimeSeriesFeatureTrackerConfig;
import com.ss.android.ugc.aweme.ml.feature.producer.time_window.TimeWindowFeatureTrackerConfig;
import com.ss.android.ugc.aweme.ml.feature.track.DeviceInfoTrackerImpl;
import com.ss.android.ugc.aweme.ml.feature.track.WeakNetTrackerImpl;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12xC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19964312xC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        boolean zLIZIZ = TeenQualityServiceProxy.INSTANCE.LIZIZ();
        C19946012uF.LIZ(new Runnable() { // from class: X.135Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PitayaFeatureCenterService.Companion.getClass();
                C199947135a.LIZ.checkAndInit();
            }
        });
        RunnableC199933134m runnableC199933134m = new Runnable() { // from class: X.134m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Integer numValueOf;
                ArrayList<JSONObject> list;
                ArrayList<JSONObject> list2;
                WeakNetTrackerImpl weakNetTrackerImpl = C199935134o.LIZ;
                if (!weakNetTrackerImpl.a) {
                    weakNetTrackerImpl.a = true;
                    C199934134n.LIZ.getClass();
                    PeriodicDataTrackerConfig periodicDataTrackerConfigLIZ = C199934134n.LIZ();
                    if (periodicDataTrackerConfigLIZ != null) {
                        weakNetTrackerImpl.b = periodicDataTrackerConfigLIZ.getGapTime();
                        if (periodicDataTrackerConfigLIZ.getWeakNetTimeEnable()) {
                            MLCommonService.Companion.getClass();
                            IMLCommonService iMLCommonService = C03W1.LIZ;
                            iMLCommonService.addCommonEventListener("app_background", weakNetTrackerImpl);
                            iMLCommonService.addCommonEventListener("net_level_change", weakNetTrackerImpl);
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String strLJFF = C199926134f.LJFF(weakNetTrackerImpl.g);
                                if (!Intrinsics.areEqual(strLJFF, "")) {
                                    WeakNetTrackerImpl.SaveContent saveContent = (WeakNetTrackerImpl.SaveContent) C13C9.LIZ(strLJFF, WeakNetTrackerImpl.SaveContent.class);
                                    if (saveContent != null && (list2 = saveContent.getList()) != null) {
                                        Iterator<JSONObject> it = list2.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            JSONObject next = it.next();
                                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                            weakNetTrackerImpl.f.add(next);
                                        }
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("loadSaveContent ");
                                    sb.append(weakNetTrackerImpl.g);
                                    sb.append(" cost:");
                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb.append(" contentSize:");
                                    sb.append(strLJFF.length());
                                    sb.append(" listSize:");
                                    if (saveContent == null || (list = saveContent.getList()) == null) {
                                        numValueOf = null;
                                    } else {
                                        numValueOf = Integer.valueOf(list.size());
                                    }
                                    sb.append(numValueOf);
                                    StringBuilderCache.release(sb);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.tr.wea2", "losacon2", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            weakNetTrackerImpl.d = C199926134f.LIZLLL("enter_time");
                            long jLIZLLL = C199926134f.LIZLLL("update_time");
                            weakNetTrackerImpl.e = jLIZLLL;
                            long j = weakNetTrackerImpl.d;
                            if (j != 0 && jLIZLLL > j) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("enter_time", weakNetTrackerImpl.d);
                                jSONObject.put("update_time", weakNetTrackerImpl.e);
                                weakNetTrackerImpl.f.add(jSONObject);
                                C199926134f.LJIIL("enter_time", 0L);
                                weakNetTrackerImpl.LIZ();
                            }
                        }
                    }
                }
            }
        };
        ClientAISmartServiceGlobalSettings clientAISmartServiceGlobalSettings = ClientAISmartServiceGlobalSettings.INSTANCE;
        C19946012uF.LIZIZ(runnableC199933134m, clientAISmartServiceGlobalSettings.ignoreInit("weak_net_tracker"));
        C19946012uF.LIZIZ(new Runnable() { // from class: X.134l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C199931134k c199931134k = C199936134p.LIZ;
                if (!c199931134k.a) {
                    c199931134k.a = true;
                    C199934134n.LIZ.getClass();
                    PeriodicDataTrackerConfig periodicDataTrackerConfigLIZ = C199934134n.LIZ();
                    if (periodicDataTrackerConfigLIZ != null) {
                        c199931134k.b = periodicDataTrackerConfigLIZ.getAppUseTimeEnable();
                        c199931134k.c = periodicDataTrackerConfigLIZ.getBackgroundThreshold();
                        if (c199931134k.b) {
                            MLCommonService.Companion.getClass();
                            IMLCommonService iMLCommonService = C03W1.LIZ;
                            iMLCommonService.addCommonEventListener("app_background", c199931134k);
                            iMLCommonService.addCommonEventListener("app_back_quit", c199931134k);
                            c199931134k.LIZ(1);
                        }
                    }
                }
            }
        }, clientAISmartServiceGlobalSettings.ignoreInit("app_use_time_tracker"));
        C19946012uF.LIZIZ(new Runnable() { // from class: X.134X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Integer numValueOf;
                ArrayList<JSONObject> list;
                ArrayList<JSONObject> list2;
                final DeviceInfoTrackerImpl deviceInfoTrackerImpl = C199921134a.LIZ;
                if (!deviceInfoTrackerImpl.a) {
                    deviceInfoTrackerImpl.a = true;
                    if (!C134Z.LIZIZ) {
                        C134Z.LIZ = (DeviceInfoTrackerConfig) ABManager.getInstance().getValueSafely(true, "device_info_tracker", 31744, DeviceInfoTrackerConfig.class, null);
                        C134Z.LIZIZ = true;
                    }
                    DeviceInfoTrackerConfig deviceInfoTrackerConfig = C134Z.LIZ;
                    if (deviceInfoTrackerConfig != null) {
                        deviceInfoTrackerImpl.b = deviceInfoTrackerConfig.getDeviceInfoEnable();
                        deviceInfoTrackerImpl.d = deviceInfoTrackerConfig.getSkipTime();
                        deviceInfoTrackerImpl.c = deviceInfoTrackerConfig.getSkipCount();
                        if (deviceInfoTrackerImpl.b) {
                            MLCommonService.Companion.getClass();
                            IMLCommonService iMLCommonService = C03W1.LIZ;
                            iMLCommonService.addCommonEventListener("app_background", deviceInfoTrackerImpl);
                            iMLCommonService.addCommonEventListener("play_first_frame", deviceInfoTrackerImpl);
                            SmartHARService.Companion.getClass();
                            C135L.LIZ.addPredictListener(new InterfaceC19954612vd() { // from class: X.134Y
                                @Override // X.InterfaceC19954612vd
                                public final void LIZ(int i, Map map, boolean z) {
                                    if (z) {
                                        deviceInfoTrackerImpl.f11311m = i;
                                    }
                                }
                            });
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String strLJFF = C199926134f.LJFF("device_info_tracker");
                                if (!Intrinsics.areEqual(strLJFF, "")) {
                                    DeviceInfoTrackerImpl.SaveContent saveContent = (DeviceInfoTrackerImpl.SaveContent) C13C9.LIZ(strLJFF, DeviceInfoTrackerImpl.SaveContent.class);
                                    if (saveContent != null && (list2 = saveContent.getList()) != null) {
                                        Iterator<JSONObject> it = list2.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            JSONObject next = it.next();
                                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                            deviceInfoTrackerImpl.i.add(next);
                                        }
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("loadSaveContent ");
                                    sb.append("device_info_tracker");
                                    sb.append(" cost:");
                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb.append(" contentSize:");
                                    sb.append(strLJFF.length());
                                    sb.append(" listSize:");
                                    if (saveContent == null || (list = saveContent.getList()) == null) {
                                        numValueOf = null;
                                    } else {
                                        numValueOf = Integer.valueOf(list.size());
                                    }
                                    sb.append(numValueOf);
                                    StringBuilderCache.release(sb);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.tr.dev27", "losacon2", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            deviceInfoTrackerImpl.e = C199926134f.LIZLLL("last_enter_time");
                            deviceInfoTrackerImpl.f = C199926134f.LIZLLL("last_leave_time");
                            String strLJFF2 = C199926134f.LJFF("last_device_info");
                            deviceInfoTrackerImpl.l = strLJFF2;
                            if (Intrinsics.areEqual(strLJFF2, "") && deviceInfoTrackerImpl.e == 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("lastEnterTime=");
                                sb2.append(deviceInfoTrackerImpl.e);
                                sb2.append(", last info was saved or does not have last info.");
                                StringBuilderCache.release(sb2);
                                return;
                            }
                            if (deviceInfoTrackerImpl.e == 0) {
                                deviceInfoTrackerImpl.l = "";
                                C199926134f.LJIILIIL("last_device_info", "");
                                return;
                            }
                            if (Intrinsics.areEqual(deviceInfoTrackerImpl.l, "")) {
                                deviceInfoTrackerImpl.e = 0L;
                                C199926134f.LJIIL("last_enter_time", 0L);
                                return;
                            }
                            long j = deviceInfoTrackerImpl.f;
                            if (j >= deviceInfoTrackerImpl.e && j != 0) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("last_enter_time", deviceInfoTrackerImpl.e);
                                jSONObject.put("last_leave_time", deviceInfoTrackerImpl.f);
                                jSONObject.put("device_info", deviceInfoTrackerImpl.l);
                                deviceInfoTrackerImpl.i.add(jSONObject);
                                C199926134f.LJIIL("last_enter_time", 0L);
                                C199926134f.LJIILIIL("last_device_info", "");
                                deviceInfoTrackerImpl.e = 0L;
                                deviceInfoTrackerImpl.l = "";
                                deviceInfoTrackerImpl.LIZJ();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("save last report json:");
                                sb3.append(jSONObject);
                                sb3.append(", storeReportJson size:");
                                sb3.append(deviceInfoTrackerImpl.i.size());
                                StringBuilderCache.release(sb3);
                                return;
                            }
                            deviceInfoTrackerImpl.e = 0L;
                            C199926134f.LJIIL("last_enter_time", 0L);
                            deviceInfoTrackerImpl.l = "";
                            C199926134f.LJIILIIL("last_device_info", "");
                        }
                    }
                }
            }
        }, clientAISmartServiceGlobalSettings.ignoreInit("device_info_tracker"));
        C19946012uF.LIZ(new Runnable() { // from class: X.12x2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19963112x0 c19963112x0 = C19963812x7.LIZ;
                if (!c19963112x0.a) {
                    c19963112x0.a = true;
                    TimeSeriesFeatureTrackerConfig timeSeriesFeatureTrackerConfigLIZ = C19963512x4.LIZ();
                    if (timeSeriesFeatureTrackerConfigLIZ != null) {
                        c19963112x0.b = timeSeriesFeatureTrackerConfigLIZ;
                        if (timeSeriesFeatureTrackerConfigLIZ.isTrackerEnable()) {
                            c19963112x0.c = timeSeriesFeatureTrackerConfigLIZ.getSkipTime();
                            c19963112x0.d = timeSeriesFeatureTrackerConfigLIZ.getSampleInterval();
                            if (timeSeriesFeatureTrackerConfigLIZ.getDelayInterval() > 0) {
                                c19963112x0.e = timeSeriesFeatureTrackerConfigLIZ.getDelayInterval();
                            }
                            if (timeSeriesFeatureTrackerConfigLIZ.getCacheEnable()) {
                                C19951612v9.LIZ = true;
                                C19951612v9.LIZIZ = Math.max(C19951612v9.LIZIZ, timeSeriesFeatureTrackerConfigLIZ.getMaxSize());
                                C19951612v9.LIZJ = Math.max(C19951612v9.LIZJ, timeSeriesFeatureTrackerConfigLIZ.getMaxDay());
                            }
                            if (timeSeriesFeatureTrackerConfigLIZ.getReportEnable()) {
                                C19963212x1.LIZ = true;
                                C19963212x1.LIZLLL = timeSeriesFeatureTrackerConfigLIZ.getReportCacheSize();
                            }
                            if (!AppMonitor.INSTANCE.isAppBackground()) {
                                c19963112x0.LIZIZ();
                            }
                            MLCommonService.Companion.getClass();
                            IMLCommonService iMLCommonService = C03W1.LIZ;
                            iMLCommonService.addCommonEventListener("app_background", c19963112x0);
                            iMLCommonService.addCommonEventListener("time_series_update", c19963112x0);
                        }
                    }
                }
            }
        });
        C19946012uF.LIZ(new Runnable() { // from class: X.12xB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19964012x9 c19964012x9 = C19964512xE.LIZ;
                if (!c19964012x9.a) {
                    c19964012x9.a = true;
                    TimeWindowFeatureTrackerConfig timeWindowFeatureTrackerConfigLIZ = C02HU.LIZ();
                    if (timeWindowFeatureTrackerConfigLIZ != null) {
                        c19964012x9.b = timeWindowFeatureTrackerConfigLIZ;
                        if (timeWindowFeatureTrackerConfigLIZ.getWindowEnable()) {
                            c19964012x9.c = timeWindowFeatureTrackerConfigLIZ.getWindowLength() + 1;
                            c19964012x9.d = timeWindowFeatureTrackerConfigLIZ.getWindowMinGap() * 60000;
                            c19964012x9.j = timeWindowFeatureTrackerConfigLIZ.getTotalFeatureOrderMap();
                            c19964012x9.f = timeWindowFeatureTrackerConfigLIZ.getTotalFeatureSetExt();
                            c19964012x9.g = timeWindowFeatureTrackerConfigLIZ.getNotWindowFeatureSet();
                            c19964012x9.e = timeWindowFeatureTrackerConfigLIZ.getSkipTime();
                            c19964012x9.n = timeWindowFeatureTrackerConfigLIZ.getSampleInterval() * 60000;
                            MLCommonService.Companion.getClass();
                            C03W1.LIZ.addCommonEventListener("app_background", c19964012x9);
                            c19964012x9.h = C20010613Bd.LIZ().schedule(c19964012x9.o, c19964012x9.e, TimeUnit.MILLISECONDS);
                        }
                    }
                }
            }
        });
        C19946012uF.LIZ(new Runnable() { // from class: X.12ub
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19948112ua.b.getClass();
                if (!C19948112ua.c) {
                    TimeWindowFeatureTrackerConfig timeWindowFeatureTrackerConfigLIZ = C02HU.LIZ();
                    if (timeWindowFeatureTrackerConfigLIZ != null && timeWindowFeatureTrackerConfigLIZ.getWindowEnable()) {
                        C19948412ud.LIZIZ.getClass();
                        C19948412ud.LIZJ = true;
                        C595102Dq.LIZ().LJIIJ(C19948312uc.a);
                    }
                    C19948112ua.c = true;
                }
            }
        });
        C19946012uF.LIZ(new Runnable() { // from class: X.1355
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass1354.b.getClass();
                if (!AnonymousClass1354.c) {
                    DDPFSignalConfig dDPFSignalConfigLIZ = AnonymousClass1357.LIZ();
                    if (dDPFSignalConfigLIZ != null && dDPFSignalConfigLIZ.getEnable()) {
                        AnonymousClass1358.LIZIZ.getClass();
                        AnonymousClass1358.LIZJ = true;
                        DDPFSignalListener.LIZIZ();
                    }
                    AnonymousClass1354.c = true;
                }
            }
        });
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12xI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartDataTrackerService.Companion.getClass();
                C131S.LIZ.checkAndInit();
            }
        }, zLIZIZ);
    }
}
