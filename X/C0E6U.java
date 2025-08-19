package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0E6U, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6U {
    public final Map<String, List<C0E6Q>> LIZ = new LinkedHashMap();
    public final String LIZIZ = "lock";

    public final void LIZ(String str) {
        synchronized (this.LIZIZ) {
            this.LIZ.remove(str);
        }
    }
}
