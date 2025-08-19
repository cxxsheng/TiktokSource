package X;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.DateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HBV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HBV implements WeakHandler.IHandler {

    /* renamed from: t, reason: collision with root package name */
    public static volatile C0HBV f1586t;
    public static boolean u;
    public final boolean a;
    public final C0HA6 b;
    public final Context c;
    public final WeakHandler d;
    public boolean e;
    public int f;
    public int g;
    public String h;
    public String i;
    public String j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f1587m;
    public long n;
    public int o;
    public boolean p;
    public final boolean q;
    public final C438150Gzy r;
    public final AtomicBoolean s;

    public final void LIZLLL() {
        long j;
        if (this.e && !this.q) {
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("RedBadgeController", "handleOnSchedule");
            }
            try {
                QmiHandler.removeMessages2(this.d, 0);
                final long jLJFF = ToolUtils.LJFF();
                if (jLJFF < this.n) {
                    this.n = jLJFF - (this.o * 1000);
                    C441030HBa.LIZ(this.c).LIZIZ(this.n);
                }
                if (C441120HBj.LIZIZ().LIZLLL() && C0HAB.LIZ().LJJLJLI()) {
                    if (C0HZA.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isApplicationForeground = true now = ");
                        sb.append(jLJFF);
                        sb.append(" mIsForeground = ");
                        sb.append(this.p);
                        C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb));
                    }
                    WeakHandler weakHandler = this.d;
                    weakHandler.sendMessage(weakHandler.obtainMessage(4, Long.valueOf(jLJFF)));
                    return;
                }
                if (C0HZA.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isApplicationForeground = false now = ");
                    sb2.append(jLJFF);
                    sb2.append(" mIsForeground = ");
                    sb2.append(this.p);
                    C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb2));
                }
                if (C0HZA.LIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mLastLeaveTime = ");
                    sb3.append(this.l);
                    sb3.append(" mLastLaunchTime = ");
                    sb3.append(this.k);
                    C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb3));
                }
                long j2 = this.l;
                long j3 = this.k;
                if (j2 < j3) {
                    j = (jLJFF - j3) - 900000;
                } else {
                    j = jLJFF - j2;
                }
                if (C0HZA.LIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("duration = ");
                    sb4.append(j / 1000);
                    sb4.append(" mQueryWaitingDuration = ");
                    sb4.append(this.g);
                    sb4.append(" mNextQueryInterval = ");
                    sb4.append(this.o);
                    sb4.append(" mLastRequestTime = ");
                    sb4.append(this.n);
                    C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb4));
                }
                if (j >= this.g * 1000 && jLJFF - this.n >= this.o * 1000) {
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("RedBadgeController", "doSendRequest");
                    }
                    if (!this.s.get()) {
                        this.s.getAndSet(true);
                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HBW
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Not initialized variable reg: 6, insn: 0x02c2: IGET (r0 I:X.0HBV) = (r6 I:X.0HBW) A[Catch: all -> 0x02db] (LINE:524994) X.0HBW.b X.0HBV, block:B:64:0x02b3 */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x023d A[Catch: all -> 0x02ac, TryCatch #3 {all -> 0x02ac, blocks: (B:3:0x0019, B:6:0x0033, B:8:0x0037, B:9:0x003c, B:11:0x0067, B:15:0x0082, B:17:0x0088, B:19:0x008c, B:20:0x009f, B:22:0x00d1, B:26:0x0100, B:28:0x0126, B:30:0x013b, B:31:0x0143, B:35:0x015c, B:37:0x018d, B:46:0x01fa, B:52:0x0239, B:54:0x023d, B:56:0x0250, B:60:0x0282, B:45:0x01f4, B:50:0x022f, B:61:0x0296), top: B:74:0x0019 }] */
                            /* JADX WARN: Removed duplicated region for block: B:56:0x0250 A[Catch: all -> 0x02ac, TryCatch #3 {all -> 0x02ac, blocks: (B:3:0x0019, B:6:0x0033, B:8:0x0037, B:9:0x003c, B:11:0x0067, B:15:0x0082, B:17:0x0088, B:19:0x008c, B:20:0x009f, B:22:0x00d1, B:26:0x0100, B:28:0x0126, B:30:0x013b, B:31:0x0143, B:35:0x015c, B:37:0x018d, B:46:0x01fa, B:52:0x0239, B:54:0x023d, B:56:0x0250, B:60:0x0282, B:45:0x01f4, B:50:0x022f, B:61:0x0296), top: B:74:0x0019 }] */
                            /* JADX WARN: Type inference failed for: r6v0, types: [X.0HBW] */
                            /* JADX WARN: Type inference failed for: r6v2, types: [X.0HBW] */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 765
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0HBW.run():void");
                            }
                        });
                        return;
                    }
                    return;
                }
                WeakHandler weakHandler2 = this.d;
                weakHandler2.sendMessage(weakHandler2.obtainMessage(4, Long.valueOf(jLJFF)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "handleOnSchedule", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static C0HBV LJ(C0HA6 c0ha6) {
        if (f1586t == null) {
            synchronized (C0HBV.class) {
                if (f1586t == null) {
                    f1586t = new C0HBV(c0ha6);
                }
            }
        }
        return f1586t;
    }

    public static JSONObject LJIIIZ(String str) {
        JSONObject jSONObject = new JSONObject();
        if (StringUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                LIZIZ("launch", jSONObject2);
                LIZIZ("leave", jSONObject2);
                LIZIZ("badge", jSONObject2);
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "strtj", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final long LJIIIIZZ(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return new JSONObject(str).optLong("rule_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeController", "parseRuleId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }

    public final void LJFF(Context context) {
        if (context == null) {
            return;
        }
        try {
            this.e = C441030HBa.LIZ(this.c).LIZ.LIZIZ("is_desktop_red_badge_show", false);
            String strLJ = C441030HBa.LIZ(this.c).LIZ.LJ("desktop_red_badge_args", "");
            if (StringUtils.isEmpty(strLJ)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strLJ);
            this.f = jSONObject.optInt("max_show_times", 5);
            this.g = jSONObject.optInt("query_waiting_duration", 30);
            this.h = jSONObject.optString("strategy");
            if (!this.e || this.q) {
                QmiHandler.removeMessages2(this.d, 0);
                QmiHandler.removeMessages2(this.d, 1);
                QmiHandler.removeMessages2(this.d, 2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "locon", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJI(Context context) {
        if (context == null) {
            return;
        }
        try {
            this.n = C441030HBa.LIZ(this.c).LIZ.LIZLLL("red_badge_last_request_time", 0L);
            this.o = C441030HBa.LIZ(this.c).LIZ.LIZJ("red_badge_next_query_interval", 600);
            this.i = C441030HBa.LIZ(this.c).LIZ.LJ("red_badge_last_time_paras", "");
            this.j = C441030HBa.LIZ(this.c).LIZ.LJ("red_badge_last_last_time_paras", "");
            if (StringUtils.isEmpty(this.i)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(this.i);
            this.k = jSONObject.optLong("launch");
            this.l = jSONObject.optLong("leave");
            this.f1587m = jSONObject.optLong("badge");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "loadRequestConfig", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Gzy] */
    public C0HBV(C0HA6 c0ha6) {
        WeakHandler weakHandler = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
        QmiHandler.setName2(weakHandler, "RedBadgeController_<init>_mHandler");
        final WeakHandler weakHandler2 = weakHandler;
        this.d = weakHandler2;
        this.p = false;
        this.r = new BroadcastReceiver() { // from class: X.0Gzy
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                if (context != null && intent != null) {
                    try {
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && NetworkUtils.isNetworkAvailable(context)) {
                            C0HBV c0hbv = this.LIZ;
                            if (c0hbv.a) {
                                c0hbv.d.sendEmptyMessage(0);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController$1", "com_ss_android_newmedia_redbadge_RedBadgeController$1__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        };
        this.s = new AtomicBoolean(false);
        ContentObserver contentObserver = new ContentObserver(weakHandler2) { // from class: X.0HBX
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("RedBadgeController", "KEY_IS_DESKTOP_RED_BADGE_SHOW");
                    }
                    C0HBV c0hbv = this.LIZ;
                    c0hbv.LJFF(c0hbv.c);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        ContentObserver contentObserver2 = new ContentObserver(weakHandler2) { // from class: X.0HBY
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("RedBadgeController", "KEY_DESKTOP_RED_BADGE_ARGS");
                    }
                    C0HBV c0hbv = this.LIZ;
                    c0hbv.LJFF(c0hbv.c);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        ContentObserver contentObserver3 = new ContentObserver(weakHandler2) { // from class: X.0HBZ
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("RedBadgeController", "KEY_LAST_TIME_PARAS");
                    }
                    C0HBV c0hbv = this.LIZ;
                    c0hbv.LJI(c0hbv.c);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        this.b = c0ha6;
        c0ha6.getClass();
        Context applicationContext = C447790HaQ.LJJJJIZL.LIZ.getApplicationContext();
        this.c = applicationContext;
        LJFF(applicationContext);
        if (applicationContext != null) {
            try {
                LIZ(applicationContext.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(applicationContext, "is_desktop_red_badge_show", "boolean"), contentObserver);
                LIZ(applicationContext.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(applicationContext, "desktop_red_badge_args", "string"), contentObserver2);
                LIZ(applicationContext.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(applicationContext, "red_badge_last_time_paras", "string"), contentObserver3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "registerContentObservers", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C0HZA.LIZIZ("RedBadgeController", "init on RedBadgeController");
        if (this.e || PushServiceManager.get().getPullExternalService().isUseNewApi()) {
            PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.registerReceiver(this.c, this.r, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            LJI(this.c);
        }
        boolean zIsUseNewOnlineRedBadgeApi = PushServiceManager.get().getPullExternalService().isUseNewOnlineRedBadgeApi();
        this.q = zIsUseNewOnlineRedBadgeApi;
        if (this.e && !zIsUseNewOnlineRedBadgeApi) {
            C0HZA.LIZIZ("RedBadgeController", "init on RedBadgeController:start red badge pull");
            this.d.sendEmptyMessageDelayed(0, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init on RedBadgeController:not start red badge pull because mIsAllowRedBadgeShow:");
            sb.append(this.e);
            sb.append(" mUseNewOnlineRedBadgeApi:");
            sb.append(zIsUseNewOnlineRedBadgeApi);
            C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb));
        }
        this.a = true;
    }

    public final void LJIIJ(String str) throws JSONException {
        String strLJ = C441030HBa.LIZ(this.c).LIZ.LJ("red_badge_last_valid_response", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUseLastValidResponse: lastRes = ");
        sb.append(strLJ);
        sb.append("  isUseRedBadgeLastValidResponse() = ");
        sb.append(C441030HBa.LIZ(this.c).LIZ.LIZIZ("red_badge_is_use_last_valid_response", true));
        C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb));
        if (C441030HBa.LIZ(this.c).LIZ.LIZIZ("red_badge_is_use_last_valid_response", true) && !TextUtils.isEmpty(strLJ)) {
            try {
                int iLIZJ = C441030HBa.LIZ(this.c).LIZ.LIZJ("red_badge_show_times", 0);
                if (!DateUtils.isToday(this.f1587m) && iLIZJ > 0) {
                    iLIZJ = 0;
                }
                if (iLIZJ >= this.f) {
                    if (C0HZA.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("badge_show_times = ");
                        sb2.append(iLIZJ);
                        C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb2));
                    }
                    PushLog.onEvent(this.c, "event_v1", "red_badge", "outdo_max_show_times", iLIZJ, this.f);
                    return;
                }
                JSONObject jSONObject = new JSONObject(strLJ);
                if ("success".equals(JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_REASON))) {
                    jSONObject.put(MiPushMessage.KEY_CONTENT, jSONObject.optInt(MiPushMessage.KEY_CONTENT, 0) + 1);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryUseLastValidResponse: res = ");
                    sb3.append(jSONObject);
                    C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb3));
                    PushLog.onEvent(this.c, "red_badge", "use_last_valid_response", jSONObject);
                    this.n = ToolUtils.LJFF();
                    this.o = jSONObject.optInt("next_query_interval", 0) + 600;
                    try {
                        C441030HBa c441030HBaLIZ = C441030HBa.LIZ(this.c);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        C441100HBh c441100HBhLIZ = c441030HBaLIZ.LIZ.LIZ();
                        c441100HBhLIZ.LIZIZ.put("red_badge_last_valid_response", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        c441100HBhLIZ.LIZ();
                        Intent intent = new Intent("com.ss.android.redbadge.message");
                        intent.putExtra("message_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        intent.setPackage(this.c.getPackageName());
                        intent.putExtra("red_data_from", "last_valid_response");
                        intent.putExtra("use_last_resp_reason", str);
                        if (Build.VERSION.SDK_INT >= 26 && C0HAY.LIZ.getApplicationInfo().targetSdkVersion >= 26) {
                            Context context = this.c;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, new ServiceConnectionC440710H9u(context, intent), 1);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.c, intent);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "tryUseLastValidResponse", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    C441030HBa.LIZ(this.c).LIZIZ(this.n);
                    C441030HBa c441030HBaLIZ2 = C441030HBa.LIZ(this.c);
                    int i = this.o;
                    C441100HBh c441100HBhLIZ2 = c441030HBaLIZ2.LIZ.LIZ();
                    c441100HBhLIZ2.LIZIZ.put("red_badge_next_query_interval", Integer.valueOf(i));
                    c441100HBhLIZ2.LIZ();
                }
                C441030HBa.LIZ(this.c).LIZIZ(this.n);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeController", "tryUseLastValidResponse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        try {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                long jLongValue = ((Long) message.obj).longValue();
                                long j = this.o * 1000;
                                long j2 = this.n + (r1 * 1000);
                                if (jLongValue <= j2) {
                                    j = j2 - jLongValue;
                                }
                                if (C0HZA.LIZ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("now=");
                                    sb.append(jLongValue);
                                    sb.append("mNextQueryInterval=");
                                    sb.append(this.o);
                                    sb.append(",mLastRequestTime=");
                                    sb.append(this.n);
                                    sb.append("next schedule time = ");
                                    sb.append(DateFormat.getDateTimeInstance().format(new Date(jLongValue + j)));
                                    C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb));
                                }
                                this.d.sendEmptyMessageDelayed(0, j);
                                return;
                            }
                            return;
                        }
                        long jLongValue2 = ((Long) message.obj).longValue();
                        long j3 = this.o * 1000;
                        if (C0HZA.LIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("next schedule time = ");
                            sb2.append(DateFormat.getDateTimeInstance().format(new Date(jLongValue2 + j3)));
                            C0HZA.LIZIZ("RedBadgeController", StringBuilderCache.release(sb2));
                        }
                        this.d.sendEmptyMessageDelayed(0, j3);
                        return;
                    }
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("RedBadgeController", "handleOnAppExit");
                    }
                    if (this.e && !this.q) {
                        this.p = false;
                        QmiHandler.removeMessages2(this.d, 0);
                        this.d.sendEmptyMessageDelayed(0, this.g * 1000);
                        return;
                    }
                    return;
                }
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("RedBadgeController", "handleOnAppEntrance");
                }
                if (this.e && !this.q) {
                    this.p = true;
                    if (!QmiHandler.hasMessages2(this.d, 0)) {
                        this.d.sendEmptyMessageDelayed(0, this.o * 1000);
                        return;
                    }
                    return;
                }
                return;
            }
            LIZLLL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "hms", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        if (!StringUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, jSONObject.optLong(str) / 1000);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "convertTime", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LJII(String str, Bundle bundle) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.optString("");
        try {
            jSONObject.put("_event_v3", 1);
            jSONObject.put("has_app_foreground", u);
            for (String str2 : bundle.keySet()) {
                jSONObject.put(str2, bundle.get(str2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "onEventV3Bundle", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        PushLog.onEvent(this.c, "event_v3", str, null, 0L, 0L, jSONObject);
    }

    public final JSONObject LIZJ(Context context, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            int iLIZJ = C441030HBa.LIZ(context).LIZ.LIZJ("red_badge_launch_times", 0);
            long jOptLong = this.k;
            long jOptLong2 = this.f1587m;
            String strLJ = this.i;
            String strLJ2 = this.j;
            String strOptString = this.h;
            if (z) {
                strLJ = C441030HBa.LIZ(context).LIZ.LJ("red_badge_last_time_paras", "");
                strLJ2 = C441030HBa.LIZ(context).LIZ.LJ("red_badge_last_last_time_paras", "");
                if (!TextUtils.isEmpty(strLJ)) {
                    JSONObject jSONObject2 = new JSONObject(strLJ);
                    jOptLong = jSONObject2.optLong("launch");
                    jOptLong2 = jSONObject2.optLong("badge");
                }
                String strLJ3 = C441030HBa.LIZ(this.c).LIZ.LJ("desktop_red_badge_args", "");
                if (!TextUtils.isEmpty(strLJ3)) {
                    strOptString = new JSONObject(strLJ3).optString("strategy");
                }
            }
            if (!DateUtils.isToday(jOptLong) && iLIZJ > 0) {
                iLIZJ = 0;
            }
            int iLIZJ2 = C441030HBa.LIZ(context).LIZ.LIZJ("red_badge_show_times", 0);
            if (!DateUtils.isToday(jOptLong2) && iLIZJ2 > 0) {
                iLIZJ2 = 0;
            }
            jSONObject.put("launch_times", iLIZJ);
            jSONObject.put("badge_show_times", iLIZJ2);
            jSONObject.put("last_time_paras", LJIIIZ(strLJ));
            jSONObject.put("last_last_time_paras", LJIIIZ(strLJ2));
            jSONObject.put("desktop_red_badge_strategy", strOptString);
            jSONObject.put("client_current_time", ToolUtils.LJFF() / 1000);
            jSONObject.put("device_id", C441120HBj.LIZIZ().LIZ());
            if (this.b != null) {
                jSONObject.put(Constants.APP_ID, C447790HaQ.LJJJJIZL.LIZIZ);
            }
            try {
                jSONObject.put("rom", ToolUtils.LJIILL());
                jSONObject.put(Constants.PHONE_BRAND, Build.BRAND);
                jSONObject.put("model", Build.MODEL);
                jSONObject.put("os_api", Build.VERSION.SDK_INT);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeController", "getRedBadgeRequestBody", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (this.b != null) {
                jSONObject.put(MicroConstants.Key.VERSION, C447790HaQ.LJJJJIZL.LIZJ);
                return jSONObject;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.new3.redbadge.RedBadgeController", "getRedBadgeRequestBody", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1544701661);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, contentObserver);
    }
}
