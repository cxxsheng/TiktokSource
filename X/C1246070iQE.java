package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.binder.BinderEntry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246070iQE {
    public static final C1246070iQE LIZJ = new C1246070iQE();
    public static C2062307vm LIZ = new C2062307vm(false, CollectionsKt__CollectionsKt.emptyList());
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();

    public final synchronized void LIZ() {
        Object objCreateFailure;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("monitor_dynamic");
        try {
            Object objFromJson = TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, (Class<Object>) C2062307vm.class);
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "TMInjection.gson.fromJso…ss.java\n                )");
            LIZ = (C2062307vm) objFromJson;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim13.man.BinderConfigManager", "in", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", thM1869exceptionOrNullimpl.getMessage());
            jSONObject.put("json_config", jsonObjectLIZ);
            TMDataCollector.INSTANCE.reportMonitorEvent("monitor_dynamic_issue", null, null, jSONObject, 0, false);
        }
        if (!LIZ.LIZ()) {
            C1246080iQF.LIZIZ.clear();
            return;
        }
        LIZIZ(LIZ);
        List<InterfaceC1248090iTU> list = C1246230iQU.LIZ;
        C1246080iQF c1246080iQF = C1246080iQF.LIZJ;
        List<InterfaceC1248090iTU> list2 = C1246230iQU.LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list2;
        if (!copyOnWriteArrayList.contains(c1246080iQF)) {
            copyOnWriteArrayList.add(c1246080iQF);
        }
        Iterator it = ((CopyOnWriteArrayList) list2).iterator();
        while (it.hasNext()) {
            InterfaceC1248090iTU interfaceC1248090iTU = (InterfaceC1248090iTU) it.next();
            BinderEntry binderEntry = BinderEntry.LIZIZ;
            if (!((CopyOnWriteArrayList) binderEntry.LIZ).contains(interfaceC1248090iTU)) {
                ((CopyOnWriteArrayList) binderEntry.LIZ).add(interfaceC1248090iTU);
            }
        }
    }

    public static void LIZIZ(C2062307vm c2062307vm) {
        for (C20964083b c20964083b : c2062307vm.LIZIZ()) {
            String strLIZIZ = c20964083b.LIZIZ();
            C1246080iQF.LIZIZ.put(strLIZIZ, new C02VW(strLIZIZ, c20964083b.LIZJ()));
            for (String str : c20964083b.LIZJ()) {
                ConcurrentHashMap<String, Integer> concurrentHashMap = LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c20964083b.LIZIZ());
                sb.append("");
                sb.append(str);
                concurrentHashMap.put(StringBuilderCache.release(sb), Integer.valueOf(c20964083b.LIZ()));
            }
        }
    }
}
