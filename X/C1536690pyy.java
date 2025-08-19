package X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.lynx.service.latch.LatchPrefetchProcessorHolder;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536690pyy implements InterfaceC1536810pzA {
    public final String LIZ = "host";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(37));
    public final Map<String, Pair<Boolean, Long>> LIZJ = new LinkedHashMap();
    public final C471620IUr LIZLLL = new C471620IUr();

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final void initPrefetch() {
        LatchPrefetchProcessorHolder.LIZ(((InterfaceC1537190pzm) Annie.LJIIIZ(InterfaceC1537190pzm.class, "host")).LJIIZILJ());
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final boolean LL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view instanceof InterfaceC1517620pUD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final String LJJJJZI(View view) {
        InterfaceC1517620pUD interfaceC1517620pUD;
        if (!(view instanceof InterfaceC1517620pUD) || (interfaceC1517620pUD = (InterfaceC1517620pUD) view) == null) {
            return null;
        }
        return interfaceC1517620pUD.getUrl();
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final boolean LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            return view instanceof LynxView;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.se.lat.lat2", "islyv", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public C1536690pyy(int i) {
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final String LJIIJJI(Uri schema) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(schema, "schema");
        String queryParameter = schema.getQueryParameter("latch_id");
        if (queryParameter == null || !(!StringsKt__StringsKt.isBlank(queryParameter)) || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) == null) {
            return null;
        }
        Pair pair = (Pair) ((LinkedHashMap) this.LIZLLL.LIZ).get(Integer.valueOf(intOrNull.intValue()));
        if (pair == null) {
            return null;
        }
        return (String) pair.getSecond();
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final void LJJZ(Uri schema) {
        Integer intOrNull;
        InterfaceC1483720obX first;
        Intrinsics.checkNotNullParameter(schema, "schema");
        String queryParameter = schema.getQueryParameter("latch_id");
        if (queryParameter != null && (!StringsKt__StringsKt.isBlank(queryParameter)) && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
            Pair<InterfaceC1483720obX, String> pairRemove = this.LIZLLL.LIZ.remove(Integer.valueOf(intOrNull.intValue()));
            if (pairRemove != null && (first = pairRemove.getFirst()) != null) {
                first.dispose();
            }
        }
    }

    public final LatchProcessOptions LLIIZ(C1536700pyz c1536700pyz) {
        C1537400q07 c1537400q07;
        LatchProcessOptions.PrefetchPartial prefetchPartial;
        LatchProcessOptions latchProcessOptions = new LatchProcessOptions();
        String str = c1536700pyz.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        latchProcessOptions.LIZ = str;
        latchProcessOptions.LIZIZ = c1536700pyz.LIZIZ;
        final InterfaceC1537520q0J interfaceC1537520q0J = c1536700pyz.LIZLLL;
        if (interfaceC1537520q0J != null) {
            c1537400q07 = new C1537400q07() { // from class: X.0q0E
                @Override // X.C1537400q07
                public final void LIZIZ(InterfaceC1527580pkH process, C1537530q0K jsbPromiseMetric) {
                    Intrinsics.checkNotNullParameter(process, "process");
                    Intrinsics.checkNotNullParameter(jsbPromiseMetric, "jsbPromiseMetric");
                    InterfaceC1537520q0J interfaceC1537520q0J2 = interfaceC1537520q0J;
                    this.getClass();
                    interfaceC1537520q0J2.LIZIZ(new C1537510q0I(jsbPromiseMetric.LIZ, jsbPromiseMetric.LIZIZ, jsbPromiseMetric.LIZJ));
                }

                @Override // X.C1537400q07
                public final void LIZLLL(InterfaceC1527580pkH process, C1537500q0H perfMetric) {
                    Intrinsics.checkNotNullParameter(process, "process");
                    Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
                    InterfaceC1537520q0J interfaceC1537520q0J2 = interfaceC1537520q0J;
                    this.getClass();
                    interfaceC1537520q0J2.LIZ(new C1537490q0G(perfMetric.LIZ, perfMetric.LIZIZ, perfMetric.LIZJ));
                }

                @Override // X.C1537400q07
                public final void LJ(InterfaceC1527580pkH process, C1537480q0F result) {
                    Intrinsics.checkNotNullParameter(process, "process");
                    Intrinsics.checkNotNullParameter(result, "result");
                    InterfaceC1537520q0J interfaceC1537520q0J2 = interfaceC1537520q0J;
                    int i = result.LIZ;
                    int i2 = result.LIZIZ;
                    interfaceC1537520q0J2.LIZJ(result.LIZJ, result.LIZLLL, result.LJFF, i, i2, result.LJ, result.LJI);
                }
            };
        } else {
            c1537400q07 = null;
        }
        latchProcessOptions.LIZLLL = c1537400q07;
        String str2 = c1536700pyz.LIZJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        latchProcessOptions.LIZJ = str2;
        Map<String, String> map = c1536700pyz.LJI;
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        latchProcessOptions.LJFF = map;
        if (c1536700pyz.LJFF) {
            prefetchPartial = LatchProcessOptions.PrefetchPartial.NATIVE;
        } else {
            prefetchPartial = LatchProcessOptions.PrefetchPartial.LATCH;
        }
        Intrinsics.checkNotNullParameter(prefetchPartial, "<set-?>");
        latchProcessOptions.LJ = prefetchPartial;
        return latchProcessOptions;
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final void LLD(String url) throws JSONException {
        String str;
        C1429820nCb c1429820nCb;
        Intrinsics.checkNotNullParameter(url, "url");
        C085U c085u = C085U.LIZ;
        String bizKey = this.LIZ;
        c085u.getClass();
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        LinkedList linkedList = (LinkedList) ((LinkedHashMap) C085U.LIZIZ).get(url);
        if (linkedList != null && (!linkedList.isEmpty())) {
            InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("optimize_type", 2);
            JSONObject jSONObject2 = new JSONObject();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Object objRemoveFirst = linkedList.removeFirst();
            Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "linkedList.removeFirst()");
            jSONObject2.put("duration", jElapsedRealtime - ((Number) objRemoveFirst).longValue());
            JSONObject jSONObject3 = new JSONObject();
            AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(bizKey);
            if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str = c1429820nCb.LIZ) == null) {
                str = "88888";
            }
            jSONObject3.put("virtual_aid", str);
            interfaceC1458630nx4LJZ.LIZIZ(null, "latch_ng_callback", url, jSONObject, jSONObject2, null, jSONObject3, 0, null);
        }
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final void LLF(String url) throws JSONException {
        Object objCreateFailure;
        Pair<Boolean, Long> pairRemove;
        int i;
        String str;
        C1429820nCb c1429820nCb;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            objCreateFailure = Uri.parse(url).getPath();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.se.lat.lat2", "rcom2du", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null || (pairRemove = this.LIZJ.remove(objCreateFailure)) == null) {
            return;
        }
        boolean zBooleanValue = pairRemove.getFirst().booleanValue();
        long jLongValue = pairRemove.getSecond().longValue();
        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
        JSONObject jSONObject = new JSONObject();
        if (zBooleanValue) {
            i = 3;
        } else {
            i = 4;
        }
        jSONObject.put("optimize_type", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", SystemClock.elapsedRealtime() - jLongValue);
        JSONObject jSONObject3 = new JSONObject();
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(this.LIZ);
        if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str = c1429820nCb.LIZ) == null) {
            str = "88888";
        }
        jSONObject3.put("virtual_aid", str);
        interfaceC1458630nx4LJZ.LIZIZ(null, "latch_ng_callback", url, jSONObject, jSONObject2, null, jSONObject3, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final void LJII(String url, boolean z) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            objCreateFailure = Uri.parse(url).getPath();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.se.lat.lat2", "rcom2st", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
            this.LIZJ.put(objCreateFailure, new Pair(Boolean.valueOf(z), Long.valueOf(SystemClock.elapsedRealtime())));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    @Override // com.bytedance.android.annie.service.latch.ILatchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.bytedance.android.annie.service.latch.ILatchService.PrefetchStrategy, java.lang.String> LJFF(android.net.Uri r20, java.lang.String r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1536690pyy.LJFF(android.net.Uri, java.lang.String):kotlin.Pair");
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final C1536700pyz LIZLLL(long j, String display, String errMsg, final String str) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        final C1536700pyz c1536700pyz = new C1536700pyz();
        c1536700pyz.LIZIZ = j;
        c1536700pyz.LIZJ = display;
        c1536700pyz.LIZ = errMsg;
        Boolean boolLIZ = AnnieConfigSettingKeys.LATCH_PREFER_NATIVE_PREFETCH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "LATCH_PREFER_NATIVE_PREFETCH.value");
        c1536700pyz.LJFF = boolLIZ.booleanValue();
        c1536700pyz.LIZLLL = new InterfaceC1537520q0J() { // from class: X.0q0D
            @Override // X.InterfaceC1537520q0J
            public final void LIZ(C1537490q0G perfMetric) throws JSONException {
                String str2;
                C1429820nCb c1429820nCb;
                Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
                InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                String str3 = str;
                JSONObject jSONObject = perfMetric.LIZIZ;
                JSONObject jSONObject2 = perfMetric.LIZ;
                JSONObject jSONObject3 = perfMetric.LIZJ;
                JSONObject jSONObject4 = new JSONObject();
                AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(this.LIZ);
                if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str2 = c1429820nCb.LIZ) == null) {
                    str2 = "88888";
                }
                jSONObject4.put("virtual_aid", str2);
                interfaceC1458630nx4LJZ.LIZIZ(null, "latch_timeline", str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, 1, c1536700pyz.LJ);
            }

            @Override // X.InterfaceC1537520q0J
            public final void LIZIZ(C1537510q0I jsbPromiseMetric) throws JSONException {
                String str2;
                Integer num;
                String str3;
                C1429820nCb c1429820nCb;
                C1429820nCb c1429820nCb2;
                Intrinsics.checkNotNullParameter(jsbPromiseMetric, "jsbPromiseMetric");
                InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                String str4 = str;
                JSONObject jSONObject = jsbPromiseMetric.LIZ;
                JSONObject jSONObject2 = new JSONObject();
                C1536690pyy c1536690pyy = this;
                ConcurrentHashMap<String, AnnieBizConfig> concurrentHashMap = C1482800oa3.LIZJ;
                AnnieBizConfig annieBizConfig = concurrentHashMap.get(c1536690pyy.LIZ);
                if (annieBizConfig == null || (c1429820nCb2 = annieBizConfig.LIZIZ) == null || (str2 = c1429820nCb2.LIZ) == null) {
                    str2 = "88888";
                }
                jSONObject2.put("virtual_aid", str2);
                interfaceC1458630nx4LJZ.LIZIZ(null, "latch_jsb_promise", str4, jSONObject, null, null, jSONObject2, 1, c1536700pyz.LJ);
                Object obj = jsbPromiseMetric.LIZ.get("status_code");
                if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 1) {
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ2 = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    String str5 = str;
                    JSONObject jSONObject3 = jsbPromiseMetric.LIZ;
                    JSONObject jSONObject4 = jsbPromiseMetric.LIZIZ;
                    JSONObject jSONObject5 = jsbPromiseMetric.LIZJ;
                    JSONObject jSONObject6 = new JSONObject();
                    AnnieBizConfig annieBizConfig2 = concurrentHashMap.get(this.LIZ);
                    if (annieBizConfig2 == null || (c1429820nCb = annieBizConfig2.LIZIZ) == null || (str3 = c1429820nCb.LIZ) == null) {
                        str3 = "88888";
                    }
                    jSONObject6.put("virtual_aid", str3);
                    interfaceC1458630nx4LJZ2.LIZIZ(null, "latch_jsb_promise_fail", str5, jSONObject3, jSONObject4, jSONObject5, jSONObject6, 0, c1536700pyz.LJ);
                }
            }

            @Override // X.InterfaceC1537520q0J
            public final void LIZJ(String transferType, String errMessage, String engineType, int i, int i2, int i3, Map extras) throws JSONException {
                String str2;
                String str3;
                C1429820nCb c1429820nCb;
                C1429820nCb c1429820nCb2;
                Intrinsics.checkNotNullParameter(transferType, "transferType");
                Intrinsics.checkNotNullParameter(errMessage, "errMessage");
                Intrinsics.checkNotNullParameter(engineType, "engineType");
                Intrinsics.checkNotNullParameter(extras, "extras");
                InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                String str4 = str;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cached", i2);
                jSONObject.put("status_code", i);
                jSONObject.put("transfer_type", transferType);
                jSONObject.put("err_msg", errMessage);
                jSONObject.put("timeout", i3);
                jSONObject.put("engine_type", engineType);
                for (Map.Entry entry : extras.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                JSONObject jSONObject2 = new JSONObject();
                AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(this.LIZ);
                if (annieBizConfig == null || (c1429820nCb2 = annieBizConfig.LIZIZ) == null || (str2 = c1429820nCb2.LIZ) == null) {
                    str2 = "88888";
                }
                jSONObject2.put("virtual_aid", str2);
                interfaceC1458630nx4LJZ.LIZIZ(null, "latch_result_all", str4, jSONObject, null, null, jSONObject2, 1, c1536700pyz.LJ);
                if (i != 1) {
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ2 = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    String str5 = str;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("status_code", i);
                    jSONObject3.put("err_msg", errMessage);
                    jSONObject3.put("timeout", i3);
                    for (Map.Entry entry2 : extras.entrySet()) {
                        jSONObject3.put((String) entry2.getKey(), entry2.getValue());
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    AnnieBizConfig annieBizConfig2 = C1482800oa3.LIZJ.get(this.LIZ);
                    if (annieBizConfig2 == null || (c1429820nCb = annieBizConfig2.LIZIZ) == null || (str3 = c1429820nCb.LIZ) == null) {
                        str3 = "88888";
                    }
                    jSONObject4.put("virtual_aid", str3);
                    interfaceC1458630nx4LJZ2.LIZIZ(null, "latch_result_error", str5, jSONObject3, null, null, jSONObject4, 0, c1536700pyz.LJ);
                }
            }
        };
        return c1536700pyz;
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final int LJJL(Context context, String str, Uri schema, C1536700pyz latchProcessOptions) {
        String string;
        String queryParameter;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
        if (str == null) {
            return -1;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "randomUUID().toString()");
        boolean z = false;
        boolean booleanQueryParameter = schema.getBooleanQueryParameter("enableLatchXBridge", false);
        latchProcessOptions.LJ = string2;
        C1449170nho.LIZ("enableRegisterXBridge", latchProcessOptions.LJI, booleanQueryParameter);
        Map<String, String> map = latchProcessOptions.LJI;
        Boolean boolLIZ = AnnieConfigSettingKeys.LATCH_ENABLE_CHECK_VERSION.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "LATCH_ENABLE_CHECK_VERSION.value");
        C1449170nho.LIZ("enableCheckVersion", map, boolLIZ.booleanValue());
        C471620IUr c471620IUr = this.LIZLLL;
        InterfaceC1536740pz3 interfaceC1536740pz3 = (InterfaceC1536740pz3) this.LIZIZ.getValue();
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        String queryParameter2 = schema.getQueryParameter("loader_name");
        if (queryParameter2 != null) {
            builderBuildUpon.appendQueryParameter("loader_name", queryParameter2);
            z = true;
        }
        String queryParameter3 = schema.getQueryParameter("lock_resource");
        if (queryParameter3 != null) {
            builderBuildUpon.appendQueryParameter("lock_resource", queryParameter3);
            String queryParameter4 = schema.getQueryParameter("forest_session_id");
            if (queryParameter4 != null) {
                if (StringsKt__StringsKt.isBlank(queryParameter4)) {
                    queryParameter4 = string2;
                }
                builderBuildUpon.appendQueryParameter("forest_session_id", queryParameter4);
            }
        } else {
            if (!z) {
                string = str;
            }
            queryParameter = schema.getQueryParameter("open_time");
            longOrNull = null;
            if (queryParameter != null && (!StringsKt__StringsKt.isBlank(queryParameter))) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter);
            }
            C1536730pz2 c1536730pz2 = new C1536730pz2(interfaceC1536740pz3.LIZIZ(context, str, new C1429150nBW(context, schema, string, longOrNull), LLIIZ(latchProcessOptions)));
            c471620IUr.getClass();
            int iIncrementAndGet = c471620IUr.LIZIZ.incrementAndGet();
            c471620IUr.LIZ.put(Integer.valueOf(iIncrementAndGet), TuplesKt.to(c1536730pz2, string2));
            return iIncrementAndGet;
        }
        string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "{\n                uriBui….toString()\n            }");
        queryParameter = schema.getQueryParameter("open_time");
        longOrNull = null;
        if (queryParameter != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter);
        }
        C1536730pz2 c1536730pz22 = new C1536730pz2(interfaceC1536740pz3.LIZIZ(context, str, new C1429150nBW(context, schema, string, longOrNull), LLIIZ(latchProcessOptions)));
        c471620IUr.getClass();
        int iIncrementAndGet2 = c471620IUr.LIZIZ.incrementAndGet();
        c471620IUr.LIZ.put(Integer.valueOf(iIncrementAndGet2), TuplesKt.to(c1536730pz22, string2));
        return iIncrementAndGet2;
    }

    @Override // com.bytedance.android.annie.service.latch.ILatchService
    public final InterfaceC1483720obX LJLLILLLL(Context context, String str, Uri schema, long j, C1536700pyz latchProcessOptions, boolean z) {
        String str2;
        Integer intOrNull;
        InterfaceC1483720obX first;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
        if (!z) {
            return new C1536730pz2(((InterfaceC1536740pz3) this.LIZIZ.getValue()).LIZ(LLIIZ(latchProcessOptions)));
        }
        if (context == null) {
            str2 = "context is null";
        } else if (str == null) {
            str2 = "url is null";
        } else {
            str2 = "";
        }
        if (str2.length() > 0) {
            InterfaceC1536740pz3 interfaceC1536740pz3 = (InterfaceC1536740pz3) this.LIZIZ.getValue();
            LatchProcessOptions latchProcessOptionsLLIIZ = LLIIZ(latchProcessOptions);
            latchProcessOptionsLLIIZ.LIZ = str2;
            return new C1536730pz2(interfaceC1536740pz3.LIZ(latchProcessOptionsLLIIZ));
        }
        String queryParameter = schema.getQueryParameter("latch_id");
        if (queryParameter != null && (true ^ StringsKt__StringsKt.isBlank(queryParameter)) && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
            Pair<InterfaceC1483720obX, String> pairRemove = this.LIZLLL.LIZ.remove(Integer.valueOf(intOrNull.intValue()));
            if (pairRemove != null && (first = pairRemove.getFirst()) != null) {
                return first;
            }
        }
        InterfaceC1536740pz3 interfaceC1536740pz32 = (InterfaceC1536740pz3) this.LIZIZ.getValue();
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNull(str);
        return new C1536730pz2(interfaceC1536740pz32.LIZIZ(context, str, new C1429150nBW(context, schema, str, Long.valueOf(j)), LLIIZ(latchProcessOptions)));
    }
}
