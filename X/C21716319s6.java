package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19s6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21716319s6 {
    public static C21716319s6 LJIIJJI;
    public final HashMap<String, C21716219s5> LJ;
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();
    public final ArrayList<InterfaceC469780INp> LIZIZ = new ArrayList<>();
    public Context LIZJ = null;
    public C21717219sF LIZLLL = null;
    public boolean LJFF = true;
    public long LJI = 0;
    public int LJII = 600;
    public long LJIIIIZZ = 0;
    public PthreadTimer LJIIIZ = null;
    public C21716619s9 LJIIJ = null;

    public static synchronized C21716319s6 LJ() {
        if (LJIIJJI == null) {
            LJIIJJI = new C21716319s6();
        }
        return LJIIJJI;
    }

    public C21716319s6() {
        HashMap<String, C21716219s5> map = new HashMap<>();
        this.LJ = map;
        map.put("vod", new C21716219s5("vod", 3));
        map.put("mdl", new C21716219s5("mdl", 3));
        map.put("upload", new C21716219s5("upload", 3));
        map.put("common", new C21716219s5("common", 2));
    }

    public final void LIZ(String str) {
        C21716219s5 c21716219s5 = this.LJ.get(str);
        if (c21716219s5.LJI(this.LIZJ.getApplicationContext())) {
            if (this.LJFF) {
                LIZIZ(str);
            } else {
                c21716219s5.LJFF();
            }
        }
    }

    public final void LIZIZ(String str) {
        this.LIZ.readLock().lock();
        Iterator<InterfaceC469780INp> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str);
        }
        this.LIZ.readLock().unlock();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.19s9] */
    public final synchronized void LIZJ(long j) {
        long j2 = j;
        synchronized (this) {
            C21716619s9 c21716619s9 = this.LJIIJ;
            if (c21716619s9 != null) {
                c21716619s9.cancel();
            }
            this.LJIIJ = new TransmitTimerTask() { // from class: X.19s9
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        C21717219sF c21717219sF = this.b.LIZLLL;
                        if (c21717219sF != null) {
                            c21717219sF.LIZLLL = 0;
                            c21717219sF.LIZIZ("all", null);
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
            PthreadTimer pthreadTimer = this.LJIIIZ;
            if (pthreadTimer != null) {
                pthreadTimer.purge();
            } else {
                this.LJIIIZ = new PthreadTimer("SettingsManager", true);
            }
            if (j2 * 1000 < 1000) {
                j2 = 86400;
            }
            try {
                long j3 = j2 * 1000;
                this.LJIIIZ.schedule(this.LJIIJ, j3, j3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.vodsetting.SettingsManager", "_scheduleEvent", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reset schedule fail. ");
                sb.append(th.toString());
                StringBuilderCache.release(sb);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LIZLLL(String str, String str2, JSONObject jSONObject) {
        boolean z;
        SharedPreferences sharedPreferences;
        if (jSONObject != null) {
            C21716219s5 c21716219s5 = this.LJ.get(str);
            JSONObject jSONObjectLIZIZ = c21716219s5.LIZIZ();
            if (jSONObjectLIZIZ == null || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                if (str2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                c21716219s5.LJI(c21716219s5.LIZJ);
                c21716219s5.LIZ.writeLock().lock();
                try {
                    try {
                        if (c21716219s5.LIZIZ != null && z) {
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                c21716219s5.LIZIZ.putOpt(next, jSONObject.opt(next));
                                Objects.toString(jSONObject.opt(next));
                            }
                        } else {
                            c21716219s5.LIZIZ = jSONObject;
                        }
                        if ((c21716219s5.LJ & 2) > 0 && (sharedPreferences = c21716219s5.LJFF) != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c21716219s5.LJI);
                            sb.append("_whole");
                            editorEdit.putString(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c21716219s5.LIZIZ));
                            editorEdit.apply();
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.vodsetting.Storage", "sto1job", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        e.toString();
                    }
                    c21716219s5.LIZ.writeLock().unlock();
                    LIZIZ(str);
                } catch (Throwable th) {
                    c21716219s5.LIZ.writeLock().unlock();
                    throw th;
                }
            }
        }
    }
}
