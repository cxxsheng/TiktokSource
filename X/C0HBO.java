package X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.newmedia.redbadge.RedBadgePushProcessService;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: X.0HBO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HBO implements WeakHandler.IHandler {

    /* renamed from: m, reason: collision with root package name */
    public static volatile C0HBO f1585m;
    public final Context a;
    public final WeakHandler b;
    public boolean c;
    public int d;
    public int e;
    public C0HBS f;
    public C0HBS g;
    public volatile boolean h;
    public boolean i;
    public final C0HBT j = new Runnable() { // from class: X.0HBT
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.a == null) {
                return;
            }
            if (C0HZA.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mRunnable AppAlive = ");
                sb.append(this.a.i);
                C0HZA.LIZIZ("RedBadgeControlClient", StringBuilderCache.release(sb));
            }
            C0HBO c0hbo = this.a;
            if (c0hbo.i) {
                c0hbo.i = false;
                c0hbo.b.sendEmptyMessage(1);
            }
        }
    };
    public final C0HBQ k;
    public final C0HBR l;

    public final void LJ() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            C441030HBa c441030HBaLIZ = C441030HBa.LIZ(this.a);
            int i = this.d;
            C441100HBh c441100HBhLIZ = c441030HBaLIZ.LIZ.LIZ();
            c441100HBhLIZ.LIZIZ.put("red_badge_launch_times", Integer.valueOf(i));
            c441100HBhLIZ.LIZ();
            C441030HBa c441030HBaLIZ2 = C441030HBa.LIZ(this.a);
            int i2 = this.e;
            C441100HBh c441100HBhLIZ2 = c441030HBaLIZ2.LIZ.LIZ();
            c441100HBhLIZ2.LIZIZ.put("red_badge_show_times", Integer.valueOf(i2));
            c441100HBhLIZ2.LIZ();
            C441030HBa c441030HBaLIZ3 = C441030HBa.LIZ(this.a);
            C0HBS c0hbs = this.f;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
            if (c0hbs == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0hbs.LIZIZ());
            }
            C441100HBh c441100HBhLIZ3 = c441030HBaLIZ3.LIZ.LIZ();
            c441100HBhLIZ3.LIZIZ.put("red_badge_last_time_paras", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            c441100HBhLIZ3.LIZ();
            C441030HBa c441030HBaLIZ4 = C441030HBa.LIZ(this.a);
            C0HBS c0hbs2 = this.g;
            if (c0hbs2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0hbs2.LIZIZ());
            }
            C441100HBh c441100HBhLIZ4 = c441030HBaLIZ4.LIZ.LIZ();
            c441100HBhLIZ4.LIZIZ.put("red_badge_last_last_time_paras", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            c441100HBhLIZ4.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient", "saveTimeParas", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static C0HBO LIZLLL(Context context) {
        if (f1585m == null) {
            synchronized (C0HBO.class) {
                if (f1585m == null) {
                    f1585m = new C0HBO(context);
                }
            }
        }
        return f1585m;
    }

    public final void LIZJ(int i) {
        try {
            long jLJFF = ToolUtils.LJFF();
            if (this.f == null) {
                this.f = new C0HBS(0);
            }
            if (this.g == null) {
                this.g = new C0HBS(0);
            }
            if (!DateUtils.isToday(this.f.LIZ)) {
                this.d = 0;
            }
            if (!DateUtils.isToday(this.f.LIZJ)) {
                this.e = 0;
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        C0HBS c0hbs = this.g;
                        C0HBS c0hbs2 = this.f;
                        c0hbs.LIZJ = c0hbs2.LIZJ;
                        c0hbs2.LIZJ = jLJFF;
                        this.e++;
                    }
                } else {
                    this.f.LIZIZ = jLJFF;
                }
            } else {
                C0HBS c0hbs3 = this.g;
                C0HBS c0hbs4 = this.f;
                c0hbs3.LIZ = c0hbs4.LIZ;
                c0hbs3.LIZIZ = c0hbs4.LIZIZ;
                c0hbs4.LIZ = jLJFF;
                c0hbs4.LIZIZ = jLJFF + 900000;
                this.d++;
            }
            LJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient", "handleTimeParasChange", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HBT] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0HBQ] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0HBR] */
    public C0HBO(final Context context) {
        boolean z;
        final WeakHandler weakHandler = this.b;
        this.k = new ContentObserver(weakHandler) { // from class: X.0HBQ
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("RedBadgeControlClient", "KEY_IS_DESKTOP_RED_BADGE_SHOW");
                    }
                    C0HBO c0hbo = this.LIZ;
                    c0hbo.c = C441030HBa.LIZ(c0hbo.a).LIZ.LIZIZ("is_desktop_red_badge_show", false);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        final WeakHandler weakHandler2 = this.b;
        this.l = new ContentObserver(weakHandler2) { // from class: X.0HBR
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("RedBadgeControlClient", "KEY_DESKTOP_RED_BADGE_ARGS");
                    }
                    C0HBO c0hbo = this.LIZ;
                    c0hbo.c = C441030HBa.LIZ(c0hbo.a).LIZ.LIZIZ("is_desktop_red_badge_show", false);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        WeakHandler weakHandler3 = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
        QmiHandler.setName2(weakHandler3, "RedBadgeControlClient_<init>_mHandler");
        this.b = weakHandler3;
        try {
            this.d = C441030HBa.LIZ(applicationContext).LIZ.LIZJ("red_badge_launch_times", 0);
            this.e = C441030HBa.LIZ(applicationContext).LIZ.LIZJ("red_badge_show_times", 0);
            String strLJ = C441030HBa.LIZ(applicationContext).LIZ.LJ("red_badge_last_time_paras", "");
            if (!StringUtils.isEmpty(strLJ)) {
                this.f = C0HBS.LIZ(strLJ);
            }
            String strLJ2 = C441030HBa.LIZ(applicationContext).LIZ.LJ("red_badge_last_last_time_paras", "");
            if (!StringUtils.isEmpty(strLJ2)) {
                this.g = C0HBS.LIZ(strLJ2);
            }
            C0HBS c0hbs = this.f;
            if (c0hbs != null) {
                if (!DateUtils.isToday(c0hbs.LIZ)) {
                    this.d = 0;
                    z = true;
                } else {
                    z = false;
                }
                if (!DateUtils.isToday(this.f.LIZJ)) {
                    this.e = 0;
                } else if (z) {
                }
                LJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient", "loadTimeParas", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HBP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0HBO c0hbo = this.b;
                Context context2 = context;
                c0hbo.getClass();
                if (context2 != null) {
                    try {
                        C0HBO.LIZ(context2.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(context2, "is_desktop_red_badge_show", "boolean"), c0hbo.k);
                        C0HBO.LIZ(context2.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(context2, "desktop_red_badge_args", "string"), c0hbo.l);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.new3.redbadge.RedBadgeControlClient", "registerContentObservers", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                C0HBO c0hbo2 = this.b;
                c0hbo2.c = C441030HBa.LIZ(c0hbo2.a).LIZ.LIZIZ("is_desktop_red_badge_show", false);
            }
        });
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
                        if (i == 3) {
                            if (PushServiceManager.get().getPullExternalService().allowAutoDismissBadge()) {
                                PushServiceManager.get().getIRedBadgeExternalService().removeCount(this.a);
                            }
                            this.h = false;
                            if (C0HZA.LIZ) {
                                C0HZA.LIZIZ("RedBadgeControlClient", "force clear redBadge");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LIZJ(1);
                    return;
                }
                LIZJ(1);
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("RedBadgeControlClient", "isAllowRedBadgeShow = " + this.c);
                }
                if (this.c) {
                    if (PushServiceManager.get().getPushExternalService().curIsWorkerProcess(this.a)) {
                        C0HAB.LIZ().LJIILL();
                        C0HBV c0hbvLJ = C0HBV.LJ(C0HA3.LIZ);
                        if (c0hbvLJ.e && !c0hbvLJ.q) {
                            c0hbvLJ.d.sendEmptyMessage(2);
                            return;
                        }
                        return;
                    }
                    Intent intent = new Intent(this.a, (Class<?>) RedBadgePushProcessService.class);
                    intent.putExtra("app_exit", true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.a, intent);
                    return;
                }
                return;
            }
            LIZJ(0);
            if (PushServiceManager.get().getPullExternalService().allowAutoDismissBadge()) {
                PushServiceManager.get().getIRedBadgeExternalService().removeCount(this.a);
            }
            this.h = false;
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("RedBadgeControlClient", "isAllowRedBadgeShow = " + this.c);
            }
            if (this.c) {
                if (PushServiceManager.get().getPushExternalService().curIsWorkerProcess(this.a)) {
                    C0HAB.LIZ().LJIILL();
                    C0HBV c0hbvLJ2 = C0HBV.LJ(C0HA3.LIZ);
                    if (c0hbvLJ2.e && !c0hbvLJ2.q) {
                        c0hbvLJ2.d.sendEmptyMessage(1);
                        return;
                    }
                    return;
                }
                Intent intent2 = new Intent(this.a, (Class<?>) RedBadgePushProcessService.class);
                intent2.putExtra("app_entrance", true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.a, intent2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient", "hms", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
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
                extraInfo.setHashTokenValue(-305743067);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, contentObserver);
    }

    public final void LIZIZ(String str, String str2, String str3, boolean z) {
        long jOptLong;
        int iNextInt;
        if (str != null && this.a != null && this.c) {
            try {
                if (C0HZA.LIZ) {
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleMessage = ");
                        sb.append(str);
                        C0HZA.LIZIZ("RedBadgeControlClient", StringBuilderCache.release(sb));
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient", "hme", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("show") <= 0) {
                    return;
                }
                String strOptString = jSONObject.optString("content_type");
                String strOptString2 = jSONObject.optString(MiPushMessage.KEY_CONTENT);
                try {
                    jOptLong = new JSONObject(str).optLong("rule_id");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.RedBadgeControlClient", "parseRuleId", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    jOptLong = 0;
                }
                if (!StringUtils.isEmpty(strOptString) && !StringUtils.isEmpty(strOptString2) && !C441120HBj.LIZIZ().LIZLLL()) {
                    try {
                        if ("desktop_red_badge".equals(strOptString)) {
                            try {
                                iNextInt = Integer.parseInt(strOptString2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.new3.redbadge.RedBadgeControlClient", "hme", "java/lang/Throwable", ProfileManager.VERSION);
                                iNextInt = new Random().nextInt(5) + 1;
                            }
                            if (iNextInt > 0) {
                                PushServiceManager.get().getIRedBadgeExternalService().applyCount(this.a, iNextInt);
                                this.h = true;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(MiPushMessage.KEY_CONTENT, strOptString2);
                                int i = 0;
                                C0HAB.LIZ().onEvent(this.a, "event_v1", "red_badge", "desktop_red_badge", iNextInt, 0L, jSONObject2);
                                Bundle bundle = new Bundle();
                                bundle.putInt("badge_number", iNextInt);
                                if (this.c) {
                                    i = 1;
                                }
                                bundle.putInt("red_badge_is_open", i);
                                bundle.putString("show_type", "request");
                                bundle.putLong("rule_id", jOptLong);
                                bundle.putBoolean("has_app_foreground", z);
                                bundle.putString("red_data_from", str2);
                                if (!TextUtils.isEmpty(str3)) {
                                    bundle.putString("use_last_resp_reason", str3);
                                }
                                C0HAB.LIZ().LJJLIIIJLJLI(bundle);
                            } else {
                                PushServiceManager.get().getIRedBadgeExternalService().removeCount(this.a);
                                this.h = false;
                            }
                            LIZJ(2);
                            return;
                        }
                        if ("notification".equals(strOptString)) {
                            C0HAB.LIZ().LJJIJ();
                            Intent intent = new Intent("com.ss.android.message");
                            C0HAB.LIZ().LJJJJJL();
                            intent.putExtra("message_data", strOptString2);
                            intent.setPackage(this.a.getPackageName());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.a, intent);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put(MiPushMessage.KEY_CONTENT, strOptString2);
                            try {
                                C0HAB.LIZ().onEvent(this.a, "event_v1", "red_badge", "notification", 0L, 0L, jSONObject3);
                            } catch (Throwable th3) {
                                th = th3;
                                CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient", "hme", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedBadgeControlClient", "hme", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
