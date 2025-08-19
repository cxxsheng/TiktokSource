package X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.orderdownload.order.multistrategy.TriggerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.SecureRandom;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11d0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19584311d0 implements ByteXGenericLifecycleObserver {
    public static final C19584311d0 a;
    public static boolean b;
    public static boolean c;
    public static InterfaceC19532411Nf d;
    public static final HandlerC639090OvI e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onForeground();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onBackground();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onBackground() {
        c = false;
        b = false;
        C11LO.LIZ("OrderTrigger", "LifecycleObserver:ON_STOP");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onForeground() {
        c = true;
        if (!b) {
            LIZ(null, TriggerType.ON_FOREGROUND.getType());
        }
        b = false;
        C11LO.LIZ("OrderTrigger", "LifecycleObserver ON_START");
    }

    static {
        C19584311d0 c19584311d0 = new C19584311d0();
        a = c19584311d0;
        b = true;
        c = true;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0OvI
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                int iHashCode;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                try {
                    C11LO.LIZ("OrderTrigger", "handleMessage " + msg + " what:" + msg.what);
                    String string = msg.getData().getString("key_with_game_id");
                    String string2 = msg.getData().getString("key_with_type");
                    StringBuilder sb = new StringBuilder("timerHandler,key:");
                    sb.append(string);
                    sb.append(", type:");
                    sb.append(string2);
                    sb.append(' ');
                    if (string == null) {
                        iHashCode = 0;
                    } else {
                        iHashCode = string.hashCode();
                    }
                    sb.append(Math.abs(iHashCode));
                    C11LO.LIZ("OrderTrigger", sb.toString());
                    if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                        if (msg.what != Math.abs(string.hashCode())) {
                            return;
                        }
                        C19584311d0.a.LIZ(string, string2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadInfoTrigger$timerHandler$1", "com_bytedance_android_gamecp_business_orderdownload_order_multistrategy_GameOrderDownloadInfoTrigger$timerHandler$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "GameOrderDownloadInfoTrigger_<clinit>_timerHandler");
        e = (HandlerC639090OvI) transmitHandler;
        if (C19533811Nt.LIZ() != 1) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(c19584311d0);
                return;
            }
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "GameOrderDownloadInfoTrigger_<clinit>");
            transmitHandler2.post(new Runnable() { // from class: X.11d1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(C19584311d0.a);
                }
            });
        }
    }

    public final void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current isForeground =");
        sb.append(c);
        sb.append(", type:");
        sb.append(str2);
        C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb));
        InterfaceC19532411Nf interfaceC19532411Nf = d;
        if (interfaceC19532411Nf != null) {
            interfaceC19532411Nf.LIZ(str, str2);
        }
    }

    public final void LIZLLL(String str, TriggerType type) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = 0;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(type.getType());
            sb.append('_');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopAlarmCheck ");
            sb2.append(strRelease);
            C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb2));
            try {
                Context contextLIZ = C11NV.LIZ();
                if (contextLIZ != null) {
                    Object systemService = contextLIZ.getSystemService("alarm");
                    if (systemService instanceof AlarmManager) {
                        alarmManager = (AlarmManager) systemService;
                    } else {
                        alarmManager = null;
                    }
                    if (Build.VERSION.SDK_INT >= 31 && alarmManager != null && !alarmManager.canScheduleExactAlarms()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("stopAlarmCheck,gameId:");
                        sb3.append(strRelease);
                        sb3.append(", hasPermission false");
                        C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("stopHandlerAlarm,key:");
                        sb4.append(str);
                        sb4.append(", type: ");
                        sb4.append(type);
                        C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb4));
                        if (str != null) {
                            iHashCode = str.hashCode();
                        }
                        QmiHandler.removeMessages2(e, Math.abs(iHashCode));
                        return;
                    }
                    int iHashCode2 = strRelease.hashCode();
                    Intent intent = new Intent(contextLIZ, (Class<?>) C19584211cz.class);
                    intent.putExtra("key_with_game_id", strRelease);
                    intent.putExtra("key_with_type", type.getType());
                    intent.setAction("com.bytedance.android.gamecp.OrderDownloadAlarmReceiver");
                    PendingIntent broadcast = PendingIntent.getBroadcast(contextLIZ, iHashCode2, intent, 201326592);
                    if (alarmManager != null) {
                        alarmManager.cancel(broadcast);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadInfoTrigger", "stoalach", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("stopAlarmCheck: ");
                sb5.append(Log.getStackTraceString(th));
                C11LO.LIZIZ("OrderTrigger", StringBuilderCache.release(sb5), null);
            }
        }
    }

    public static void LIZIZ(long j, String str, TriggerType triggerType) {
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAlarmByHandler, key:");
        sb.append(str);
        sb.append(" type: ");
        sb.append(triggerType);
        sb.append(" intervalTimeMills: ");
        sb.append(jCurrentTimeMillis);
        C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis <= 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + jCurrentTimeMillis;
        int iAbs = Math.abs(str.hashCode());
        HandlerC639090OvI handlerC639090OvI = e;
        Message messageObtainMessage = handlerC639090OvI.obtainMessage(iAbs);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.getData().putString("key_with_game_id", str);
        messageObtainMessage.getData().putString("key_with_type", triggerType.getType());
        handlerC639090OvI.sendMessageAtTime(messageObtainMessage, jUptimeMillis);
    }

    public final void LIZJ(long j, String str, TriggerType type) {
        boolean z;
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(type, "type");
        if (C19533811Nt.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C11LO.LIZ("OrderTrigger", "startCheck return");
            return;
        }
        long jNextInt = j + new SecureRandom().nextInt(C11LQ.LIZ().optInt("game_order_download_delay_time", 5) * 1000);
        if (jNextInt >= System.currentTimeMillis()) {
            int i = Build.VERSION.SDK_INT;
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(type.getType());
                sb.append('_');
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                Context contextLIZ = C11NV.LIZ();
                if (contextLIZ != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startCheckAlarm,gameId:");
                    sb2.append(strRelease);
                    sb2.append(",gameId hashCode:");
                    sb2.append(str.hashCode());
                    C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb2));
                    try {
                        Object systemService = contextLIZ.getSystemService("alarm");
                        if (systemService instanceof AlarmManager) {
                            alarmManager = (AlarmManager) systemService;
                        } else {
                            alarmManager = null;
                        }
                        if (i >= 31 && alarmManager != null && !alarmManager.canScheduleExactAlarms()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("startCheckAlarm,gameId:");
                            sb3.append(strRelease);
                            sb3.append(", hasPermission false return.");
                            C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb3));
                            LIZIZ(jNextInt, str, type);
                            return;
                        }
                        int iHashCode = strRelease.hashCode();
                        Intent intent = new Intent(contextLIZ, (Class<?>) C19584211cz.class);
                        intent.putExtra("key_with_game_id", str);
                        intent.putExtra("key_with_type", type.getType());
                        intent.setAction("com.bytedance.android.gamecp.OrderDownloadAlarmReceiver");
                        PendingIntent broadcast = PendingIntent.getBroadcast(contextLIZ, iHashCode, intent, 201326592);
                        if (alarmManager != null) {
                            alarmManager.setExact(1, jNextInt, broadcast);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.multistrategy.GameOrderDownloadInfoTrigger", "stch", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("startCheck: ");
                        sb4.append(Log.getStackTraceString(th));
                        C11LO.LIZIZ("OrderTrigger", StringBuilderCache.release(sb4), null);
                        return;
                    }
                }
                return;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("startCheckAlarm time set error, return. key:{");
        sb5.append(str);
        sb5.append('}');
        C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb5));
    }
}
