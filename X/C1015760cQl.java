package X;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015760cQl {
    public final String LIZ;
    public long LIZIZ;
    public final Map<String, String> LIZJ;
    public boolean LIZLLL;

    public final C1015700cQf LIZJ() {
        C1015700cQf c1015700cQf = new C1015700cQf();
        c1015700cQf.LIZJ = this.LIZ;
        long jElapsedRealtime = this.LIZIZ;
        if (jElapsedRealtime == Long.MAX_VALUE) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        c1015700cQf.LIZ = jElapsedRealtime;
        c1015700cQf.LIZLLL = this.LIZLLL;
        ((ConcurrentHashMap) c1015700cQf.LIZIZ).putAll(this.LIZJ);
        return c1015700cQf;
    }

    public C1015760cQl(String mName) {
        Intrinsics.checkNotNullParameter(mName, "mName");
        this.LIZ = mName;
        this.LIZIZ = Long.MAX_VALUE;
        this.LIZJ = new ConcurrentHashMap();
    }

    public final void LIZIZ(Map props) {
        Intrinsics.checkNotNullParameter(props, "props");
        for (Map.Entry entry : props.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                ((ConcurrentHashMap) this.LIZJ).put(entry.getKey(), value);
            }
        }
    }

    public final void LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            ((ConcurrentHashMap) this.LIZJ).put(key, str);
        }
    }
}
