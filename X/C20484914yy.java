package X;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20484914yy extends EmptyLifecycleCallback implements InterfaceC1158080g8J {
    public static final String A;
    public static final C20484914yy B;
    public static boolean a = false;
    public static boolean b = false;
    public static final AtomicLong c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final AtomicBoolean j;
    public static Runnable k;
    public static final CopyOnWriteArraySet<Runnable> l;

    /* renamed from: m, reason: collision with root package name */
    public static final Stack<AbstractC20487214zL> f4153m;
    public static final ConcurrentHashMap<String, Integer> n;
    public static final ConcurrentHashMap<String, String> o;
    public static final AtomicInteger p;
    public static boolean q;
    public static String r;
    public static C1222370ho0 s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f4154t;
    public static final ConcurrentHashMap<String, InterfaceC20486314zC> u;
    public static ArrayList<String> v;
    public static final boolean w;
    public static boolean x;
    public static String y;
    public static final AtomicBoolean z;

    @Override // X.InterfaceC1158080g8J
    public final String getTaskKey() {
        return A;
    }

    public final long LJIL() {
        TimeManager timeManagerInst = TimeManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
        long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
        if (currentTimeStamp == 0) {
            return System.currentTimeMillis();
        }
        return currentTimeStamp;
    }

    public final Activity LJJI() {
        Activity[] activityStack = LifecycleSDK.getActivityStack();
        int length = activityStack.length - 1;
        int length2 = activityStack.length;
        for (int i2 = 0; i2 < length2; i2++) {
            Activity activity = activityStack[length - i2];
            if (activity != null && !activity.isFinishing()) {
                return activity;
            }
        }
        return LifecycleSDK.getTopActivity();
    }

    public static JSONObject LJJ() {
        try {
            String pref = SharePrefHelper.getInstance("timer_task_cached").getPref("timer_task_progress", "");
            if (TextUtils.isEmpty(pref)) {
                return new JSONObject();
            }
            return new JSONObject(pref);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.TimerTaskManager", "getTotalCached", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("TimerTaskManager", ExtsKt.LIZ("getCachedTask()", th.getLocalizedMessage()), th);
            return new JSONObject();
        }
    }

    public final void LJIJI() {
        JSONObject jSONObjectLJJ = LJJ();
        Iterator<String> itKeys = jSONObjectLJJ.keys();
        while (itKeys.hasNext()) {
            String taskId = itKeys.next();
            String strOptString = jSONObjectLJJ.optString(taskId);
            if (strOptString == null) {
                strOptString = "";
            }
            C959830ayY c959830ayYLJIJJLI = LJIJJLI(strOptString);
            if (c959830ayYLJIJJLI != null && LJIL() > c959830ayYLJIJJLI.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCacheProgress: task_id = ");
                sb.append(taskId);
                sb.append(" 过期了,将所有任务相关的数据全部清空");
                LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb));
                LJJIIJZLJL(taskId);
                ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(taskId, "taskId");
                actionTaskManager.getClass();
                LJIJJ(ActionTaskManager.LJJIJLIJ(taskId));
            }
        }
    }

    public final void LJJIIJ() {
        LuckyDogLogger.i("TimerTaskManager", "tryInit() TimerTaskManager registerPendantExclusionListener called; 触发内部init方法执行");
        C1127650fLE.LIZIZ(InterfaceC20481514yQ.class, new C1158070g8I());
        InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
        if (interfaceC20481514yQ != null) {
            interfaceC20481514yQ.LIZIZ(this);
        }
        z.set(true);
        if (f4154t) {
            Iterator<Map.Entry<String, InterfaceC20486314zC>> it = u.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZ();
            }
            f4154t = false;
            u.clear();
        }
    }

    static {
        C20484914yy c20484914yy = new C20484914yy();
        B = c20484914yy;
        c = new AtomicLong(86400000L);
        d = "luckydog_timer_task_config_pref";
        e = "luckydog_task_timer_config";
        f = "account_refresh_id_white_list";
        g = "account_refresh_switch";
        h = "luckydog_has_settings_updated";
        i = "default";
        j = new AtomicBoolean(false);
        l = new CopyOnWriteArraySet<>();
        f4153m = new Stack<>();
        n = new ConcurrentHashMap<>();
        o = new ConcurrentHashMap<>();
        p = new AtomicInteger(0);
        r = "";
        u = new ConcurrentHashMap<>();
        y = LuckyDogApiConfigManager.INSTANCE.getUserId();
        z = new AtomicBoolean(false);
        A = "key_task_pendant";
        C20484814yx.LIZJ = new InterfaceC471270ITi() { // from class: X.14z0
            @Override // X.InterfaceC471270ITi
            public final void LIZ(Set set) throws JSONException {
                int iOptInt;
                int iOptInt2;
                JSONObject jSONObject;
                JSONObject jSONObject2;
                C20484914yy.B.getClass();
                AtomicInteger atomicInteger = C20484914yy.p;
                if (atomicInteger.get() == 30) {
                    atomicInteger.set(0);
                    C20484914yy.LJIJ();
                }
                atomicInteger.getAndAdd(1);
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    for (AbstractC20487214zL abstractC20487214zL : C20484914yy.f4153m) {
                        String globalTaskId = abstractC20487214zL.getSelfActionModel().getGlobalTaskId();
                        Integer num = C20484914yy.n.get(globalTaskId);
                        if (num == null) {
                            num = 0;
                        }
                        Intrinsics.checkExpressionValueIsNotNull(num, "taskProgress[globalTaskId] ?: 0");
                        int iIntValue = num.intValue();
                        String strOptString = abstractC20487214zL.getSelfActionModel().LJII.optString("scenes");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "executor.selfActionModel…aParams.optString(SCENES)");
                        Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                        boolean z2 = true;
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(it2.next(), next) && z2) {
                                iIntValue++;
                                ActionTaskModel selfActionModel = abstractC20487214zL.getSelfActionModel();
                                if (selfActionModel != null && (jSONObject2 = selfActionModel.LJII) != null) {
                                    iOptInt = jSONObject2.optInt("total_report_count");
                                } else {
                                    iOptInt = 0;
                                }
                                ActionTaskModel selfActionModel2 = abstractC20487214zL.getSelfActionModel();
                                if (selfActionModel2 != null && (jSONObject = selfActionModel2.LJII) != null) {
                                    iOptInt2 = jSONObject.optInt("report_interval");
                                } else {
                                    iOptInt2 = 0;
                                }
                                int i2 = iOptInt * iOptInt2;
                                if (i2 <= iIntValue) {
                                    iIntValue = i2;
                                }
                                z2 = false;
                            }
                        }
                        C20484914yy.n.put(globalTaskId, Integer.valueOf(iIntValue));
                        NormalTimerTaskExecutor normalTimerTaskExecutor = (NormalTimerTaskExecutor) abstractC20487214zL;
                        if (!normalTimerTaskExecutor.LJIILL.get()) {
                            normalTimerTaskExecutor.LJIILL.set(true);
                            try {
                                C20486414zD.LIZJ(normalTimerTaskExecutor.getSelfActionModel(), "luckydog_countdown_start_timing", null);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTimerTaskEvent", "luckyDogCountdownStartTimingEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                LuckyDogLogger.e("LuckyTimerTaskEvent", ExtsKt.LIZ("luckyDogCountdownStartTimingEvent", th.getLocalizedMessage()), th);
                            }
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (normalTimerTaskExecutor.LIZIZ.get() >= normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("total_report_count")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("reportProgress currentCount >= totalReportCount currentCount = ");
                            sb.append(normalTimerTaskExecutor.LIZIZ.get());
                            LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
                        } else {
                            int iOptInt3 = normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("report_interval") * (normalTimerTaskExecutor.LIZJ.get() + 1);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" nextReportTime = ");
                            sb2.append(iOptInt3);
                            sb2.append(" progress = ");
                            sb2.append(iIntValue);
                            LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb2));
                            if (iIntValue >= iOptInt3) {
                                LuckyDogLogger.i("NormalTimerTaskExecutor", "reportProgress call");
                                int iOptInt4 = normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("total_report_count");
                                int iOptInt5 = (normalTimerTaskExecutor.LIZJ.get() - (iOptInt4 - normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("remaining_report_count"))) + 1;
                                normalTimerTaskExecutor.LIZJ.getAndAdd(1);
                                C20484914yy c20484914yy2 = C20484914yy.B;
                                String str = normalTimerTaskExecutor.LJIILIIL;
                                C20485214z1 c20485214z1 = new C20485214z1(normalTimerTaskExecutor, iIntValue, iOptInt5, jCurrentTimeMillis, iOptInt4);
                                c20484914yy2.getClass();
                                C20484914yy.LJJIIZ(iOptInt5, jCurrentTimeMillis, normalTimerTaskExecutor, str, c20485214z1);
                            }
                        }
                        normalTimerTaskExecutor.LJIIIZ(normalTimerTaskExecutor.LJFF(iIntValue), iIntValue);
                    }
                }
            }
        };
        LifecycleSDK.registerAppLifecycleCallback(c20484914yy);
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_timer_task_config_pref");
        Boolean bool = Boolean.FALSE;
        x = sharePrefHelper.getPref("account_refresh_switch", bool);
        w = SharePrefHelper.getInstance("luckydog_timer_task_config_pref").getPref("luckydog_has_settings_updated", bool);
        try {
            v = (ArrayList) new Gson().fromJson(SharePrefHelper.getInstance("luckydog_timer_task_config_pref").getPref("account_refresh_id_white_list", ""), new TypeToken<ArrayList<String>>() { // from class: X.14zB
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.TimerTaskManager", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("TimerTaskManager", th.getLocalizedMessage(), th);
        }
        LuckyDogLogger.i("TimerTaskManager", "init onCall, accountRefreshSwitch: " + x + ", accountRefreshIdWhiteList: " + v);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ() throws org.json.JSONException {
        /*
            java.util.Stack<X.14zL> r0 = X.C20484914yy.f4153m
            java.util.Iterator r6 = r0.iterator()
        L6:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r2 = r6.next()
            com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor r2 = (com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor) r2
            X.14yy r5 = X.C20484914yy.B
            r5.getClass()
            if (r2 == 0) goto L9f
            com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel r0 = r2.getSelfActionModel()     // Catch: java.lang.Exception -> L84
            org.json.JSONObject r1 = r0.LJII     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "persistent_type"
            int r1 = r1.optInt(r0)     // Catch: java.lang.Exception -> L84
            r0 = 1
            if (r1 != r0) goto L9f
            com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel r0 = r2.getSelfActionModel()     // Catch: java.lang.Exception -> L84
            org.json.JSONObject r1 = r0.LJII     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "expire_time"
            long r8 = r1.optLong(r0)     // Catch: java.lang.Exception -> L84
            com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel r0 = r2.getSelfActionModel()     // Catch: java.lang.Exception -> L84
            java.lang.String r10 = r0.getGlobalTaskId()     // Catch: java.lang.Exception -> L84
            java.lang.String r2 = ""
            if (r10 != 0) goto L41
            r10 = r2
        L41:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = X.C20484914yy.n     // Catch: java.lang.Exception -> L84
            java.lang.Object r1 = r0.get(r10)     // Catch: java.lang.Exception -> L84
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> L84
            if (r1 != 0) goto L50
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L84
        L50:
            java.lang.String r0 = "taskProgress[globalTaskId] ?:0"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Exception -> L84
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L84
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = X.C20484914yy.o     // Catch: java.lang.Exception -> L84
            java.lang.Object r12 = r0.get(r10)     // Catch: java.lang.Exception -> L84
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Exception -> L84
            if (r12 != 0) goto L64
            r12 = r2
        L64:
            X.0ayY r7 = new X.0ayY     // Catch: java.lang.Exception -> L84
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L84
            r7.<init>(r8, r10, r11, r12)     // Catch: java.lang.Exception -> L84
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L84
            r1.<init>()     // Catch: java.lang.Exception -> L84
            java.lang.Class<X.0ayY> r0 = X.C959830ayY.class
            java.lang.String r0 = r1.toJson(r7, r0)     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L7b
            r2 = r0
        L7b:
            org.json.JSONObject r0 = LJJ()     // Catch: java.lang.Exception -> L84
            org.json.JSONObject r3 = r0.put(r10, r2)     // Catch: java.lang.Exception -> L84
            goto La0
        L84:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.luc.ta.tasktimer.TimerTaskManager"
            java.lang.String r0 = "getCacheDateByExecutor"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "getCacheDateByExecutor()"
            java.lang.String r0 = r4.getLocalizedMessage()
            java.lang.String r1 = com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt.LIZ(r1, r0)
            java.lang.String r0 = "TimerTaskManager"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r0, r1, r4)
        L9f:
            r3 = 0
        La0:
            monitor-enter(r5)
            if (r3 == 0) goto Lb5
            java.lang.String r0 = "timer_task_cached"
            com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper r2 = com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper.getInstance(r0)     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r1 = "timer_task_progress"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Throwable -> Lb8
            r2.setPref(r1, r0)     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r5)
            goto L6
        Lb5:
            monitor-exit(r5)
            goto L6
        Lb8:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20484914yy.LJIJ():void");
    }

    @Override // X.InterfaceC1158080g8J
    public final boolean LJIILLIIL(String str) {
        q = true;
        if (Intrinsics.areEqual(str, "task_pendant")) {
            b = true;
        }
        if (a && b) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) throws JSONException {
        super.onEnterBackground(activity);
        LuckyDogLogger.i("TimerTaskManager", "退到后台 主动持久化在内存中的任务的进度");
        LJIJI();
        LJIJ();
    }

    public static C959830ayY LJIJJLI(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = (C959830ayY) new Gson().fromJson(str, C959830ayY.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.TimerTaskManager", "gcacmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LuckyDogLogger.e("TimerTaskManager", "发生JsonSyntaxException: cacheStr: ".concat(str), thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C959830ayY) objCreateFailure;
    }

    public static void LJJIJIL(boolean z2) {
        j.set(false);
        if (!z2) {
            k = null;
            return;
        }
        Runnable runnable = k;
        if (runnable != null) {
            LuckyDogLogger.i("TimerTaskManager", "task init finished and show");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TimerTaskManager_taskInitialized");
            transmitHandler.post(runnable);
        }
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "TimerTaskManager_taskInitialized");
        transmitHandler2.post(new Runnable() { // from class: X.14z7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z3 = C20484914yy.a;
                Iterator<Runnable> it = C20484914yy.l.iterator();
                Intrinsics.checkExpressionValueIsNotNull(it, "pendingShowRunnableSet.iterator()");
                while (it.hasNext()) {
                    it.next().run();
                }
                boolean z4 = C20484914yy.a;
                C20484914yy.l.clear();
            }
        });
    }

    public final void LJIJJ(BaseActionTaskExecutor baseActionTaskExecutor) {
        LuckyDogLogger.i("TimerTaskManager", "cleanExecutorMsg");
        InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
        if (interfaceC20481514yQ != null) {
            interfaceC20481514yQ.LIZ(this);
        }
        z.set(false);
        if ((baseActionTaskExecutor instanceof AbstractC20487214zL) && baseActionTaskExecutor != null) {
            f4153m.remove(baseActionTaskExecutor);
            n.remove(baseActionTaskExecutor.getSelfActionModel().getGlobalTaskId());
            o.remove(baseActionTaskExecutor.getSelfActionModel().getGlobalTaskId());
        }
    }

    public final void LJJIIJZLJL(String str) {
        JSONObject jSONObjectLJJ = LJJ();
        Iterator<String> itKeys = jSONObjectLJJ.keys();
        while (itKeys.hasNext()) {
            if (Intrinsics.areEqual(itKeys.next(), str)) {
                itKeys.remove();
                synchronized (this) {
                    SharePrefHelper.getInstance("timer_task_cached").setPref("timer_task_progress", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJ));
                }
                return;
            }
        }
    }

    public static void LJJIII(NormalTimerTaskExecutor normalTimerTaskExecutor) {
        int iOptInt = normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("persistent_type");
        String globalTaskId = normalTimerTaskExecutor.getSelfActionModel().getGlobalTaskId();
        int iOptInt2 = normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("report_interval") * (normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("total_report_count") - normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("remaining_report_count"));
        if (iOptInt != 1) {
            n.put(globalTaskId, Integer.valueOf(iOptInt2));
            return;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = n;
        Integer num = concurrentHashMap.get(globalTaskId);
        if (num == null) {
            num = 0;
        }
        if (Intrinsics.compare(iOptInt2, num.intValue()) <= 0) {
            return;
        }
        concurrentHashMap.put(globalTaskId, Integer.valueOf(iOptInt2));
    }

    public static void LJJIJIIJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopAllTaskProxy called, begin proxy. reason: ");
        sb.append(str);
        sb.append(", accountRefreshSwitch: ");
        sb.append(x);
        sb.append(", accountRefreshIdWhiteList: ");
        sb.append(v);
        LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb));
        if (!x || ((!Intrinsics.areEqual(str, "account_bind")) && (!Intrinsics.areEqual(str, "account_switch")))) {
            LuckyDogLogger.i("TimerTaskManager", "原逻辑清除所有任务");
            Iterator<AbstractC20487214zL> it = f4153m.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "taskStack.iterator()");
            while (it.hasNext()) {
                AbstractC20487214zL next = it.next();
                if (next instanceof AbstractC20487214zL) {
                    if (next != null) {
                        it.remove();
                        n.remove(next.getSelfActionModel().getGlobalTaskId());
                        o.remove(next.getSelfActionModel().getGlobalTaskId());
                    }
                    NormalTimerTaskExecutor normalTimerTaskExecutor = (NormalTimerTaskExecutor) next;
                    IExecuteCallback iExecuteCallback = normalTimerTaskExecutor.LJIIIIZZ;
                    if (iExecuteCallback != null) {
                        iExecuteCallback.onFailure(normalTimerTaskExecutor.getSelfActionModel(), str);
                    }
                    normalTimerTaskExecutor.LJIIJJI();
                    normalTimerTaskExecutor.LIZLLL();
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopAllTask reason: ");
            sb2.append(str);
            LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb2));
            return;
        }
        LuckyDogLogger.i("TimerTaskManager", "新逻辑清除所有任务");
        List listEmptyList = v;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String userId = LuckyDogApiConfigManager.INSTANCE.getUserId();
        boolean z2 = !Intrinsics.areEqual(y, userId);
        if (z2) {
            y = userId;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkUidChange onCall: hasChange: ");
        sb3.append(z2);
        LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb3));
        Iterator<AbstractC20487214zL> it2 = f4153m.iterator();
        Intrinsics.checkExpressionValueIsNotNull(it2, "taskStack.iterator()");
        while (it2.hasNext()) {
            AbstractC20487214zL next2 = it2.next();
            if ((next2 instanceof AbstractC20487214zL) && next2 != null) {
                if ((listEmptyList.contains(next2.getSelfActionModel().getTaskId()) || listEmptyList.isEmpty()) && !z2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("豁免删除任务： taskId:");
                    sb4.append(next2.getSelfActionModel().getTaskId());
                    LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb4));
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("清除任务: ");
                    sb5.append(next2.getSelfActionModel().getTaskId());
                    LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb5));
                    it2.remove();
                    n.remove(next2.getSelfActionModel().getGlobalTaskId());
                    o.remove(next2.getSelfActionModel().getGlobalTaskId());
                    NormalTimerTaskExecutor normalTimerTaskExecutor2 = (NormalTimerTaskExecutor) next2;
                    IExecuteCallback iExecuteCallback2 = normalTimerTaskExecutor2.LJIIIIZZ;
                    if (iExecuteCallback2 != null) {
                        iExecuteCallback2.onFailure(normalTimerTaskExecutor2.getSelfActionModel(), str);
                    }
                    normalTimerTaskExecutor2.LJIIJJI();
                    normalTimerTaskExecutor2.LIZLLL();
                }
            }
        }
    }

    @Override // X.InterfaceC1158080g8J
    public final void LJIIIZ(String str, C1222370ho0 c1222370ho0) {
        JSONObject jSONObject;
        if (c1222370ho0 != null && (jSONObject = c1222370ho0.LIZIZ) != null) {
            LJJIFFI(jSONObject.optString("sceneId"), (FrameLayout) jSONObject.opt("root"));
        }
    }

    public static void LJJIFFI(String str, FrameLayout frameLayout) {
        LuckyDogLogger.i("TimerTaskManager", "hideTimerPendent onCall");
        if (str != null && frameLayout != null) {
            for (AbstractC20487214zL abstractC20487214zL : f4153m) {
                String strOptString = abstractC20487214zL.getSelfActionModel().LJII.optString("scenes");
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "executor.selfActionModel…aParams.optString(SCENES)");
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), str)) {
                        ((NormalTimerTaskExecutor) abstractC20487214zL).LJI(frameLayout);
                    }
                }
            }
            return;
        }
        LuckyDogLogger.i("TimerTaskManager", "params error, can not show pendant");
    }

    @Override // X.InterfaceC1158080g8J
    public final void LIZIZ(String str, C1222370ho0 c1222370ho0) {
        JSONObject jSONObject;
        try {
            r = str;
            s = c1222370ho0;
            if (c1222370ho0 != null && (jSONObject = c1222370ho0.LIZIZ) != null) {
                String strOptString = jSONObject.optString("sceneId");
                Object objOpt = jSONObject.opt("root");
                Object objOpt2 = jSONObject.opt("params");
                int iOptInt = jSONObject.optInt("viewIndex");
                String strOptString2 = jSONObject.optString("from", LiveAudienceAvatarConfig.DEFAULT);
                if (Intrinsics.areEqual(strOptString2, LiveAudienceAvatarConfig.DEFAULT)) {
                    if (!(objOpt instanceof FrameLayout)) {
                        objOpt = null;
                    }
                    FrameLayout frameLayout = (FrameLayout) objOpt;
                    if (!(objOpt2 instanceof FrameLayout.LayoutParams)) {
                        objOpt2 = null;
                    }
                    LJJIJ(strOptString, frameLayout, (FrameLayout.LayoutParams) objOpt2, iOptInt);
                    return;
                }
                if (Intrinsics.areEqual(strOptString2, "robust")) {
                    if (!(objOpt instanceof FrameLayout)) {
                        objOpt = null;
                    }
                    FrameLayout frameLayout2 = (FrameLayout) objOpt;
                    if (!(objOpt2 instanceof FrameLayout.LayoutParams)) {
                        objOpt2 = null;
                    }
                    LJJIJIIJI(strOptString, frameLayout2, (FrameLayout.LayoutParams) objOpt2, iOptInt);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.TimerTaskManager", "showPendant", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("TimerTaskManager", ExtsKt.LIZ("showPendant()", th.getLocalizedMessage()), th);
        }
    }

    public final synchronized void LJJIIZI(String str, boolean z2, TaskReShowCallback taskReShowCallback) {
        if (taskReShowCallback != null) {
            if (str == null) {
                u.put(i, taskReShowCallback);
            } else {
                u.put(str, taskReShowCallback);
            }
        } else {
            u.clear();
        }
        f4154t = z2;
    }

    public static void LJJIJ(final String str, final FrameLayout frameLayout, final FrameLayout.LayoutParams layoutParams, final int i2) {
        LuckyDogLogger.i("TimerTaskManager", "showTimerPendant onCall");
        if (str != null && frameLayout != null) {
            if (j.get()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showTimerPendant pending, sceneId = ");
                sb.append(str);
                LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb));
                k = new Runnable() { // from class: X.14z8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LuckyDogLogger.i("TimerTaskManager", "showTimerPendant pending show");
                        C20484914yy c20484914yy = C20484914yy.B;
                        String str2 = str;
                        FrameLayout frameLayout2 = frameLayout;
                        FrameLayout.LayoutParams layoutParams2 = layoutParams;
                        int i3 = i2;
                        c20484914yy.getClass();
                        C20484914yy.LJJIJ(str2, frameLayout2, layoutParams2, i3);
                        C20484914yy.k = null;
                    }
                };
                return;
            }
            LJJII(str, frameLayout, layoutParams, i2);
            return;
        }
        LuckyDogLogger.i("TimerTaskManager", "params error, can not show pendant");
    }

    public static void LJJIJIIJI(final String str, final FrameLayout frameLayout, final FrameLayout.LayoutParams layoutParams, final int i2) {
        LuckyDogLogger.i("TimerTaskManager", "showTimerPendantRobust onCall");
        if (str != null && frameLayout != null) {
            if (j.get()) {
                LuckyDogLogger.i("TimerTaskManager", "接口还未返回, pending show");
                l.add(new Runnable(str, frameLayout, layoutParams, i2) { // from class: X.14z6
                    public CallbackRunnable _d_p;
                    public final WeakReference<FrameLayout> a;
                    public final WeakReference<FrameLayout.LayoutParams> b;
                    public final String c;
                    public final int d;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout2 = this.a.get();
                        if (frameLayout2 != null) {
                            C20484914yy c20484914yy = C20484914yy.B;
                            String str2 = this.c;
                            FrameLayout.LayoutParams layoutParams2 = this.b.get();
                            int i3 = this.d;
                            c20484914yy.getClass();
                            C20484914yy.LJJIJIIJI(str2, frameLayout2, layoutParams2, i3);
                        }
                    }

                    {
                        this.c = str;
                        this.d = i2;
                        this.a = new WeakReference<>(frameLayout);
                        this.b = new WeakReference<>(layoutParams);
                    }
                });
                return;
            } else {
                LJJII(str, frameLayout, layoutParams, i2);
                return;
            }
        }
        LuckyDogLogger.i("TimerTaskManager", "params error, can not show pendant");
    }

    public static void LJJII(String str, FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i2) {
        for (AbstractC20487214zL abstractC20487214zL : f4153m) {
            if (abstractC20487214zL.getSelfActionModel().LJII.optInt("need_pendant") != 1) {
                NormalTimerTaskExecutor normalTimerTaskExecutor = (NormalTimerTaskExecutor) abstractC20487214zL;
                if (!normalTimerTaskExecutor.LJIILJJIL.get()) {
                    normalTimerTaskExecutor.LJIILJJIL.set(true);
                    C20486414zD.LIZIZ(abstractC20487214zL.getSelfActionModel(), "task_without_pendant");
                }
            } else {
                String strOptString = abstractC20487214zL.getSelfActionModel().LJII.optString("scenes");
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "executor.selfActionModel…aParams.optString(SCENES)");
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), str)) {
                        Integer num = n.get(abstractC20487214zL.getSelfActionModel().getGlobalTaskId());
                        if (num == null) {
                            num = 0;
                        }
                        ((NormalTimerTaskExecutor) abstractC20487214zL).LJIILIIL(frameLayout, layoutParams, i2, num.intValue());
                        return;
                    }
                }
            }
        }
    }

    public static void LJJIIZ(int i2, long j2, NormalTimerTaskExecutor normalTimerTaskExecutor, String str, final InterfaceC20471914ws interfaceC20471914ws) {
        String str2 = normalTimerTaskExecutor.getSelfActionModel().LIZLLL;
        int iOptInt = normalTimerTaskExecutor.getSelfActionModel().LJII.optInt("task_token_type", 0);
        String luckydogActivityId = normalTimerTaskExecutor.getSelfActionModel().LJII.optString("luckydog_activity_id", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportTimerTask taskType = ");
        sb.append(str2);
        LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb));
        Intrinsics.checkExpressionValueIsNotNull(luckydogActivityId, "luckydogActivityId");
        C20472114wu.LIZIZ(str2, j2, i2, iOptInt, luckydogActivityId, str, new InterfaceC20471914ws() { // from class: X.14wt
            @Override // X.InterfaceC20471914ws
            public final void onSuccess() {
                InterfaceC20471914ws interfaceC20471914ws2 = interfaceC20471914ws;
                if (interfaceC20471914ws2 != null) {
                    interfaceC20471914ws2.onSuccess();
                }
            }

            @Override // X.InterfaceC20471914ws
            public final void onFail(int i3, String str3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reportTimerTask onFail errCode = ");
                sb2.append(i3);
                LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb2));
                InterfaceC20471914ws interfaceC20471914ws2 = interfaceC20471914ws;
                if (interfaceC20471914ws2 != null) {
                    interfaceC20471914ws2.onFail(i3, str3);
                }
            }
        }, false);
    }
}
