package X;

import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.thread.ThreadWithHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.AbsMonitor;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284810jQi extends AbsMonitor {
    public final C1284870jQo LJFF;
    public int LJI;
    public volatile int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public C1284860jQn LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public int LJIILIIL;
    public long LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public C1285000jR1 LJIIZILJ;
    public volatile boolean LJIJ;
    public boolean LJIJI;
    public final ThreadWithHandler LJIJJ;
    public volatile boolean LJIJJLI;
    public final RunnableC1285570jRw LJIL;

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJI() {
        this.LIZLLL = false;
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJII(int i) {
    }

    public final JSONArray LJIIIIZZ() {
        return null;
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, ?> LIZIZ() {
        return new Pair<>(this.LIZ, LJIIIZ());
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0jR1] */
    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJ() {
        super.LJ();
        if (!this.LJIJ) {
            this.LJIJ = true;
            int i = this.LIZJ;
            if (i != 0 && i != 1) {
                if (i == 2 || i == 3) {
                    this.LJIIIIZZ = 300;
                    this.LJIIIZ = CameraPositionSearchWaitTime.DEFAULT;
                }
            } else {
                this.LJIIIIZZ = 100;
                this.LJIIIZ = 300;
            }
            this.LJIIJ = new C1284860jQn(this.LJIIIIZZ);
            this.LJIIZILJ = new AbstractC1285950jSY() { // from class: X.0jR1
                @Override // X.AbstractC1285950jSY
                public final boolean LIZJ() {
                    return C464340I2r.LIZ(128);
                }

                @Override // X.AbstractC1285950jSY
                public final void LIZ(Message message) {
                    this.LIZ = false;
                    C1284810jQi c1284810jQi = this.LIZLLL;
                    c1284810jQi.LJI++;
                    c1284810jQi.LJIIJ(AbstractC1285950jSY.LIZIZ, false);
                    C1284810jQi c1284810jQi2 = this.LIZLLL;
                    c1284810jQi2.LJIILL = c1284810jQi2.LJIILLIIL;
                    c1284810jQi2.LJIILLIIL = "no message running";
                    c1284810jQi2.LJIJJLI = false;
                }

                @Override // X.AbstractC1285950jSY
                public final void LIZIZ(String str) {
                    this.LIZLLL.LJIJJLI = true;
                    this.LIZLLL.LJIILLIIL = str;
                    this.LIZ = true;
                    this.LIZLLL.LJIIJ(AbstractC1285950jSY.LIZIZ, true);
                }
            };
            if (C464340I2r.LIZ(128)) {
                C1285850jSO.LJI(this.LJIIZILJ);
            }
            C1238700iEL.LIZIZ(C1238700iEL.LIZ());
        }
    }

    public final JSONObject LJIIIZ() throws JSONException {
        long jUptimeMillis = SystemClock.uptimeMillis();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = ((ArrayList) this.LJIIJ.LIZ()).iterator();
            int i = 0;
            while (it.hasNext()) {
                C1284820jQj c1284820jQj = (C1284820jQj) it.next();
                if (c1284820jQj != null) {
                    i++;
                    jSONArray.put(c1284820jQj.LIZIZ().put("id", i));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.LooperDispatchMonitor", "dumpHistoryMsg", "java/lang/Throwable", ProfileManager.VERSION);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("message", this.LJIILLIIL);
            jSONObject2.put("currentMessageCost", jUptimeMillis - this.LJIIL);
            jSONObject2.put("currentMessageCpu", C1284780jQf.LJIIIIZZ(this.LJIILIIL) - this.LJIILJJIL);
            jSONObject2.put("messageCount", this.LJI);
            jSONObject2.put("start", this.LJIIL);
            jSONObject2.put("end", jUptimeMillis);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.mon.collector.LooperDispatchMonitor", "dumpCurrentMsg", "java/lang/Throwable", ProfileManager.VERSION);
        }
        MessageQueue messageQueueLIZ = C1238700iEL.LIZ();
        JSONArray jSONArray2 = new JSONArray();
        if (messageQueueLIZ != null) {
            try {
                synchronized (messageQueueLIZ) {
                    Message messageLIZIZ = C1238700iEL.LIZIZ(messageQueueLIZ);
                    if (messageLIZIZ != null) {
                        int i2 = 0;
                        int i3 = 0;
                        while (messageLIZIZ != null && i3 < 100) {
                            i3++;
                            i2++;
                            JSONObject jSONObjectLJIIL = LJIIL(messageLIZIZ, jUptimeMillis);
                            try {
                                jSONObjectLJIIL.put("id", i2);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.mon.collector.LooperDispatchMonitor", "dumpPendingMsg", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            jSONArray2.put(jSONObjectLJIIL);
                            messageLIZIZ = C1238700iEL.LIZJ(messageLIZIZ);
                        }
                    }
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.mon.collector.LooperDispatchMonitor", "dumpPendingMsg", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            jSONObject.put("history_message", jSONArray);
            jSONObject.put("current_message", jSONObject2);
            jSONObject.put("pending_messages", jSONArray2);
            jSONObject.put("check_time_info", LJIIIIZZ());
            return jSONObject;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mon.collector.LooperDispatchMonitor", "dumpMessages", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0jRw] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0jQo] */
    public C1284810jQi(int i) {
        super(i, "block_looper_info");
        this.LJIIIIZZ = 100;
        this.LJIIIZ = CameraPositionSearchWaitTime.DEFAULT;
        this.LJIIJJI = -1L;
        this.LJIIL = -1L;
        this.LJIILIIL = -1;
        this.LJIILJJIL = -1L;
        this.LJIL = new Runnable() { // from class: X.0jRw
            public CallbackRunnable _d_p;
            public long a;
            public long b;
            public int c = -1;
            public int d;
            public int e;

            @Override // java.lang.Runnable
            public final void run() {
                SystemClock.uptimeMillis();
                this.f.getClass();
                throw null;
            }
        };
        C653002Zx c653002Zx = C653002Zx.b;
        c653002Zx.getClass();
        try {
            Handler handler = (Handler) C02TC.LIZLLL();
            Field fieldLIZ = C625102Pe.LIZ(Handler.class, "mCallback");
            c653002Zx.a = (Handler.Callback) fieldLIZ.get(handler);
            fieldLIZ.set(handler, c653002Zx);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.se.ServiceTrackMonitor", "st", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LJFF = new InterfaceC1286030jSg() { // from class: X.0jQo
            @Override // X.InterfaceC1286030jSg
            public final void LIZ(long[] jArr) {
                C1284860jQn c1284860jQn;
                C1284820jQj c1284820jQjLIZIZ;
                C1284810jQi c1284810jQi = this.LIZ;
                if (c1284810jQi.LJIJI && (c1284860jQn = c1284810jQi.LJIIJ) != null && (c1284820jQjLIZIZ = c1284860jQn.LIZIZ()) != null && c1284820jQjLIZIZ.LIZLLL == 8) {
                    C1285440jRj c1285440jRj = new C1285440jRj();
                    if (jArr != null) {
                        c1285440jRj.LIZ = jArr[1];
                        c1285440jRj.LIZIZ = jArr[5];
                        c1285440jRj.LIZJ = jArr[6];
                        c1285440jRj.LIZLLL = jArr[7];
                        c1285440jRj.LJ = jArr[8];
                    }
                    c1284820jQjLIZIZ.LJIILIIL = c1285440jRj;
                }
            }
        };
        this.LJIJJ = null;
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, ?> LIZJ(long j, long j2) {
        try {
            return new Pair<>(this.LIZ, LJIIIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.collector.LooperDispatchMonitor", "dumpInfosRange", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject LJIIL(Message message, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("when", message.getWhen() - j);
            if (message.getCallback() != null) {
                jSONObject.put("callback", String.valueOf(message.getCallback()));
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", String.valueOf(message.getTarget()));
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            Object obj = message.obj;
            if (obj != null) {
                jSONObject.put("obj", obj);
            }
            jSONObject.put("start", message.getWhen());
            jSONObject.put("end", -1);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.collector.LooperDispatchMonitor", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final void LJIIJ(final long j, final boolean z) {
        int i = this.LJII + 1;
        this.LJII = i;
        this.LJII = i & 65535;
        this.LJIJI = false;
        if (this.LJIIJJI < 0) {
            this.LJIIJJI = j;
        }
        if (this.LJIIL < 0) {
            this.LJIIL = j;
        }
        if (this.LJIILIIL < 0) {
            this.LJIILIIL = Process.myTid();
            this.LJIILJJIL = SystemClock.currentThreadTimeMillis();
        }
        C654402aB c654402aB = C653002Zx.c;
        C653002Zx.c = null;
        long j2 = j - this.LJIIJJI;
        long j3 = this.LJIIIZ;
        if (j2 > j3 || c654402aB != null) {
            long j4 = this.LJIIL;
            if (j - j4 <= j3 && c654402aB == null) {
                LJIIJJI(9, j, this.LJIILLIIL, true, null);
            } else if (z) {
                if (this.LJI == 0) {
                    LJIIJJI(1, j, "no message running", true, null);
                } else {
                    LJIIJJI(9, j4, this.LJIILL, true, null);
                    LJIIJJI(1, j, "no message running", false, null);
                }
            } else if (this.LJI == 0) {
                LJIIJJI(8, j, this.LJIILLIIL, true, c654402aB);
            } else {
                LJIIJJI(9, j4, this.LJIILL, false, null);
                LJIIJJI(8, j, this.LJIILLIIL, true, c654402aB);
            }
        }
        this.LJIIL = j;
        final String str = this.LJIILLIIL;
        if (this.LIZLLL) {
            final long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            PerfMonitorManager.getInstance().mThreadWithHandler.post(new Runnable(this, z, j, jCurrentThreadTimeMillis, str) { // from class: X.0jRc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PerfMonitorManager.getInstance().getLogInstance();
                }
            });
        }
    }

    public final void LJIIJJI(int i, long j, String str, boolean z, C654402aB c654402aB) {
        int i2;
        this.LJIJI = true;
        C1284860jQn c1284860jQn = this.LJIIJ;
        C1284820jQj c1284820jQj = c1284860jQn.LIZJ;
        if (c1284820jQj != null) {
            c1284820jQj.LIZLLL = i;
            c1284860jQn.LIZJ = null;
        } else {
            c1284820jQj = new C1284820jQj();
            c1284820jQj.LIZLLL = i;
        }
        c1284820jQj.LJFF = j - this.LJIIJJI;
        if (z) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            c1284820jQj.LJI = jCurrentThreadTimeMillis - this.LJIILJJIL;
            this.LJIILJJIL = jCurrentThreadTimeMillis;
        } else {
            c1284820jQj.LJI = -1L;
        }
        c1284820jQj.LJ = this.LJI;
        c1284820jQj.LJIIIIZZ = str;
        c1284820jQj.LIZ = this.LJIIJJI;
        c1284820jQj.LIZIZ = j;
        c1284820jQj.LIZJ = this.LJIIL;
        if (c654402aB != null) {
            c1284820jQj.LJII = c654402aB;
        }
        C1284860jQn c1284860jQn2 = this.LJIIJ;
        int size = ((ArrayList) c1284860jQn2.LIZLLL).size();
        int i3 = c1284860jQn2.LIZ;
        if (size < i3) {
            ((ArrayList) c1284860jQn2.LIZLLL).add(c1284820jQj);
            c1284860jQn2.LIZIZ = ((ArrayList) c1284860jQn2.LIZLLL).size();
        } else {
            int i4 = c1284860jQn2.LIZIZ % i3;
            c1284860jQn2.LIZIZ = i4;
            C1284820jQj c1284820jQj2 = (C1284820jQj) ((ArrayList) c1284860jQn2.LIZLLL).set(i4, c1284820jQj);
            c1284820jQj2.LIZLLL = -1;
            c1284820jQj2.LJ = -1;
            c1284820jQj2.LJFF = -1L;
            c1284820jQj2.LJIIIIZZ = null;
            c1284820jQj2.LJIIIZ = null;
            c1284820jQj2.LJIIJ = null;
            c1284820jQj2.LJIIJJI = null;
            c1284820jQj2.LJIIL = null;
            c1284820jQj2.LJIILIIL = null;
            c1284820jQj2.LJII = null;
            c1284860jQn2.LIZJ = c1284820jQj2;
            c1284860jQn2.LIZIZ++;
        }
        if (C1285410jRg.LIZIZ && (c1284820jQj.LIZIZ - c1284820jQj.LIZJ > 17 || c1284820jQj.LJFF > 400 || (i2 = c1284820jQj.LJ) > 300 || i2 < 20 || c1284820jQj.LIZLLL == 1 || c1284820jQj.LJI < 20)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg:");
            sb.append(C1276860jDt.LIZ(c1284820jQj.LJIIIIZZ));
            sb.append(",cpuDuration:");
            sb.append(c1284820jQj.LJI);
            sb.append(",duration:");
            sb.append(c1284820jQj.LJFF);
            sb.append(",type:");
            sb.append(c1284820jQj.LIZLLL);
            sb.append(",messageCount:");
            sb.append(c1284820jQj.LJ);
            sb.append(",lastDuration:");
            sb.append(c1284820jQj.LIZIZ - c1284820jQj.LIZJ);
            sb.append(",start:");
            sb.append(c1284820jQj.LIZ);
            sb.append(",end:");
            sb.append(c1284820jQj.LIZIZ);
            final String strRelease = StringBuilderCache.release(sb);
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1285410jRg.LIZ("block_looper_info", strRelease);
                }
            });
        }
        this.LJI = 0;
        this.LJIIJJI = j;
    }
}
