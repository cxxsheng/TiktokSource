package X;

import Y.AComparatorS91S0000000_41;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogFlexibleDialog;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.PriorityBlockingQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.152y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204989152y {
    public static final Map<String, Object> LIZ;
    public static volatile boolean LIZIZ;
    public static IDialogCallback LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile String LJ;
    public static volatile String LJFF;
    public static final PriorityBlockingQueue<C204988152x> LJI = new PriorityBlockingQueue<>(11, new AComparatorS91S0000000_41(10));
    public static final TransmitHandler LJII;
    public static final AppLifecycleCallback LJIIIIZZ;
    public static final C153C LJIIIZ;

    public static boolean LJFF() {
        return TextUtils.isEmpty(LJFF);
    }

    public static void LJII() {
        IDialogCallback iDialogCallback = LIZJ;
        if (iDialogCallback != null) {
            iDialogCallback.onDismiss();
        }
        LIZJ = null;
    }

    public static void LJIIJJI() {
        Iterator<C204988152x> it = LJI.iterator();
        while (it.hasNext()) {
            if (it.next().LIZJ.getBoolean("key_is_h5_request", false)) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.153C] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DialogActivityManager_<clinit>_S_HANDLER");
        LJII = transmitHandler;
        LJIIIIZZ = new EmptyLifecycleCallback() { // from class: X.1533
            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
            public final void onEnterActivityForeground(Activity activity) {
                super.onEnterActivityForeground(activity);
                C204989152y.LJII.postDelayed(new C153Q(), 1000L);
            }

            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
            public final void onEnterBackground(Activity activity) {
                super.onEnterBackground(activity);
                PriorityBlockingQueue<C204988152x> priorityBlockingQueue = C204989152y.LJI;
                if (priorityBlockingQueue.size() <= 0) {
                    LuckyDogLogger.i("DialogActivityManager", "reportDialogRequestPollWhenBackground, QUEUE'size <= 0");
                    return;
                }
                try {
                    Iterator<C204988152x> it = priorityBlockingQueue.iterator();
                    while (it.hasNext()) {
                        C204988152x next = it.next();
                        if (!TextUtils.isEmpty(next.LJ)) {
                            AnonymousClass1535.LIZIZ(next.LJ, next.LIZIZ(), next.LJFF(), next.LIZ(), next.LIZJ(), false, next.LJFF, next.LJI());
                            next.LJFF = 1;
                            ((CopyOnWriteArraySet) next.LIZIZ).clear();
                            next.LJIIIIZZ("");
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.di.DialogActivityManager", "reportDialogRequestPollWhenBackground", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("DialogActivityManager", e.getLocalizedMessage(), e);
                }
            }

            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
            public final void onActivityDestroyed(Activity activity) {
                String currentLuckyCatUrl;
                super.onActivityDestroyed(activity);
                if ("com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxActivity".equals(activity.getClass().getName()) || "com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxTransparentActivity".equals(activity.getClass().getName())) {
                    ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig = C1146870fqE.LIZ.LIZLLL;
                    if (iLuckyDogAdapterCatConfig != null) {
                        currentLuckyCatUrl = iLuckyDogAdapterCatConfig.getCurrentLuckyCatUrl(activity);
                    } else {
                        currentLuckyCatUrl = "";
                    }
                    if (!TextUtils.isEmpty(currentLuckyCatUrl) && !TextUtils.isEmpty(C204989152y.LJ)) {
                        String queryParameter = C204989152y.LJ;
                        if (TextUtils.isEmpty(queryParameter) || !C1153040g0B.LIZIZ(Uri.parse(queryParameter))) {
                            Uri uri = Uri.parse(queryParameter);
                            queryParameter = uri.getQueryParameter("url");
                            if (TextUtils.isEmpty(queryParameter) || !C1153040g0B.LIZIZ(Uri.parse(queryParameter))) {
                                queryParameter = uri.getQueryParameter("surl");
                            }
                        }
                        if (!TextUtils.isEmpty(queryParameter) && Uri.parse(currentLuckyCatUrl).getPath().equals(Uri.parse(queryParameter).getPath())) {
                            C204989152y.LIZLLL = false;
                            C204989152y.LJ = null;
                            C204989152y.LJII();
                        }
                    }
                }
            }
        };
        HashMap map = new HashMap();
        LIZ = map;
        map.put("com.bytedance.ug.sdk.luckycat.library.ui.redpacket.RedPacketActivity", new Object());
        LifecycleSDK.registerAppLifecycleCallback(LJIIIIZZ);
        LJIIIZ = new Runnable() { // from class: X.153C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C204989152y.LJI.isEmpty()) {
                    QmiHandler.removeCallbacks2(C204989152y.LJII, C204989152y.LJIIIZ);
                } else {
                    C204989152y.LJIILJJIL();
                    C204989152y.LJII.postDelayed(C204989152y.LJIIIZ, 5000L);
                }
            }
        };
    }

    public static void LJIILJJIL() {
        boolean z;
        C204988152x next;
        long jLIZIZ;
        boolean z2;
        PriorityBlockingQueue<C204988152x> priorityBlockingQueue;
        boolean zShowDialog;
        boolean z3;
        String str;
        int i;
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity == null) {
            LuckyDogLogger.i("DialogActivityManager", "tryResetLynxPopup, top activity is null");
        } else {
            String className = topActivity.getComponentName().getClassName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryResetLynxPopup, curActivityClazzName = ");
            sb.append(className);
            sb.append(", sIsLynxDialogShowing = ");
            sb.append(LIZLLL);
            sb.append(", LuckyDogLynxDialogManager.sLastPopupActivityName = ");
            sb.append(C204985152u.LIZ);
            sb.append(", LuckyDogLynxDialogManager.sLastPopupShowing = ");
            sb.append(C204985152u.LIZIZ);
            sb.append(", schema = ");
            sb.append(LJ);
            LuckyDogLogger.i("DialogActivityManager", StringBuilderCache.release(sb));
            if (LIZLLL && !TextUtils.isEmpty(LJ) && C204985152u.LIZ != null && !C204985152u.LIZ.equalsIgnoreCase(className) && C204985152u.LIZIZ) {
                LuckyDogLogger.i("DialogActivityManager", "tryResetLynxPopup, reset lynx pop up status");
                C204985152u.LIZ = null;
                C204985152u.LIZIZ = false;
                LuckyDogLogger.i("LuckyDogLynxDialogManager", "resetLynxPopupStatus");
                LJIIL(false);
            }
        }
        boolean zIsAppVisible = LifecycleSDK.isAppVisible();
        if (LJFF() && !LIZIZ && !AbstractActivityC205003153m.X3() && !LIZLLL && !LJI.isEmpty() && zIsAppVisible) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryShowDialog: isForeground = ");
        sb2.append(zIsAppVisible);
        sb2.append(" queue size = ");
        PriorityBlockingQueue<C204988152x> priorityBlockingQueue2 = LJI;
        sb2.append(priorityBlockingQueue2.size());
        sb2.append(" isDialogShowing = ");
        sb2.append(AbstractActivityC205003153m.X3());
        sb2.append(" preparing ");
        sb2.append(LIZIZ);
        sb2.append(" sIsLynxDialogShowing ");
        sb2.append(LIZLLL);
        sb2.append(" enable = ");
        sb2.append(LJFF());
        LuckyDogLogger.i("DialogActivityManager", StringBuilderCache.release(sb2));
        if (!z) {
            C204988152x c204988152xPeek = priorityBlockingQueue2.peek();
            if (c204988152xPeek != null) {
                int i2 = c204988152xPeek.LJFF;
                if (!zIsAppVisible) {
                    i2 >>= 0;
                    str = "in_background";
                } else {
                    str = "unable";
                }
                if (LIZIZ) {
                    i2 >>= 1;
                    str = "processing";
                    i = 1;
                } else {
                    i = 0;
                }
                if (AbstractActivityC205003153m.X3() || LIZLLL) {
                    i2 >>= 2;
                    str = "dialog_showing";
                    i = 2;
                }
                c204988152xPeek.LJFF = i2;
                c204988152xPeek.LJIIIZ(i);
                c204988152xPeek.LJIIIIZZ(str);
                long jLIZIZ2 = c204988152xPeek.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryShowDialog: isForeground = ");
                sb3.append(zIsAppVisible);
                sb3.append(" queue size = ");
                sb3.append(priorityBlockingQueue2.size());
                sb3.append(" isDialogShowing = ");
                sb3.append(AbstractActivityC205003153m.X3());
                sb3.append(" preparing ");
                sb3.append(LIZIZ);
                sb3.append(" sIsLynxDialogShowing ");
                sb3.append(LIZLLL);
                sb3.append(" enable = ");
                sb3.append(LJFF());
                C151E.LJFF(jLIZIZ2, "", "dequeue fail satisfyPopDialogCondition", StringBuilderCache.release(sb3), false);
                return;
            }
            return;
        }
        LIZIZ = true;
        Activity activityLIZJ = AnonymousClass1534.LIZJ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("tryShowDialog, current activity: ");
        sb4.append(activityLIZJ);
        LuckyDogLogger.i("DialogActivityManager", StringBuilderCache.release(sb4));
        String newScene = "";
        C204988152x c204988152xPeek2 = priorityBlockingQueue2.peek();
        if (c204988152xPeek2 != null) {
            newScene = c204988152xPeek2.getNewScene();
        }
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        if (!luckyDogSDKApiManager.LJJIII.get()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("getDialogStatus : ");
            sb5.append(luckyDogSDKApiManager.LJJII.get());
            LuckyDogALog.i("LuckyDogSDKApiManager", StringBuilderCache.release(sb5));
            if (luckyDogSDKApiManager.LJJII.get()) {
                LIZIZ = false;
                if (c204988152xPeek2 != null && activityLIZJ != null) {
                    c204988152xPeek2.LJIIIIZZ("dialog_queue_paused");
                    C151E.LJFF(c204988152xPeek2.LIZIZ(), "", "dialog_queue_paused", "dialog_queue_paused", false);
                    return;
                }
                return;
            }
        }
        if (TextUtils.isEmpty(newScene) && !c204988152xPeek2.LIZJ.getBoolean("is_feedback") && LJI(activityLIZJ)) {
            LIZIZ = false;
            if (activityLIZJ != null) {
                c204988152xPeek2.LJFF >>= 3;
                c204988152xPeek2.LJIIIZ(3);
                c204988152xPeek2.LJIIIIZZ("in_global_block");
                C151E.LJFF(c204988152xPeek2.LIZIZ(), "", "in_global_block", String.format("current activity name %s ", activityLIZJ.getComponentName().getClassName()), false);
                return;
            }
            c204988152xPeek2.LJFF >>= 4;
            c204988152xPeek2.LJIIIZ(4);
            c204988152xPeek2.LJIIIIZZ("top_activity_null");
            C151E.LJFF(c204988152xPeek2.LIZIZ(), "", "top_activity_null", "top_activity_null", false);
            return;
        }
        LuckyDogLogger.i("DialogActivityManager", "popDialog");
        if (!priorityBlockingQueue2.isEmpty()) {
            synchronized (C204989152y.class) {
                long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                Iterator<C204988152x> it = priorityBlockingQueue2.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    long j = next.LIZJ.getLong("key_expire_time_ms", -1L);
                    if (j != -1 && currentTimeStamp != 0 && j < currentTimeStamp) {
                        long jLIZIZ3 = next.LIZIZ();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("currentTime= ");
                        sb6.append(currentTimeStamp);
                        sb6.append(", dialogExpiredTime= ");
                        sb6.append(j);
                        C151E.LJFF(jLIZIZ3, "", "dequeue fail expired", StringBuilderCache.release(sb6), false);
                        it.remove();
                        AnonymousClass1518.LJFF(next.LIZIZ());
                        next.LJFF >>= 7;
                        next.LJIIIZ(7);
                        AnonymousClass1535.LIZIZ("expired", next.LIZIZ(), next.LJFF(), next.LIZ(), next.LIZJ(), false, next.LJFF, next.LJI());
                        long jLIZIZ4 = next.LIZIZ();
                        String strLJFF = next.LJFF();
                        String strLIZ = next.LIZ();
                        String strLIZJ = next.LIZJ();
                        if (next.LIZLLL() == 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        C204938150z.LJI(jLIZIZ4, strLJFF, strLIZ, strLIZJ, "expired", z3);
                        C151E.LJ(next.LIZIZ());
                    } else if (!AnonymousClass1534.LIZ(next)) {
                        C151E.LJFF(next.LIZIZ(), "", "dequeue fail", "pollDialog: can not poll", false);
                    } else {
                        boolean zIsTiny = next.isTiny();
                        boolean zIsTaskTabSelected = LuckyDogApiConfigManager.INSTANCE.isTaskTabSelected();
                        if (!zIsTiny && zIsTaskTabSelected) {
                            C151E.LJFF(next.LIZIZ(), "", "task_tab_selected", "task_tab_selected", false);
                            next.LJFF >>= 12;
                            next.LJIIIZ(12);
                            next.LJIIIIZZ("task_tab_selected");
                        } else {
                            boolean zLIZJ = C1153040g0B.LIZJ(next.LIZJ.getStringArrayList("key_position_url"));
                            long jLIZIZ5 = next.LIZIZ();
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("pollDialog: isInMain= ");
                            sb7.append(zLIZJ);
                            C151E.LJFF(jLIZIZ5, "", "pollDialog: main", StringBuilderCache.release(sb7), true);
                            if (zLIZJ) {
                                if (next.LIZJ.getInt("key_scene", 0) != -2) {
                                    it.remove();
                                    jLIZIZ = next.LIZIZ();
                                    break;
                                } else {
                                    next.LJIIIIZZ("not_allowed_path");
                                    C151E.LJFF(next.LIZIZ(), "", "not_allowed_path", "pollDialog: isInMain = true ", false);
                                }
                            } else if (next.LIZJ.getInt("key_scene", 0) != 2) {
                                it.remove();
                                jLIZIZ = next.LIZIZ();
                                break;
                            } else {
                                next.LJIIIIZZ("not_allowed_path");
                                C151E.LJFF(next.LIZIZ(), "", "not_allowed_path", "pollDialog: isInMain = false", false);
                            }
                        }
                    }
                }
                next = null;
                jLIZIZ = -11;
                if (next != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("after pollDialog QUEUE.size: ");
                priorityBlockingQueue = LJI;
                sb8.append(priorityBlockingQueue.size());
                C151E.LJFF(jLIZIZ, "", "pollDialog: finish", StringBuilderCache.release(sb8), z2);
            }
            if (next == null) {
                C151E.LJFF(-11L, "", "request must not be null", "request is null", false);
                LIZIZ = false;
                return;
            }
            if (next.LJII() && !LuckyDogApiConfigManager.INSTANCE.isLynxLoaded()) {
                LIZIZ = false;
                C151E.LJFF(next.LIZIZ(), "", "lynx_not_ready", "lynx_not_ready", false);
                priorityBlockingQueue.offer(next);
                next.LJFF >>= 5;
                next.LJIIIZ(5);
                next.LJIIIIZZ("lynx_not_ready");
                return;
            }
            ILuckyDogDialogConfig iLuckyDogDialogConfig = C1146870fqE.LIZ.LIZ;
            if (iLuckyDogDialogConfig != null) {
                zShowDialog = iLuckyDogDialogConfig.showDialog(next);
            } else {
                zShowDialog = false;
            }
            boolean z4 = !zShowDialog;
            long jLIZIZ6 = next.LIZIZ();
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("blockingDialog, LuckyDogSDKConfigManager isBlock = ");
            sb9.append(z4);
            C151E.LJFF(jLIZIZ6, "", "blockingDialog, LuckyDogSDKConfigManager check", StringBuilderCache.release(sb9), true);
            if (!z4) {
                return;
            }
            LIZIZ = false;
            long jLIZIZ7 = next.LIZIZ();
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("block_by_host, reEnqueue: ");
            sb10.append(next.LIZ.getName());
            C151E.LJFF(jLIZIZ7, "", "block_by_host", StringBuilderCache.release(sb10), false);
            priorityBlockingQueue.offer(next);
            next.LJFF >>= 6;
            next.LJIIIZ(6);
            next.LJIIIIZZ("block_by_host");
            return;
        }
        LIZIZ = false;
    }

    public static void LJIIIIZZ(IDialogCallback iDialogCallback) {
        if (iDialogCallback != null) {
            iDialogCallback.onDialogNotShow();
        }
    }

    public static boolean LIZ(long j) {
        Iterator<C204988152x> it = LJI.iterator();
        while (it.hasNext()) {
            if (j == it.next().LIZIZ()) {
                return true;
            }
        }
        return false;
    }

    public static void LJIIL(boolean z) {
        LuckyDogLogger.i("DialogActivityManager", "destroyLynxPopup");
        LIZLLL = false;
        LJ = null;
        if (z) {
            LJII();
        }
    }

    public static void LIZLLL(Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueueLynxDialog, before enqueue QUEUE.size: ");
        sb.append(LJI.size());
        LuckyDogLogger.i("DialogActivityManager", StringBuilderCache.release(sb));
        LJ(LuckyDogFlexibleDialog.class, bundle);
    }

    public static void LJIIJ(long j) {
        Iterator<C204988152x> it = LJI.iterator();
        while (it.hasNext()) {
            if (it.next().LIZIZ() == j) {
                it.remove();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeDialog: , QUEUE.size: ");
        sb.append(LJI.size());
        C151E.LJFF(j, "", "remove dialog", StringBuilderCache.release(sb), true);
    }

    public static boolean LJI(Activity activity) {
        C153R c153r;
        if (activity != null) {
            if (!((HashMap) LIZ).containsKey(activity.getComponentName().getClassName()) && activity != null) {
                ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
                if (iLuckyDogCommonSettingsService != null && (c153r = (C153R) iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.notification_config", C153R.class)) != null && c153r.LIZ() != null) {
                    Iterator<C153K> it = c153r.LIZ().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C153K next = it.next();
                        if (next != null && String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId()).equals(next.LIZ())) {
                            List<String> listLIZJ = next.LIZJ();
                            if (listLIZJ != null && listLIZJ.size() != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("dialogBlockByServer, blockList's size = ");
                                sb.append(listLIZJ.size());
                                sb.append(", blockList = ");
                                sb.append(listLIZJ);
                                C151E.LJFF(-100L, "", "dialogBlockByServer: success", StringBuilderCache.release(sb), true);
                                if (!listLIZJ.contains(activity.getComponentName().getClassName())) {
                                    return false;
                                }
                            }
                        }
                    }
                }
                LuckyDogLogger.i("WindowPollUtils", "dialogBlockByServer: blockList is null or size is 0");
                return false;
            }
        }
        return true;
    }

    public static void LJIILIIL(C204988152x c204988152x, IDialogCallback iDialogCallback) {
        LJII.postDelayed(new AnonymousClass1536(c204988152x, iDialogCallback), 300L);
    }

    public static void LIZIZ(final C204988152x c204988152x, final IDialogCallback iDialogCallback) {
        Bundle bundle = c204988152x.LIZJ;
        if (bundle == null) {
            LJIIIIZZ(iDialogCallback);
            return;
        }
        final String string = bundle.getString("pic_url", "");
        if (TextUtils.isEmpty(string)) {
            LJIILIIL(c204988152x, iDialogCallback);
        } else {
            ImagePreloadManager.getInstance().downloadImage(string, new ImagePreloadManager.Callback() { // from class: X.153F
                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onError() {
                    long jLIZIZ = c204988152x.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download fail, picUrl= ");
                    sb.append(string);
                    C151E.LJFF(jLIZIZ, "", "download fail", StringBuilderCache.release(sb), true);
                    C204989152y.LJIILIIL(c204988152x, iDialogCallback);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onSuccess(String str) {
                    long jLIZIZ = c204988152x.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download success: filePath= ");
                    sb.append(str);
                    sb.append(", picUrl= ");
                    sb.append(string);
                    C151E.LJFF(jLIZIZ, "", "download success", StringBuilderCache.release(sb), true);
                    C204989152y.LJIILIIL(c204988152x, iDialogCallback);
                }
            });
        }
    }

    public static void LIZJ(Class<? extends AbstractActivityC205003153m> cls, Bundle bundle) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueueDialog: ");
        sb.append(cls.getName());
        sb.append(", before enqueue QUEUE.size: ");
        sb.append(LJI.size());
        LuckyDogLogger.i("DialogActivityManager", StringBuilderCache.release(sb));
        if (!bundle.containsKey("key_scene")) {
            bundle.putInt("key_scene", 0);
        }
        LJ(cls, bundle);
    }

    public static void LJ(Class<? extends AbstractActivityC205003153m> cls, Bundle bundle) throws JSONException {
        if (bundle == null) {
            C151E.LJFF(-11L, "", "innerEnqueue, fail ", "innerEnqueue, fail data == null", false);
            return;
        }
        if (LuckyDogApiConfigManager.INSTANCE.isForbidden()) {
            C151E.LJFF(bundle.getLong("popup_id"), "", "enqueueDialog fail isTeenMode or isBasicMode return", "enqueueDialog fail isTeenMode or isBasicMode return", false);
            return;
        }
        C204988152x c204988152x = new C204988152x(cls, bundle);
        if (C151E.LIZ(c204988152x.LIZIZ())) {
            C151E.LJFF(c204988152x.LIZIZ(), LuckyDialogConstants.PopupType.REMOVE_POP.getType(), "enqueueDialog fail is cancel_pop", "enqueueDialog fail is cancel_pop", true);
            return;
        }
        LJI.offer(c204988152x);
        C151E.LJFF(c204988152x.LIZIZ(), "", "enqueueDialog success", "success", true);
        long jLIZIZ = c204988152x.LIZIZ();
        String strLJFF = c204988152x.LJFF();
        String strLIZ = c204988152x.LIZ();
        String strLIZJ = c204988152x.LIZJ();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pop_id", jLIZIZ);
            jSONObject.put("pop_name", AnonymousClass1535.LIZ(strLJFF));
            jSONObject.put("pop_key", strLIZ);
            jSONObject.put("enter_from", strLIZJ);
            LuckyDogAppLog.onAppLogEvent("luckydog_pop_enqueue", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "onDialogRequestEnqueue", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
        C204938150z.LJIIJ(c204988152x.LIZIZ(), LuckyDialogConstants.PopupStatus.ENQUEUE.getStatus());
        TransmitHandler transmitHandler = LJII;
        C153C c153c = LJIIIZ;
        QmiHandler.removeCallbacks2(transmitHandler, c153c);
        transmitHandler.postDelayed(c153c, 5000L);
        LJIILJJIL();
    }

    public static void LJIIIZ(C204988152x c204988152x, IDialogCallback iDialogCallback) {
        String str;
        boolean z;
        boolean z2;
        LIZJ = iDialogCallback;
        long jLIZIZ = c204988152x.LIZIZ();
        LuckyDialogConstants.PopupType popupType = LuckyDialogConstants.PopupType.REMOVE_POP;
        String type = popupType.getType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realShowDialog is called, request = ");
        sb.append(c204988152x);
        C151E.LJFF(jLIZIZ, type, "realShowDialog is called", StringBuilderCache.release(sb), true);
        if (C151E.LIZ(c204988152x.LIZIZ())) {
            C151E.LJFF(c204988152x.LIZIZ(), popupType.getType(), "realShowDialog cancel dialog", "realShowDialog cancel dialog", false);
            LJIIIIZZ(iDialogCallback);
            return;
        }
        if (c204988152x.LJII()) {
            if (!TextUtils.isEmpty(c204988152x.LJ()) && LuckyDogApiConfigManager.INSTANCE.isLynxLoaded()) {
                if (c204988152x.LIZLLL() != 1) {
                    c204988152x.LJFF >>= 25;
                    c204988152x.LJIIIZ(25);
                    AnonymousClass1535.LIZIZ("", c204988152x.LIZIZ(), c204988152x.LJFF(), c204988152x.LIZ(), c204988152x.LIZJ(), true, c204988152x.LJFF, c204988152x.LJI());
                    C151E.LJFF(c204988152x.LIZIZ(), "", "isForceLynxDialog dequeue success", "isForceLynxDialog dequeue success", true);
                    C204938150z.LJIIJ(c204988152x.LIZIZ(), LuckyDialogConstants.PopupStatus.DEQUEUE.getStatus());
                }
                LIZLLL = true;
                LJ = c204988152x.LJ();
                if (!C204985152u.LIZIZ(c204988152x, iDialogCallback)) {
                    LJIIIIZZ(iDialogCallback);
                    long jLIZIZ2 = c204988152x.LIZIZ();
                    String strLJFF = c204988152x.LJFF();
                    String strLIZ = c204988152x.LIZ();
                    String strLIZJ = c204988152x.LIZJ();
                    if (c204988152x.LIZLLL() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C204938150z.LJI(jLIZIZ2, strLJFF, strLIZ, strLIZJ, "lynx_force_can_not_show", z2);
                    C151E.LJ(c204988152x.LIZIZ());
                }
            } else {
                long jLIZIZ3 = c204988152x.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isForceLynxDialog lynx_load = ");
                sb2.append(LuckyDogApiConfigManager.INSTANCE.isLynxLoaded());
                sb2.append(", lynx_schema is null = ");
                sb2.append(TextUtils.isEmpty(c204988152x.LJ()));
                C151E.LJFF(jLIZIZ3, "", "isForceLynxDialog, lynx_schema is empty or lynx is not loaded", StringBuilderCache.release(sb2), false);
                LJIIIIZZ(iDialogCallback);
                if (TextUtils.isEmpty(c204988152x.LJ())) {
                    str = "lynx_failure_empty_schema";
                } else {
                    str = "lynx_not_loaded";
                }
                long jLIZIZ4 = c204988152x.LIZIZ();
                String strLJFF2 = c204988152x.LJFF();
                String strLIZ2 = c204988152x.LIZ();
                String strLIZJ2 = c204988152x.LIZJ();
                if (c204988152x.LIZLLL() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                C204938150z.LJI(jLIZIZ4, strLJFF2, strLIZ2, strLIZJ2, str, z);
                C151E.LJ(c204988152x.LIZIZ());
            }
            AnonymousClass1518.LJFF(c204988152x.LIZIZ());
            LIZIZ = false;
            return;
        }
        if (c204988152x.LIZJ.getInt("popup_type", 0) == 2) {
            if (!TextUtils.isEmpty(c204988152x.LJ()) && LuckyDogApiConfigManager.INSTANCE.isLynxLoaded()) {
                if (c204988152x.LIZLLL() != 1) {
                    c204988152x.LJFF >>= 25;
                    c204988152x.LJIIIZ(25);
                    AnonymousClass1535.LIZIZ("", c204988152x.LIZIZ(), c204988152x.LJFF(), c204988152x.LIZ(), c204988152x.LIZJ(), true, c204988152x.LJFF, c204988152x.LJI());
                    C151E.LJFF(c204988152x.LIZIZ(), "", "isFirstLynxDialog dequeue success", "isFirstLynxDialog dequeue success", true);
                    C204938150z.LJIIJ(c204988152x.LIZIZ(), LuckyDialogConstants.PopupStatus.DEQUEUE.getStatus());
                }
                LIZLLL = true;
                LJ = c204988152x.LJ();
                if (!C204985152u.LIZIZ(c204988152x, iDialogCallback)) {
                    LIZIZ(c204988152x, iDialogCallback);
                }
                AnonymousClass1518.LJFF(c204988152x.LIZIZ());
                LIZIZ = false;
                return;
            }
            LIZIZ(c204988152x, iDialogCallback);
            return;
        }
        if (c204988152x.LIZJ.getBoolean("key_is_h5_request", false)) {
            if (C153A.c == null) {
                synchronized (C153A.class) {
                    if (C153A.c == null) {
                        C153A.c = new C153A();
                    }
                }
            }
            C153A c153a = C153A.c;
            String string = c204988152x.LIZJ.getString("key_h5_dialog_key", "");
            c153a.getClass();
            LuckyDogLogger.i("H5DialogRequestManager", "showH5Dialog, key= " + string);
            c153a.b = string;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("key", string);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.di.H5DialogRequestManager", "showH5Dialog", "org/json/JSONException", ProfileManager.VERSION);
                LuckyDogLogger.e("H5DialogRequestManager", e.getLocalizedMessage(), e);
            }
            C1153010g08.LIZIZ("luckycatCanShowDialog", jSONObject);
            if (TextUtils.isEmpty(LJFF)) {
                LJFF = "h5";
            }
            QmiHandler.removeMessages2(c153a.a, 1000);
            c153a.a.sendEmptyMessageDelayed(1000, 15000L);
            IDialogCallback iDialogCallback2 = LIZJ;
            if (iDialogCallback2 != null) {
                iDialogCallback2.onShow();
            }
            LIZIZ = false;
            return;
        }
        LJIILIIL(c204988152x, iDialogCallback);
    }
}
