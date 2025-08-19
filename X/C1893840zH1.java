package X;

import android.app.ActivityManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.cache.BitmapCacheUtil;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.optimize.statistics.FrescoMonitor;
import com.ss.android.ugc.aweme.c2feed.exp.C2BottomTabEntranceCacheExp;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.experiment.ABLiveGiftCustomCacheExperiment;
import com.ss.android.ugc.aweme.experiment.ABLiveInteractCustomCacheExperiment;
import com.ss.android.ugc.aweme.experiment.ABUserProfileCustomDisk;
import com.ss.android.ugc.aweme.experiment.HpBottomTabIconCacheSizeExp;
import com.ss.android.ugc.aweme.experiment.HpBottomTabIconTextStyleExp;
import com.ss.android.ugc.aweme.experiment.ImFrescoDiskCacheOptimizeExp;
import com.ss.android.ugc.aweme.experiment.ImFrescoDiskMD5Experiment;
import com.ss.android.ugc.aweme.experiment.ImFrescoEncryptDiskExperiment;
import com.ss.android.ugc.aweme.experiment.ImFrescoPrivateCacheSetting;
import com.ss.android.ugc.aweme.experiment.ImHighFrequencyFrescoCacheExperiment;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarThumbPreviewMode;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotoLaunchUnconsumedCache;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotosLaunchRequestCache;
import com.ss.android.ugc.aweme.image.ABDiskCacheEvictRatio;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoAnimOptConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoAutoSr;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoCalculateColorOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoControllerListener;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDiskCacheCountOptConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoExceedTheLimitBitmapMonitorConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFileProviderOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoMdlCancelAddOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoMdlCancelOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoMonitorReportOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoPureDPTTNetOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoPureTTNetOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoStabilityInfoOpt;
import com.ss.android.ugc.aweme.image.experiment.ABHangoutHistoryCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ABMLFirstFeedCacheCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ABMLVideoImageCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ABSearchCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ControllerListenerConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoAutoSrConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoDiskCacheCountOptConfig;
import com.ss.android.ugc.aweme.image.experiment.SearchImageCustomCacheConfig;
import com.ss.android.ugc.aweme.net.ABFrescoTeaMonitorEnable;
import com.ss.android.ugc.aweme.net.FrescoTeaManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.video.experiment.ThumbChangeFrescoLoadExp;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0zH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893840zH1 {
    public static final ConcurrentHashSet LIZ = new ConcurrentHashSet();

    public static void LJI() {
        if (ABFrescoTeaMonitorEnable.LIZ()) {
            ((ArrayList) FrescoMonitor.LIZJ).add(new InterfaceC1886820z5h() { // from class: X.0z5k
                @Override // X.InterfaceC1886820z5h
                public final void LIZ(JSONObject jSONObject) {
                    if (((Boolean) ABFrescoMonitorReportOpt.LIZ.getValue()).booleanValue()) {
                        FrescoTeaManager.LJ(jSONObject);
                    } else {
                        FrescoTeaManager.LIZLLL(jSONObject);
                    }
                }
            });
            ((ArrayList) FrescoMonitor.LIZIZ).add(new InterfaceC1886870z5m() { // from class: X.0z5l
                @Override // X.InterfaceC1886870z5m
                public final void LIZ(JSONObject jSONObject) {
                    if (((Boolean) ABFrescoMonitorReportOpt.LIZ.getValue()).booleanValue()) {
                        FrescoTeaManager.LIZJ(jSONObject);
                    } else {
                        FrescoTeaManager.LIZIZ(jSONObject);
                    }
                }
            });
        }
    }

    public static void LIZLLL() {
        C1893900zH7 c1893900zH7 = ABFrescoAnimOptConfig.LIZ;
        C1893900zH7 c1893900zH72 = (C1893900zH7) ABFrescoAnimOptConfig.LIZIZ.getValue();
        if (c1893900zH72 != null && c1893900zH72.LIZ()) {
            BitmapCacheUtil.setOptAnim(true);
            BitmapCacheUtil.setOptAnimTotalLimit(c1893900zH72.LIZJ());
            BitmapCacheUtil.setOptAnimSingleLimit(c1893900zH72.LIZIZ());
        }
    }

    public static void LJ() {
        C1891860zDp c1891860zDp = (C1891860zDp) ABFrescoExceedTheLimitBitmapMonitorConfig.LIZIZ.getValue();
        if (c1891860zDp != null && c1891860zDp.LIZ()) {
            long jLIZJ = c1891860zDp.LIZJ();
            int iLIZIZ = c1891860zDp.LIZIZ();
            long jLIZLLL = c1891860zDp.LIZLLL();
            C1886940z5t.LIZ = iLIZIZ;
            C1886940z5t.LIZIZ = jLIZJ;
            C1886940z5t.LIZJ = jLIZLLL;
            boolean z = C0X3E.f2415t;
        }
    }

    public static void LJIIL() {
        Lazy lazy = ABFrescoAutoSr.LIZIZ;
        FrescoAutoSrConfig frescoAutoSrConfig = (FrescoAutoSrConfig) lazy.getValue();
        if (frescoAutoSrConfig == null || !frescoAutoSrConfig.getEnableAutoSr().booleanValue()) {
            return;
        }
        float fFloatValue = ((FrescoAutoSrConfig) lazy.getValue()).getSr().floatValue();
        if (fFloatValue > 0.0f) {
            C1889150z9S.setOptAutoSr(true);
            C1889150z9S.setStretchAboveForSR(fFloatValue);
        }
    }

    public static void LIZ() {
        if (((Boolean) ABFrescoPureTTNetOpt.LIZ.getValue()).booleanValue()) {
            ImageRequestBuilder.setHeaderInterceptor(new InterfaceC784190Uik() { // from class: X.0j47
                @Override // X.InterfaceC784190Uik
                public final Map<String, String> interceptHeader(Uri uri, Map<String, String> map) {
                    if (uri != null) {
                        if ("https".equalsIgnoreCase(uri.getScheme())) {
                            if (map == null) {
                                map = new HashMap<>(3);
                            }
                            map.put("x-metasec-bypass-ttnet-features", ProfileManager.VERSION);
                            map.put("x-tt-bypass-dp", ProfileManager.VERSION);
                            map.put("x-metasec-bypass-mssdk", ProfileManager.VERSION);
                        }
                        if (((Boolean) ABFrescoStabilityInfoOpt.LIZ.getValue()).booleanValue()) {
                            C936590aN4 c936590aN4 = C936590aN4.LIZ;
                            C936590aN4.LIZ(uri.toString());
                        }
                    }
                    return map;
                }
            });
        } else if (((Boolean) ABFrescoStabilityInfoOpt.LIZ.getValue()).booleanValue()) {
            ImageRequestBuilder.setHeaderInterceptor(new InterfaceC784190Uik() { // from class: X.0aN5
                @Override // X.InterfaceC784190Uik
                public final Map<String, String> interceptHeader(Uri uri, Map<String, String> map) {
                    if (uri != null) {
                        C936590aN4 c936590aN4 = C936590aN4.LIZ;
                        C936590aN4.LIZ(uri.toString());
                    }
                    return map;
                }
            });
        }
        if (((Boolean) ABFrescoPureDPTTNetOpt.LIZ.getValue()).booleanValue()) {
            ImageRequestBuilder.setHeaderInterceptor(new InterfaceC784190Uik() { // from class: X.0j46
                @Override // X.InterfaceC784190Uik
                public final Map<String, String> interceptHeader(Uri uri, Map<String, String> map) {
                    if (uri != null) {
                        if (map == null) {
                            map = new HashMap<>(2);
                        }
                        map.put("x-metasec-bypass-ttnet-features", ProfileManager.VERSION);
                        map.put("x-metasec-bypass-mssdk", ProfileManager.VERSION);
                    }
                    return map;
                }
            });
        }
    }

    public static void LJFF() {
        Lazy lazy = ABFrescoFileProviderOpt.LIZ;
        if (((Boolean) ABFrescoFileProviderOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setEnableFileProviderOpt(true);
        }
        Lazy lazy2 = ABFrescoCalculateColorOpt.LIZ;
        if (((Boolean) ABFrescoCalculateColorOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setEnableCalculateColor(true);
        }
        Lazy lazy3 = ABFrescoMdlCancelOpt.LIZ;
        if (((Boolean) ABFrescoMdlCancelOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setOptMDLCancel(true);
        }
        Lazy lazy4 = ABFrescoMdlCancelAddOpt.LIZ;
        if (((Boolean) ABFrescoMdlCancelAddOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setAddMDLCancel(true);
        }
    }

    public static void LJIILIIL() {
        ControllerListenerConfig controllerListenerConfig = (ControllerListenerConfig) ABFrescoControllerListener.LIZIZ.getValue();
        if (controllerListenerConfig == null) {
            return;
        }
        C1886880z5n.LIZIZ = controllerListenerConfig.getEnable().booleanValue();
        if (controllerListenerConfig.getForceRunInSubThread().booleanValue()) {
            C1886880z5n.LIZ = true;
        }
        if (controllerListenerConfig.getUseOptHashMap().booleanValue()) {
            C1886880z5n.LJFF = true;
        }
        int iIntValue = controllerListenerConfig.getMaxSize().intValue();
        if (iIntValue > 0) {
            C1886880z5n.LIZJ = iIntValue;
        }
        if (controllerListenerConfig.getAutoClear().booleanValue()) {
            AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0zH5
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration configuration) {
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                    ControllerListenerConfig controllerListenerConfig2 = (ControllerListenerConfig) ABFrescoControllerListener.LIZIZ.getValue();
                    if (controllerListenerConfig2 != null && controllerListenerConfig2.getAutoClear().booleanValue()) {
                        C1886880z5n.LIZJ();
                    }
                }
            });
        }
    }

    public static void LJIILJJIL() {
        FrescoDiskCacheCountOptConfig frescoDiskCacheCountOptConfig = (FrescoDiskCacheCountOptConfig) ABFrescoDiskCacheCountOptConfig.LIZIZ.getValue();
        if (!frescoDiskCacheCountOptConfig.getEnable().booleanValue()) {
            return;
        }
        C1893960zHD.LIZIZ = true;
        if (frescoDiskCacheCountOptConfig.getMaxSize().intValue() > 0) {
            C1893960zHD.LIZ = frescoDiskCacheCountOptConfig.getMaxSize().intValue();
        }
        if (frescoDiskCacheCountOptConfig.getAutoClear().booleanValue()) {
            AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0zH4
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration configuration) {
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                    FrescoDiskCacheCountOptConfig frescoDiskCacheCountOptConfig2 = (FrescoDiskCacheCountOptConfig) ABFrescoDiskCacheCountOptConfig.LIZIZ.getValue();
                    if (frescoDiskCacheCountOptConfig2 != null && frescoDiskCacheCountOptConfig2.getAutoClear().booleanValue()) {
                        C1886880z5n.LIZJ();
                    }
                }
            });
        }
    }

    public static long LJIIIIZZ(int i) {
        return LJIIIZ(i, 1048576);
    }

    public static long LJIIJ(float f) {
        long j;
        long jMin = Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (jMin < 16777216) {
            j = Config.DEFAULT_MAX_FILE_LENGTH;
        } else if (jMin < 33554432) {
            j = 2097152;
        } else {
            j = 4194304;
        }
        return (long) (j * f);
    }

    public static HashMap<String, C1890510zBe> LIZIZ(File file) {
        Object objCreateFailure;
        boolean zBooleanValue;
        Object objCreateFailure2;
        boolean zBooleanValue2;
        Boolean boolLIZIZ;
        Integer numLIZ;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        HashMap<String, C1890510zBe> map = new HashMap<>();
        float fLIZ = ((C1891810zDk) ABDiskCacheEvictRatio.LIZIZ.getValue()).LIZ();
        if (((C1893980zHF) ImFrescoDiskCacheOptimizeExp.LIZIZ.getValue()).LIZ()) {
            C1890510zBe c1890510zBe = new C1890510zBe();
            c1890510zBe.LIZIZ = file;
            c1890510zBe.LIZ = LJIIJJI(file, "im_fresco_cache");
            if (((Boolean) ImFrescoDiskMD5Experiment.LIZ.getValue()).booleanValue()) {
                c1890510zBe.LIZLLL = true;
                c1890510zBe.LIZIZ = file;
                c1890510zBe.LIZJ = "im_fresco_cache";
                c1890510zBe.LJFF = fLIZ;
            }
            map.put("im_fresco_cache", c1890510zBe);
        }
        if (((Boolean) ImFrescoPrivateCacheSetting.LIZ.getValue()).booleanValue()) {
            C1890510zBe c1890510zBe2 = new C1890510zBe();
            c1890510zBe2.LIZIZ = C2231721CGh.LJIIIIZZ();
            c1890510zBe2.LIZ = LJIIJJI(file, "im_private_fresco_cache");
            if (((Boolean) ImFrescoDiskMD5Experiment.LIZ.getValue()).booleanValue()) {
                c1890510zBe2.LIZLLL = true;
                c1890510zBe2.LIZIZ = C2231721CGh.LJIIIIZZ();
                c1890510zBe2.LIZJ = "im_private_fresco_cache";
                c1890510zBe2.LJFF = fLIZ;
            }
            map.put("im_private_fresco_cache", c1890510zBe2);
        }
        if (((Boolean) ImFrescoEncryptDiskExperiment.LIZ.getValue()).booleanValue()) {
            C1890510zBe c1890510zBe3 = new C1890510zBe();
            c1890510zBe3.LIZIZ = file;
            c1890510zBe3.LIZ = LJIIJJI(file, "im_encrypt_fresco_cache");
            c1890510zBe3.LJ = true;
            c1890510zBe3.LJFF = fLIZ;
            map.put("im_encrypt_fresco_cache", c1890510zBe3);
        }
        if (((Boolean) ImHighFrequencyFrescoCacheExperiment.LIZ.getValue()).booleanValue()) {
            C1890510zBe c1890510zBe4 = new C1890510zBe();
            c1890510zBe4.LIZIZ = C2231721CGh.LJIIIIZZ();
            c1890510zBe4.LIZ = LJIIJJI(file, "im_high_frequency_fresco_cache");
            if (((Boolean) ImFrescoDiskMD5Experiment.LIZ.getValue()).booleanValue()) {
                c1890510zBe4.LIZLLL = true;
                c1890510zBe4.LIZIZ = C2231721CGh.LJIIIIZZ();
                c1890510zBe4.LIZJ = "im_high_frequency_fresco_cache";
            }
            c1890510zBe4.LJFF = fLIZ;
            map.put("im_high_frequency_fresco_cache", c1890510zBe4);
        }
        C1890510zBe c1890510zBe5 = new C1890510zBe();
        c1890510zBe5.LIZIZ = file;
        c1890510zBe5.LIZ = 41943040L;
        c1890510zBe5.LJFF = fLIZ;
        map.put("tools_fresco_disk_cache", c1890510zBe5);
        C1893930zHA c1893930zHA = (C1893930zHA) ABUserProfileCustomDisk.LIZIZ.getValue();
        if (c1893930zHA.LIZ()) {
            C1890510zBe c1890510zBe6 = new C1890510zBe();
            c1890510zBe6.LIZIZ = file;
            c1890510zBe6.LIZ = LJIIIIZZ(c1893930zHA.LIZIZ());
            c1890510zBe6.LJFF = fLIZ;
            map.put("my_profile_fresco_cache", c1890510zBe6);
        }
        C1893910zH8 c1893910zH8 = (C1893910zH8) ABLiveGiftCustomCacheExperiment.LIZIZ.getValue();
        if (c1893910zH8.LIZ()) {
            C1890510zBe c1890510zBe7 = new C1890510zBe();
            c1890510zBe7.LIZIZ = file;
            c1890510zBe7.LIZ = LJIIIIZZ(c1893910zH8.LIZIZ());
            c1890510zBe7.LJFF = fLIZ;
            map.put("live_gift_fresco_cache", c1890510zBe7);
        }
        C1893920zH9 c1893920zH9 = (C1893920zH9) ABLiveInteractCustomCacheExperiment.LIZIZ.getValue();
        if (c1893920zH9.LIZ()) {
            C1890510zBe c1890510zBe8 = new C1890510zBe();
            c1890510zBe8.LIZIZ = file;
            c1890510zBe8.LIZ = LJIIIIZZ(c1893920zH9.LIZIZ());
            c1890510zBe8.LJFF = fLIZ;
            map.put("live_multi_player_scene_fresco_cache", c1890510zBe8);
        }
        ABHangoutHistoryCustomCache.Config configLIZ = ABHangoutHistoryCustomCache.LIZ();
        if (configLIZ.getEnable()) {
            C1890510zBe c1890510zBe9 = new C1890510zBe();
            c1890510zBe9.LIZIZ = file;
            c1890510zBe9.LIZ = LJIIIIZZ(configLIZ.getMaxSize());
            c1890510zBe9.LJFF = fLIZ;
            map.put("hangout_history_image_cache", c1890510zBe9);
        }
        try {
            objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ec_mall_image_custom_disk_cache_enable", 31744, true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ecm37", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            C1890510zBe c1890510zBe10 = new C1890510zBe();
            c1890510zBe10.LIZIZ = file;
            int iIntValue = 5;
            try {
                objCreateFailure5 = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_mall_image_custom_disk_cache_size", 31744, 5));
                Result.m1866constructorimpl(objCreateFailure5);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ima.ex.ecm36", "gsi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure5 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure5);
            }
            if (Result.m1872isFailureimpl(objCreateFailure5)) {
                objCreateFailure5 = null;
            }
            Integer num = (Integer) objCreateFailure5;
            if (num != null) {
                iIntValue = num.intValue();
            }
            c1890510zBe10.LIZ = LJIIIIZZ(iIntValue);
            c1890510zBe10.LJFF = fLIZ;
            map.put("ec_mall_image_cache", c1890510zBe10);
            int iIntValue2 = 0;
            try {
                objCreateFailure6 = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_mall_image_backup_custom_disk_cache_size", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure6);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ima.ex.ECMallImageBackupCustomDiskCacheSizeExperiment", "gsi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure6 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure6);
            }
            if (Result.m1872isFailureimpl(objCreateFailure6)) {
                objCreateFailure6 = null;
            }
            Integer num2 = (Integer) objCreateFailure6;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            if (iIntValue2 > 0) {
                C1890510zBe c1890510zBe11 = new C1890510zBe();
                c1890510zBe11.LIZIZ = file;
                c1890510zBe11.LIZ = LJIIIIZZ(iIntValue2);
                c1890510zBe11.LJFF = fLIZ;
                map.put("ec_mall_image_backup_cache", c1890510zBe11);
            }
        }
        if (AnonymousClass0178.LIZ()) {
            C1890510zBe c1890510zBe12 = new C1890510zBe();
            c1890510zBe12.LIZIZ = file;
            int iIntValue3 = 80;
            try {
                objCreateFailure4 = Integer.valueOf(ABManager.getInstance().getIntValue(true, "offline_comment_size", 31744, 80));
                Result.m1866constructorimpl(objCreateFailure4);
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ex.off22", "gsi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure4 = ResultKt.createFailure(th4);
                Result.m1866constructorimpl(objCreateFailure4);
            }
            if (Result.m1872isFailureimpl(objCreateFailure4)) {
                objCreateFailure4 = null;
            }
            Integer num3 = (Integer) objCreateFailure4;
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            }
            c1890510zBe12.LIZ = LJIIIIZZ(iIntValue3);
            c1890510zBe12.LJFF = fLIZ;
            map.put("offline_comment_image", c1890510zBe12);
        }
        C1893940zHB c1893940zHB = (C1893940zHB) ABMLVideoImageCustomCache.LIZIZ.getValue();
        if (c1893940zHB.LIZIZ()) {
            C1890510zBe c1890510zBe13 = new C1890510zBe();
            c1890510zBe13.LIZIZ = file;
            c1890510zBe13.LIZ = LJIIIIZZ(c1893940zHB.LIZ());
            c1890510zBe13.LJFF = fLIZ;
            map.put("ml_video_image_cache", c1890510zBe13);
        }
        C1893890zH6 c1893890zH6 = (C1893890zH6) ABMLFirstFeedCacheCustomCache.LIZIZ.getValue();
        if (c1893890zH6.LJ()) {
            C1890510zBe c1890510zBe14 = new C1890510zBe();
            c1890510zBe14.LIZIZ = file;
            c1890510zBe14.LIZ = LJIIIIZZ(c1893890zH6.LIZIZ());
            c1890510zBe14.LJFF = fLIZ;
            map.put("ml_first_feed_cache", c1890510zBe14);
        }
        if (c1893890zH6.LJFF()) {
            C1890510zBe c1890510zBe15 = new C1890510zBe();
            c1890510zBe15.LIZIZ = file;
            c1890510zBe15.LIZ = LJIIIIZZ(c1893890zH6.LIZJ());
            c1890510zBe15.LJFF = fLIZ;
            map.put("ml_first_feed_cache_for_bitmap", c1890510zBe15);
        }
        SearchImageCustomCacheConfig searchImageCustomCacheConfig = (SearchImageCustomCacheConfig) ABSearchCustomCache.LIZIZ.getValue();
        if (searchImageCustomCacheConfig.isEnable()) {
            C1890510zBe c1890510zBe16 = new C1890510zBe();
            c1890510zBe16.LIZIZ = file;
            c1890510zBe16.LIZ = LJIIIIZZ(searchImageCustomCacheConfig.getMaxDiskSize());
            c1890510zBe16.LJFF = fLIZ;
            map.put("search_image_cache", c1890510zBe16);
        }
        if (((Boolean) ThumbChangeFrescoLoadExp.LIZIZ.getValue()).booleanValue()) {
            C1890510zBe c1890510zBe17 = new C1890510zBe();
            c1890510zBe17.LIZIZ = file;
            c1890510zBe17.LIZ = LJIIIIZZ(((Number) ThumbChangeFrescoLoadExp.LIZ.getValue()).intValue());
            c1890510zBe17.LJFF = fLIZ;
            map.put("progress_thumb_fresco_cache", c1890510zBe17);
        } else if (((C1681540tkb) SeekBarThumbPreviewMode.LIZIZ.getValue()).LIZ()) {
            C1890510zBe c1890510zBe18 = new C1890510zBe();
            c1890510zBe18.LIZIZ = file;
            c1890510zBe18.LIZ = LJIIIIZZ(15);
            c1890510zBe18.LJFF = fLIZ;
            map.put("seek_bar_thumb_preview", c1890510zBe18);
        }
        if (C793202wZ.LIZ) {
            C1890510zBe c1890510zBe19 = new C1890510zBe();
            c1890510zBe19.LIZIZ = file;
            c1890510zBe19.LIZ = LJIIIIZZ(1);
            c1890510zBe19.LJFF = fLIZ;
            map.put("offline_mode_avatar_dir", c1890510zBe19);
        }
        try {
            objCreateFailure2 = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "life_groupon_image_custom_disk_cache_enable", 31744, true));
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.ima.ex.lif40", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        Boolean bool2 = (Boolean) objCreateFailure2;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = true;
        }
        if (zBooleanValue2) {
            C1890510zBe c1890510zBe20 = new C1890510zBe();
            c1890510zBe20.LIZIZ = file;
            int iIntValue4 = 800;
            try {
                objCreateFailure3 = Integer.valueOf(ABManager.getInstance().getIntValue(true, "life_groupon_image_custom_disk_cache_size", 31744, 800));
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.ima.ex.lif52", "gsi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th6);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure3)) {
                obj = objCreateFailure3;
            }
            Integer num4 = (Integer) obj;
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            }
            c1890510zBe20.LIZ = LJIIIZ(iIntValue4, 1024);
            c1890510zBe20.LJFF = fLIZ;
            map.put("life_homepage_image_cache", c1890510zBe20);
        }
        if (IHotSpotFeedService.CC.getInst().isEnableHotspotCacheDir()) {
            C1890510zBe c1890510zBe21 = new C1890510zBe();
            c1890510zBe21.LIZIZ = file;
            c1890510zBe21.LIZ = LJIIIIZZ(IHotSpotFeedService.CC.getInst().getHotspotCacheMaxSize());
            c1890510zBe21.LJFF = fLIZ;
            map.put("hotspot_image_cache", c1890510zBe21);
        }
        Lazy lazy = C2BottomTabEntranceCacheExp.LIZIZ;
        C1578430r4I c1578430r4I = (C1578430r4I) lazy.getValue();
        if (c1578430r4I == null || (boolLIZIZ = c1578430r4I.LIZIZ()) == null) {
            boolLIZIZ = C2BottomTabEntranceCacheExp.LIZ.LIZIZ();
            Intrinsics.checkNotNull(boolLIZIZ);
        }
        if (boolLIZIZ.booleanValue()) {
            C1890510zBe c1890510zBe22 = new C1890510zBe();
            c1890510zBe22.LIZIZ = file;
            C1578430r4I c1578430r4I2 = (C1578430r4I) lazy.getValue();
            if (c1578430r4I2 == null || (numLIZ = c1578430r4I2.LIZ()) == null) {
                numLIZ = C2BottomTabEntranceCacheExp.LIZ.LIZ();
                Intrinsics.checkNotNull(numLIZ);
            }
            c1890510zBe22.LIZ = LJIIIZ(numLIZ.intValue(), 1024);
            c1890510zBe22.LJFF = fLIZ;
            map.put("c2_bottom_tab_entrance_cache_key", c1890510zBe22);
        }
        if (HpBottomTabIconTextStyleExp.LIZ()) {
            C1890510zBe c1890510zBe23 = new C1890510zBe();
            c1890510zBe23.LIZIZ = file;
            c1890510zBe23.LIZ = LJIIIIZZ(((Number) HpBottomTabIconCacheSizeExp.LIZ.getValue()).intValue());
            c1890510zBe23.LJFF = fLIZ;
            map.put("hp_bottom_tab_icon_cache", c1890510zBe23);
        }
        ABPhotoLaunchUnconsumedCache.Config configLIZ2 = ABPhotoLaunchUnconsumedCache.LIZ();
        if (configLIZ2.getEnable()) {
            C1890510zBe c1890510zBe24 = new C1890510zBe();
            c1890510zBe24.LIZIZ = file;
            c1890510zBe24.LIZ = LJIIIIZZ(configLIZ2.getMaxSize());
            c1890510zBe24.LJFF = fLIZ;
            map.put("photo_launch_cache_unconsumed_data", c1890510zBe24);
        }
        ABPhotosLaunchRequestCache.Config configLIZ3 = ABPhotosLaunchRequestCache.LIZ();
        if (configLIZ3.getEnable()) {
            C1890510zBe c1890510zBe25 = new C1890510zBe();
            c1890510zBe25.LIZIZ = file;
            c1890510zBe25.LIZ = LJIIIIZZ(configLIZ3.getMaxSize());
            c1890510zBe25.LJFF = fLIZ;
            map.put("photo_launch_cache_request_data", c1890510zBe25);
        }
        return map;
    }

    public static long LJIIIZ(int i, int i2) {
        long j = i * i2;
        if (FileCacheManagerServiceImpl.LJIIJ().ultraLowAvailStorage() && j >= 10485760) {
            return j / 4;
        }
        return j;
    }

    public static long LJII(float f, Context context) {
        long j;
        long jMin = Math.min(((ActivityManager) context.getSystemService("activity")).getMemoryClass() * 1048576, UserPublishActiveness.INVALID_VALUE);
        if (jMin < 33554432) {
            j = 4194304;
        } else if (jMin < 67108864) {
            j = 6291456;
        } else {
            j = jMin / 8;
        }
        return (long) (j * f);
    }

    public static void LIZJ(JSONObject json, boolean z) {
        int iOptInt;
        if (!z && (40 == (iOptInt = json.optInt("err_code")) || 41 == iOptInt)) {
            return;
        }
        synchronized (C1893950zHC.LIZ) {
            Intrinsics.checkNotNullParameter(json, "json");
            String strOptString = json.optString("uri");
            if (strOptString != null && strOptString.length() != 0) {
                boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "~tplv-tiktok-shrink", false, 2, (Object) null);
                if (z) {
                    C1893860zH3 c1893860zH3 = C1893950zHC.LIZIZ;
                    c1893860zH3.LIZ++;
                    c1893860zH3.LIZJ += json.optInt("file_size") / 1024;
                    c1893860zH3.LJ += json.optInt("duration");
                    if (zContains$default) {
                        c1893860zH3.LIZIZ++;
                        c1893860zH3.LIZLLL += json.optInt("file_size") / 1024;
                        c1893860zH3.LJFF += json.optInt("duration");
                    }
                } else {
                    C1893860zH3 c1893860zH32 = C1893950zHC.LIZIZ;
                    c1893860zH32.LJI++;
                    if (zContains$default) {
                        c1893860zH32.LJII++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJIIJJI(java.io.File r6, java.lang.String r7) {
        /*
            X.0zHc r0 = com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt.LIZ()
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L78
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.hashCode()
            r2 = 1
            switch(r0) {
                case -1492586076: goto L60;
                case -80377282: goto L57;
                case 162011104: goto L4e;
                case 2014300942: goto L37;
                default: goto L17;
            }
        L17:
            r4 = -1
        L19:
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            r2 = 41943040(0x2800000, double:2.0722615E-316)
            if (r0 < 0) goto L77
            if (r6 == 0) goto L2b
            long r2 = r6.getFreeSpace()
            r0 = 8
            long r2 = r2 / r0
        L2b:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L36
            r4 = 10485760(0xa00000, double:5.180654E-317)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L77
        L36:
            return r4
        L37:
            java.lang.String r0 = "im_high_frequency_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L17
            X.0zH2 r1 = com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt.LIZLLL
            if (r1 == 0) goto L17
            boolean r0 = r1.LIZJ()
            if (r0 != r2) goto L17
            long r4 = r1.LIZIZ()
            goto L19
        L4e:
            java.lang.String r0 = "im_private_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L68
            goto L17
        L57:
            java.lang.String r0 = "im_encrypt_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L68
            goto L17
        L60:
            java.lang.String r0 = "im_fresco_cache"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L17
        L68:
            X.0zH2 r1 = com.ss.android.ugc.aweme.experiment.IMDiskCacheOpt.LJ
            if (r1 == 0) goto L17
            boolean r0 = r1.LIZJ()
            if (r0 != r2) goto L17
            long r4 = r1.LIZIZ()
            goto L19
        L77:
            return r2
        L78:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ImFrescoDiskCacheOptimizeExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0zHF r0 = (X.C1893980zHF) r0
            r0.getClass()
            int r1 = r0.LJ()
            r0 = 1048576(0x100000, float:1.469368E-39)
            int r1 = r1 * r0
            long r4 = (long) r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1893840zH1.LJIIJJI(java.io.File, java.lang.String):long");
    }
}
