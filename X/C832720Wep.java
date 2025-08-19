package X;

import android.app.Application;
import com.bytedance.bdauditsdkbase.TMProcessKillerConfigCache;
import com.bytedance.bdauditsdkbase.core.TimonAmsDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMInjection;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832720Wep {
    public static C832570Wea LIZ = new C832570Wea(false, false, 120000, false, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList());

    public static void LIZ(Application application) throws Exception {
        C832570Wea c832570Wea;
        boolean z;
        JsonObject jsonObjectLIZ;
        JsonObject jsonObject;
        C832730Weq.LIZ = new InterfaceC832740Wer() { // from class: X.0Wes
            @Override // X.InterfaceC832740Wer
            public final void log(String str) {
                if (str == null) {
                    str = "";
                }
                C1243720iMR.LJ("ProcessKiller", str);
            }

            @Override // X.InterfaceC832740Wer
            public final void reportException(Throwable th) {
                C1243490iM4.LIZIZ().monitorThrowable(th, "ProcessKiller", MapsKt__MapsKt.emptyMap());
            }
        };
        if (C1246500iQv.LIZJ(application) && (jsonObjectLIZ = C1243460iM1.LIZ("timon_config")) != null) {
            JsonElement jsonElement = ((JsonObject) GsonProtectorUtils.fromJson(TMInjection.LIZ(), (JsonElement) jsonObjectLIZ, JsonObject.class)).get("anti_survival_switch");
            if (jsonElement == null || (jsonObject = jsonElement.getAsJsonObject()) == null) {
                jsonObject = new JsonObject();
            }
            TMProcessKillerConfigCache.LIZJ.getClass();
            try {
                if (jsonObject.has("enable")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ = C832580Web.LIZ();
                    JsonElement jsonElement2 = jsonObject.get("enable");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "jsonObject.get(KEY_ENABLE)");
                    interfaceC832770WeuLIZ.putBoolean("enable", jsonElement2.getAsBoolean());
                } else {
                    C832580Web.LIZ().remove("enable");
                }
                if (jsonObject.has("monitor_enable")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ2 = C832580Web.LIZ();
                    JsonElement jsonElement3 = jsonObject.get("monitor_enable");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "jsonObject.get(KEY_MONITOR_ENABLE)");
                    interfaceC832770WeuLIZ2.putBoolean("monitor_enable", jsonElement3.getAsBoolean());
                } else {
                    C832580Web.LIZ().remove("monitor_enable");
                }
                if (jsonObject.has("monitor_check_threshold")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ3 = C832580Web.LIZ();
                    JsonElement jsonElement4 = jsonObject.get("monitor_check_threshold");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement4, "jsonObject.get(KEY_MONITOR_CHECK_THRESHOLD)");
                    interfaceC832770WeuLIZ3.putLong("monitor_check_threshold", jsonElement4.getAsLong());
                } else {
                    C832580Web.LIZ().remove("monitor_check_threshold");
                }
                if (jsonObject.has("sticky_swap_enable")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ4 = C832580Web.LIZ();
                    JsonElement jsonElement5 = jsonObject.get("sticky_swap_enable");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "jsonObject.get(KEY_STICKY_SWAP_ENABLE)");
                    interfaceC832770WeuLIZ4.putBoolean("sticky_swap_enable", jsonElement5.getAsBoolean());
                } else {
                    C832580Web.LIZ().remove("sticky_swap_enable");
                }
                if (jsonObject.has("sticky_service_list")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ5 = C832580Web.LIZ();
                    JsonArray asJsonArray = jsonObject.getAsJsonArray("sticky_service_list");
                    Intrinsics.checkExpressionValueIsNotNull(asJsonArray, "jsonObject.getAsJsonArray(KEY_STICKY_SERVICE_LIST)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                    Iterator<JsonElement> it = asJsonArray.iterator();
                    while (it.hasNext()) {
                        JsonElement it2 = it.next();
                        Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                        arrayList.add(it2.getAsString());
                    }
                    interfaceC832770WeuLIZ5.putString("sticky_service_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                } else {
                    C832580Web.LIZ().remove("sticky_service_list");
                }
                if (jsonObject.has("redirect_service_v2")) {
                    String redirectMap = TMInjection.LIZ().toJson((JsonElement) jsonObject.getAsJsonObject("redirect_service_v2"));
                    InterfaceC832770Weu interfaceC832770WeuLIZ6 = C832580Web.LIZ();
                    Intrinsics.checkExpressionValueIsNotNull(redirectMap, "redirectMap");
                    interfaceC832770WeuLIZ6.putString("redirect_service_v2", redirectMap);
                } else {
                    C832580Web.LIZ().remove("redirect_service_v2");
                }
                if (jsonObject.has("manually_clean_service")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ7 = C832580Web.LIZ();
                    JsonArray asJsonArray2 = jsonObject.getAsJsonArray("manually_clean_service");
                    Intrinsics.checkExpressionValueIsNotNull(asJsonArray2, "jsonObject.getAsJsonArra…Y_MANUALLY_CLEAN_SERVICE)");
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray2, 10));
                    Iterator<JsonElement> it3 = asJsonArray2.iterator();
                    while (it3.hasNext()) {
                        JsonElement it4 = it3.next();
                        Intrinsics.checkExpressionValueIsNotNull(it4, "it");
                        arrayList2.add(it4.getAsString());
                    }
                    interfaceC832770WeuLIZ7.putString("manually_clean_service", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                } else {
                    C832580Web.LIZ().remove("manually_clean_service");
                }
                if (jsonObject.has("forbidden_job_scheduler")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ8 = C832580Web.LIZ();
                    JsonElement jsonElement6 = jsonObject.get("forbidden_job_scheduler");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement6, "jsonObject.get(KEY_FORBIDDEN_JOB_SCHEDULER)");
                    interfaceC832770WeuLIZ8.putBoolean("forbidden_job_scheduler", jsonElement6.getAsBoolean());
                } else {
                    C832580Web.LIZ().remove("forbidden_job_scheduler");
                }
                if (jsonObject.has("forbidden_alarm_service")) {
                    InterfaceC832770Weu interfaceC832770WeuLIZ9 = C832580Web.LIZ();
                    JsonElement jsonElement7 = jsonObject.get("forbidden_alarm_service");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement7, "jsonObject.get(KEY_FORBIDDEN_ALARM_SERVICE)");
                    interfaceC832770WeuLIZ9.putBoolean("forbidden_alarm_service", jsonElement7.getAsBoolean());
                } else {
                    C832580Web.LIZ().remove("forbidden_alarm_service");
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bda.TMProcessKillerConfigCache$Companion", "pu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C832580Web c832580Web = TMProcessKillerConfigCache.LIZJ;
        c832580Web.getClass();
        if (C832580Web.LIZ().contains("enable")) {
            c832570Wea = null;
        } else {
            c832570Wea = LIZ;
        }
        TMProcessKillerConfigCache tMProcessKillerConfigCache = new TMProcessKillerConfigCache(c832570Wea);
        if (c832570Wea != null) {
            z = c832570Wea.LIZ;
        } else {
            c832580Web.getClass();
            z = C832580Web.LIZ().getBoolean("enable", false);
        }
        if (z && TimonAmsDelegate.INSTANCE.isInitial() && tMProcessKillerConfigCache.LIZ()) {
            C832730Weq.LIZ("AutoStartReporter enable");
            C832630Weg c832630Weg = new C832630Weg();
            long j = 120000;
            if (c832570Wea == null) {
                j = C832580Web.LIZ().getLong("monitor_check_threshold", 120000L);
            }
            c832630Weg.LIZIZ(j, application);
        }
    }
}
