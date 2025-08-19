package X;

import O.O;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.AppActivateManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0Hxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462330Hxs {
    public static final SharePrefHelper LIZ;
    public static final AtomicBoolean LIZIZ;
    public static final AtomicBoolean LIZJ;
    public static final AtomicBoolean LIZLLL;
    public static final AtomicBoolean LJ;
    public static final AtomicBoolean LJFF;
    public static final AtomicInteger LJI;
    public static final AtomicInteger LJII;
    public static final ConcurrentHashMap<String, String> LJIIIIZZ;
    public static final ConcurrentHashMap<String, ServiceConnection> LJIIIZ;
    public static final AtomicBoolean LJIIJ;
    public static final AtomicBoolean LJIIJJI;
    public static long LJIIL;
    public static long LJIILIIL;
    public static long LJIILJJIL;
    public static long LJIILL;
    public static final C462290Hxo LJIILLIIL;
    public static final C462280Hxn LJIIZILJ;

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Hxo] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Hxn] */
    static {
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_app_activate_helper_config");
        LIZ = sharePrefHelper;
        Boolean bool = Boolean.FALSE;
        LIZIZ = new AtomicBoolean(sharePrefHelper.getPref("luckydog_cross_has_try_broadcast_path", bool));
        LIZJ = new AtomicBoolean(sharePrefHelper.getPref("luckydog_cross_has_try_clipboard_path", bool));
        LIZLLL = new AtomicBoolean(false);
        LJ = new AtomicBoolean(false);
        LJFF = new AtomicBoolean(false);
        LJI = new AtomicInteger(0);
        LJII = new AtomicInteger(0);
        LJIIIIZZ = new ConcurrentHashMap<>();
        LJIIIZ = new ConcurrentHashMap<>();
        LJIIJ = new AtomicBoolean(false);
        LJIIJJI = new AtomicBoolean(false);
        LJIILLIIL = new BroadcastReceiver() { // from class: X.0Hxo
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, android.os.Messenger] */
            /* JADX WARN: Type inference failed for: r6v1, types: [X.0Hxq, android.content.ServiceConnection] */
            public static void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                String strValueOf = String.valueOf(luckyDogApiConfigManager.getAppId());
                final String stringExtra = intent.getStringExtra("importer_aid");
                if (stringExtra != null) {
                    String stringExtra2 = intent.getStringExtra("importer_pkg_name");
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    if (Intrinsics.areEqual(intent.getAction(), "com.bytedance.luckydog.crossover.launch")) {
                        ConcurrentHashMap<String, String> concurrentHashMap = C462330Hxs.LJIIIIZZ;
                        if (concurrentHashMap.keySet().contains(stringExtra) && (!Intrinsics.areEqual(stringExtra, strValueOf))) {
                            final String str = concurrentHashMap.get(stringExtra);
                            if (str == null) {
                                str = "";
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('[');
                            sb.append(strValueOf);
                            sb.append("] receive LAUNCH broadcast, ready to send token");
                            LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb));
                            concurrentHashMap.remove(stringExtra);
                            if (TextUtils.isEmpty(str)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("token is empty, [");
                                sb2.append(strValueOf);
                                sb2.append("] cancel send");
                                LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb2));
                                return;
                            }
                            C462330Hxs.LIZJ("receive_launch", strValueOf, stringExtra);
                            final Context appContext = luckyDogApiConfigManager.getAppContext();
                            if (appContext == null) {
                                return;
                            }
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = null;
                            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            objectRef2.element = null;
                            final String strValueOf2 = String.valueOf(luckyDogApiConfigManager.getAppId());
                            final ?? r6 = new ServiceConnection() { // from class: X.0Hxq
                                public AsyncContext _async_context;

                                @Override // android.content.ServiceConnection
                                public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        LIZ(iBinder);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                @Override // android.content.ServiceConnection
                                public final void onServiceDisconnected(ComponentName componentName) {
                                    LuckyDogLogger.i("AppActivateHelper", "onServiceDisconnected onCall");
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r0v5, types: [T, android.os.Messenger] */
                                public final void LIZ(IBinder iBinder) {
                                    try {
                                        SharePrefHelper sharePrefHelper2 = C462330Hxs.LIZ;
                                        C462330Hxs.LIZJ("bind_success", strValueOf2, stringExtra);
                                        LuckyDogLogger.i("AppActivateHelper", "onServiceConnected onCall");
                                        objectRef.element = new Messenger(iBinder);
                                        C462330Hxs.LJIIIZ.put(stringExtra, this);
                                        Bundle bundle = new Bundle();
                                        bundle.putString("token", str);
                                        bundle.putString("exporter_aid", strValueOf2);
                                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                        QmiHandler.setName2(transmitHandler, "AppActivateHelper$sendTokenToCrossApp$crossOverConnection$1_com_bytedance_ug_sdk_luckydog_task_AppActivateHelper$sendTokenToCrossApp$crossOverConnection$1_fork_by_transmit_onServiceConnected");
                                        Message messageObtain = Message.obtain(transmitHandler, 36865, bundle);
                                        messageObtain.replyTo = (Messenger) objectRef2.element;
                                        LuckyDogLogger.i("AppActivateHelper", O.C("[", strValueOf2, "] send token:[", str, "] to [", stringExtra, ']'));
                                        Messenger messenger = (Messenger) objectRef.element;
                                        if (messenger == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        AsyncStackHandler.send(messenger, messageObtain);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateHelper$sendTokenToCrossApp$crossOverConnection$1", "com_bytedance_ug_sdk_luckydog_task_AppActivateHelper$sendTokenToCrossApp$crossOverConnection$1_fork_by_transmit_onServiceConnected", "java/lang/Throwable", ProfileManager.VERSION);
                                        C462330Hxs.LJ("onServiceConnected", th);
                                    }
                                }
                            };
                            final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Hxp
                                @Override // android.os.Handler
                                public final void handleMessage(Message message) {
                                    try {
                                        StackCarrier.replay(message);
                                        LJI(message);
                                    } finally {
                                        StackCarrier.restore();
                                    }
                                }

                                public final void LJI(Message message) {
                                    Object objCreateFailure;
                                    try {
                                        super.handleMessage(message);
                                        if (message.what == 36866) {
                                            SharePrefHelper sharePrefHelper2 = C462330Hxs.LIZ;
                                            C462330Hxs.LIZJ("consume_token", strValueOf2, stringExtra);
                                            LuckyDogLogger.i("AppActivateHelper", O.C("[", strValueOf2, "] receive TOKEN_CONSUME, call unbindService"));
                                            appContext.unbindService(r6);
                                            C462330Hxs.LJIIIZ.remove(stringExtra);
                                        }
                                        objCreateFailure = Unit.INSTANCE;
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateHelper$sendTokenToCrossApp$1", "com_bytedance_ug_sdk_luckydog_task_AppActivateHelper$sendTokenToCrossApp$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        C462330Hxs.LJ("handleMessage", thM1869exceptionOrNullimpl);
                                    }
                                }
                            };
                            QmiHandler.setName2(transmitHandler, "AppActivateHelper_sendTokenToCrossApp");
                            objectRef2.element = new Messenger(transmitHandler);
                            try {
                                Intent intent2 = new Intent();
                                intent2.setAction("com.bytedance.luckydog.crossover.token");
                                intent2.setPackage(stringExtra2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(appContext, intent2, r6, 1);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append('[');
                                sb3.append(strValueOf2);
                                sb3.append("] try bindService to [");
                                sb3.append(stringExtra);
                                sb3.append(']');
                                LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb3));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateHelper", "sendTokenToCrossApp", "java/lang/Throwable", ProfileManager.VERSION);
                                LuckyDogLogger.i("AppActivateHelper", th.getLocalizedMessage(), th);
                            }
                        }
                    }
                }
            }
        };
        LJIIZILJ = new BroadcastReceiver() { // from class: X.0Hxn
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Intent intent) {
                String stringExtra;
                String stringExtra2;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                String strValueOf = String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId());
                if (Intrinsics.areEqual(intent.getAction(), "com.bytedance.luckydog.crossover.clear") && (stringExtra = intent.getStringExtra("importer_aid")) != null && (stringExtra2 = intent.getStringExtra("exporter_aid")) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(strValueOf);
                    sb.append("] receive CLEAR broadcast from [");
                    sb.append(stringExtra2);
                    sb.append("], check to remove token");
                    LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb));
                    ConcurrentHashMap<String, String> concurrentHashMap = C462330Hxs.LJIIIIZZ;
                    if (concurrentHashMap.keySet().contains(stringExtra) && (!Intrinsics.areEqual(String.valueOf(r8.getAppId()), stringExtra2))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(strValueOf);
                        sb2.append("] clear token as [");
                        sb2.append(stringExtra2);
                        sb2.append("] is last exporter");
                        LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb2));
                        concurrentHashMap.remove(stringExtra);
                    }
                }
            }
        };
    }

    public static void LIZ() {
        Object objCreateFailure;
        String packageName;
        try {
            LuckyDogLogger.i("AppActivateHelper", "doWhenFirstLaunch onCall");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateHelper", "doWhenFirstLaunch", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!LIZLLL.get()) {
            LuckyDogLogger.i("AppActivateHelper", "隐私未同意 不发送广播或读剪切板");
            LJ.set(true);
            return;
        }
        AtomicInteger atomicInteger = LJII;
        if (atomicInteger.get() == 0 && LJI.get() == 0) {
            LuckyDogLogger.i("AppActivateHelper", "settings未返回 不发送广播或读剪切板");
            LJFF.set(true);
            return;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isForbidden()) {
            LuckyDogLogger.i("AppActivateHelper", "青少年模式，或者基本模式 不优化");
            return;
        }
        if (atomicInteger.get() > 0) {
            AtomicBoolean atomicBoolean = LIZIZ;
            if (!atomicBoolean.get()) {
                Context appContext = luckyDogApiConfigManager.getAppContext();
                if (appContext != null) {
                    String strValueOf = String.valueOf(luckyDogApiConfigManager.getAppId());
                    Intent intent = new Intent();
                    intent.setAction("com.bytedance.luckydog.crossover.launch");
                    intent.putExtra("importer_aid", strValueOf);
                    Context appContext2 = luckyDogApiConfigManager.getAppContext();
                    if (appContext2 == null || (packageName = appContext2.getPackageName()) == null) {
                        packageName = "";
                    }
                    intent.putExtra("importer_pkg_name", packageName);
                    LuckyDogLogger.i("AppActivateHelper", O.C("[", strValueOf, "] send LAUNCH broadcast"));
                    LJFF("case_cross_broadcast_opt", true);
                    appContext.sendBroadcast(intent);
                    LIZ.setPref("luckydog_cross_has_try_broadcast_path", true);
                    atomicBoolean.set(true);
                } else {
                    return;
                }
            } else {
                LuckyDogLogger.i("AppActivateHelper", "has try broadcast path, not send");
            }
        }
        if (LJI.get() > 0) {
            AtomicBoolean atomicBoolean2 = LIZJ;
            if (!atomicBoolean2.get()) {
                AppActivateManager.getInstance().handleClipboard();
                LIZ.setPref("luckydog_cross_has_try_clipboard_path", true);
                atomicBoolean2.set(true);
            } else {
                LuckyDogLogger.i("AppActivateHelper", "has try clipboard path, not read");
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LJ("doWhenFirstLaunch", thM1869exceptionOrNullimpl);
        }
    }

    public static void LIZIZ(Bundle bundle) {
        String str;
        String strValueOf = String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId());
        String string = bundle.getString("token");
        String string2 = bundle.getString("exporter_aid");
        if (string2 != null) {
            str = string2;
        } else {
            str = "";
        }
        LIZJ("receive_token", str, strValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(strValueOf);
        sb.append("] receiver tokenInfo from [");
        sb.append(string2);
        sb.append("], obj: ");
        sb.append(bundle);
        sb.append(", token: [");
        sb.append(string);
        sb.append("], ready to request re_ack install");
        LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(string)) {
            LJFF("case_cross_broadcast_opt", false);
            AppActivateManager.getInstance().LJII(string, false);
        }
    }

    public static void LIZLLL(String str) {
        long j;
        long j2;
        int iHashCode = str.hashCode();
        if (iHashCode != -1986360516) {
            if (iHashCode == 1122044135 && str.equals("case_cross_broadcast_opt")) {
                j = LJIILJJIL;
                if (j != 0) {
                    j2 = LJIILL;
                    if (j2 == 0) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else if (str.equals("case_cross_clipboard_opt")) {
            j = LJIIL;
            if (j != 0) {
                j2 = LJIILIIL;
                if (j2 == 0) {
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
        long j3 = j2 - j;
        if (j3 > 0) {
            try {
                LuckyDogLogger.i("AppActivateHelper", "report time elapse event, path: " + str + ", startTime: " + j + ", endTime: " + j2 + ", elapse: " + j3 + "ms");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("path_name", str);
                jSONObject.put("path_start", String.valueOf(j));
                jSONObject.put("path_end", String.valueOf(j2));
                jSONObject.put("path_elapse", String.valueOf(j3));
                LuckyDogAppLog.onAppLogEvent("luckydog_crossover_opt_time_elapse", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateHelper", "reportElapseData", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i("AppActivateHelper", th.getLocalizedMessage(), th);
            }
        }
    }

    public static void LJ(String str, Throwable th) {
        Object objCreateFailure;
        try {
            LuckyDogLogger.e("AppActivateHelper", O.C("methodName: ", str, ", message: ", th.getLocalizedMessage()), th);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method_name", str);
            jSONObject.put("local_message", th.getLocalizedMessage());
            jSONObject.put("message", th.getMessage());
            LuckyDogMonitor.onMonitorEvent("luckydog_cross_over_exception", jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ta.AppActivateHelper", "reportSlardarException", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public static void LJFF(String str, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tagOptPathMillstone onCall, path: ");
        sb.append(str);
        sb.append(", isStart: ");
        sb.append(z);
        sb.append(", time: ");
        sb.append(jElapsedRealtime);
        LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb));
        int iHashCode = str.hashCode();
        if (iHashCode != -1986360516) {
            if (iHashCode == 1122044135 && str.equals("case_cross_broadcast_opt")) {
                if (z) {
                    LJIILJJIL = jElapsedRealtime;
                    return;
                } else {
                    LJIILL = jElapsedRealtime;
                    LIZLLL("case_cross_broadcast_opt");
                    return;
                }
            }
            return;
        }
        if (!str.equals("case_cross_clipboard_opt")) {
            return;
        }
        if (z) {
            LJIIL = jElapsedRealtime;
        } else {
            LJIILIIL = jElapsedRealtime;
            LIZLLL("case_cross_clipboard_opt");
        }
    }

    public static void LIZJ(String str, String str2, String str3) {
        try {
            LuckyDogLogger.i("AppActivateHelper", O.C("report broadcast path stage, stage: ", str, ", exporterAid: ", str2, ", importerAid: ", str3));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stage", str);
            jSONObject.put("exporter_aid", str2);
            jSONObject.put("importer_aid", str3);
            LuckyDogAppLog.onAppLogEvent("luckydog_activation_broadcast", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateHelper", "reportBroadcastPath", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("AppActivateHelper", th.getLocalizedMessage(), th);
        }
    }
}
