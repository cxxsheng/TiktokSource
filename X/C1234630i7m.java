package X;

import Y.ARunnableS160S0200000_27;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.HashMap;

/* renamed from: X.0i7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234630i7m {
    public static long LIZIZ;
    public final HashMap<Class, int[]> LIZ = new HashMap<>();

    public C1234630i7m() {
        LIZIZ = SystemClock.uptimeMillis();
    }

    public final void LIZ(int i, Object obj) {
        if (i != 0 && i != 1) {
            return;
        }
        int iLIZ = C1276180jCn.LIZ(obj);
        Class<?> cls = obj.getClass();
        int[] iArr = this.LIZ.get(cls);
        if (iArr == null) {
            iArr = new int[]{0, 0, iLIZ};
            this.LIZ.put(cls, iArr);
        }
        iArr[i] = iArr[i] + 1;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - LIZIZ > 180000) {
            LIZIZ = jUptimeMillis;
            HashMap map = new HashMap(this.LIZ);
            this.LIZ.clear();
            ThreadPoolHelper.getIOExecutor().execute(new ARunnableS160S0200000_27(this, map, 31));
        }
    }
}
