package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationModel;
import com.bytedance.ug.sdk.luckydog.window.notification.LuckyDogNotificationManager;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.json.JSONException;

/* renamed from: X.151A, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151A implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        LinkedHashSet<String> notificationSet;
        LinkedHashSet linkedHashSet = null;
        try {
            LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
            if (localSettings != null && (notificationSet = localSettings.getNotificationSet()) != null && (!notificationSet.isEmpty())) {
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator<String> it = notificationSet.iterator();
                while (it.hasNext()) {
                    linkedHashSet2.add(new Gson().fromJson(it.next(), InAppNotificationModel.class));
                }
                linkedHashSet = linkedHashSet2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.man.WindowLocalStorage", "getNotificationSet", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("WindowLocalStorage", "getNotificationSet meet throwable, " + th);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkShowNotification, notificationModelSet = ");
        sb.append(linkedHashSet);
        LuckyDogLogger.i("LuckyDogNotificationManager", StringBuilderCache.release(sb));
        if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                final InAppNotificationModel inAppNotificationModel = (InAppNotificationModel) it2.next();
                if (inAppNotificationModel != null) {
                    HashSet hashSet = (HashSet) LuckyDogNotificationManager.LIZJ;
                    if (hashSet.contains(Long.valueOf(inAppNotificationModel.notificationId))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkShowNotification, id = ");
                        sb2.append(inAppNotificationModel.notificationId);
                        sb2.append(" is processing");
                        LuckyDogLogger.i("LuckyDogNotificationManager", StringBuilderCache.release(sb2));
                    } else {
                        hashSet.add(Long.valueOf(inAppNotificationModel.notificationId));
                        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                        if (currentTimeStamp <= 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("checkShowNotification, currentTime error, value = ");
                            sb3.append(currentTimeStamp);
                            LuckyDogLogger.i("LuckyDogNotificationManager", StringBuilderCache.release(sb3));
                            return;
                        }
                        long j = inAppNotificationModel.showTimeMs - currentTimeStamp;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("currentTime= ");
                        sb4.append(currentTimeStamp);
                        sb4.append(", timeDiff= ");
                        sb4.append(j);
                        LuckyDogLogger.i("LuckyDogNotificationManager", StringBuilderCache.release(sb4));
                        if (j > 0) {
                            HashMap map = (HashMap) LuckyDogNotificationManager.LIZIZ;
                            Runnable runnable = (Runnable) map.get(Long.valueOf(inAppNotificationModel.notificationId));
                            if (runnable != null) {
                                QmiHandler.removeCallbacks2(LuckyDogNotificationManager.LIZ, runnable);
                            }
                            Runnable runnable2 = new Runnable() { // from class: X.151B
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    LuckyDogNotificationManager.LIZ(inAppNotificationModel);
                                }
                            };
                            map.put(Long.valueOf(inAppNotificationModel.notificationId), runnable2);
                            LuckyDogNotificationManager.LIZ.postDelayed(runnable2, j);
                        } else {
                            LuckyDogNotificationManager.LIZ(inAppNotificationModel);
                        }
                    }
                }
            }
        }
    }
}
