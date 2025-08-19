package com.bytedance.android.annie.monitor.common.timing.jsb;

import X.C1431080nEd;
import X.C1538300q1Z;
import X.C1547100qFl;
import X.C1547110qFm;
import X.InterfaceC1430870nEI;
import X.InterfaceC1486210ofY;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.monitor.common.timing.PerformanceTiming;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GetPerfTimingMethod extends BaseStatefulMethod<JSONObject, Object> {
    public final IJSBridgeManager a;
    public final Lazy b;
    public final Lazy c;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public GetPerfTimingMethod(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(2));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 24));
        JSBridgeManager jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class);
        if (jSBridgeManager != null) {
            this.a = jSBridgeManager;
        }
    }

    public static int LJIIIZ(JSONObject jSONObject) {
        int i;
        if (jSONObject.optInt("is_memory") == 1) {
            i = 1;
        } else {
            i = 0;
        }
        if (jSONObject.optInt("is_preloaded") == 1) {
            i += 2;
        }
        if (jSONObject.optInt("is_request_reused") == 1) {
            return i + 4;
        }
        return i;
    }

    public GetPerfTimingMethod(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(2));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 24));
        this.a = manager;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, final CallContext context) {
        final String uuid;
        IHybridComponent hybridComponent;
        Map<String, Long> extraPerfInfo;
        Map<String, Object> perfInfo;
        long jLongValue;
        Long l;
        IHybridComponent hybridComponent2;
        IHybridComponent hybridComponent3;
        C1538300q1Z annieContext;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final JSONObject jSONObject2 = new JSONObject();
        try {
            IJSBridgeManager iJSBridgeManager = this.a;
            Map<String, Long> perfTimingMap = null;
            if (iJSBridgeManager == null || (hybridComponent3 = iJSBridgeManager.getHybridComponent()) == null || !(hybridComponent3 instanceof InterfaceC1430870nEI) || (annieContext = ((InterfaceC1430870nEI) hybridComponent3).getAnnieContext()) == null || (uuid = annieContext.getUuid()) == null) {
                IJSBridgeManager iJSBridgeManager2 = this.a;
                if (iJSBridgeManager2 != null && (hybridComponent = iJSBridgeManager2.getHybridComponent()) != null) {
                    uuid = hybridComponent.containerId();
                } else {
                    uuid = "";
                }
            }
            final int iOptInt = params.optInt("level");
            if (iOptInt == 0) {
                IJSBridgeManager iJSBridgeManager3 = this.a;
                if (iJSBridgeManager3 != null && (hybridComponent2 = iJSBridgeManager3.getHybridComponent()) != null) {
                    extraPerfInfo = hybridComponent2.getExtraPerfInfo();
                } else {
                    extraPerfInfo = null;
                }
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                ConcurrentHashMap<String, PerformanceTiming> concurrentHashMap = C1431080nEd.LIZ;
                PerformanceTiming performanceTiming = concurrentHashMap.get(uuid);
                if (performanceTiming != null) {
                    perfInfo = performanceTiming.getPerfInfo();
                } else {
                    perfInfo = null;
                }
                if (perfInfo != null) {
                    JSONObject jSONObject3 = new JSONObject(perfInfo);
                    if (extraPerfInfo != null && (l = extraPerfInfo.get("res_from")) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    if (jLongValue != 0) {
                        if (jLongValue == 1) {
                            jSONObject3.put("main_res_type", "cdn");
                        }
                    } else {
                        jSONObject3.put("main_res_type", "gecko");
                    }
                    jSONObject2.put("container_info", jSONObject3);
                }
                PerformanceTiming performanceTiming2 = concurrentHashMap.get(uuid);
                if (performanceTiming2 != null) {
                    perfTimingMap = performanceTiming2.getPerfTimingMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (perfTimingMap != null) {
                    linkedHashMap.putAll(perfTimingMap);
                }
                if (extraPerfInfo != null) {
                    linkedHashMap.putAll(extraPerfInfo);
                    linkedHashMap.remove("res_from");
                }
                if (!linkedHashMap.isEmpty()) {
                    jSONObject2.put("container_timing", new JSONObject(linkedHashMap));
                }
                LJIIIIZZ(context, uuid, jSONObject2);
                finishWithResult(jSONObject2);
            } else {
                ContainerStandardApi.INSTANCE.getPerformance(uuid, params.optInt("waitCompleteData"), new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.annie.monitor.common.timing.jsb.GetPerfTimingMethod$invoke$1$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject4) throws JSONException {
                        Object jSONObject5;
                        String strOptString;
                        String strOptString2;
                        JSONObject jSONObject6;
                        JSONObject jSONObject7;
                        String strOptString3;
                        String strOptString4;
                        JSONObject jSONObject8;
                        JSONObject jSONObject9;
                        String strOptString5;
                        String strOptString6;
                        JSONObject jSONObject10;
                        JSONObject jSONObject11;
                        Long lValueOf;
                        Long lValueOf2;
                        JSONObject jSONObject12;
                        JSONObject jSONObject13;
                        JSONObject jSONObjectOptJSONObject;
                        JSONObject jSONObject14;
                        JSONObject jSONObject15;
                        JSONObject jSONObjectOptJSONObject2;
                        JSONObject jSONObject16;
                        JSONObject jSONObjectOptJSONObject3;
                        Long lValueOf3;
                        Long lValueOf4;
                        JSONObject jSONObject17;
                        JSONObject jSONObject18;
                        JSONObject jSONObjectOptJSONObject4;
                        JSONObject jSONObject19;
                        JSONObject jSONObject20;
                        JSONObject jSONObjectOptJSONObject5;
                        JSONObject jSONObject21;
                        JSONObject jSONObjectOptJSONObject6;
                        Long lValueOf5;
                        Long lValueOf6;
                        JSONObject jSONObject22;
                        JSONObject jSONObject23;
                        JSONObject jSONObjectOptJSONObject7;
                        JSONObject jSONObject24;
                        JSONObject jSONObject25;
                        JSONObject jSONObjectOptJSONObject8;
                        JSONObject jSONObject26;
                        JSONObject jSONObjectOptJSONObject9;
                        JSONObject jSONObjectOptJSONObject10;
                        JSONObject performanceResult = jSONObject4;
                        Intrinsics.checkNotNullParameter(performanceResult, "performanceResult");
                        JSONObject jSONObjectOptJSONObject11 = performanceResult.optJSONObject("nativeInfo");
                        if (jSONObjectOptJSONObject11 == null) {
                            jSONObjectOptJSONObject11 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject12 = performanceResult.optJSONObject("jsBase");
                        if (jSONObjectOptJSONObject12 == null) {
                            jSONObjectOptJSONObject12 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject13 = performanceResult.optJSONObject("jsInfo");
                        if (jSONObjectOptJSONObject13 == null) {
                            jSONObjectOptJSONObject13 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject14 = performanceResult.optJSONObject("containerInfo");
                        if (jSONObjectOptJSONObject14 == null) {
                            jSONObjectOptJSONObject14 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject15 = performanceResult.optJSONObject("containerBase");
                        if (jSONObjectOptJSONObject15 == null) {
                            jSONObjectOptJSONObject15 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject16 = jSONObjectOptJSONObject15.optJSONObject("context");
                        if (jSONObjectOptJSONObject16 == null) {
                            jSONObjectOptJSONObject16 = new JSONObject();
                        }
                        JSONObject jSONObject27 = new JSONObject();
                        String release = jSONObjectOptJSONObject12.optString(BuildConfig.BUILD_TYPE);
                        Intrinsics.checkNotNullExpressionValue(release, "release");
                        if (release.length() == 0 && ((jSONObjectOptJSONObject10 = performanceResult.optJSONObject("nativeBase")) == null || (release = jSONObjectOptJSONObject10.optString("page_version")) == null)) {
                            release = "";
                        }
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(release);
                        jSONObject27.put("version", jSONArray);
                        jSONObject27.put("enter_from", jSONObjectOptJSONObject16.optString("enter_from"));
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObjectOptJSONObject16.optInt("first_open"));
                        jSONArray2.put(jSONObjectOptJSONObject16.optInt("web_first_open"));
                        jSONArray2.put(jSONObjectOptJSONObject16.optInt("lynx_first_open"));
                        jSONArray2.put(jSONObjectOptJSONObject16.optBoolean("is_reinstall") ? 1 : 0);
                        jSONObject27.put("first_open", jSONArray2);
                        jSONObject27.put("open_time", jSONObjectOptJSONObject14.optLong("open_time"));
                        jSONObject27.put("user_open_time", jSONObjectOptJSONObject14.optLong("user_open_time"));
                        JSONArray jSONArray3 = new JSONArray();
                        jSONArray3.put(jSONObjectOptJSONObject14.optLong("prepare_component_start"));
                        jSONArray3.put(jSONObjectOptJSONObject14.optLong("prepare_component_end"));
                        jSONObject27.put("prepare_component", jSONArray3);
                        JSONArray jSONArray4 = new JSONArray();
                        jSONArray4.put(jSONObjectOptJSONObject14.optLong("prepare_engine_load_start"));
                        jSONArray4.put(jSONObjectOptJSONObject14.optLong("prepare_engine_load_end"));
                        jSONObject27.put("prepare_engine_load", jSONArray4);
                        jSONObject27.put("containerview_didappear", jSONObjectOptJSONObject14.optLong("containerview_didappear"));
                        jSONObject27.put("resolve_fmp_end", Math.max(jSONObjectOptJSONObject11.optLong("fmp_end"), jSONObjectOptJSONObject14.optLong("containerview_didappear")));
                        JSONArray jSONArray5 = new JSONArray();
                        jSONArray5.put(jSONObjectOptJSONObject16.optInt("is_pia"));
                        jSONArray5.put(jSONObjectOptJSONObject16.optInt("is_latch"));
                        jSONArray5.put(jSONObjectOptJSONObject16.optInt("is_prerender"));
                        jSONArray5.put(jSONObjectOptJSONObject16.optInt("is_prerender_hit"));
                        jSONArray5.put(jSONObjectOptJSONObject16.optInt("is_prefetch"));
                        jSONArray5.put(jSONObjectOptJSONObject16.optInt("is_precreate"));
                        jSONArray5.put(jSONObjectOptJSONObject14.optBoolean("invoke_fallback") ? 1 : 0);
                        jSONArray5.put(jSONObjectOptJSONObject16.optInt("has_reload"));
                        jSONObject27.put("optimization", jSONArray5);
                        JSONObject jSONObjectOptJSONObject17 = jSONObjectOptJSONObject11.optJSONObject("res_template_dur");
                        if (jSONObjectOptJSONObject17 == null) {
                            jSONObjectOptJSONObject17 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject18 = jSONObjectOptJSONObject17.optJSONObject("res_loader_info");
                        if (jSONObjectOptJSONObject18 == null) {
                            jSONObjectOptJSONObject18 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject19 = jSONObjectOptJSONObject17.optJSONObject("res_info");
                        if (jSONObjectOptJSONObject19 == null) {
                            jSONObjectOptJSONObject19 = new JSONObject();
                        }
                        JSONObject jSONObjectOptJSONObject20 = jSONObjectOptJSONObject17.optJSONObject("res_load_perf");
                        if (jSONObjectOptJSONObject20 == null) {
                            jSONObjectOptJSONObject20 = new JSONObject();
                        }
                        JSONObject jSONObject28 = new JSONObject();
                        GetPerfTimingMethod getPerfTimingMethod = this;
                        JSONArray jSONArray6 = new JSONArray();
                        jSONArray6.put(jSONObjectOptJSONObject14.optLong("prepare_template_start"));
                        jSONArray6.put(jSONObjectOptJSONObject14.optLong("prepare_template_end"));
                        jSONObject28.put("prepare_template", jSONArray6);
                        JSONArray jSONArray7 = new JSONArray();
                        jSONArray7.put(jSONObjectOptJSONObject20.optLong("res_load_start"));
                        jSONArray7.put(jSONObjectOptJSONObject20.optLong("res_load_finish"));
                        jSONObject28.put("res_load_t", jSONArray7);
                        jSONObject28.put("res_version", jSONObjectOptJSONObject19.optString("res_version"));
                        jSONObject28.put("res_src", jSONObjectOptJSONObject19.optString("res_src"));
                        jSONObject28.put("res_from", jSONObjectOptJSONObject19.optString("res_from"));
                        jSONObject28.put("res_size", jSONObjectOptJSONObject19.optLong("res_size"));
                        getPerfTimingMethod.getClass();
                        jSONObject28.put("res_opt", GetPerfTimingMethod.LJIIIZ(jSONObjectOptJSONObject19));
                        jSONObject28.put("res_loader_name", jSONObjectOptJSONObject18.optString("res_loader_name"));
                        JSONObject jSONObjectOptJSONObject21 = jSONObjectOptJSONObject11.optJSONObject("sub_res_dur");
                        if (jSONObjectOptJSONObject21 == null) {
                            jSONObjectOptJSONObject21 = new JSONObject();
                        }
                        JSONObject jSONObject29 = new JSONObject();
                        GetPerfTimingMethod getPerfTimingMethod2 = this;
                        jSONObject29.put("res_dur_avg", jSONObjectOptJSONObject21.optLong("res_dur_avg"));
                        jSONObject29.put("res_count", jSONObjectOptJSONObject21.optLong("res_count"));
                        jSONObject29.put("res_dur_sum", jSONObjectOptJSONObject21.optLong("res_dur_sum"));
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject21.optJSONArray("sub_res_dur_list");
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = new JSONArray();
                        }
                        int length = jSONArrayOptJSONArray.length();
                        int i = 0;
                        while (true) {
                            Object objOptString = null;
                            if (i >= length) {
                                break;
                            }
                            if (i != 0) {
                                if (i != 1) {
                                    if (i == 2) {
                                        JSONArray jSONArray8 = new JSONArray();
                                        Object objOpt = jSONArrayOptJSONArray.opt(i);
                                        if ((objOpt instanceof JSONObject) && (jSONObject26 = (JSONObject) objOpt) != null && (jSONObjectOptJSONObject9 = jSONObject26.optJSONObject("res_load_perf")) != null) {
                                            lValueOf5 = Long.valueOf(jSONObjectOptJSONObject9.optLong("res_load_start"));
                                        } else {
                                            lValueOf5 = null;
                                        }
                                        jSONArray8.put(lValueOf5);
                                        Object objOpt2 = jSONArrayOptJSONArray.opt(i);
                                        if ((objOpt2 instanceof JSONObject) && (jSONObject25 = (JSONObject) objOpt2) != null && (jSONObjectOptJSONObject8 = jSONObject25.optJSONObject("res_load_perf")) != null) {
                                            lValueOf6 = Long.valueOf(jSONObjectOptJSONObject8.optLong("res_load_finish"));
                                        } else {
                                            lValueOf6 = null;
                                        }
                                        jSONArray8.put(lValueOf6);
                                        jSONObject29.put("t3_res_load_t", jSONArray8);
                                        Object objOpt3 = jSONArrayOptJSONArray.opt(i);
                                        if (!(objOpt3 instanceof JSONObject) || (jSONObject24 = (JSONObject) objOpt3) == null || (jSONObject22 = jSONObject24.optJSONObject("res_info")) == null) {
                                            jSONObject22 = new JSONObject();
                                        }
                                        jSONObject29.put("t3_res_version", jSONObject22.optString("res_version"));
                                        jSONObject29.put("t3_res_src", jSONObject22.optString("res_src"));
                                        jSONObject29.put("t3_res_from", jSONObject22.optString("res_from"));
                                        jSONObject29.put("t3_res_size", jSONObject22.optLong("res_size"));
                                        getPerfTimingMethod2.getClass();
                                        jSONObject29.put("t3_res_opt", GetPerfTimingMethod.LJIIIZ(jSONObject22));
                                        Object objOpt4 = jSONArrayOptJSONArray.opt(i);
                                        if (objOpt4 instanceof JSONObject) {
                                            jSONObject23 = (JSONObject) objOpt4;
                                        } else {
                                            jSONObject23 = null;
                                        }
                                        if (jSONObject23 != null && (jSONObjectOptJSONObject7 = jSONObject23.optJSONObject("res_loader_info")) != null) {
                                            objOptString = jSONObjectOptJSONObject7.optString("res_loader_name");
                                        }
                                        jSONObject29.put("t3_res_loader_name", objOptString);
                                    }
                                } else {
                                    JSONArray jSONArray9 = new JSONArray();
                                    Object objOpt5 = jSONArrayOptJSONArray.opt(i);
                                    if ((objOpt5 instanceof JSONObject) && (jSONObject21 = (JSONObject) objOpt5) != null && (jSONObjectOptJSONObject6 = jSONObject21.optJSONObject("res_load_perf")) != null) {
                                        lValueOf3 = Long.valueOf(jSONObjectOptJSONObject6.optLong("res_load_start"));
                                    } else {
                                        lValueOf3 = null;
                                    }
                                    jSONArray9.put(lValueOf3);
                                    Object objOpt6 = jSONArrayOptJSONArray.opt(i);
                                    if ((objOpt6 instanceof JSONObject) && (jSONObject20 = (JSONObject) objOpt6) != null && (jSONObjectOptJSONObject5 = jSONObject20.optJSONObject("res_load_perf")) != null) {
                                        lValueOf4 = Long.valueOf(jSONObjectOptJSONObject5.optLong("res_load_finish"));
                                    } else {
                                        lValueOf4 = null;
                                    }
                                    jSONArray9.put(lValueOf4);
                                    jSONObject29.put("t2_res_load_t", jSONArray9);
                                    Object objOpt7 = jSONArrayOptJSONArray.opt(i);
                                    if (!(objOpt7 instanceof JSONObject) || (jSONObject19 = (JSONObject) objOpt7) == null || (jSONObject17 = jSONObject19.optJSONObject("res_info")) == null) {
                                        jSONObject17 = new JSONObject();
                                    }
                                    jSONObject29.put("t2_res_version", jSONObject17.optString("res_version"));
                                    jSONObject29.put("t2_res_src", jSONObject17.optString("res_src"));
                                    jSONObject29.put("t2_res_from", jSONObject17.optString("res_from"));
                                    jSONObject29.put("t2_res_size", jSONObject17.optLong("res_size"));
                                    getPerfTimingMethod2.getClass();
                                    jSONObject29.put("t2_res_opt", GetPerfTimingMethod.LJIIIZ(jSONObject17));
                                    Object objOpt8 = jSONArrayOptJSONArray.opt(i);
                                    if (objOpt8 instanceof JSONObject) {
                                        jSONObject18 = (JSONObject) objOpt8;
                                    } else {
                                        jSONObject18 = null;
                                    }
                                    if (jSONObject18 != null && (jSONObjectOptJSONObject4 = jSONObject18.optJSONObject("res_loader_info")) != null) {
                                        objOptString = jSONObjectOptJSONObject4.optString("res_loader_name");
                                    }
                                    jSONObject29.put("t2_res_loader_name", objOptString);
                                }
                            } else {
                                JSONArray jSONArray10 = new JSONArray();
                                Object objOpt9 = jSONArrayOptJSONArray.opt(i);
                                if ((objOpt9 instanceof JSONObject) && (jSONObject16 = (JSONObject) objOpt9) != null && (jSONObjectOptJSONObject3 = jSONObject16.optJSONObject("res_load_perf")) != null) {
                                    lValueOf = Long.valueOf(jSONObjectOptJSONObject3.optLong("res_load_start"));
                                } else {
                                    lValueOf = null;
                                }
                                jSONArray10.put(lValueOf);
                                Object objOpt10 = jSONArrayOptJSONArray.opt(i);
                                if ((objOpt10 instanceof JSONObject) && (jSONObject15 = (JSONObject) objOpt10) != null && (jSONObjectOptJSONObject2 = jSONObject15.optJSONObject("res_load_perf")) != null) {
                                    lValueOf2 = Long.valueOf(jSONObjectOptJSONObject2.optLong("res_load_finish"));
                                } else {
                                    lValueOf2 = null;
                                }
                                jSONArray10.put(lValueOf2);
                                jSONObject29.put("t1_res_load_t", jSONArray10);
                                Object objOpt11 = jSONArrayOptJSONArray.opt(i);
                                if (!(objOpt11 instanceof JSONObject) || (jSONObject14 = (JSONObject) objOpt11) == null || (jSONObject12 = jSONObject14.optJSONObject("res_info")) == null) {
                                    jSONObject12 = new JSONObject();
                                }
                                jSONObject29.put("t1_res_version", jSONObject12.optString("res_version"));
                                jSONObject29.put("t1_res_src", jSONObject12.optString("res_src"));
                                jSONObject29.put("t1_res_from", jSONObject12.optString("res_from"));
                                jSONObject29.put("t1_res_size", jSONObject12.optLong("res_size"));
                                getPerfTimingMethod2.getClass();
                                jSONObject29.put("t1_res_opt", GetPerfTimingMethod.LJIIIZ(jSONObject12));
                                Object objOpt12 = jSONArrayOptJSONArray.opt(i);
                                if ((objOpt12 instanceof JSONObject) && (jSONObject13 = (JSONObject) objOpt12) != null && (jSONObjectOptJSONObject = jSONObject13.optJSONObject("res_loader_info")) != null) {
                                    objOptString = jSONObjectOptJSONObject.optString("res_loader_name");
                                }
                                jSONObject29.put("t1_res_loader_name", objOptString);
                            }
                            i++;
                        }
                        JSONObject jSONObjectOptJSONObject22 = jSONObjectOptJSONObject11.optJSONObject("request_dur");
                        if (jSONObjectOptJSONObject22 == null) {
                            jSONObjectOptJSONObject22 = new JSONObject();
                        }
                        JSONObject jSONObject30 = new JSONObject();
                        jSONObject30.put("request_dur_avg", jSONObjectOptJSONObject22.optLong("request_dur_avg"));
                        jSONObject30.put("request_count", jSONObjectOptJSONObject22.optLong("request_count"));
                        jSONObject30.put("request_dur_sum", jSONObjectOptJSONObject22.optLong("request_dur_sum"));
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject22.optJSONArray("request_dur_list");
                        if (jSONArrayOptJSONArray2 == null) {
                            jSONArrayOptJSONArray2 = new JSONArray();
                        }
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 == 2) {
                                        JSONArray jSONArray11 = new JSONArray();
                                        Object objOpt13 = jSONArrayOptJSONArray2.opt(i2);
                                        if ((objOpt13 instanceof JSONObject) && (jSONObject11 = (JSONObject) objOpt13) != null) {
                                            strOptString5 = jSONObject11.optString("request_start");
                                        } else {
                                            strOptString5 = null;
                                        }
                                        jSONArray11.put(strOptString5);
                                        Object objOpt14 = jSONArrayOptJSONArray2.opt(i2);
                                        if ((objOpt14 instanceof JSONObject) && (jSONObject10 = (JSONObject) objOpt14) != null) {
                                            strOptString6 = jSONObject10.optString("request_end");
                                        } else {
                                            strOptString6 = null;
                                        }
                                        jSONArray11.put(strOptString6);
                                        jSONObject30.put("t3_request_t", jSONArray11);
                                    }
                                } else {
                                    JSONArray jSONArray12 = new JSONArray();
                                    Object objOpt15 = jSONArrayOptJSONArray2.opt(i2);
                                    if ((objOpt15 instanceof JSONObject) && (jSONObject9 = (JSONObject) objOpt15) != null) {
                                        strOptString3 = jSONObject9.optString("request_start");
                                    } else {
                                        strOptString3 = null;
                                    }
                                    jSONArray12.put(strOptString3);
                                    Object objOpt16 = jSONArrayOptJSONArray2.opt(i2);
                                    if ((objOpt16 instanceof JSONObject) && (jSONObject8 = (JSONObject) objOpt16) != null) {
                                        strOptString4 = jSONObject8.optString("request_end");
                                    } else {
                                        strOptString4 = null;
                                    }
                                    jSONArray12.put(strOptString4);
                                    jSONObject30.put("t2_request_t", jSONArray12);
                                }
                            } else {
                                JSONArray jSONArray13 = new JSONArray();
                                Object objOpt17 = jSONArrayOptJSONArray2.opt(i2);
                                if ((objOpt17 instanceof JSONObject) && (jSONObject7 = (JSONObject) objOpt17) != null) {
                                    strOptString = jSONObject7.optString("request_start");
                                } else {
                                    strOptString = null;
                                }
                                jSONArray13.put(strOptString);
                                Object objOpt18 = jSONArrayOptJSONArray2.opt(i2);
                                if ((objOpt18 instanceof JSONObject) && (jSONObject6 = (JSONObject) objOpt18) != null) {
                                    strOptString2 = jSONObject6.optString("request_end");
                                } else {
                                    strOptString2 = null;
                                }
                                jSONArray13.put(strOptString2);
                                jSONObject30.put("t1_request_t", jSONArray13);
                            }
                        }
                        JSONObject jSONObject31 = jSONObject2;
                        GetPerfTimingMethod getPerfTimingMethod3 = this;
                        int i3 = iOptInt;
                        getPerfTimingMethod3.getClass();
                        if (((i3 >> 0) & 1) == 1) {
                            jSONObject31.put("container_info", jSONObject27);
                            jSONObject31.put("main_res_info", jSONObject28);
                            jSONObject31.put("sub_res_info", jSONObject29);
                            jSONObject31.put("request_info", jSONObject30);
                            JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject13.optJSONObject("timing");
                            if (jSONObjectOptJSONObject23 != null) {
                                if (jSONObjectOptJSONObject13.optInt("fcp") > 0) {
                                    jSONObjectOptJSONObject23.put("fcpEnd", jSONObjectOptJSONObject23.optLong("navigationStart") + jSONObjectOptJSONObject13.optInt("fcp"));
                                }
                                if (jSONObjectOptJSONObject13.optInt("fmp") > 0) {
                                    jSONObjectOptJSONObject23.put("fmpEnd", jSONObjectOptJSONObject23.optLong("navigationStart") + jSONObjectOptJSONObject13.optInt("fmp"));
                                }
                                if (jSONObjectOptJSONObject13.optInt("actual_fmp") > 0) {
                                    jSONObjectOptJSONObject23.put("actualFmpEnd", jSONObjectOptJSONObject23.optLong("navigationStart") + jSONObjectOptJSONObject13.optInt("actual_fmp"));
                                }
                            } else {
                                jSONObjectOptJSONObject23 = new JSONObject();
                            }
                            jSONObject31.put("webview_info", jSONObjectOptJSONObject23);
                            Object objOptJSONObject = jSONObjectOptJSONObject11.optJSONObject("setup_timing");
                            if (objOptJSONObject == null) {
                                objOptJSONObject = new JSONObject();
                            }
                            jSONObject31.put("lynx_setup_info", objOptJSONObject);
                            JSONObject jSONObjectOptJSONObject24 = jSONObjectOptJSONObject11.optJSONObject("update_timings");
                            if (jSONObjectOptJSONObject24 == null || (jSONObject5 = jSONObjectOptJSONObject24.optJSONObject("__lynx_timing_actual_fmp")) == null) {
                                jSONObject5 = new JSONObject();
                            }
                            jSONObject31.put("lynx_update_info", jSONObject5);
                        }
                        GetPerfTimingMethod getPerfTimingMethod4 = this;
                        CallContext callContext = context;
                        String str = uuid;
                        JSONObject jSONObject32 = jSONObject2;
                        getPerfTimingMethod4.getClass();
                        GetPerfTimingMethod.LJIIIIZZ(callContext, str, jSONObject32);
                        Looper looperMyLooper = Looper.myLooper();
                        Object value = this.b.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-mainLooper>(...)");
                        if (Intrinsics.areEqual(looperMyLooper, value)) {
                            this.finishWithResult(jSONObject2);
                        } else {
                            Handler handler = (Handler) this.c.getValue();
                            final GetPerfTimingMethod getPerfTimingMethod5 = this;
                            final JSONObject jSONObject33 = jSONObject2;
                            handler.post(new Runnable() { // from class: X.0mtl
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    getPerfTimingMethod5.finishWithResult(jSONObject33);
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.js.get21", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIIIZZ(CallContext callContext, String uuid, JSONObject jSONObject) throws JSONException {
        C1547110qFm c1547110qFmLIZ;
        View hybridView = callContext.getHybridView();
        if (hybridView != null && (hybridView instanceof WebView)) {
            WebView webView = (WebView) hybridView;
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Intrinsics.checkNotNullParameter(webView, "webView");
            PerformanceTiming performanceTiming = C1431080nEd.LIZ.get(uuid);
            if (performanceTiming == null || (c1547110qFmLIZ = performanceTiming.getTTWebViewLoadInfo(webView)) == null) {
                try {
                    JSONObject jSONObjectLJLJJLL = ((InterfaceC1486210ofY) Annie.LJIIIZ(InterfaceC1486210ofY.class, "host")).LJLJJLL(webView);
                    if (jSONObjectLJLJJLL != null) {
                        List<String> list = C1547110qFm.LIZLLL;
                        c1547110qFmLIZ = C1547100qFl.LIZ(jSONObjectLJLJJLL, null);
                        if (c1547110qFmLIZ == null) {
                            return;
                        }
                    } else {
                        Result.m1866constructorimpl(null);
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.js.get21", "gttwevloi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            Map<String, Long> map = c1547110qFmLIZ.LIZ;
            if (!map.isEmpty()) {
                jSONObject.put("ttwebview_timing", new JSONObject(map));
            }
            Map<String, Object> map2 = c1547110qFmLIZ.LIZIZ;
            if (!map2.isEmpty()) {
                jSONObject.put("ttwebview_info", new JSONObject(map2));
            }
            String str = c1547110qFmLIZ.LIZJ;
            if (str != null) {
                jSONObject.put("ttwebview_new_metrics", new JSONObject(str));
            }
        }
    }
}
