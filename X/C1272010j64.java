package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.jato.jit.JitMonitor;
import com.bytedance.common.jato.jit.JitOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.tools.PGODumpFileUtil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dpf.experiment.SmartJITAB;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272010j64 extends AbstractC1268260j01 {
    public Context c;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "SmartJITSession";
    }

    @Override // X.AbstractC1268270j02
    public final JsonObject LIZJ() {
        JsonObject jsonObject = SmartJITAB.SmartJITSessionConfig.LIZ;
        return (JsonObject) SmartJITAB.SmartJITSessionConfig.LIZIZ.getValue();
    }

    @Override // X.AbstractC1268270j02
    public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return LJII(value, key);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0jBn] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, java.lang.Object] */
    public final AbstractC1268410j0G LJII(JsonObject value, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C1275560jBn(-1, -1, -1, -1, -1);
        if ((((Boolean) SmartJITAB.JITProfileDumpReportAB.LIZ.getValue()).booleanValue() & value.has("jit_dump")) && value.get("jit_dump").getAsBoolean()) {
            String strDumpJit = JitMonitor.getInstance().dumpJit();
            JSONObject jSONObject = new JSONObject();
            for (String str : strDumpJit.split("\n")) {
                try {
                    if (str.contains("Current number of JIT code cache entries")) {
                        try {
                            jSONObject.put("code_cache_entries", Integer.parseInt(str.split(Constants.COLON_SEPARATOR, 2)[1].trim()));
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dp.ses.JITDumpUtil", "parseJITMonitorDump", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else if (str.contains("Total number of JIT baseline compilations")) {
                        jSONObject.put("baseline_compilations", Integer.parseInt(str.split(Constants.COLON_SEPARATOR, 2)[1].trim()));
                    } else if (str.contains("Total number of JIT optimized compilations")) {
                        jSONObject.put("optimized_compilations", Integer.parseInt(str.split(Constants.COLON_SEPARATOR, 2)[1].trim()));
                    } else if (str.contains("Total number of JIT compilations for on stack replacement")) {
                        jSONObject.put("OSR_compilations", Integer.parseInt(str.split(Constants.COLON_SEPARATOR, 2)[1].trim()));
                    } else if (str.contains("Total number of JIT code cache collections")) {
                        jSONObject.put("code_cache_collections", Integer.parseInt(str.split(Constants.COLON_SEPARATOR, 2)[1].trim()));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            for (String str2 : JitMonitor.getInstance().dumpProfileSaver().split("\n")) {
                if (str2.contains("=")) {
                    String[] strArrSplit = str2.split("=", 2);
                    String strTrim = strArrSplit[0].trim();
                    String strTrim2 = strArrSplit[1].trim();
                    try {
                        if (strTrim.contains("ProfileSaver total_bytes_written")) {
                            jSONObject.put("profile_bytes_written", Integer.parseInt(strTrim2));
                        } else if (strTrim.contains("ProfileSaver total_number_of_writes")) {
                            jSONObject.put("profile_number_of_writes", Integer.parseInt(strTrim2));
                        } else if (strTrim.contains("ProfileSaver total_ms_of_sleep")) {
                            jSONObject.put("profile_ms_of_sleep", Integer.parseInt(strTrim2));
                        } else if (strTrim.contains("ProfileSaver total_ms_of_work")) {
                            jSONObject.put("profile_ms_of_work", Integer.parseInt(strTrim2));
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.dp.ses.JITDumpUtil", "parseJITMonitorDump", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
            try {
                jSONObject.put("signal", key);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_jit_profiler_info", jSONObject, "com.ss.android.ugc.aweme.dpf.session.JITDumpUtil", "com.ss.android.ugc.aweme.dpf.session.JITDumpUtil", "dumpJITInfo", "(Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.dp.ses.JITDumpUtil", "dumpJITInfo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
        }
        if ((((Boolean) SmartJITAB.AOTProfileProfileDumpAB.LIZ.getValue()).booleanValue() & value.has("aot_profile_dump")) && value.get("aot_profile_dump").getAsBoolean()) {
            Context context = this.c;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            try {
                List<String> listLIZIZ = C0I8N.LIZIZ(Dex2oatUtils.LJ(context));
                int i = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) listLIZIZ;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("signal", key);
                    jSONObject2.put("sceneId", 2);
                    jSONObject2.put("processId", 101);
                    jSONObject2.put("type", 1128);
                    jSONObject2.put("version", 1);
                    C0I8N.LIZ(i, arrayList.size(), System.currentTimeMillis(), (String) arrayList.get(i), jSONObject2);
                    i++;
                }
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.dp.ses.JITDumpUtil", "dumpAOTProfile", "java/io/IOException", ProfileManager.VERSION);
            } catch (JSONException e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.dp.ses.JITDumpUtil", "dumpAOTProfile", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (value.has("jit_options")) {
            ?? FromJson = GsonProtectorUtils.fromJson(new Gson(), value.get("jit_options"), (Class<??>) C1275560jBn.class);
            Intrinsics.checkNotNullExpressionValue(FromJson, "fromJson(...)");
            objectRef.element = FromJson;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        if (value.has("profile_skip_post")) {
            intRef.element = value.get("profile_skip_post").getAsInt();
        }
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        if (value.has("jit_block")) {
            intRef2.element = value.get("jit_block").getAsInt();
        }
        final Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = -1;
        if (value.has("jit_compile_interval")) {
            intRef3.element = value.get("jit_compile_interval").getAsInt();
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        if (value.has("byte_pgo_dump")) {
            ?? asString = value.get("byte_pgo_dump").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            objectRef2.element = asString;
        }
        C1272020j65 c1272020j65 = new C1272020j65();
        c1272020j65.LIZIZ(new Runnable() { // from class: X.0jBo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JitOptions.setCompileThreshold(objectRef.element.LIZ(), objectRef.element.LJ(), objectRef.element.LIZJ(), objectRef.element.LIZLLL(), objectRef.element.LIZIZ());
                int i2 = intRef.element;
                if (i2 != -1) {
                    JatoXL.writeProfileOpt(i2);
                }
                if (intRef2.element != -1) {
                    JitBlock.initJitBlock(true);
                    JitBlock.lightJitBlockStart();
                    this.LIZ().LIZIZ().postDelayed(new Runnable() { // from class: X.0jBp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            JitBlock.lightJitBlockStop();
                        }
                    }, intRef2.element);
                }
                int i3 = intRef3.element;
                if (i3 != -1) {
                    JitBlock.setInterval(i3);
                }
                if (objectRef2.element.length() > 0) {
                    Context context2 = this.c;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context2 = null;
                    }
                    String soName = objectRef2.element;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(soName, "soName");
                    PGODumpFileUtil.dumpPGOProfile(context2, soName, C0I7U.LIZ(context2, soName));
                }
            }
        });
        return c1272020j65;
    }

    @Override // X.AbstractC1268260j01
    public final AbstractC1268410j0G LJFF(String signal, List<Float> range, JsonObject value) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(value, "value");
        return LJII(value, signal);
    }

    @Override // X.AbstractC1268260j01
    public final AbstractC1268410j0G LJI(String signal, JsonObject value, String flatKey) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(flatKey, "flatKey");
        Intrinsics.checkNotNullParameter(value, "value");
        return LJII(value, signal);
    }
}
