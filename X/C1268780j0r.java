package X;

import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0j0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268780j0r {
    public volatile C1268790j0s LIZ;
    public volatile InterfaceC1267070iy6 LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public JSONArray LJI;

    public C1268780j0r() {
        new Runnable() { // from class: X.0ixy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strLJJIFFI = NativeBridge.LJJIFFI();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("time", jCurrentTimeMillis);
                    jSONObject.put("trace", strLJJIFFI);
                    this.a.LJI.put(jSONObject);
                    if (this.a.LJI.length() >= 5) {
                        this.a.LJI.remove(0);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.loo5.LooperMessageManager$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        };
    }

    public final synchronized void LIZ(Message message) {
        boolean z;
        if (this.LIZIZ == null) {
            return;
        }
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.LIZJ;
        if (j != 0) {
            InterfaceC1267070iy6 interfaceC1267070iy6LIZ = this.LIZIZ.LIZ(message, jCurrentTimeMillis - j, jCurrentThreadTimeMillis - this.LIZLLL, this.LJ);
            if (interfaceC1267070iy6LIZ == null) {
                interfaceC1267070iy6LIZ = this.LIZ;
            }
            this.LIZIZ = interfaceC1267070iy6LIZ;
        }
        if (message != null) {
            z = true;
        } else {
            z = false;
        }
        this.LJFF = z;
        this.LIZJ = jCurrentTimeMillis;
        this.LIZLLL = jCurrentThreadTimeMillis;
        this.LJ = jUptimeMillis;
    }
}
