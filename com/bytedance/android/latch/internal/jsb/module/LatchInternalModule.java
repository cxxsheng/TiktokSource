package com.bytedance.android.latch.internal.jsb.module;

import X.C1449160nhn;
import X.C1516930pT6;
import X.C1537070pza;
import X.C1537080pzb;
import X.C1537200pzn;
import X.InterfaceC1527480pk7;
import X.InterfaceC618002Ml;
import android.content.Context;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.internal.util.LatchException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LatchInternalModule extends JSModule {
    public final InterfaceC618002Ml dataHolder;
    public final C1537200pzn monitor;
    public final LatchStateHolder stateHolder;

    @JSMethod
    public final int getSDKVersion() {
        InterfaceC1527480pk7.LIZ.getClass();
        return 1;
    }

    @JSMethod
    public final void initJsFinished() {
        this.monitor.LIZJ();
    }

    @JSMethod
    public final WritableMap getGlobalProps() {
        JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(C1516930pT6.LIZIZ(this.dataHolder.getGlobalProps()));
        Intrinsics.checkNotNullExpressionValue(javaOnlyMapFrom, "from(dataHolder.globalPr….rConvertToJavaOnlyMap())");
        return javaOnlyMapFrom;
    }

    @JSMethod
    public final void readyToRunScript() {
        C1537200pzn c1537200pzn = this.monitor;
        c1537200pzn.LJII(1);
        LatchPerfMetricCollector.LIZ(c1537200pzn.LJ, LatchPerfMetricCollector.PerfPoints.EVALUATE_LATCH_INIT_START, null, null, 0L, 14);
        c1537200pzn.LJI(new C1537080pzb("readyToRunScript", 0, 6));
    }

    @JSMethod
    public final void returnValue(ReadableMap params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        this.monitor.LJIIIIZZ();
        this.stateHolder.LJI(C1516930pT6.LIZLLL(params));
    }

    @JSMethod
    public final WritableMap getFromInitialProps(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Object objLIZ = this.dataHolder.LIZ(key);
        if (objLIZ instanceof Map) {
            objLIZ = C1516930pT6.LIZIZ((Map) objLIZ);
        } else if (objLIZ instanceof List) {
            objLIZ = C1516930pT6.LIZ((List) objLIZ);
        }
        javaOnlyMap.put(key, objLIZ);
        return javaOnlyMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JSMethod
    public final void attach(ReadableMap params) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        C1537200pzn c1537200pzn = this.monitor;
        JSONObject attachJson = C1516930pT6.LIZLLL(params);
        c1537200pzn.getClass();
        Intrinsics.checkNotNullParameter(attachJson, "attachJson");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchJsAttach: ");
        sb.append(attachJson);
        c1537200pzn.LJI(new C1537080pzb(StringBuilderCache.release(sb), 0, 6));
        LatchStateHolder latchStateHolder = this.stateHolder;
        JSONObject json = C1516930pT6.LIZLLL(params);
        latchStateHolder.getClass();
        Intrinsics.checkNotNullParameter(json, "json");
        C1449160nhn c1449160nhn = latchStateHolder.f5556m;
        Boolean bool = Boolean.TRUE;
        String str = c1449160nhn.LIZ.get(c1449160nhn.LIZIZ);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Comparable comparable = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            if (str == 0) {
                numValueOf = null;
            } else {
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.lat.in.lat3", "jsfun1att1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (numValueOf instanceof Boolean) {
                comparable = numValueOf;
            }
            Boolean bool2 = (Boolean) comparable;
            if (bool2 != null) {
                bool = bool2;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            if (str != 0 && !Intrinsics.areEqual(str, ProfileManager.VERSION) && Intrinsics.areEqual(str, "0")) {
                bool = Boolean.FALSE;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            boolean z = str instanceof Boolean;
            Boolean bool3 = str;
            if (!z) {
                bool3 = null;
            }
            Boolean bool4 = bool3;
            if (bool4 != null) {
                bool = bool4;
            }
        }
        if (bool.booleanValue()) {
            latchStateHolder.n = json.optString("version");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatchInternalModule(Context context, Object params) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1537070pza c1537070pza = (C1537070pza) params;
        this.stateHolder = c1537070pza.LIZ;
        this.dataHolder = c1537070pza.LIZIZ;
        this.monitor = c1537070pza.LIZJ;
    }

    @JSMethod
    public final void log(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.monitor.LJI(new C1537080pzb(message, i, "User"));
    }

    @JSMethod
    public final void onError(int i, String message, ReadableMap extra) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Occasion: ");
        sb.append(i);
        sb.append(", message: ");
        sb.append(message);
        sb.append(", extra: ");
        sb.append(extra.toHashMap());
        String message2 = StringBuilderCache.release(sb);
        LatchStateHolder latchStateHolder = this.stateHolder;
        latchStateHolder.getClass();
        Intrinsics.checkNotNullParameter(message2, "message");
        latchStateHolder.e.invoke(new LatchException(-i, message2, null));
        C1537200pzn c1537200pzn = this.monitor;
        HashMap<String, Object> hashMap = extra.toHashMap();
        Intrinsics.checkNotNullExpressionValue(hashMap, "extra.toHashMap()");
        c1537200pzn.LIZLLL(i, message, hashMap);
    }
}
