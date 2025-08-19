package X;

import com.ss.android.videoshop.log.tracer.PathID;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* renamed from: X.1G3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330251G3g {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ = System.currentTimeMillis();
    public final int LIZLLL;
    public Map<String, String> LJ;

    public final void LIZ(String str, String str2) {
        if (this.LJ == null) {
            this.LJ = new HashMap();
        }
        ((HashMap) this.LJ).put(str, str2);
    }

    public C2330251G3g(String str, String str2, int i) {
        this.LIZIZ = str;
        this.LIZ = str2;
        this.LIZLLL = i;
    }

    public static C2330251G3g LIZIZ(String str, PathID pathID, int i) {
        if (i >= 6 && ((HashSet) C11GP.LIZ).contains(pathID)) {
            return new C2330251G3g(str, pathID.name(), i);
        }
        return null;
    }
}
