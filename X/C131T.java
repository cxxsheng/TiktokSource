package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.SmartTriggerService;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.android.ugc.aweme.ml.infra.TriggerEventType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.131T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131T {
    public static final ConcurrentHashMap<String, C131T> LJJIFFI = new ConcurrentHashMap<>();
    public final String LIZ;
    public boolean LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final C131W LJIIJ;
    public int LJIIJJI;
    public final C131W LJIIL;
    public final C131W LJIILIIL;
    public final C131W LJIILJJIL;
    public ConcurrentHashMap<String, Object> LJIILL;
    public boolean LJIILLIIL;
    public InterfaceC19961812wn LJIIZILJ;
    public SmartSceneConfig LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public final LinkedList<C131V> LJIL;
    public boolean LJJ;
    public String LJJI;

    public final ConcurrentHashMap<String, Object> LIZLLL() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LJIILL;
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap2 = new ConcurrentHashMap<>();
        this.LJIILL = concurrentHashMap2;
        return concurrentHashMap2;
    }

    public final void LJI() {
        if (!this.LIZIZ) {
            return;
        }
        this.LJIIL.LIZ = System.currentTimeMillis();
        this.LJI++;
    }

    public final void LIZ() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.LJIL) {
            Iterator<C131V> it = this.LJIL.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C131V next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                jSONArray.put(LIZJ(next));
            }
        }
        if (jSONArray.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ml_monitor_run_");
            sb.append(this.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C199926134f.LJIILIIL(strRelease, string);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ml_monitor_run_");
        sb2.append(this.LIZ);
        C199926134f.LJIIIIZZ(StringBuilderCache.release(sb2));
    }

    public static JSONObject LIZJ(C131V c131v) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("waitType", c131v.LIZLLL);
        jSONObject.put("waitCount", c131v.LJ);
        jSONObject.put("runKey", C199875132g.LJIIJ(c131v.LIZIZ));
        jSONObject.put("data", c131v.LIZJ);
        jSONObject.put("appStartTime", c131v.LJI);
        jSONObject.put("appColdStartTime", c131v.LJII);
        jSONObject.put("exitCount", c131v.LJIIIZ);
        return jSONObject;
    }

    public C131T(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(scene);
        StringBuilderCache.release(sb);
        this.LIZIZ = C20011013Bh.LIZ;
        this.LJII = "";
        this.LJIIJ = new C131W();
        this.LJIIL = new C131W();
        this.LJIILIIL = new C131W();
        this.LJIILJJIL = new C131W();
        this.LJIL = new LinkedList<>();
        this.LJJI = scene;
    }

    public final void LJ(int i, C19948512ue c19948512ue) {
        SmartSceneConfig smartSceneConfig;
        TriggerEvent triggerEvent;
        if (this.LJIIZILJ == null || (smartSceneConfig = this.LJIJ) == null || smartSceneConfig.getRealTriggerType() != i) {
            return;
        }
        if (c19948512ue == null) {
            c19948512ue = new C19948512ue();
        }
        if (i != 0) {
            if (i != 200) {
                triggerEvent = new TriggerEvent(String.valueOf(i), TriggerEventType.CUSTOM);
            } else {
                TriggerEvent.Companion.getClass();
                triggerEvent = TriggerEvent.TRIGGER_BY_CUSTOM;
            }
        } else {
            TriggerEvent.Companion.getClass();
            triggerEvent = TriggerEvent.TRIGGER_BY_PREDICT_RUN;
        }
        String strLJIIIZ = c19948512ue.LJIIIZ("real_trigger_event");
        if (Intrinsics.areEqual(strLJIIIZ, "app_restart")) {
            triggerEvent = new TriggerEvent(strLJIIIZ, TriggerEventType.SMART_EVENT);
        }
        LJFF(triggerEvent, c19948512ue);
    }

    public final boolean LIZIZ(JSONObject jSONObject, SmartInputData smartInputData) {
        SmartSceneConfig smartSceneConfig;
        TriggerConfig realTriggerConfig;
        final TriggerEvent runAfterEvent;
        Object objLIZ;
        JsonElement jsonElement;
        String asString;
        if (this.LJIIZILJ == null || smartInputData == null || (smartSceneConfig = this.LJIJ) == null) {
            return false;
        }
        C131V c131v = new C131V(smartSceneConfig, smartInputData, jSONObject);
        synchronized (this.LJIL) {
            if (this.LJIL.size() > 64) {
                this.LJIL.clear();
            }
            this.LJIL.addLast(c131v);
        }
        if (this.LJIJJ) {
            LIZ();
        }
        TriggerConfig realTriggerConfig2 = smartSceneConfig.getRealTriggerConfig();
        if (realTriggerConfig2 != null && realTriggerConfig2.getRunAfterEvent() != null && (realTriggerConfig = c131v.LIZ.getRealTriggerConfig()) != null && (runAfterEvent = realTriggerConfig.getRunAfterEvent()) != null) {
            final C19948512ue c19948512ue = new C19948512ue();
            SmartInputData smartInputData2 = c131v.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(runAfterEvent.getEvent());
            sb.append('#');
            sb.append(smartInputData2.LIZ);
            c19948512ue.LJIIJJI(StringBuilderCache.release(sb), "runKey");
            List<String> fieldList = runAfterEvent.getFieldList();
            if (fieldList != null) {
                for (String str : fieldList) {
                    Object objLIZ2 = smartInputData2.LIZ(str);
                    if (objLIZ2 != null) {
                        JsonObject fieldNameMap = runAfterEvent.getFieldNameMap();
                        if (fieldNameMap != null && (jsonElement = fieldNameMap.get(str)) != null && (asString = jsonElement.getAsString()) != null) {
                            str = asString;
                        }
                        c19948512ue.LJIIJJI(objLIZ2, str);
                    }
                }
            }
            c19948512ue.LJIIJJI(Integer.valueOf(c131v.hashCode()), "_predict_hash_code");
            Aweme awemeLIZ = C199875132g.LIZ(smartInputData2);
            if ((awemeLIZ != null && (objLIZ = awemeLIZ.getAid()) != null) || (objLIZ = smartInputData2.LIZ("awemeId")) != null || (objLIZ = smartInputData2.LIZ("aweme_id")) != null) {
                c19948512ue.LJIIJJI(objLIZ, "_predict_aweme_id");
            }
            C20011913Bq.LIZIZ(runAfterEvent.getDelay(), new Runnable() { // from class: X.12wi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (runAfterEvent.getOnlyRunInFront() && AppMonitor.INSTANCE.isAppBackground()) {
                        return;
                    }
                    this.LJFF(runAfterEvent, c19948512ue);
                }
            });
            return true;
        }
        return true;
    }

    public final void LJIIIIZZ(SmartSceneConfig sceneConfig, InterfaceC19961812wn injector) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        Intrinsics.checkNotNullParameter(injector, "injector");
        if (this.LJIILLIIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPredictTruthInterceptor ignore as hasSet ");
            sb.append(injector.getClass().getSimpleName());
            StringBuilderCache.release(sb);
            return;
        }
        this.LJIILLIIL = true;
        this.LJIJ = sceneConfig;
        if (sceneConfig.getRealTriggerType() == -100 && sceneConfig.getRealTriggerConfig() == null) {
            return;
        }
        sceneConfig.setRealTriggerConfig(C19958612wH.LIZ(sceneConfig.getRealTriggerType(), sceneConfig.getRealTriggerConfig()));
        this.LJIIZILJ = injector;
        final TriggerConfig realTriggerConfig = sceneConfig.getRealTriggerConfig();
        if (realTriggerConfig != null) {
            C20010613Bd.LIZJ(256L, new Runnable() { // from class: X.131h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C131T c131tLIZ;
                    String str = this.a.LIZ;
                    TriggerConfig triggerConfig = realTriggerConfig;
                    if (str != null && triggerConfig != null && (c131tLIZ = C19951012v3.LIZ(str)) != null) {
                        InterfaceC19961212wh interfaceC19961212wh = new InterfaceC19961212wh(c131tLIZ, str, triggerConfig) { // from class: X.12wc
                            public final C131T LIZ;

                            {
                                Intrinsics.checkNotNullParameter(c131tLIZ, "monitor");
                                Intrinsics.checkNotNullParameter(str, "serviceName");
                                Intrinsics.checkNotNullParameter(triggerConfig, "realTriggerConfig");
                                this.LIZ = c131tLIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("ml#");
                                sb2.append(str);
                                StringBuilderCache.release(sb2);
                            }

                            @Override // X.InterfaceC19961212wh
                            public final void LIZ(TriggerConfig trigger, TriggerEvent event, C19948512ue c19948512ue) {
                                C19948512ue c19948512ue2;
                                Iterable<String> fieldList;
                                JsonElement jsonElement;
                                String asString;
                                Intrinsics.checkNotNullParameter(trigger, "trigger");
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (c19948512ue == null) {
                                    c19948512ue2 = new C19948512ue();
                                } else {
                                    c19948512ue2 = c19948512ue;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(event.getEvent());
                                sb2.append('#');
                                sb2.append(event.getRunTimes());
                                c19948512ue2.LJIIJJI(StringBuilderCache.release(sb2), "runKey");
                                c19948512ue2.LJIIJJI(Integer.valueOf(trigger.getTriggerTimes()), "all_trigger_times");
                                c19948512ue2.LJIIJJI(Integer.valueOf(event.getRunTimes()), "cur_event_trigger_times");
                                c19948512ue2.LJIIJJI(event.getEvent(), "cur_trigger_event_name");
                                c19948512ue2.LJIIJJI(event.getType().toString(), "cur_trigger_event_type");
                                long jCurrentTimeMillis = 0;
                                if (trigger.getLastTriggerTime() > 0) {
                                    jCurrentTimeMillis = System.currentTimeMillis() - trigger.getLastTriggerTime();
                                }
                                c19948512ue2.LJIIJJI(Long.valueOf(jCurrentTimeMillis), "last_run_gap");
                                String fields = event.getFields();
                                if (c19948512ue != null && fields != null) {
                                    if (Intrinsics.areEqual(fields, "all")) {
                                        fieldList = c19948512ue.LIZ();
                                    } else {
                                        fieldList = event.getFieldList();
                                    }
                                    if (fieldList != null) {
                                        for (String str2 : fieldList) {
                                            Object objLIZIZ = c19948512ue.LIZIZ(str2);
                                            if (objLIZIZ != null) {
                                                JsonObject fieldNameMap = event.getFieldNameMap();
                                                if (fieldNameMap != null && (jsonElement = fieldNameMap.get(str2)) != null && (asString = jsonElement.getAsString()) != null) {
                                                    str2 = asString;
                                                }
                                                c19948512ue.LJIIJJI(objLIZIZ, str2);
                                            }
                                        }
                                    }
                                }
                                this.LIZ.LJFF(event, c19948512ue2);
                            }
                        };
                        SmartTriggerService.Companion.getClass();
                        C199852131j.LIZ.addTrigger(triggerConfig, interfaceC19961212wh);
                    }
                }
            });
        }
        SmartSceneMonitorConfig monitor = sceneConfig.getMonitor();
        if (monitor != null) {
            this.LJIJI = monitor.getNeedWait();
            this.LJIJJ = monitor.getNeedSave();
        }
        InputFeaturesConfig realConfig = sceneConfig.getRealConfig();
        if (realConfig != null) {
            if (realConfig.getFeatureFilterKeys() == null && sceneConfig.getRealFeatureKeys() != null) {
                realConfig.setFeatureFilterKeys(sceneConfig.getRealFeatureKeys());
            }
            SmartServiceConfig realTrackServiceConfig = sceneConfig.getRealTrackServiceConfig();
            if (realTrackServiceConfig != null) {
                MLDataCenterService.Companion.getClass();
                C19940212tJ.LIZ.addSceneModelConfig(realTrackServiceConfig);
            }
        }
        this.LJIJJLI = sceneConfig.getRealUnique();
        OneSmartDataTrackConfig track = sceneConfig.getTrack();
        if (track != null) {
            if (track.getRealTriggerType() == 1) {
                this.LJJ = true;
            }
            String scene = track.getScene();
            if (scene == null) {
                scene = this.LIZ;
            }
            this.LJJI = scene;
        }
        if (this.LJIJJ) {
            SmartSceneConfig smartSceneConfig = this.LJIJ;
            if (smartSceneConfig != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ml_monitor_run_");
                sb2.append(this.LIZ);
                String strLJFF = C199926134f.LJFF(StringBuilderCache.release(sb2));
                if (!TextUtils.isEmpty(strLJFF)) {
                    try {
                        synchronized (this.LJIL) {
                            JSONArray jSONArray = new JSONArray(strLJFF);
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i);
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                if (jSONObjectOptJSONObject != null) {
                                    SmartInputData smartInputData = new SmartInputData(0, 1, null);
                                    smartInputData.LIZ = jSONObject.optString("runKey");
                                    C131V c131v = new C131V(smartSceneConfig, smartInputData, jSONObjectOptJSONObject);
                                    c131v.LIZLLL = jSONObject.optInt("waitType");
                                    c131v.LJ = jSONObject.optInt("waitCount");
                                    c131v.LJI = jSONObject.optLong("appStartTime");
                                    c131v.LJII = jSONObject.optLong("appColdStartTime");
                                    c131v.LJIIIZ = jSONObject.optInt("exitCount");
                                    c131v.LJIIIIZZ = true;
                                    this.LJIL.addLast(c131v);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("checkAndLoadCache scene:");
                                    sb3.append(this.LIZ);
                                    sb3.append(" add cacheItem:");
                                    sb3.append(c131v);
                                    StringBuilderCache.release(sb3);
                                }
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("checkAndLoadCache scene:");
                            sb4.append(this.LIZ);
                            sb4.append(" cache:");
                            sb4.append(this.LJIL.size());
                            sb4.append('-');
                            sb4.append(this.LJIL);
                            StringBuilderCache.release(sb4);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.inf1.mon.sma18", "chandloca", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            if (!this.LJIJI && this.LJIL.size() > 0) {
                C19948512ue c19948512ue = new C19948512ue();
                c19948512ue.LJIIJJI(Boolean.TRUE, "is_cold_restart_report");
                TriggerEvent.Companion.getClass();
                LJFF(TriggerEvent.TRIGGER_SAVE_NOWAIT_REPORT, c19948512ue);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0123 A[Catch: all -> 0x0226, TryCatch #0 {, blocks: (B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:46:0x00e6, B:75:0x0149, B:77:0x014f, B:81:0x017f, B:85:0x0194, B:89:0x01a4, B:91:0x01cc, B:92:0x01d7, B:93:0x01e8, B:51:0x00f6, B:54:0x0100, B:57:0x0108, B:59:0x0110, B:61:0x011d, B:64:0x0123, B:66:0x0127, B:69:0x012d, B:71:0x013a, B:72:0x0140, B:94:0x020c, B:96:0x0214, B:97:0x021d, B:99:0x0221), top: B:105:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014f A[Catch: all -> 0x0226, TryCatch #0 {, blocks: (B:41:0x00c2, B:42:0x00cd, B:44:0x00d3, B:46:0x00e6, B:75:0x0149, B:77:0x014f, B:81:0x017f, B:85:0x0194, B:89:0x01a4, B:91:0x01cc, B:92:0x01d7, B:93:0x01e8, B:51:0x00f6, B:54:0x0100, B:57:0x0108, B:59:0x0110, B:61:0x011d, B:64:0x0123, B:66:0x0127, B:69:0x012d, B:71:0x013a, B:72:0x0140, B:94:0x020c, B:96:0x0214, B:97:0x021d, B:99:0x0221), top: B:105:0x00c2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.ml.infra.TriggerEvent r21, X.C19948512ue r22) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C131T.LJFF(com.ss.android.ugc.aweme.ml.infra.TriggerEvent, X.12ue):void");
    }

    public final void LJII(final SmartInputData smartInputData, final SmartOutputData smartOutputData, final AnonymousClass1327 anonymousClass1327) {
        if (!this.LIZIZ) {
            return;
        }
        this.LJIIL.LIZIZ = System.currentTimeMillis();
        C19946012uF.LIZ(new Runnable() { // from class: X.131U
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 574
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C131U.run():void");
            }
        });
    }
}
