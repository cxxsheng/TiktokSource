package X;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.net.FrescoTTNetFetcher;
import com.optimize.statistics.FrescoMonitor;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.dpf.session.fresco.ABFrescoDynamicAdjustMemoryThreshold;
import com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment;
import com.ss.android.ugc.aweme.experiment.FrescoDelayWriteDiskExperiment;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoCountingMemoryCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDiskCacheQueryOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoExceedLimitMonitor;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFixHeifParseOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoFixVvicDecodeOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoGpuCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoHeifAnimDecOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoHeifDecOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoImageOOMOptStrategy;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoImageStrategyCenter;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoLazyInit;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoLightenConfigProxyInitOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoMultiUrlCacheOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoNetworkProducerHeaderInterceptor;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoNewResultMsgOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoPreviewBlurHashMetadata;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRGBAForPostProcessorOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoSensibleMonitorOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoSimpleDraweeViewAnrOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoStabilityInfoOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoWasteRateOpt;
import com.ss.android.ugc.aweme.image.experiment.ABNewHeifBitmapOptV3;
import com.ss.android.ugc.aweme.net.LightenConfigInit;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892010zE4 {
    public static void LIZ() {
        FrescoHelper.LIZ = true;
        if (((Number) FrescoDelayWriteDiskExperiment.LIZ.getValue()).intValue() > 0) {
            C1889150z9S.setDelayWriteDisk(true, ((Number) r1.getValue()).intValue());
        }
        if (((Boolean) ABFrescoStabilityInfoOpt.LIZ.getValue()).booleanValue()) {
            Npth.addAttachLongUserData(C936590aN4.LIZ, CrashType.ALL);
        }
        if (ABFrescoLazyInit.LIZ()) {
            ConcurrentHashSet concurrentHashSet = C1893840zH1.LIZ;
            FLog.setLoggingDelegate(C698002hD.LIZIZ);
            Lazy lazy = ABFrescoLightenConfigProxyInitOpt.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                C1891750zDe.LIZ = true;
            }
            Fresco.setCanReInitialize(true);
            Fresco.setIsLazyInit(true);
            if (((Boolean) ABFrescoImageStrategyCenter.LIZ.getValue()).booleanValue()) {
                AbstractC1887740z7B.setStrategy(new AbstractC1887740z7B() { // from class: X.0z7C
                });
            }
            FrescoTTNetFetcher.LIZJ = new FrescoTTNetFetcher.FetcherInterceptorProvider() { // from class: X.0zDJ
                @Override // com.facebook.net.FrescoTTNetFetcher.FetcherInterceptorProvider
                public final FrescoTTNetFetcher.FetcherInterceptor getInterceptor() {
                    return new C1891490zDE();
                }
            };
            Lighten.LIZ.lazyInit();
            Lighten.LIZLLL = true;
            if (!((Boolean) lazy.getValue()).booleanValue()) {
                C1891750zDe.LIZ = true;
            }
            if (((Boolean) ABFrescoWasteRateOpt.LIZ.getValue()).booleanValue()) {
                ((ArrayList) FrescoMonitor.LIZLLL).add(new InterfaceC1489680ol9() { // from class: X.0ol8
                    @Override // X.InterfaceC1489680ol9
                    public final void LIZ(JSONObject jSONObject, boolean z) {
                        String queryParameter;
                        String path;
                        String queryParameter2 = "";
                        String strOptString = jSONObject.optString("uri");
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        Uri uri = Uri.parse(strOptString);
                        try {
                            queryParameter = uri.getQueryParameter("biz_tag");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.FrescoWasteMonitor$init$1", "onImageShowCallback", "java/lang/Exception", ProfileManager.VERSION);
                            queryParameter = "";
                        }
                        try {
                            queryParameter2 = uri.getQueryParameter("sc");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ima.FrescoWasteMonitor$init$1", "onImageShowCallback", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (queryParameter != null) {
                            for (String str : C1499630p1C.LIZ) {
                                if (Intrinsics.areEqual(str, queryParameter)) {
                                    if (queryParameter2 != null) {
                                        for (String str2 : C1499630p1C.LIZIZ) {
                                            if (Intrinsics.areEqual(str2, queryParameter2)) {
                                                if (z) {
                                                    C1499630p1C.LIZIZ(jSONObject);
                                                    return;
                                                } else {
                                                    if (TextUtils.isEmpty(strOptString) || (path = Uri.parse(strOptString).getPath()) == null) {
                                                        return;
                                                    }
                                                    Map<String, JSONObject> map = C1499630p1C.LIZJ;
                                                    Intrinsics.checkNotNull(jSONObject);
                                                    map.put(path, jSONObject);
                                                    return;
                                                }
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                });
            }
            if (((Boolean) ABFrescoNetworkProducerHeaderInterceptor.LIZ.getValue()).booleanValue()) {
                C1888590z8Y.setHeaderInterceptor(new C1892090zEC());
            }
            ConcurrentHashSet concurrentHashSet2 = C1893840zH1.LIZ;
            if (!concurrentHashSet2.isEmpty()) {
                Iterator it = concurrentHashSet2.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1665140tK9) it.next()).hasInited();
                }
                return;
            }
            return;
        }
        ConcurrentHashSet concurrentHashSet3 = C1893840zH1.LIZ;
        FLog.setLoggingDelegate(C698002hD.LIZIZ);
        FrescoTTNetFetcher.LIZJ = new FrescoTTNetFetcher.FetcherInterceptorProvider() { // from class: X.0zDI
            @Override // com.facebook.net.FrescoTTNetFetcher.FetcherInterceptorProvider
            public final FrescoTTNetFetcher.FetcherInterceptor getInterceptor() {
                return new C1891490zDE();
            }
        };
        if (EnableFrescoLazyExperiment.LIZ() != 0 && EnableFrescoLazyExperiment.LIZ() != 3 && EnableFrescoLazyExperiment.LIZ() != 4) {
            LightenConfigInit lightenConfigInit = new LightenConfigInit();
            if (!Lighten.LIZLLL) {
                Lighten.LIZLLL = true;
                Lighten.LIZJ = lightenConfigInit;
                Application applicationLIZ = lightenConfigInit.LIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZ, "<get-context>(...)");
                Lighten.LJ = applicationLIZ.getPackageName();
                Lighten.LIZ.init(lightenConfigInit);
            }
        } else {
            LightenConfig lightenConfig = (LightenConfig) new LightenConfigInit().LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(lightenConfig, "<get-config>(...)");
            Lighten.init(lightenConfig);
        }
        C1892070zEA c1892070zEA = C1892070zEA.a;
        if (C1892070zEA.LIZ()) {
            AppStatusManager.getInstance().registerAppSwitchListener(c1892070zEA);
        }
        C1893840zH1.LJIILIIL();
        C1893840zH1.LJIIL();
        Fresco.setCanReInitialize(false);
        if (((Boolean) ABFrescoImageStrategyCenter.LIZ.getValue()).booleanValue()) {
            AbstractC1887740z7B.setStrategy(new AbstractC1887740z7B() { // from class: X.0z7C
            });
        }
        String str = (String) ABFrescoPreviewBlurHashMetadata.LIZ.getValue();
        if (!TextUtils.isEmpty(str)) {
            C1885470z3W.setGlobalMetaData(str);
        }
        C1889150z9S.setMultiUrlCacheOpt(((Boolean) ABFrescoMultiUrlCacheOpt.LIZ.getValue()).booleanValue());
        if (((Boolean) ABNewHeifBitmapOptV3.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setUseUltimateOptHeifBitmap(true);
        }
        C1893840zH1.LJIILJJIL();
        if (((Boolean) ABFrescoSimpleDraweeViewAnrOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setOptSimpleDraweeViewAnr(true);
        }
        if (((Boolean) ABFrescoCountingMemoryCacheOpt.LIZ.getValue()).booleanValue()) {
            CountingMemoryCache.isForceRunInSubThread = true;
        }
        if (((Boolean) ABFrescoRGBAForPostProcessorOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setOptRgbaForPostProcessor(true);
        }
        if (((Boolean) ABFrescoSensibleMonitorOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setOptSensibleMonitor(true);
        }
        if (((Boolean) ABFrescoHeifDecOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setTTHeifDecOpt(true);
        }
        if (((Boolean) ABFrescoHeifAnimDecOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setTTHeifAnimDecOpt(true);
        }
        if (((Boolean) ABFrescoExceedLimitMonitor.LIZ.getValue()).booleanValue()) {
            C832870Wf4.LIZ = true;
        }
        C1893840zH1.LIZ();
        if (((Boolean) ABFrescoNewResultMsgOpt.LIZ.getValue()).booleanValue()) {
            C1885090z2u.LIZ = true;
        }
        if (((Boolean) ABFrescoDiskCacheQueryOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setIsFallBackMainDisk(true);
        }
        C1893840zH1.LJI();
        if (((Boolean) ABFrescoWasteRateOpt.LIZ.getValue()).booleanValue()) {
            ((ArrayList) FrescoMonitor.LIZLLL).add(new InterfaceC1489680ol9() { // from class: X.0ol8
                @Override // X.InterfaceC1489680ol9
                public final void LIZ(JSONObject jSONObject, boolean z) {
                    String queryParameter;
                    String path;
                    String queryParameter2 = "";
                    String strOptString = jSONObject.optString("uri");
                    if (TextUtils.isEmpty(strOptString)) {
                        return;
                    }
                    Uri uri = Uri.parse(strOptString);
                    try {
                        queryParameter = uri.getQueryParameter("biz_tag");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.FrescoWasteMonitor$init$1", "onImageShowCallback", "java/lang/Exception", ProfileManager.VERSION);
                        queryParameter = "";
                    }
                    try {
                        queryParameter2 = uri.getQueryParameter("sc");
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ima.FrescoWasteMonitor$init$1", "onImageShowCallback", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (queryParameter != null) {
                        for (String str2 : C1499630p1C.LIZ) {
                            if (Intrinsics.areEqual(str2, queryParameter)) {
                                if (queryParameter2 != null) {
                                    for (String str22 : C1499630p1C.LIZIZ) {
                                        if (Intrinsics.areEqual(str22, queryParameter2)) {
                                            if (z) {
                                                C1499630p1C.LIZIZ(jSONObject);
                                                return;
                                            } else {
                                                if (TextUtils.isEmpty(strOptString) || (path = Uri.parse(strOptString).getPath()) == null) {
                                                    return;
                                                }
                                                Map<String, JSONObject> map = C1499630p1C.LIZJ;
                                                Intrinsics.checkNotNull(jSONObject);
                                                map.put(path, jSONObject);
                                                return;
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            });
        }
        if (((Boolean) ABFrescoGpuCacheOpt.LIZ.getValue()).booleanValue()) {
            C1885090z2u.LIZ = true;
        }
        if (((Boolean) ABFrescoNetworkProducerHeaderInterceptor.LIZ.getValue()).booleanValue()) {
            C1888590z8Y.setHeaderInterceptor(new C1892090zEC());
        }
        C1893840zH1.LIZLLL();
        if (((Boolean) ABFrescoImageOOMOptStrategy.LIZ.getValue()).booleanValue()) {
            AbstractC1887630z70.setStrategy(new C1885360z3L());
        }
        C1893840zH1.LJ();
        if (((Boolean) ABFrescoDynamicAdjustMemoryThreshold.LIZ.getValue()).booleanValue()) {
            AbstractC1890700zBx.setStrategy(new C1IOJ());
        }
        if (((Boolean) ABFrescoFixVvicDecodeOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setFixVvicDecode(true);
        }
        if (((Boolean) ABFrescoFixHeifParseOpt.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setOptHeifParse(true);
        }
        C1893840zH1.LJFF();
        ConcurrentHashSet concurrentHashSet4 = C1893840zH1.LIZ;
        if (!concurrentHashSet4.isEmpty()) {
            Iterator it2 = concurrentHashSet4.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1665140tK9) it2.next()).hasInited();
            }
        }
    }
}
