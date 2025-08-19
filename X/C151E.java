package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.window.ColdPopupModel;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.base.window.CancelDataModel;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.151E, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151E {
    public static final Set<Long> LIZ = new HashSet();
    public static final TransmitHandler LIZIZ;
    public static final Map<Long, Runnable> LIZJ;
    public static final AtomicBoolean LIZLLL;

    public static void LIZIZ() {
        LuckyDogLogger.i("LuckyDogDialogManager", "checkShowPopupDialog is called");
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        Runnable runnable = new Runnable() { // from class: X.151D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinkedHashSet<PopupModel> linkedHashSetLIZJ = AnonymousClass1518.LIZJ();
                if (linkedHashSetLIZJ != null && !linkedHashSetLIZJ.isEmpty()) {
                    Iterator<PopupModel> it = linkedHashSetLIZJ.iterator();
                    while (it.hasNext()) {
                        PopupModel next = it.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkShowPopupDialog= ");
                        sb.append(next);
                        LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb));
                        if (next != null && next.getPopupId() > 0) {
                            Set<Long> set = C151E.LIZ;
                            if (((HashSet) set).contains(Long.valueOf(next.getPopupId()))) {
                                C151E.LJFF(next.getPopupId(), "", "dialog is checking", "dialog is checking", false);
                            } else {
                                ((HashSet) set).add(Long.valueOf(next.getPopupId()));
                                C151E.LJII(next);
                            }
                        }
                    }
                }
            }
        };
        luckyDogSDKConfigManager.getClass();
        LuckyDogSDKConfigManager.LIZ(runnable);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogDialogManager_<clinit>_sHandler");
        LIZIZ = transmitHandler;
        LIZJ = new ConcurrentHashMap();
        LIZLLL = new AtomicBoolean(true);
    }

    public static boolean LIZ(long j) {
        ArrayList<Long> arrayListLIZ;
        CancelDataModel cancelDataModel = (CancelDataModel) ((ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class)).getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.cancel_data", CancelDataModel.class);
        if (cancelDataModel != null && cancelDataModel.LIZ() != null && !cancelDataModel.LIZ().isEmpty() && (arrayListLIZ = cancelDataModel.LIZ()) != null && arrayListLIZ.contains(Long.valueOf(j))) {
            LIZJ(cancelDataModel);
            return true;
        }
        return false;
    }

    public static void LIZJ(CancelDataModel cancelDataModel) {
        ArrayList<Long> arrayListLIZ;
        if (cancelDataModel != null && (arrayListLIZ = cancelDataModel.LIZ()) != null) {
            Iterator<Long> it = arrayListLIZ.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                C151C c151c = new C151C(jLongValue);
                luckyDogSDKConfigManager.getClass();
                LuckyDogSDKConfigManager.LIZ(c151c);
            }
        }
    }

    public static void LJII(PopupModel popupModel) {
        long popupId;
        boolean z;
        if (popupModel == null) {
            popupId = -11;
        } else {
            popupId = popupModel.getPopupId();
        }
        if (popupModel != null) {
            z = true;
        } else {
            z = false;
        }
        LJFF(popupId, "", "showPopupDialog is called", "showPopupDialog is called", z);
        if (popupModel.getPopupType() != 3 && popupModel.getPopupType() != 2) {
            C204986152v.LJ(popupModel);
        } else {
            C204985152u.LIZJ(popupModel);
        }
    }

    public static void LJ(long j) {
        if (!LuckyDogSDKApiManager.getInstance().LJJ) {
            LuckyDogLogger.d("DialogALog", "LuckyDogDialogManager removeColdPopData close");
            return;
        }
        String strLIZIZ = AnonymousClass1518.LIZIZ();
        if (TextUtils.isEmpty(strLIZIZ)) {
            LuckyDogLogger.i("DialogALog", "LuckyDogDialogManager removeColdPopData coldPopData is null");
            return;
        }
        try {
            PopupModel popupModel = (PopupModel) new Gson().fromJson(strLIZIZ, PopupModel.class);
            if (popupModel != null && j == popupModel.getPopupId()) {
                AnonymousClass1518.LJI("");
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.di.LuckyDogDialogManager", "removeColdPopData", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DialogALog", "LuckyDogDialogManager removeColdPopData err = " + th);
        }
        LuckyDogLogger.i("DialogALog", "LuckyDogDialogManager removeColdPopData fail pop_id = " + j);
    }

    public static void LJIIIIZZ(boolean z) {
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateColdRequestResult LuckyDogLocalSettings is null isSuccess = ");
            sb.append(z);
            LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb));
            return;
        }
        if (z) {
            localSettings.setColdRequestFailTimes(0);
            LuckyDogLogger.i("LuckyDogDialogManager", "updateColdRequestResult success ");
            return;
        }
        int coldRequestFailTimes = localSettings.getColdRequestFailTimes() + 1;
        if (coldRequestFailTimes >= 3) {
            AnonymousClass1518.LJI("");
            LuckyDogLogger.i("LuckyDogDialogManager", "updateColdRequestResult fail times >= 3");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateColdRequestResult fail times = ");
        sb2.append(coldRequestFailTimes);
        LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb2));
        localSettings.setColdRequestFailTimes(coldRequestFailTimes);
    }

    public static void LIZLLL(ColdPopupModel coldPopupModel) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestColdPopup is called, coldPopupModel = ");
        sb.append(coldPopupModel);
        LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb));
        final boolean z = LuckyDogSDKApiManager.getInstance().LJJ;
        final String strLIZIZ = AnonymousClass1518.LIZIZ();
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
        if (appExtraConfig != null && appExtraConfig.isEnableLoadingDialogDataByPopupGet()) {
            return;
        }
        if (coldPopupModel == null) {
            if (z && !TextUtils.isEmpty(strLIZIZ)) {
                AnonymousClass1518.LJI("");
                LuckyDogLogger.i("LuckyDogDialogManager", "coldPopup clear data coldPopupModel is null");
                return;
            }
            return;
        }
        if (coldPopupModel.getColdPopups() != null && coldPopupModel.getColdPopups().size() > 0) {
            Iterator<ColdPopupModel.ColdDataInfo> it = coldPopupModel.getColdPopups().iterator();
            while (it.hasNext()) {
                final ColdPopupModel.ColdDataInfo next = it.next();
                if (next != null && !TextUtils.isEmpty(next.getActivityUrl())) {
                    LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                    Runnable runnable = new Runnable() { // from class: X.151F
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                String strBody = NetworkWrapper.executePostAddTag(next.getActivityUrl(), C151E.LJI(strLIZIZ, z), true).body();
                                if (TextUtils.isEmpty(strBody)) {
                                    LuckyDogLogger.i("LuckyDogDialogManager", "coldPopup response is null ");
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject(strBody);
                                int iOptInt = jSONObject.optInt("err_no", -1);
                                String strOptString = jSONObject.optString("err_tips");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("errNo = ");
                                sb2.append(iOptInt);
                                sb2.append(", errTips = ");
                                sb2.append(strOptString);
                                sb2.append(", url = ");
                                sb2.append(next.getActivityUrl());
                                LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb2));
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onRequestColdPopup, data = ");
                                sb3.append(jSONObjectOptJSONObject);
                                LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb3));
                                if (iOptInt == 0) {
                                    if (jSONObjectOptJSONObject != null) {
                                        C151E.LJIIIIZZ(true);
                                        PopupModel popupModel = (PopupModel) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), PopupModel.class);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("onRequestColdPopup, popupModel = ");
                                        sb4.append(popupModel);
                                        LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb4));
                                        if (popupModel != null && popupModel.getPopupId() > 0) {
                                            String str = "cold_start";
                                            if (!popupModel.isColdStart()) {
                                                str = "personal_settings";
                                            }
                                            popupModel.setEnterFrom(str);
                                            LuckyDogEventHelper.sendPopupReceiveEvent(popupModel.getPopupId(), popupModel.getTitle(), popupModel.getPopupKey(), str, popupModel.getIsForce());
                                            if (!popupModel.isColdStart()) {
                                                LuckyDogLogger.i("LuckyDogDialogManager", "onRequestColdPopup, isColdStart = false, save dialog data to local");
                                                LuckyDogLocalStorage.addPopup2Set(new Gson().toJson(popupModel));
                                                long popupId = popupModel.getPopupId();
                                                String type = LuckyDialogConstants.PopupType.DYNAMIC_POP.getType();
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("onRequestColdPopup, isNotColdStart ");
                                                sb5.append(jSONObjectOptJSONObject);
                                                C151E.LJFF(popupId, type, "popup receive", StringBuilderCache.release(sb5), true);
                                                C151E.LIZIZ();
                                                return;
                                            }
                                            LuckyDogLogger.i("LuckyDogDialogManager", "onRequestColdPopup, isColdStart = true");
                                            long popupId2 = popupModel.getPopupId();
                                            String type2 = LuckyDialogConstants.PopupType.CLOD_POP.getType();
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("onRequestColdPopup, isColdStart ");
                                            sb6.append(jSONObjectOptJSONObject);
                                            C151E.LJFF(popupId2, type2, "popup receive", StringBuilderCache.release(sb6), true);
                                            C151E.LJII(popupModel);
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("onRequestColdPopup, set cold data = ");
                                            sb7.append(jSONObjectOptJSONObject);
                                            sb7.append(", forbidden= ");
                                            sb7.append(popupModel.LIZIZ());
                                            LuckyDogLogger.i("LuckyDogDialogManager", StringBuilderCache.release(sb7));
                                            if (z && !popupModel.LIZIZ()) {
                                                AnonymousClass1518.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (z && !TextUtils.isEmpty(strLIZIZ)) {
                                        AnonymousClass1518.LJI("");
                                    }
                                    LuckyDogLogger.i("LuckyDogDialogManager", "onRequestColdPopup, data = null");
                                    C151E.LJIIIIZZ(true);
                                    return;
                                }
                                C151E.LJIIIIZZ(false);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.di.LuckyDogDialogManager$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("coldPopup request exception:");
                                sb8.append(e);
                                LuckyDogLogger.e("LuckyDogDialogManager", StringBuilderCache.release(sb8), e);
                            }
                        }
                    };
                    luckyDogSDKConfigManager.getClass();
                    LuckyDogSDKConfigManager.LIZ(runnable);
                }
            }
        }
    }

    public static JSONObject LJI(String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        LuckyDogLogger.i("LuckyDogDialogManager", "coldPopup setColdRequestParams data = " + str);
        if (z) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    AtomicBoolean atomicBoolean = LIZLLL;
                    if (atomicBoolean.get()) {
                        PopupModel popupModel = (PopupModel) new Gson().fromJson(str, PopupModel.class);
                        if (popupModel != null && popupModel.LIZIZ()) {
                            AnonymousClass1518.LJI("");
                            LuckyDogLogger.i("LuckyDogDialogManager", "coldPopup isForbiddenColdRequest clear data");
                            return jSONObject;
                        }
                        if (popupModel != null && !TextUtils.isEmpty(popupModel.LIZ()) && popupModel.getPopupId() > 0 && popupModel.getTsExpireMs() > TimeManager.inst().getCurrentTimeStamp()) {
                            jSONObject.put("resource_id", popupModel.LIZ());
                            jSONObject.put("pop_id", popupModel.getPopupId());
                            atomicBoolean.set(false);
                            LuckyDogLogger.i("LuckyDogDialogManager", "coldPopup add params , resource_id = " + popupModel.LIZ());
                            return jSONObject;
                        }
                        LuckyDogLogger.i("LuckyDogDialogManager", "coldPopup popupModel is null model = " + popupModel);
                        return jSONObject;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.di.LuckyDogDialogManager", "setColdRequestParams", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyDogDialogManager", "coldPopup getColdResourceId err = " + th);
            }
        }
        return jSONObject;
    }

    public static void LJFF(long j, String str, String str2, String str3, boolean z) {
        C1155670g4Q c1155670g4Q = new C1155670g4Q();
        c1155670g4Q.LIZIZ("popupId", String.valueOf(j));
        c1155670g4Q.LIZIZ(MiPushCommandMessage.KEY_REASON, str3);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("pop_type", str);
        }
        map.put("status", Boolean.valueOf(z));
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("DialogALog", str2, map, c1155670g4Q);
    }
}
