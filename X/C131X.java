package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.IMLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.SmartTriggerService;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.131X, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131X extends SmartService {
    public static final /* synthetic */ int q = 0;
    public final String e;
    public boolean f;
    public AnonymousClass1327 g;
    public C131T h;
    public SmartOutputData i;
    public OneSmartDataTrackConfig j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4039m;
    public boolean n;
    public int o;
    public int p;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.i;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean LJI() {
        AnonymousClass1327 anonymousClass1327 = this.g;
        if (anonymousClass1327 != null) {
            return anonymousClass1327.LIZLLL();
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        if (enable()) {
            C20010613Bd.LIZIZ(new Runnable() { // from class: X.131d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJ(false);
                }
            });
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        AnonymousClass1327 anonymousClass1327 = this.g;
        if (anonymousClass1327 != null) {
            return anonymousClass1327.LIZIZ();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C131X(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(name);
        this.e = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.ss.ugc.clientai.core.api.SmartOutputData] */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(final SmartInputData smartInputData) throws JSONException {
        C131T c131t = this.h;
        if (c131t != null) {
            c131t.LJI();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJIILLIIL = LJIILLIIL(smartInputData, false);
        objectRef.element = LJIILLIIL;
        if (LJIILLIIL != 0) {
            final C131T c131t2 = this.h;
            if (c131t2 != null) {
                if (c131t2.LIZIZ) {
                    c131t2.LJIILJJIL.LIZIZ = System.currentTimeMillis();
                }
                C20011913Bq.LIZIZ(32L, new Runnable() { // from class: X.131B
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c131t2.LJII(smartInputData, objectRef.element, this.g);
                    }
                });
            }
        } else {
            LJIIZILJ(false, smartInputData, new SmartService.Callback() { // from class: X.12w6
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    objectRef.element = smartOutputData;
                }
            });
        }
        return (SmartOutputData) objectRef.element;
    }

    public final void LJIJ(boolean z) {
        if (this.f4039m) {
            if (this.k < 32) {
                AnonymousClass1327 anonymousClass1327 = this.g;
                if (anonymousClass1327 != null && anonymousClass1327.LIZLLL()) {
                    return;
                }
            } else {
                return;
            }
        }
        C131T c131t = this.h;
        if (c131t != null && c131t.LIZIZ && !c131t.LJIIIZ) {
            c131t.LJIIJ.LIZ = System.currentTimeMillis();
        }
        if (z) {
            AnonymousClass1327 anonymousClass13272 = this.g;
            if (anonymousClass13272 != null) {
                anonymousClass13272.LJFF();
            }
        } else {
            AnonymousClass1327 anonymousClass13273 = this.g;
            if (anonymousClass13273 != null) {
                anonymousClass13273.LJ();
            }
        }
        C131T c131t2 = this.h;
        if (c131t2 != null && c131t2.LIZIZ && !c131t2.LJIIIZ) {
            c131t2.LJIIIZ = true;
            c131t2.LJIIJJI = 0;
            c131t2.LJIIJ.LIZIZ = System.currentTimeMillis();
        }
        this.f4039m = true;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJFF(SmartServiceConfig smartServiceConfig) {
        SmartSceneConfig smartSceneConfigLJIIJJI;
        Boolean boolValueOf;
        boolean z;
        if (this.f) {
            return;
        }
        boolean z2 = true;
        this.f = true;
        this.b = smartServiceConfig;
        if (smartServiceConfig != null) {
            smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(smartServiceConfig);
            if (smartSceneConfigLJIIJJI != null && !smartSceneConfigLJIIJJI.getDisable()) {
                PortraitFilterConfig filters = smartSceneConfigLJIIJJI.getFilters();
                if (filters != null) {
                    boolean useInInit = filters.getUseInInit();
                    PortraitFilterConfig.Companion.getClass();
                    z = !C1760140vnN.LIZ(filters);
                    if (useInInit && z) {
                        return;
                    }
                } else {
                    z = false;
                }
                this.g = new AnonymousClass1327(smartSceneConfigLJIIJJI, this.c);
                if (enable()) {
                    MLDataCenterService.Companion.getClass();
                    IMLDataCenterService iMLDataCenterService = C19940212tJ.LIZ;
                    iMLDataCenterService.addSceneModelConfig(smartServiceConfig);
                    SmartServiceConfig batchCommonFeaturesServiceConfig = smartSceneConfigLJIIJJI.getBatchCommonFeaturesServiceConfig();
                    if (batchCommonFeaturesServiceConfig != null) {
                        iMLDataCenterService.addSceneModelConfig(batchCommonFeaturesServiceConfig);
                    }
                    if (smartSceneConfigLJIIJJI.enableMonitor()) {
                        String scene = this.c;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        ConcurrentHashMap<String, C131T> concurrentHashMap = C131T.LJJIFFI;
                        C131T c131t = concurrentHashMap.get(scene);
                        if (c131t == null) {
                            c131t = new C131T(scene);
                            c131t.LIZIZ = true;
                            boolean z3 = C20011013Bh.LIZ;
                            concurrentHashMap.put(scene, c131t);
                        }
                        this.h = c131t;
                        String strLJIIIZ = C199875132g.LJIIIZ(smartSceneConfigLJIIJJI);
                        if (strLJIIIZ == null) {
                            strLJIIIZ = "";
                        }
                        c131t.LJII = strLJIIIZ;
                        c131t.LIZJ = C200069139s.LIZJ;
                        c131t.LIZLLL = C200069139s.LIZLLL;
                        SmartSceneMonitorConfig monitor = smartSceneConfigLJIIJJI.getMonitor();
                        if (monitor != null) {
                            c131t.LIZJ = monitor.getInitRate();
                            c131t.LIZLLL = monitor.getRunRate();
                            c131t.LJ = monitor.getReportInputs();
                            c131t.LJFF = monitor.getReportInputMap();
                        }
                    }
                    OneSmartDataTrackConfig track = smartSceneConfigLJIIJJI.getTrack();
                    if (track != null) {
                        this.j = track;
                        if (track.getPredict() == null) {
                            track.setPredict(smartSceneConfigLJIIJJI.getFeatures());
                        }
                        if (track.getReal() == null) {
                            track.setReal(smartSceneConfigLJIIJJI.getRealConfig());
                        }
                        SmartDataTrackerService.Companion.getClass();
                        C131S.LIZ.configOneNewTrack(track);
                    }
                    this.o = smartSceneConfigLJIIJJI.getResultToFeedInfo();
                    this.p = smartSceneConfigLJIIJJI.getResultToPortrait();
                    this.n = smartSceneConfigLJIIJJI.getTrackIgnoreOut();
                    int preloadEnvDelay = smartSceneConfigLJIIJJI.getPreloadEnvDelay();
                    if (preloadEnvDelay >= 0 && !z) {
                        C20010613Bd.LIZJ(preloadEnvDelay, new Runnable() { // from class: X.131c
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJIJ(false);
                            }
                        });
                    }
                    final TriggerConfig runTriggerConfig = smartSceneConfigLJIIJJI.getRunTriggerConfig();
                    if (runTriggerConfig != null) {
                        C20010613Bd.LIZJ(128L, new Runnable() { // from class: X.131i
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str = this.a.c;
                                TriggerConfig triggerConfig = runTriggerConfig;
                                if (str != null && triggerConfig != null) {
                                    InterfaceC19961212wh interfaceC19961212wh = new InterfaceC19961212wh(str, triggerConfig) { // from class: X.12wf
                                        public final String LIZ;
                                        public SmartService LIZIZ;
                                        public boolean LIZJ;

                                        {
                                            Intrinsics.checkNotNullParameter(str, "serviceName");
                                            Intrinsics.checkNotNullParameter(triggerConfig, "runTriggerConfig");
                                            String serviceName = triggerConfig.getServiceName();
                                            serviceName = serviceName != null ? serviceName : str;
                                            this.LIZ = serviceName;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("ml#");
                                            sb.append(serviceName);
                                            StringBuilderCache.release(sb);
                                        }

                                        @Override // X.InterfaceC19961212wh
                                        public final void LIZ(final TriggerConfig trigger, final TriggerEvent event, final C19948512ue c19948512ue) {
                                            Intrinsics.checkNotNullParameter(trigger, "trigger");
                                            Intrinsics.checkNotNullParameter(event, "event");
                                            if (!this.LIZJ) {
                                                this.LIZIZ = SmartServiceManager.Companion.instance().getService(this.LIZ);
                                                this.LIZJ = true;
                                            }
                                            SmartService smartService = this.LIZIZ;
                                            if (smartService != null) {
                                                final SmartInputData smartInputData = new SmartInputData(0, 1, null);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(event.getEvent());
                                                sb.append('#');
                                                sb.append(event.getRunTimes());
                                                smartInputData.LIZ = StringBuilderCache.release(sb);
                                                C19946012uF.LIZ(new Runnable() { // from class: X.12wd
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C19960612wb.LIZ(trigger, event, c19948512ue, smartInputData);
                                                    }
                                                });
                                                if (event.getSync()) {
                                                    smartService.runSync(smartInputData);
                                                } else {
                                                    smartService.LJIIJJI(event.getDelay(), smartInputData, new SmartService.Callback() { // from class: X.12wg
                                                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                                        public final void onSmartResult(SmartOutputData smartOutputData) {
                                                            getClass();
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                    };
                                    SmartTriggerService.Companion.getClass();
                                    C199852131j.LIZ.addTrigger(triggerConfig, interfaceC19961212wh);
                                }
                            }
                        });
                    }
                }
            }
        } else {
            smartSceneConfigLJIIJJI = null;
        }
        if (C20011013Bh.LIZ) {
            String str = this.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configService config:");
            sb.append(smartServiceConfig);
            sb.append(" enable:");
            sb.append(enable());
            sb.append(" enableMonitor:");
            if (smartSceneConfigLJIIJJI != null) {
                boolValueOf = Boolean.valueOf(smartSceneConfigLJIIJJI.enableMonitor());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(" mixRunner:");
            sb.append(this.g);
            sb.append(" trackNotNull:");
            if (this.j == null) {
                z2 = false;
            }
            sb.append(z2);
            C20011013Bh.LIZJ(str, StringBuilderCache.release(sb), null);
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final C19948512ue LIZLLL(String method, C19948512ue c19948512ue) {
        AnonymousClass1327 anonymousClass1327;
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(method, "getSmartRunner") && (anonymousClass1327 = this.g) != null) {
            C19948512ue c19948512ue2 = new C19948512ue();
            c19948512ue2.LJIIJJI(anonymousClass1327, "result");
            return c19948512ue2;
        }
        return null;
    }

    public final void LJIJI(SmartInputData smartInputData, SmartOutputData smartOutputData) throws JSONException {
        Object objLIZ;
        String string;
        if (this.o > 0 || this.p > 0) {
            Aweme awemeLIZ = C199875132g.LIZ(smartInputData);
            if ((awemeLIZ == null || (objLIZ = awemeLIZ.getAid()) == null) && (objLIZ = smartInputData.LIZ("awemeId")) == null) {
                objLIZ = smartInputData.LIZ("aweme_id");
            }
            String str = this.c;
            if (objLIZ != null) {
                string = objLIZ.toString();
            } else {
                string = null;
            }
            C19938812t5.LIZIZ(str, smartOutputData, string, this.o, this.p);
        }
    }

    public final SmartOutputData LJIILLIIL(SmartInputData smartInputData, boolean z) {
        SmartSceneConfig smartSceneConfigLJIIJJI;
        try {
            if (smartInputData == null) {
                return new SmartOutputData(-3);
            }
            AnonymousClass1327 anonymousClass1327 = this.g;
            if (anonymousClass1327 == null) {
                return new SmartOutputData(-1);
            }
            if (z && !anonymousClass1327.LJIIIIZZ()) {
                return new SmartOutputData(-102);
            }
            if (!anonymousClass1327.LIZJ()) {
                this.k++;
                if (C20011013Bh.LIZ) {
                    C20011013Bh.LIZJ(this.e, "beforeRunCheck skip, base env not ready envNotReadyTimes:" + this.k, null);
                }
                return new SmartOutputData(-2);
            }
            if (this.l > 32) {
                if (C20011013Bh.LIZ) {
                    C20011013Bh.LIZJ(this.e, "beforeRunCheck skip, continues failed failTimes:" + this.l, null);
                }
                return new SmartOutputData(-7);
            }
            if (C19947012uP.LIZ) {
                if (C20011013Bh.LIZ) {
                    C20011013Bh.LIZJ(this.e, "beforeRunCheck skip, globalDisable", null);
                }
                return new SmartOutputData(-103);
            }
            SmartServiceConfig smartServiceConfig = this.b;
            if (smartServiceConfig != null) {
                smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(smartServiceConfig);
            } else {
                smartSceneConfigLJIIJJI = null;
            }
            if (!C19947012uP.LIZIZ(smartSceneConfigLJIIJJI)) {
                return null;
            }
            if (C20011013Bh.LIZ) {
                C20011013Bh.LIZJ(this.e, "beforeRunCheck skip, highDowngrade " + C19947012uP.LIZ(), null);
            }
            SmartOutputData smartOutputData = new SmartOutputData(-104);
            smartOutputData.LIZLLL(C19947012uP.LIZ(), "degrade_key");
            return smartOutputData;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.inf1.sma30", "beruch", "java/lang/Throwable", ProfileManager.VERSION);
            C20011013Bh.LIZJ(this.e, "beforeRunCheck skip, error", th);
            return new SmartOutputData(-6);
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartOutputData smartOutputDataLJIILLIIL = LJIILLIIL(smartInputData, true);
        if (smartOutputDataLJIILLIIL != null) {
            C131T c131t = this.h;
            if (c131t != null) {
                c131t.LJI();
            }
            C131T c131t2 = this.h;
            if (c131t2 != null && c131t2.LIZIZ) {
                c131t2.LJIILJJIL.LIZIZ = System.currentTimeMillis();
            }
            if (callback != null) {
                callback.onSmartResult(smartOutputDataLJIILLIIL);
            }
            C131T c131t3 = this.h;
            if (c131t3 != null) {
                c131t3.LJII(smartInputData, smartOutputDataLJIILLIIL, this.g);
                return;
            }
            return;
        }
        C20011913Bq.LIZIZ(j, new Runnable() { // from class: X.131b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C131T c131t4 = this.a.h;
                if (c131t4 != null) {
                    c131t4.LJI();
                }
                this.a.LJIIZILJ(true, smartInputData, callback);
            }
        });
    }

    public final void LJIIZILJ(final boolean z, final SmartInputData smartInputData, final SmartService.Callback callback) throws JSONException {
        final long jCurrentTimeMillis;
        String scene;
        AnonymousClass1327 anonymousClass1327 = this.g;
        if (anonymousClass1327 == null || smartInputData == null) {
            return;
        }
        try {
            LJIJ(true);
            if (!anonymousClass1327.LIZLLL()) {
                this.k++;
                if (C20011013Bh.LIZ) {
                    String str = this.e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doRun asyncMode:");
                    sb.append(z);
                    sb.append(" skip, env not ready envNotReadyTimes:");
                    sb.append(this.k);
                    C20011013Bh.LIZJ(str, StringBuilderCache.release(sb), null);
                }
                LJIILJJIL(z, smartInputData, new SmartOutputData(-2), callback);
                return;
            }
            OneSmartDataTrackConfig oneSmartDataTrackConfig = this.j;
            if (oneSmartDataTrackConfig != null && oneSmartDataTrackConfig.getRunTriggerType() == 0) {
                OneSmartDataTrackConfig oneSmartDataTrackConfig2 = this.j;
                if (oneSmartDataTrackConfig2 != null) {
                    scene = oneSmartDataTrackConfig2.getScene();
                } else {
                    scene = null;
                }
                C19973112yc.LIZIZ(scene, smartInputData);
            }
            C131T c131t = this.h;
            if (c131t != null) {
                c131t.LJ(0, null);
            }
            C131T c131t2 = this.h;
            if (c131t2 != null && c131t2.LIZIZ) {
                c131t2.LJIILIIL.LIZ = System.currentTimeMillis();
            }
            MLDataCenterService.Companion.getClass();
            C19940212tJ.LIZ.fillFeatures(this.b, smartInputData);
            C131T c131t3 = this.h;
            if (c131t3 != null && c131t3.LIZIZ) {
                c131t3.LJIILIIL.LIZIZ = System.currentTimeMillis();
            }
            boolean z2 = C20011013Bh.LIZ;
            if (z2) {
                String str2 = this.e;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doRun asyncMode:");
                sb2.append(z);
                sb2.append(" extInputs.importantMap:");
                sb2.append(smartInputData.importantMap());
                sb2.append(" extInputs.inputMap.size:");
                sb2.append(smartInputData.LIZLLL().size());
                C20011013Bh.LIZJ(str2, StringBuilderCache.release(sb2), null);
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            if (z) {
                anonymousClass1327.LJI(smartInputData, new SmartService.Callback() { // from class: X.131Y
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) throws JSONException {
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            String str3 = this.e;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("doRun async end, trackIgnoreOut:");
                            sb3.append(this.n);
                            sb3.append(" cost:");
                            sb3.append(jCurrentTimeMillis2);
                            sb3.append(" result:");
                            sb3.append(smartOutputData);
                            C20011013Bh.LIZ(str3, StringBuilderCache.release(sb3));
                        }
                        this.LJIILL(z, smartInputData, smartOutputData, callback);
                    }
                });
                return;
            }
            SmartOutputData smartOutputDataLJII = anonymousClass1327.LJII(smartInputData);
            if (z2) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String str3 = this.e;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("doRun sync end, trackIgnoreOut:");
                sb3.append(this.n);
                sb3.append(" cost:");
                sb3.append(jCurrentTimeMillis2);
                sb3.append(" result:");
                sb3.append(smartOutputDataLJII);
                C20011013Bh.LIZ(str3, StringBuilderCache.release(sb3));
            }
            LJIILL(z, smartInputData, smartOutputDataLJII, callback);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.inf1.sma30", "doru", "java/lang/Throwable", ProfileManager.VERSION);
            C20011013Bh.LIZIZ().LIZIZ(this.e, "doRun error:");
            LJIILJJIL(z, smartInputData, new SmartOutputData(-6), callback);
        }
    }

    public final void LJIILJJIL(boolean z, final SmartInputData smartInputData, final SmartOutputData smartOutputData, SmartService.Callback callback) throws JSONException {
        C131T c131t = this.h;
        if (c131t != null && c131t.LIZIZ) {
            c131t.LJIILJJIL.LIZIZ = System.currentTimeMillis();
        }
        if (callback != null) {
            callback.onSmartResult(smartOutputData);
        }
        if (z) {
            LJIJI(smartInputData, smartOutputData);
            C131T c131t2 = this.h;
            if (c131t2 != null) {
                c131t2.LJII(smartInputData, smartOutputData, this.g);
                return;
            }
            return;
        }
        C20011913Bq.LIZIZ(32L, new Runnable() { // from class: X.131a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJIJI(smartInputData, smartOutputData);
                C131X c131x = this.a;
                C131T c131t3 = c131x.h;
                if (c131t3 != null) {
                    c131t3.LJII(smartInputData, smartOutputData, c131x.g);
                }
            }
        });
    }

    public final void LJIILL(boolean z, SmartInputData smartInputData, SmartOutputData smartOutputData, SmartService.Callback callback) throws JSONException {
        if (smartOutputData != null && smartOutputData.success()) {
            this.l = 0;
        } else {
            this.l++;
        }
        this.i = smartOutputData;
        if (this.n) {
            this.i = new SmartOutputData(-105);
        }
        LJIILJJIL(z, smartInputData, this.i, callback);
    }
}
