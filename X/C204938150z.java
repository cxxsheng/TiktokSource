package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.150z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204938150z {
    public static C204932150t LIZ;
    public static ConcurrentSkipListSet<PopupModel> LJIIIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final CopyOnWriteArrayList<JSONObject> LJFF = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<JSONObject> LJI = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<JSONObject> LJII = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<JSONObject> LJIIIIZZ = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean LJIIJ = new AtomicBoolean(false);

    @JvmStatic
    public static final ConcurrentSkipListSet<PopupModel> LIZLLL() {
        LinkedHashSet<String> popupSet;
        try {
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings != null) {
                popupSet = localSettings.getPopupSet();
            } else {
                popupSet = null;
            }
            if (popupSet == null || !(!popupSet.isEmpty())) {
                return null;
            }
            ConcurrentSkipListSet<PopupModel> concurrentSkipListSet = new ConcurrentSkipListSet<>();
            Iterator<String> it = popupSet.iterator();
            while (it.hasNext()) {
                PopupModel popupModel = (PopupModel) new Gson().fromJson(it.next(), PopupModel.class);
                if (popupModel != null) {
                    concurrentSkipListSet.add(popupModel);
                }
            }
            return concurrentSkipListSet;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.wi.LuckyDogDialogTracker", "getPopupSet", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyDogDialogTracker", "getPopupSet meet throwable, " + th);
            return null;
        }
    }

    @JvmStatic
    public static final synchronized void LJIIJJI() {
        boolean zBooleanValue;
        Boolean bool;
        AtomicBoolean atomicBoolean = LIZJ;
        C151U c151u = C151N.LIZ;
        C151S c151sLIZIZ = C151N.LIZIZ(ILuckyDogCommonSettingsService.Channel.STATIC);
        if (c151sLIZIZ != null && (bool = (Boolean) c151sLIZIZ.LJIIIIZZ(Boolean.TYPE, "data.common_info.extra.lucky_sidechain_tracker.enable_dialog_tracker")) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        atomicBoolean.set(zBooleanValue);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSettings switch = ");
        sb.append(atomicBoolean.get());
        LuckyDogLogger.i("LuckyDogDialogTracker", StringBuilderCache.release(sb));
        LIZLLL.set(true);
        if (LJ.get()) {
            LuckyDogLogger.i("LuckyDogDialogTracker", "pending init");
            LJFF();
        }
    }

    public static void LIZ() {
        LuckyDogLogger.i("LuckyDogDialogTracker", "afterUpdate call");
        CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList = LJFF;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<JSONObject> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                LJII(next.optLong("popup_id", 0L), next.optString("pop_name"), next.optString("pop_key"), next.optString("enter_from"), next.optBoolean("is_force"));
            }
        }
        LJFF.clear();
        CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList2 = LJIIIIZZ;
        if (!copyOnWriteArrayList2.isEmpty()) {
            Iterator<JSONObject> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                JSONObject next2 = it2.next();
                LJIIJ(next2.optLong("popup_id", 0L), next2.optString("status"));
            }
        }
        LJIIIIZZ.clear();
        CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList3 = LJI;
        if (!copyOnWriteArrayList3.isEmpty()) {
            Iterator<JSONObject> it3 = copyOnWriteArrayList3.iterator();
            while (it3.hasNext()) {
                JSONObject next3 = it3.next();
                LJIIIZ(next3.optLong("popup_id", 0L), next3.optString("pop_name"), next3.optString("pop_key"), next3.optString("enter_from"), next3.optString("popup_reason"), next3.optBoolean("is_force"));
            }
        }
        LJI.clear();
        CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList4 = LJII;
        if (!copyOnWriteArrayList4.isEmpty()) {
            Iterator<JSONObject> it4 = copyOnWriteArrayList4.iterator();
            while (it4.hasNext()) {
                JSONObject next4 = it4.next();
                LJI(next4.optLong("popup_id", 0L), next4.optString("pop_name"), next4.optString("pop_key"), next4.optString("enter_from"), next4.optString("popup_reason"), next4.optBoolean("is_force"));
            }
        }
        LJII.clear();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.150w] */
    @JvmStatic
    public static final synchronized void LJFF() {
        AtomicBoolean atomicBoolean = LJIIJ;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            LJIIIZ = LIZLLL();
            LuckyDogLogger.i("LuckyDogDialogTracker", "update popup model");
        }
        if (!LIZLLL.get()) {
            LuckyDogLogger.i("LuckyDogDialogTracker", "未获取开关数据，等待数据更新");
            LJ.set(true);
            return;
        }
        LJ.set(false);
        if (!LIZJ.get()) {
            LuckyDogLogger.i("LuckyDogDialogTracker", "开关关闭，无法进行全链路埋点上报");
            LIZIZ.set(true);
            LuckyDogLogger.i("LuckyDogDialogTracker", "release 释放资源");
            LIZ = null;
            ConcurrentSkipListSet<PopupModel> concurrentSkipListSet = LJIIIZ;
            if (concurrentSkipListSet != null) {
                concurrentSkipListSet.clear();
            }
            LJFF.clear();
            LJI.clear();
            LJII.clear();
            LJIIIIZZ.clear();
            return;
        }
        AtomicBoolean atomicBoolean2 = LIZIZ;
        if (atomicBoolean2.get()) {
            LuckyDogLogger.i("LuckyDogDialogTracker", "already init");
            return;
        }
        LuckyDogLogger.i("LuckyDogDialogTracker", "init call");
        LIZ = new C204932150t(new InterfaceC204936150x() { // from class: X.150w
            @Override // X.InterfaceC204936150x
            public final void LIZ(final String str, final JSONObject jSONObject) {
                LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.150y
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(9:28|3|(1:5)|6|(1:8)|9|(1:11)|12|(1:14))|(2:30|15)|20|26|21|24|25|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e8, code lost:
                    
                        r4 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e9, code lost:
                    
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "popupTrackEvent", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                        com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e("popupTrackEvent", r4.getLocalizedMessage(), r4);
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 259
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC204937150y.run():void");
                    }
                });
            }
        });
        LJIIIIZZ();
        LIZ();
        atomicBoolean2.set(true);
    }

    @JvmStatic
    public static final void LJIIIIZZ() throws JSONException {
        AnonymousClass1510 anonymousClass1510;
        Integer numValueOf;
        C204932150t c204932150t;
        List<PopupModel> listLIZ;
        boolean z;
        LuckyDogLogger.i("LuckyDogDialogTracker", "update");
        ConcurrentSkipListSet<PopupModel> concurrentSkipListSet = LJIIIZ;
        boolean z2 = false;
        if (concurrentSkipListSet != null) {
            Iterator<PopupModel> it = concurrentSkipListSet.iterator();
            while (it.hasNext()) {
                PopupModel model = it.next();
                C204932150t c204932150t2 = LIZ;
                if (c204932150t2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(model, "model");
                    String strValueOf = String.valueOf(model.getPopupId());
                    String title = model.getTitle();
                    String popupKey = model.getPopupKey();
                    String enterFrom = model.getEnterFrom();
                    if (model.getIsForce() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c204932150t2.LIZ(strValueOf, LJ(title, popupKey, enterFrom, z));
                }
            }
        }
        C151U c151u = C151N.LIZ;
        ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        if (c151sLIZIZ != null) {
            anonymousClass1510 = (AnonymousClass1510) c151sLIZIZ.LJIIIIZZ(AnonymousClass1510.class, "data.common_info");
        } else {
            anonymousClass1510 = null;
        }
        C151S c151sLIZIZ2 = C151N.LIZIZ(channel);
        if (c151sLIZIZ2 != null) {
            numValueOf = Integer.valueOf(c151sLIZIZ2.LJII(c151sLIZIZ2.LIZJ));
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rainPopupModel = null ? ");
        if (anonymousClass1510 == null) {
            z2 = true;
        }
        sb.append(z2);
        sb.append(" version = ");
        sb.append(numValueOf);
        LuckyDogLogger.i("LuckyDogDialogTracker", StringBuilderCache.release(sb));
        if (anonymousClass1510 != null && (listLIZ = anonymousClass1510.LIZ()) != null) {
            for (PopupModel model2 : listLIZ) {
                C204932150t c204932150t3 = LIZ;
                if (c204932150t3 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(model2, "model");
                    c204932150t3.LIZ(String.valueOf(model2.getPopupId()), null);
                }
            }
        }
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        String pref = SharePrefHelper.getInstance("activity_local.sp").getPref("key_cold_pop_data", "");
        if (localSettings != null) {
            pref = localSettings.getColdPopData();
        }
        try {
            if (!TextUtils.isEmpty(pref)) {
                PopupModel popupModel = (PopupModel) new Gson().fromJson(pref, PopupModel.class);
                if (popupModel != null && (c204932150t = LIZ) != null) {
                    c204932150t.LIZ(String.valueOf(popupModel.getPopupId()), null);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.wi.LuckyDogDialogTracker", "getColdPopModel", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogDialogTracker", "getColdPopModel err = " + th);
        }
        C204932150t c204932150t4 = LIZ;
        if (c204932150t4 != null) {
            LuckyDogLogger.i(c204932150t4.LJ, "onActivateCachedTrackedObjectEnd call");
            Iterator<Map.Entry<String, JSONObject>> it2 = c204932150t4.LIZ.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, JSONObject> next = it2.next();
                if (!c204932150t4.LIZIZ.contains(next.getKey())) {
                    JSONObject jSONObjectOptJSONObject = next.getValue().optJSONObject("extra_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    TimeManager timeManagerInst = TimeManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
                    jSONObjectOptJSONObject.put("event_end_time_ms", timeManagerInst.getCurrentTimeStamp());
                    next.getValue().put("extra_data", jSONObjectOptJSONObject);
                    InterfaceC204936150x interfaceC204936150x = c204932150t4.LJFF;
                    String key = next.getKey();
                    JSONObject value = next.getValue();
                    c204932150t4.LIZJ("untracked", value);
                    interfaceC204936150x.LIZ(key, value);
                    it2.remove();
                    String str = c204932150t4.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stopTrackingObject remove ");
                    sb2.append(next.getKey());
                    LuckyDogLogger.i(str, StringBuilderCache.release(sb2));
                }
            }
        }
    }

    @JvmStatic
    public static final synchronized void LJIIJ(long j, String str) {
        C204932150t c204932150t;
        if (!LIZIZ.get()) {
            LJIIIIZZ.add(LIZJ(j, null, null, null, null, str, false));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateObjectStatus status = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyDogDialogTracker", StringBuilderCache.release(sb));
        if (LIZIZ(String.valueOf(j), str) && (c204932150t = LIZ) != null) {
            c204932150t.LIZLLL(String.valueOf(j), str);
        }
    }

    public static boolean LIZIZ(String str, String str2) {
        JSONObject jSONObject;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        C204932150t c204932150t = LIZ;
        if (c204932150t != null) {
            synchronized (c204932150t) {
                ConcurrentHashMap<String, JSONObject> concurrentHashMap = c204932150t.LIZ;
                if (concurrentHashMap != null && (jSONObject = concurrentHashMap.get(str)) != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("status");
                    if (strOptString != null && strOptString.length() != 0) {
                        if (Intrinsics.areEqual(str2, strOptString)) {
                            return false;
                        }
                        LuckyDialogConstants.PopupStatus popupStatus = LuckyDialogConstants.PopupStatus.ENQUEUE;
                        if (Intrinsics.areEqual(strOptString, popupStatus.getStatus())) {
                            if (Intrinsics.areEqual(str2, LuckyDialogConstants.PopupStatus.RECEIVE.getStatus())) {
                                return false;
                            }
                        } else if (Intrinsics.areEqual(strOptString, LuckyDialogConstants.PopupStatus.DEQUEUE.getStatus())) {
                            if (Intrinsics.areEqual(str2, LuckyDialogConstants.PopupStatus.RECEIVE.getStatus()) || Intrinsics.areEqual(str2, popupStatus.getStatus())) {
                                return false;
                            }
                        } else if (Intrinsics.areEqual(strOptString, LuckyDialogConstants.PopupStatus.SHOW.getStatus())) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        }
        return true;
    }

    public static JSONObject LJ(String str, String str2, String str3, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pop_name", str);
            jSONObject.put("pop_key", str2);
            jSONObject.put("enter_from", str3);
            jSONObject.put("is_force", z);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.wi.LuckyDogDialogTracker", "getTrackData", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogDialogTracker", "getTrackData e = " + th);
            return jSONObject;
        }
    }

    @JvmStatic
    public static final void LJII(long j, String str, String str2, String str3, boolean z) {
        if (!LIZIZ.get()) {
            LJFF.add(LIZJ(j, str, str2, str3, null, null, z));
        }
        LuckyDogLogger.i("LuckyDogDialogTracker", "trackNewObject");
        C204932150t c204932150t = LIZ;
        if (c204932150t != null) {
            String strValueOf = String.valueOf(j);
            JSONObject jSONObjectLJ = LJ(str, str2, str3, z);
            JSONObject jSONObjectLIZIZ = c204932150t.LIZ.get(strValueOf);
            try {
                if (jSONObjectLIZIZ != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("extra_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONObjectOptJSONObject.put("receive_count", jSONObjectOptJSONObject.optInt("receive_count", 0) + 1);
                    jSONObjectLIZIZ.put("extra_data", jSONObjectOptJSONObject);
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("receive_count", 1);
                    TimeManager timeManagerInst = TimeManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
                    jSONObject.put("event_receive_time_ms", timeManagerInst.getCurrentTimeStamp());
                    jSONObjectLIZIZ = c204932150t.LIZIZ(strValueOf, jSONObjectLJ, new JSONObject(), jSONObject);
                }
                c204932150t.LIZ.put(strValueOf, jSONObjectLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "trackNewObject", "java/lang/Throwable", ProfileManager.VERSION);
                String str4 = c204932150t.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trackNewObject e = ");
                sb.append(th);
                LuckyDogLogger.e(str4, StringBuilderCache.release(sb));
            }
        }
    }

    @JvmStatic
    public static final void LJI(long j, String str, String str2, String str3, String str4, boolean z) {
        if (!LIZIZ.get()) {
            LJII.add(LIZJ(j, str, str2, str3, str4, null, z));
        }
        LuckyDogLogger.i("LuckyDogDialogTracker", "stopTrackingObject");
        C204932150t c204932150t = LIZ;
        if (c204932150t != null) {
            String strValueOf = String.valueOf(j);
            JSONObject jSONObjectLJ = LJ(str, str2, str3, z);
            JSONObject jSONObjectLIZIZ = c204932150t.LIZ.get(strValueOf);
            JSONObject jSONObject = new JSONObject();
            try {
                if (jSONObjectLIZIZ != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("extra_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    TimeManager timeManagerInst = TimeManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
                    jSONObjectOptJSONObject.put("event_end_time_ms", timeManagerInst.getCurrentTimeStamp());
                    jSONObjectLIZIZ.put("extra_data", jSONObjectOptJSONObject);
                    c204932150t.LIZJ(str4, jSONObjectLIZIZ);
                } else {
                    String str5 = c204932150t.LJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stopTrackingObject abnormal_untracked reason = ");
                    sb.append(str4);
                    LuckyDogLogger.i(str5, StringBuilderCache.release(sb));
                    jSONObject.put("abnormal_untracked", 1);
                    jSONObject.put(str4, 1);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("receive_count", 0);
                    TimeManager timeManagerInst2 = TimeManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(timeManagerInst2, "TimeManager.inst()");
                    jSONObject2.put("event_receive_time_ms", timeManagerInst2.getCurrentTimeStamp());
                    TimeManager timeManagerInst3 = TimeManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(timeManagerInst3, "TimeManager.inst()");
                    jSONObject2.put("event_end_time_ms", timeManagerInst3.getCurrentTimeStamp());
                    jSONObjectLIZIZ = c204932150t.LIZIZ(strValueOf, jSONObjectLJ, jSONObject, jSONObject2);
                }
                c204932150t.LIZ.remove(strValueOf);
                String str6 = c204932150t.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("stopTrackingObject remove ");
                sb2.append(strValueOf);
                LuckyDogLogger.i(str6, StringBuilderCache.release(sb2));
                c204932150t.LJFF.LIZ(strValueOf, jSONObjectLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "stopTrackingObject", "java/lang/Throwable", ProfileManager.VERSION);
                String str7 = c204932150t.LJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("stopTrackingObject e = ");
                sb3.append(th);
                LuckyDogLogger.e(str7, StringBuilderCache.release(sb3));
            }
        }
    }

    @JvmStatic
    public static final void LJIIIZ(long j, String str, String str2, String str3, String str4, boolean z) {
        if (!LIZIZ.get()) {
            LJI.add(LIZJ(j, str, str2, str3, str4, null, z));
        }
        LuckyDogLogger.i("LuckyDogDialogTracker", "updateObjectReason");
        C204932150t c204932150t = LIZ;
        if (c204932150t != null) {
            String strValueOf = String.valueOf(j);
            JSONObject jSONObjectLJ = LJ(str, str2, str3, z);
            JSONObject jSONObjectLIZIZ = c204932150t.LIZ.get(strValueOf);
            JSONObject jSONObject = new JSONObject();
            try {
                if (jSONObjectLIZIZ != null) {
                    c204932150t.LIZJ(str4, jSONObjectLIZIZ);
                } else {
                    String str5 = c204932150t.LJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateObjectReason abnormal_untracked reason = ");
                    sb.append(str4);
                    LuckyDogLogger.i(str5, StringBuilderCache.release(sb));
                    jSONObject.put("abnormal_untracked", 1);
                    jSONObject.put(str4, 1);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("receive_count", 0);
                    TimeManager timeManagerInst = TimeManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
                    jSONObject2.put("event_receive_time_ms", timeManagerInst.getCurrentTimeStamp());
                    jSONObjectLIZIZ = c204932150t.LIZIZ(strValueOf, jSONObjectLJ, jSONObject, jSONObject2);
                }
                c204932150t.LIZ.put(strValueOf, jSONObjectLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "updateObjectReason", "java/lang/Throwable", ProfileManager.VERSION);
                String str6 = c204932150t.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("activateCachedTrackedObject e = ");
                sb2.append(th);
                LuckyDogLogger.e(str6, StringBuilderCache.release(sb2));
            }
        }
    }

    public static JSONObject LIZJ(long j, String str, String str2, String str3, String str4, String str5, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_force", z);
            jSONObject.put("popup_id", j);
            if (str != null) {
                jSONObject.put("pop_name", str);
            }
            if (str2 != null) {
                jSONObject.put("pop_key", str2);
            }
            if (str3 != null) {
                jSONObject.put("enter_from", str3);
            }
            if (str4 != null) {
                jSONObject.put("popup_reason", str4);
            }
            if (str5 != null) {
                jSONObject.put("status", str5);
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.wi.LuckyDogDialogTracker", "createPendingData", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogDialogTracker", "createPendingData e = " + th);
        }
        return jSONObject;
    }
}
