package X;

import Y.AComparatorS91S0000000_41;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.callback.INotificationCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationModel;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;

/* renamed from: X.152z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204990152z {
    public static final Map<String, Object> LIZ;
    public static volatile boolean LIZIZ;
    public static INotificationCallback LIZJ;
    public static volatile String LIZLLL;
    public static final PriorityBlockingQueue<AnonymousClass1538> LJ = new PriorityBlockingQueue<>(6, new AComparatorS91S0000000_41(12));
    public static final TransmitHandler LJFF;
    public static final AppLifecycleCallback LJI;
    public static final C153D LJII;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.153D] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NotificationQueueManager_<clinit>_S_HANDLER");
        LJFF = transmitHandler;
        LJI = new EmptyLifecycleCallback() { // from class: X.1537
            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
            public final void onEnterActivityForeground(Activity activity) {
                super.onEnterActivityForeground(activity);
                C204990152z.LIZJ();
            }

            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
            public final void onEnterBackground(Activity activity) {
                super.onEnterBackground(activity);
                try {
                    PriorityBlockingQueue<AnonymousClass1538> priorityBlockingQueue = C204990152z.LJ;
                    if (priorityBlockingQueue.size() <= 0) {
                        LuckyDogLogger.i("NotificationActivityManager", "reportLetterRequestPollWhenBackground, QUEUE'size <= 0");
                        return;
                    }
                    Iterator<AnonymousClass1538> it = priorityBlockingQueue.iterator();
                    while (it.hasNext()) {
                        AnonymousClass1538 next = it.next();
                        InAppNotificationModel inAppNotificationModelLIZ = next.LIZ();
                        if (!TextUtils.isEmpty(next.LIZLLL) && inAppNotificationModelLIZ != null) {
                            AnonymousClass1535.LIZJ(inAppNotificationModelLIZ.notificationId, next.LIZLLL, inAppNotificationModelLIZ.title, inAppNotificationModelLIZ.pushKey, false);
                            next.LIZLLL = "";
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.no.NotificationQueueManager", "reportLetterRequestPollWhenBackground", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("NotificationActivityManager", e.getLocalizedMessage(), e);
                }
            }
        };
        HashMap map = new HashMap();
        LIZ = map;
        map.put("com.bytedance.ug.sdk.luckycat.library.ui.redpacket.RedPacketActivity", new Object());
        LifecycleSDK.registerAppLifecycleCallback(LJI);
        LJII = new Runnable() { // from class: X.153D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C204990152z.LJ.isEmpty()) {
                    QmiHandler.removeCallbacks2(C204990152z.LJFF, C204990152z.LJII);
                } else {
                    C204990152z.LIZJ();
                    C204990152z.LJFF.postDelayed(C204990152z.LJII, 5000L);
                }
            }
        };
    }

    public static void LIZJ() {
        boolean z;
        AnonymousClass1538 next;
        PriorityBlockingQueue<AnonymousClass1538> priorityBlockingQueue;
        String str;
        boolean zIsAppForeground = LifecycleSDK.isAppForeground();
        if (TextUtils.isEmpty(LIZLLL) && !LIZIZ && !LJ.isEmpty() && zIsAppForeground) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("satisfyPopNotificationCondition: isForeground = ");
        sb.append(zIsAppForeground);
        sb.append(" queue size = ");
        PriorityBlockingQueue<AnonymousClass1538> priorityBlockingQueue2 = LJ;
        sb.append(priorityBlockingQueue2.size());
        sb.append(" preparing ");
        sb.append(LIZIZ);
        sb.append(" enable = ");
        sb.append(TextUtils.isEmpty(LIZLLL));
        LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb));
        AnonymousClass1538 anonymousClass1538Peek = priorityBlockingQueue2.peek();
        if (!z) {
            if (anonymousClass1538Peek != null) {
                if (!zIsAppForeground) {
                    str = "background";
                } else {
                    str = "unable";
                }
                if (LIZIZ) {
                    str = "processing";
                }
                anonymousClass1538Peek.LIZLLL = str;
                return;
            }
            return;
        }
        LIZIZ = true;
        Activity activityLIZJ = AnonymousClass1534.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryShowNotification, current activity: ");
        sb2.append(activityLIZJ);
        LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb2));
        if (LIZ(activityLIZJ)) {
            LIZIZ = false;
            AnonymousClass1538 anonymousClass1538Peek2 = priorityBlockingQueue2.peek();
            if (anonymousClass1538Peek2 != null) {
                if (activityLIZJ != null) {
                    anonymousClass1538Peek2.LIZLLL = "in_global_block_list";
                    return;
                } else {
                    anonymousClass1538Peek2.LIZLLL = "top_activity_null";
                    return;
                }
            }
            return;
        }
        LuckyDogLogger.i("NotificationActivityManager", "popNotification");
        if (!priorityBlockingQueue2.isEmpty()) {
            synchronized (C204990152z.class) {
                long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                Iterator<AnonymousClass1538> it = priorityBlockingQueue2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        long j = next.LIZ.getLong("key_expire_time_ms", -1L);
                        if (j != -1 && currentTimeStamp != 0 && j < currentTimeStamp) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("pollNotification: notification has expired, currentTime= ");
                            sb3.append(currentTimeStamp);
                            sb3.append(", expiredTime= ");
                            sb3.append(j);
                            LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb3));
                            it.remove();
                            if (next.LIZ() != null) {
                                AnonymousClass1518.LJ(next.LIZ().notificationId);
                            }
                            if (next.LIZ() != null) {
                                AnonymousClass1535.LIZJ(next.LIZ().notificationId, "expired", next.LIZ().title, next.LIZ().pushKey, false);
                            }
                        } else if (!AnonymousClass1534.LIZIZ(next)) {
                            LuckyDogLogger.i("NotificationActivityManager", "pollNotification: can not poll");
                        } else {
                            boolean zLIZLLL = C1153040g0B.LIZLLL(next.LIZ.getStringArrayList("key_position_url"));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("pollNotification, isInMain = ");
                            sb4.append(zLIZLLL);
                            sb4.append(", request = ");
                            sb4.append(next);
                            LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb4));
                            if (!zLIZLLL) {
                                if (next.LIZ.getInt("key_scene", 0) != 2) {
                                    it.remove();
                                    break;
                                }
                            } else if (next.LIZ.getInt("key_scene", 0) != -2) {
                                it.remove();
                                break;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("pollNotification: ");
                sb5.append(next);
                sb5.append(", after pollNotification QUEUE.size: ");
                priorityBlockingQueue = LJ;
                sb5.append(priorityBlockingQueue.size());
                LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb5));
            }
            if (next == null) {
                LuckyDogLogger.e("NotificationActivityManager", "request must not be null");
                LIZIZ = false;
                return;
            }
            if (C1146870fqE.LIZ.LIZ != null && !(!r0.showNotification(next))) {
                return;
            }
            LIZIZ = false;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("the host can not handler, reEnqueue = ");
            sb6.append(next);
            LuckyDogLogger.i("NotificationActivityManager", StringBuilderCache.release(sb6));
            priorityBlockingQueue.offer(next);
            next.LIZLLL = "block_by_host";
            return;
        }
        LIZIZ = false;
    }

    public static void LIZIZ(INotificationCallback iNotificationCallback) {
        if (iNotificationCallback != null) {
            iNotificationCallback.onNotificationNotShow();
        }
    }

    public static boolean LIZ(Activity activity) {
        List<String> listLIZIZ;
        C153R c153r;
        if (activity != null) {
            if (!((HashMap) LIZ).containsKey(activity.getComponentName().getClassName()) && activity != null) {
                ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
                if (iLuckyDogCommonSettingsService != null && (c153r = (C153R) iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.notification_config", C153R.class)) != null && c153r.LIZ() != null) {
                    for (C153K c153k : c153r.LIZ()) {
                        if (c153k != null && String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId()).equals(c153k.LIZ())) {
                            listLIZIZ = c153k.LIZIZ();
                            break;
                        }
                    }
                    listLIZIZ = null;
                    if (listLIZIZ == null) {
                    }
                    LuckyDogLogger.i("WindowPollUtils", "notificationBlockByServer, blockList is null or size is 0");
                    return false;
                }
                listLIZIZ = null;
                if (listLIZIZ == null && listLIZIZ.size() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("notificationBlockByServer, blockList's size = ");
                    sb.append(listLIZIZ.size());
                    sb.append(", blockList = ");
                    sb.append(listLIZIZ);
                    LuckyDogLogger.i("WindowPollUtils", StringBuilderCache.release(sb));
                    if (!listLIZIZ.contains(activity.getComponentName().getClassName())) {
                        return false;
                    }
                } else {
                    LuckyDogLogger.i("WindowPollUtils", "notificationBlockByServer, blockList is null or size is 0");
                    return false;
                }
            }
        }
        return true;
    }
}
