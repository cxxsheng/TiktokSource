package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dpf.experiment.ExpMapInjectAB;
import com.ss.android.ugc.aweme.dpf.experiment.StatsConfigAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C843303Bc {
    public static final C843303Bc LIZ = new C843303Bc();

    public final void onEvent(final String scenarioName, final int i, final String scenarioTrigger, final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(scenarioName, "scenarioName");
        Intrinsics.checkNotNullParameter(scenarioTrigger, "scenarioTrigger");
        if (!((Boolean) StatsConfigAB.LIZJ.getValue()).booleanValue()) {
            Lazy lazy = StatsConfigAB.LIZIZ;
            if (!((C843203Bb) lazy.getValue()).LIZ() || Random.Default.nextFloat() >= ((C843203Bb) lazy.getValue()).LIZJ()) {
                return;
            }
        }
        C0H2B.LJI().post(new Runnable() { // from class: X.01aR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("scenario_duration", i);
                jSONObject2.put("scenario_trigger", scenarioTrigger);
                jSONObject2.put(Scene.SCENE_SERVICE, scenarioName);
                String scenarioName2 = scenarioName;
                Map<String, Object> map2 = map;
                JsonObject jsonObject = ExpMapInjectAB.LIZ;
                Intrinsics.checkNotNullParameter(scenarioName2, "scenarioName");
                JsonElement jsonElement = ((JsonObject) ExpMapInjectAB.LIZIZ.getValue()).get(scenarioName2);
                if (jsonElement != null) {
                    ArrayList arrayList = new ArrayList();
                    JsonArray asJsonArray = jsonElement.getAsJsonArray();
                    if (asJsonArray != null) {
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        while (it.hasNext()) {
                            JsonElement next = it.next();
                            try {
                                if (!(next instanceof JsonNull)) {
                                    String asString = next.getAsString();
                                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                                    if (StringsKt__StringsJVMKt.startsWith$default(asString, "0x", false, 2, null)) {
                                        String asString2 = next.getAsString();
                                        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                                        arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.removePrefix(asString2, (CharSequence) "0x"), 16)));
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dp.ex.ExpMapInjectAB", "getListByScenarioName", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                    jSONObject = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = ((Number) it2.next()).intValue();
                        C1261580ipF c1261580ipFLIZ = C1261570ipE.LIZ(iIntValue);
                        if (c1261580ipFLIZ != null) {
                            jSONObject3.putOpt(Integer.toHexString(iIntValue), c1261580ipFLIZ.LIZ());
                        }
                    }
                    jSONObject.put("exp_map", jSONObject3);
                    if (map2 != null) {
                        for (Map.Entry<String, Object> entry : map2.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    if (map2 != null) {
                        jSONObject = new JSONObject();
                        for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                            jSONObject.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_ddpf_stats", jSONObject2, "com.ss.android.ugc.aweme.dpf.stats.StatsHelper", "com.ss.android.ugc.aweme.dpf.stats.StatsHelper$onEvent$1", "run", "()V", "0");
                }
                jSONObject2.put("virtual_params", jSONObject);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_ddpf_stats", jSONObject2, "com.ss.android.ugc.aweme.dpf.stats.StatsHelper", "com.ss.android.ugc.aweme.dpf.stats.StatsHelper$onEvent$1", "run", "()V", "0");
            }
        });
    }
}
