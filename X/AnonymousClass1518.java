package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationModel;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1518, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1518 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZIZ() {
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings != null) {
            String coldPopData = localSettings.getColdPopData();
            Intrinsics.checkExpressionValueIsNotNull(coldPopData, "luckyDogSettingsManager.coldPopData");
            return coldPopData;
        }
        String pref = SharePrefHelper.getInstance("activity_local.sp").getPref("key_cold_pop_data", "");
        Intrinsics.checkExpressionValueIsNotNull(pref, "SharePrefHelper.getInsta…ef(KEY_COLD_POP_DATA, \"\")");
        return pref;
    }

    @JvmStatic
    public static final LinkedHashSet<PopupModel> LIZJ() {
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
            LinkedHashSet<PopupModel> linkedHashSet = new LinkedHashSet<>();
            Iterator<String> it = popupSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                PopupModel popupModel = (PopupModel) new Gson().fromJson(next, PopupModel.class);
                if (popupModel != null) {
                    linkedHashSet.add(popupModel);
                } else {
                    popupSet.remove(next);
                }
            }
            return linkedHashSet;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.man.WindowLocalStorage", "getPopupSet", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("WindowLocalStorage", "getPopupSet meet throwable, " + th);
            return null;
        }
    }

    @JvmStatic
    public static final boolean LIZLLL(long j) {
        LinkedHashSet<Long> shownNotificationIdSet;
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings != null && (shownNotificationIdSet = localSettings.getShownNotificationIdSet()) != null && !shownNotificationIdSet.isEmpty()) {
            return shownNotificationIdSet.contains(Long.valueOf(j));
        }
        return false;
    }

    @JvmStatic
    public static final void LJI(String str) {
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings != null) {
            localSettings.setColdPopData(str);
        } else {
            SharePrefHelper.getInstance("activity_local.sp").setPref("key_cold_pop_data", str);
        }
    }

    @JvmStatic
    public static final void LJII(long j) {
        LinkedHashSet<Long> linkedHashSet;
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings == null || (linkedHashSet = localSettings.getShownPopupIdSet()) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        if (linkedHashSet.size() >= 20) {
            Iterator<Long> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (linkedHashSet.remove(it.next())) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        linkedHashSet.add(Long.valueOf(j));
        LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings2 != null) {
            localSettings2.setShownPopupIdSet(linkedHashSet);
        }
    }

    @JvmStatic
    public static final void LIZ(String str) {
        LinkedHashSet<String> linkedHashSet;
        try {
            long jOptLong = new JSONObject(str).optLong("letter_id");
            if (LIZLLL(jOptLong)) {
                LuckyDogLogger.i("WindowLocalStorage", "hasShownNotification, letter id = " + jOptLong);
                return;
            }
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings == null || (linkedHashSet = localSettings.getNotificationSet()) == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            if (!linkedHashSet.isEmpty()) {
                Iterator<String> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    if (((InAppNotificationModel) new Gson().fromJson(it.next(), InAppNotificationModel.class)).notificationId == jOptLong) {
                        LuckyDogLogger.i("WindowLocalStorage", "addNotification2Set --> " + jOptLong + " has exist");
                        return;
                    }
                }
            }
            linkedHashSet.add(str);
            LuckyDogLogger.i("WindowLocalStorage", "addNotification2Set --> add success");
            LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings2 != null) {
                localSettings2.setNotificationSet(linkedHashSet);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowLocalStorage", "addNotification2Set", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.i("WindowLocalStorage", "addNotification2Set meet throwable, " + e);
        }
    }

    @JvmStatic
    public static final void LJ(long j) {
        LinkedHashSet<String> notificationSet;
        try {
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings != null && (notificationSet = localSettings.getNotificationSet()) != null && (!notificationSet.isEmpty())) {
                Iterator<String> it = notificationSet.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (((InAppNotificationModel) new Gson().fromJson(next, InAppNotificationModel.class)).notificationId == j) {
                        notificationSet.remove(next);
                        LuckyDogLogger.i("WindowLocalStorage", "removeNotificationFromSet --> " + j + " has remove");
                        LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                        if (localSettings2 != null) {
                            localSettings2.setNotificationSet(notificationSet);
                            return;
                        }
                        return;
                    }
                }
            }
            LuckyDogLogger.i("WindowLocalStorage", "removeNotificationFromSet --> remove failed");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowLocalStorage", "removeNotificationFromSet", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.i("WindowLocalStorage", "removeNotificationFromSet meet throwable, " + e);
        }
    }

    @JvmStatic
    public static final void LJFF(long j) {
        LinkedHashSet<String> popupSet;
        try {
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings != null && (popupSet = localSettings.getPopupSet()) != null && (!popupSet.isEmpty())) {
                Iterator<String> it = popupSet.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    PopupModel model = (PopupModel) new Gson().fromJson(next, PopupModel.class);
                    Intrinsics.checkExpressionValueIsNotNull(model, "model");
                    if (model.getPopupId() == j) {
                        popupSet.remove(next);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removePopupFromSet --> ");
                        sb.append(j);
                        sb.append(" has remove");
                        LuckyDogLogger.i("WindowLocalStorage", StringBuilderCache.release(sb));
                        LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                        if (localSettings2 != null) {
                            localSettings2.setPopupSet(popupSet);
                        }
                        C151E.LJFF(j, "", "removePopupFromSet success", "removePopupFromSet success", true);
                        return;
                    }
                }
            }
            LuckyDogLogger.i("WindowLocalStorage", "removePopupFromSet --> remove failed");
            C151E.LJFF(j, "", "removePopupFromSet fail", "removePopupFromSet fail", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.man.WindowLocalStorage", "removePopupFromSet", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removePopupFromSet meet throwable, ");
            sb2.append(th);
            LuckyDogLogger.i("WindowLocalStorage", StringBuilderCache.release(sb2));
        }
    }
}
