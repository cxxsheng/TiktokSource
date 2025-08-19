package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feature.ab.ActionStaFeatureConfig;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.ml.feature.portrait.urgency.UrgencyPortraitConfig;
import com.ss.android.ugc.aweme.ml.infra.init.LaunchInitTaskImpl;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12u0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19944512u0 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    @JvmStatic
    public static final void LIZ(int i) {
        int i2;
        int i3;
        LaunchInitTaskImpl.LIZIZ("task_helper");
        if (C19947012uP.LIZ) {
            return;
        }
        int i4 = 0;
        if (!LIZ) {
            LIZ = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                C19944812u3.LIZ = new InterfaceC19945112u6() { // from class: X.12u4
                };
                C19946012uF.LIZ(new Runnable() { // from class: X.12sX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MLCommonService.Companion.getClass();
                        C03W1.LIZ.checkAndInit();
                    }
                });
                C19946012uF.LIZ(new Runnable() { // from class: X.12sy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C19937812sv.LIZ("launch");
                    }
                });
                TeenQualityServiceProxy.INSTANCE.LIZIZ();
                C19946012uF.LIZ(new Runnable() { // from class: X.12sP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C19946012uF.LIZ(new Runnable() { // from class: X.12ri
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z = true;
                                UrgencyPortraitConfig urgencyPortraitConfig = (UrgencyPortraitConfig) ABManager.getInstance().getValueSafely(true, "urgency_portrait_config", 31744, UrgencyPortraitConfig.class, null);
                                if (urgencyPortraitConfig != null && urgencyPortraitConfig.getEnable()) {
                                    JsonObject events = urgencyPortraitConfig.getEvents();
                                    if (events != null) {
                                        for (Map.Entry<String, JsonElement> entry : events.entrySet()) {
                                            if (entry.getValue().getAsInt() == 1) {
                                                C19930212rh.LIZIZ.put(entry.getKey(), new C19930112rg());
                                            }
                                        }
                                    }
                                    boolean z2 = !C19930212rh.LIZIZ.isEmpty();
                                    C19930212rh.LIZ = z2;
                                    if (!z2 || !urgencyPortraitConfig.getEnableWorm()) {
                                        z = false;
                                    }
                                    C19930212rh.LIZJ = z;
                                }
                            }
                        });
                    }
                });
                C19946012uF.LIZ(new Runnable() { // from class: X.12tx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C19946512uK c19946512uK = C19946512uK.a;
                        c19946512uK.LIZ();
                        SmartServiceManager.Companion.instance().LIZ("__inner_back", c19946512uK);
                    }
                });
                C19946012uF.LIZ(new Runnable() { // from class: X.084r
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PortraitCenterService.LJIIJ.getClass();
                        C19929112rW.LIZ();
                    }
                });
                i3 = 0;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.inf1.ini.lau5", "chandinlau", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "checkAndInitLaunch error, please check!!");
                i3 = -2;
            }
            C19944712u2.LIZ = true;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            final long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
            final long j2 = jCurrentTimeMillis2 - MLConstants.LIZ;
            C19944612u1.LIZLLL = j;
            C19944612u1.LJ = j2;
            C19944612u1.LJFF = i3;
            C20011913Bq.LIZIZ(100L, new Runnable() { // from class: X.12sk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MLCommonService.Companion.getClass();
                    IMLCommonService iMLCommonService = C03W1.LIZ;
                    C19948512ue c19948512ue = new C19948512ue();
                    c19948512ue.LJIIJJI(Long.valueOf(j2), "gap");
                    c19948512ue.LJIIJJI(Long.valueOf(j), "cost");
                    iMLCommonService.onNotifyCommonEvent("ml_init_finish_step_launch", c19948512ue);
                }
            });
        }
        if (i >= 2) {
            if (!LIZIZ) {
                LIZIZ = true;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                try {
                    TeenQualityServiceProxy.INSTANCE.LIZIZ();
                    C19946012uF.LIZ(new Runnable() { // from class: X.12sJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19933912sI c19933912sI = C19933112sA.LIZ;
                            if (!c19933912sI.g) {
                                c19933912sI.g = true;
                                C1295350jhi.LJ();
                                c19933912sI.LJII();
                            }
                        }
                    });
                    C19946012uF.LIZ(new Runnable() { // from class: X.12tM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MLDataCenterService.Companion.getClass();
                            C19940212tJ.LIZ.checkAndInit();
                        }
                    });
                    C19946012uF.LIZ(new Runnable() { // from class: X.12tw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19944012tv c19944012tv = C19944012tv.g;
                            c19944012tv.getClass();
                            C19943912tu.b.getClass();
                            if (!C19943912tu.c) {
                                C19943912tu.c = true;
                                C19945512uA.b.getClass();
                                if (!C19945512uA.c) {
                                    C19945512uA.c = true;
                                    if (ABManager.getInstance().getBooleanValue(true, "client_ai_global_his_page_enable", 31744, true) && !C19945512uA.d) {
                                        C19945512uA.d = true;
                                        C595102Dq.LIZ().LJIIJ(C19953012vN.a);
                                    }
                                }
                            }
                            c19944012tv.LJIIJJI("follow", C133U.b);
                            c19944012tv.LJIIJJI("c2_feed", C19949412un.b);
                            c19944012tv.LJIIJJI("commercialize", C19941612tX.b);
                            c19944012tv.LJIIJJI("ecom", C19942112tc.b);
                            c19944012tv.LJIIJJI("related", C19942012tb.b);
                            c19944012tv.LJIIJJI("profile", new C19948612uf() { // from class: X.12tz
                                @Override // X.C19948612uf
                                public final void LIZJ(SmartServiceConfig config) {
                                    Intrinsics.checkNotNullParameter(config, "config");
                                    C19959412wP.b.LIZJ(config);
                                    C19959512wQ.b.LIZJ(config);
                                    C19950312uw.b.LIZJ(config);
                                }

                                @Override // X.C19948612uf
                                public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
                                    Intrinsics.checkNotNullParameter(config, "config");
                                    Intrinsics.checkNotNullParameter(inputData, "inputData");
                                    C19959412wP.b.LIZLLL(config, inputData);
                                    C19959512wQ.b.LIZLLL(config, inputData);
                                    C19950312uw.b.LIZLLL(config, inputData);
                                }

                                @Override // X.C19948612uf
                                public final Object LJFF(String featureName, JSONObject jSONObject) {
                                    Intrinsics.checkNotNullParameter(featureName, "featureName");
                                    C19959412wP.b.getClass();
                                    C19959512wQ.b.getClass();
                                    C19950312uw.b.getClass();
                                    return null;
                                }
                            });
                            c19944012tv.LJIIJJI("action_sta", C19947712uW.b);
                            c19944012tv.LJIIJJI("time_series", new C19948612uf() { // from class: X.12ty
                                @Override // X.C19948612uf
                                public final void LIZJ(SmartServiceConfig config) {
                                    Intrinsics.checkNotNullParameter(config, "config");
                                    C19951412v7.b.LIZJ(config);
                                    C19951512v8.b.LIZJ(config);
                                }

                                @Override // X.C19948612uf
                                public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
                                    Intrinsics.checkNotNullParameter(config, "config");
                                    Intrinsics.checkNotNullParameter(inputData, "inputData");
                                    C19951412v7.b.LIZLLL(config, inputData);
                                    C19951512v8.b.LIZLLL(config, inputData);
                                }
                            });
                            c19944012tv.LJIIJJI("time_window", C19948112ua.b);
                            c19944012tv.LJIIJJI("fanta", C19946112uG.b);
                            c19944012tv.LJIIJJI("feed_aweme", C19940012tH.b);
                            c19944012tv.LJIIJJI("volume", C19949012uj.b);
                            c19944012tv.LJIIJJI("memory", C1277470jEs.b);
                            c19944012tv.LJIIJJI("ddpf", AnonymousClass1354.b);
                        }
                    });
                    C19946012uF.LIZ(new Runnable() { // from class: X.12u8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19945412u9.LIZ.LJIILLIIL();
                        }
                    });
                    C19946012uF.LIZ(new Runnable() { // from class: X.12uY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19947712uW c19947712uW = C19947712uW.b;
                            c19947712uW.getClass();
                            if (C19947712uW.c) {
                                if (!C19948012uZ.LIZIZ) {
                                    C19948012uZ.LIZ = (ActionStaFeatureConfig) ABManager.getInstance().getValueSafely(true, "action_sta_features", 31744, ActionStaFeatureConfig.class, null);
                                    C19948012uZ.LIZIZ = true;
                                }
                                ActionStaFeatureConfig actionStaFeatureConfig = C19948012uZ.LIZ;
                                if (actionStaFeatureConfig != null) {
                                    if (actionStaFeatureConfig.getEnable()) {
                                        C2122608Dd.LIZIZ.getClass();
                                        C2122608Dd.LJ = true;
                                        C2122608Dd.LJFF = actionStaFeatureConfig.getTimeLimit();
                                        for (String str : C19947712uW.f) {
                                            C2122608Dd.LIZIZ.getClass();
                                            C2122608Dd.LJIIIZ(str, true);
                                        }
                                        for (String str2 : C19947712uW.g) {
                                            C2122608Dd.LIZIZ.getClass();
                                            C2122608Dd.LJIIJ(0L, 0L, str2, true);
                                        }
                                        c19947712uW.LJIIJ();
                                    }
                                    C19947712uW.c = false;
                                }
                            }
                        }
                    });
                    C19977112zG.LIZ();
                    i2 = 0;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.inf1.ini.lau5", "chandineme", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th2, "checkAndInitEmergency error, please check!!");
                    i2 = -3;
                }
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                final long j3 = jCurrentTimeMillis4 - jCurrentTimeMillis3;
                final long j4 = jCurrentTimeMillis4 - MLConstants.LIZ;
                C19944612u1.LJI = j3;
                C19944612u1.LJII = j4;
                C19944612u1.LJIIIIZZ = i2;
                C20011913Bq.LIZIZ(100L, new Runnable() { // from class: X.12sj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MLCommonService.Companion.getClass();
                        IMLCommonService iMLCommonService = C03W1.LIZ;
                        C19948512ue c19948512ue = new C19948512ue();
                        c19948512ue.LJIIJJI(Long.valueOf(j4), "gap");
                        c19948512ue.LJIIJJI(Long.valueOf(j3), "cost");
                        iMLCommonService.onNotifyCommonEvent("ml_init_finish_step_emergency", c19948512ue);
                    }
                });
            }
            if (i >= 3 && !LIZJ) {
                LIZJ = true;
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                try {
                    C19977112zG.LIZIZ();
                    C19964312xC.LIZ();
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ml.inf1.ini.lau5", "chandinnoneme", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th3, "checkAndInitNonEmergency error, please check!!");
                    i4 = -4;
                }
                long jCurrentTimeMillis6 = System.currentTimeMillis();
                final long j5 = jCurrentTimeMillis6 - jCurrentTimeMillis5;
                final long j6 = jCurrentTimeMillis6 - MLConstants.LIZ;
                C19944612u1.LJIIIZ = j5;
                C19944612u1.LJIIJ = j6;
                C19944612u1.LJIIJJI = i4;
                if (C200069139s.LIZ("ml_common_service")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Scene.SCENE_SERVICE, "ml_common_service");
                    jSONObject.put("model_name", C19944612u1.LJIIL);
                    jSONObject.put("step1", C19944612u1.LIZ);
                    jSONObject.put("gap1", (int) C19944612u1.LIZIZ);
                    jSONObject.put("step1_suc", C19944612u1.LIZJ);
                    jSONObject.put("step2", (int) C19944612u1.LIZLLL);
                    jSONObject.put("gap2", (int) C19944612u1.LJ);
                    jSONObject.put("step2_suc", C19944612u1.LJFF);
                    jSONObject.put("step3", (int) C19944612u1.LJI);
                    jSONObject.put("gap3", (int) C19944612u1.LJII);
                    jSONObject.put("step3_suc", C19944612u1.LJIIIIZZ);
                    jSONObject.put("step4", (int) C19944612u1.LJIIIZ);
                    jSONObject.put("gap4", (int) C19944612u1.LJIIJ);
                    jSONObject.put("step4_suc", C19944612u1.LJIIJJI);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_init", jSONObject, "com.ss.android.ugc.aweme.ml.infra.monitor.ClientAiInitMonitor", "com.ss.android.ugc.aweme.ml.infra.monitor.ClientAiInitMonitor", "reportInitCost", "()V", "0");
                }
                C20011913Bq.LIZIZ(100L, new Runnable() { // from class: X.12sl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MLCommonService.Companion.getClass();
                        IMLCommonService iMLCommonService = C03W1.LIZ;
                        C19948512ue c19948512ue = new C19948512ue();
                        c19948512ue.LJIIJJI(Long.valueOf(j6), "gap");
                        c19948512ue.LJIIJJI(Long.valueOf(j5), "cost");
                        iMLCommonService.onNotifyCommonEvent("ml_init_finish_step_all", c19948512ue);
                    }
                });
            }
        }
    }
}
