package X;

import android.app.Application;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443770HLo implements Handler.Callback {
    public static volatile C443770HLo a;

    public static C443770HLo LIZ() {
        if (a == null) {
            synchronized (C443770HLo.class) {
                if (a == null) {
                    a = new C443770HLo();
                }
            }
        }
        return a;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean z;
        try {
            StackCarrier.replay(message);
            if (message.what == 4171758) {
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HLn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        JSONObject jSONObject;
                        JSONObject jSONObject2;
                        C0HZA.LIZIZ("PushMultiProcessMonitor", "reportEvent now");
                        C443740HLl c443740HLlLIZJ = C443740HLl.LIZJ(C0HAY.LIZ);
                        List<C443790HLq> listLIZIZ = c443740HLlLIZJ.LIZIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("events len is :");
                        sb.append(((ArrayList) listLIZIZ).size());
                        C0HZA.LIZIZ("PushMultiProcessMonitor", StringBuilderCache.release(sb));
                        while (!listLIZIZ.isEmpty()) {
                            for (C443790HLq c443790HLq : listLIZIZ) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("report:");
                                sb2.append(c443790HLq.b);
                                C0HZA.LIZIZ("PushMultiProcessMonitor", StringBuilderCache.release(sb2));
                                String str = c443790HLq.b;
                                JSONObject jSONObject3 = null;
                                try {
                                    jSONObject = new JSONObject(c443790HLq.c);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.pus.mon.multiprocess.MonitorEvent", "getCategory", "java/lang/Throwable", ProfileManager.VERSION);
                                    jSONObject = null;
                                }
                                try {
                                    jSONObject2 = new JSONObject(c443790HLq.d);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.pus.mon.multiprocess.MonitorEvent", "getMetric", "java/lang/Throwable", ProfileManager.VERSION);
                                    jSONObject2 = null;
                                }
                                try {
                                    jSONObject3 = new JSONObject(c443790HLq.e);
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.pus.mon.multiprocess.MonitorEvent", "gex", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                C0HIE.LIZJ(str, jSONObject, jSONObject2, jSONObject3);
                                long j = c443790HLq.a;
                                synchronized (c443740HLlLIZJ) {
                                    boolean z2 = false;
                                    try {
                                        SQLiteDatabase sQLiteDatabaseLJ = c443740HLlLIZJ.LJ();
                                        if (sQLiteDatabaseLJ != null && sQLiteDatabaseLJ.isOpen()) {
                                            if (sQLiteDatabaseLJ.delete("event", "_id = ?", new String[]{String.valueOf(j)}) > 0) {
                                                z2 = true;
                                            }
                                            c443740HLlLIZJ.LIZ();
                                            if (!z2) {
                                            }
                                        } else {
                                            C0HZA.LJIIIZ("MultiProcessMonitorDBHelper", "[deleteEvent] db not establish and open");
                                            c443740HLlLIZJ.LIZ();
                                        }
                                    } catch (Throwable th4) {
                                        try {
                                            CatcherTrace.reportThrowable(th4, "c.b.pus.mon.multiprocess.MultiProcessMonitorDBHelper", "deleteEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                            C0HZA.LJFF("MultiProcessMonitorDBHelper", "[deleteEvent] error when delete monitor event ", th4);
                                        } finally {
                                        }
                                    }
                                }
                                C0HZA.LJIIIZ("PushMultiProcessMonitor", "error when delete monitor event,break now");
                            }
                            listLIZIZ = c443740HLlLIZJ.LIZIZ();
                        }
                        C440770HAa.LIZJ().a.sendEmptyMessageDelayed(4171758, 60000L);
                    }
                });
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            StackCarrier.restore();
        }
    }

    public static void LIZIZ(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        final Application application = C0HAY.LIZ;
        if (ToolUtils.LJJIFFI(application)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on main process monitor event,report now:");
            sb.append(str);
            C0HZA.LIZIZ("PushMultiProcessMonitor", StringBuilderCache.release(sb));
            C0HIE.LIZJ(str, jSONObject, jSONObject2, jSONObject3);
            return;
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HLp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C443790HLq c443790HLq = new C443790HLq(str, jSONObject, jSONObject2, jSONObject3);
                    C0HZA.LIZIZ("PushMultiProcessMonitor", String.format("on child process monitor event,insert to db:%s", c443790HLq));
                    C443740HLl c443740HLlLIZJ = C443740HLl.LIZJ(application);
                    if (c443740HLlLIZJ != null) {
                        long jLIZLLL = c443740HLlLIZJ.LIZLLL(c443790HLq);
                        if (jLIZLLL < 0) {
                            C0HZA.LJIIIZ("PushMultiProcessMonitor", String.format("failed to insert event to monitor db, insert result:%s", Long.valueOf(jLIZLLL)));
                        } else {
                            C0HZA.LIZIZ("PushMultiProcessMonitor", String.format("success to insert event to monitor db, insert result:%s", Long.valueOf(jLIZLLL)));
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.mon.multiprocess.PushMultiProcessMonitor$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }
}
