package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;

/* renamed from: X.1EmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class CallableC2295521EmR<T> implements Callable<C2295481EmN<T>> {
    public String a = "AsyncTask";

    public void LIZ() {
    }

    public void LIZJ() {
    }

    public void LIZLLL(Exception exc) {
        throw null;
    }

    public T LJFF() {
        throw null;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i;
        T t2 = null;
        try {
            SystemClock.uptimeMillis();
            LIZJ();
            T tLJFF = LJFF();
            LIZ();
            SystemClock.uptimeMillis();
            i = 0;
            e = null;
            t2 = tLJFF;
        } catch (Exception e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.tas.AsyncTask", "cal", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL(e);
            i = 1;
        }
        return new C2295481EmN(t2, i, e, this.a);
    }
}
