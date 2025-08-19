package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.teen.protection.api.TimeLockApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kDB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314860kDB {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static C1314840kD9 LIZJ;
    public static final List<String> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf("TeenTimeLockActivity", "CrossPlatformActivity", "DeepLinkHandlerActivity", "TransDeepLinkHandlerActivity", "BulletContainerActivity", "LiveDummyActivity", "FaceLoadingActivity", "ToygerPortActivity");

    public static void LJFF() {
        Application application;
        C1314840kD9 c1314840kD9;
        ALog.i("TeenTimeLock", "stopIllegalPageMonitor");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null && (c1314840kD9 = LIZJ) != null) {
            application.unregisterActivityLifecycleCallbacks(c1314840kD9);
        }
        LIZJ = null;
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        jSONObject.put("is_login", AccountProxyService.userService().isLogin());
        jSONObject.put("is_teen_mode", ComplianceServiceProvider.teenModeService().isTeenModeON());
        jSONObject.put("is_U14", ComplianceServiceProvider.teenModeService().isU14());
        Boolean cache = C818910Vxe.LIZ.LJI().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        jSONObject.put("is_fore_teen", cache.booleanValue());
        int i = C817200Vut.LIZ[ComplianceServiceProvider.parentalService().getRole().ordinal()];
        if (i != 1) {
            if (i != 2) {
                jSONObject.put("parent_platform_role", "none");
            } else {
                jSONObject.put("parent_platform_role", "child");
            }
        } else {
            jSONObject.put("parent_platform_role", "parent");
        }
        jSONObject.put("time_limit", TeenTimeManager.LJIIIZ() / 1000);
    }

    @JvmStatic
    public static final void LIZJ(String type) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        LIZ = false;
        if (!C1314890kDE.LIZ().LJFF()) {
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("lock_page_show", type);
        Intrinsics.checkNotNull(jSONObjectPut);
        LIZ(jSONObjectPut);
        long jLJ = TeenTimeManager.LJ();
        long jLIZJ = TeenTimeManager.LIZJ();
        if (jLIZJ - jLJ < 21600000) {
            jSONObjectPut.put("has_sync", true);
        } else {
            jSONObjectPut.put("has_sync", false);
        }
        JSONObject jSONObject = new JSONObject();
        long j = 1000;
        jSONObject.put("local_cache_time", TeenTimeManager.LJI() / j);
        jSONObject.put("server_record_time", Keva.getRepo("teen_only_time_lock_repo").getLong("server_record_time", 0L) / j);
        jSONObject.put("last_sync_time", jLJ);
        jSONObject.put("server_timestamp", jLIZJ);
        ALog.i("TeenTimeLock", "monitorLockPageShow, category: " + jSONObjectPut + ", extra: " + jSONObject);
        if (C1314890kDE.LIZ().LJIIIZ()) {
            C1285320jRX c1285320jRX = new C1285320jRX();
            c1285320jRX.LIZ = "teen_compliance_page_event_v2";
            c1285320jRX.LIZJ = jSONObjectPut;
            c1285320jRX.LJ = jSONObject;
            c1285320jRX.LJFF = true;
            ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
        } else {
            ApmAgent.monitorEvent("teen_compliance_page_event_v2", jSONObjectPut, null, jSONObject);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = jSONObjectPut.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilderNewBuilder.appendParam(next, jSONObjectPut.get(next));
        }
        Iterator<String> itKeys2 = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            eventMapBuilderNewBuilder.appendParam(next2, jSONObject.get(next2));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_compliance_page_event_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "monitorLockPageShow", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        if (Intrinsics.areEqual(type, "time_lock")) {
            str = "time_lock_popup_show";
        } else {
            str = "curfew_popup_show";
        }
        TimeLockApi.LIZ.getClass();
        TimeLockApi timeLockApiLIZ = C1311860k8L.LIZ();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("close_type", "check_password");
        timeLockApiLIZ.reportUserEvent(str, "popup", jSONObject2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<BaseResponse>() { // from class: X.0L5X
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportUserEvent success t=");
                sb.append(FormatExtensionKtKt.toJSONString(t2));
                ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportUserEvent, ");
                sb.append(e.getLocalizedMessage());
                ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(String type, String reason) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZ = false;
        if (!C1314890kDE.LIZ().LJFF()) {
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("lock_page_close", type);
        jSONObjectPut.put("unlock_reason", reason);
        Intrinsics.checkNotNull(jSONObjectPut);
        LIZ(jSONObjectPut);
        ALog.i("TeenTimeLock", "monitorLockPageClose, category: " + jSONObjectPut);
        if (C1314890kDE.LIZ().LJIIIZ()) {
            C1285320jRX c1285320jRX = new C1285320jRX();
            c1285320jRX.LIZ = "teen_compliance_page_event_v2";
            c1285320jRX.LIZJ = jSONObjectPut;
            c1285320jRX.LJFF = true;
            ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
        } else {
            ApmAgent.monitorEvent("teen_compliance_page_event_v2", jSONObjectPut, null, null);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = jSONObjectPut.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilderNewBuilder.appendParam(next, jSONObjectPut.get(next));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_compliance_page_event_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "monitorLockPageClose", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        if (Intrinsics.areEqual(type, "time_lock")) {
            str = "time_lock_popup_close";
        } else {
            str = "curfew_popup_close";
        }
        TimeLockApi.LIZ.getClass();
        TimeLockApi timeLockApiLIZ = C1311860k8L.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("close_type", reason);
        timeLockApiLIZ.reportUserEvent(str, "popup", jSONObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<BaseResponse>() { // from class: X.0L5W
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportUserEvent success t=");
                sb.append(FormatExtensionKtKt.toJSONString(t2));
                ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportUserEvent, ");
                sb.append(e.getLocalizedMessage());
                ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
            }
        });
    }

    @JvmStatic
    public static final void LIZLLL(int i, String str) throws JSONException {
        if (!C1314890kDE.LIZ().LJFF()) {
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("password_error", i);
        Intrinsics.checkNotNull(jSONObjectPut);
        LIZ(jSONObjectPut);
        JSONObject jSONObjectPut2 = new JSONObject().put("message", str);
        ALog.i("TeenTimeLock", "monitorPasswordError, category: " + jSONObjectPut + ", extra: " + jSONObjectPut2);
        ApmAgent.monitorEvent("teen_compliance_page_event_v2", jSONObjectPut, null, jSONObjectPut2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = jSONObjectPut.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilderNewBuilder.appendParam(next, jSONObjectPut.get(next));
        }
        Iterator<String> itKeys2 = jSONObjectPut2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            eventMapBuilderNewBuilder.appendParam(next2, jSONObjectPut2.get(next2));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_compliance_page_event_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "monitorPasswordError", "(ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJ(long j, String scene, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!C1314890kDE.LIZ().LJFF()) {
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("record_time_fail", scene);
        jSONObjectPut.put("record_time", j / 1000);
        JSONObject jSONObjectPut2 = new JSONObject().put("message", str);
        ALog.i("TeenTimeLock", "monitorTimeRecordFail, category: " + jSONObjectPut + ", extra: " + jSONObjectPut2);
        ApmAgent.monitorEvent("teen_compliance_page_event_v2", jSONObjectPut, null, jSONObjectPut2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = jSONObjectPut.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilderNewBuilder.appendParam(next, jSONObjectPut.get(next));
        }
        Iterator<String> itKeys2 = jSONObjectPut2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            eventMapBuilderNewBuilder.appendParam(next2, jSONObjectPut2.get(next2));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_compliance_page_event_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "com.ss.android.ugc.aweme.teen.protection.TeenTimeLockMonitorV2", "monitorTimeRecordFail", "(Ljava/lang/String;JLjava/lang/String;)V", ProfileManager.VERSION);
    }
}
