package X;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015770cQm {
    public final String LIZ;
    public long LIZIZ;
    public final Map<String, String> LIZJ;
    public boolean LIZLLL;

    public final C1015750cQk LIZIZ() {
        C1015750cQk c1015750cQk = new C1015750cQk();
        c1015750cQk.LIZJ = this.LIZ;
        long jElapsedRealtime = this.LIZIZ;
        if (jElapsedRealtime == Long.MAX_VALUE) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        c1015750cQk.LIZ = jElapsedRealtime;
        c1015750cQk.LIZLLL = this.LIZLLL;
        ((ConcurrentHashMap) c1015750cQk.LIZIZ).putAll(this.LIZJ);
        return c1015750cQk;
    }

    public C1015770cQm(String mName) {
        Intrinsics.checkNotNullParameter(mName, "mName");
        this.LIZ = mName;
        this.LIZIZ = Long.MAX_VALUE;
        this.LIZJ = new ConcurrentHashMap();
    }

    public final void LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            ((ConcurrentHashMap) this.LIZJ).put(key, str);
        }
    }
}
