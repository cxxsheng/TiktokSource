package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1555405wD {
    public long LIZ;
    public long LIZIZ;
    public final Map<String, Long> LIZJ = new LinkedHashMap();
    public final Map<String, Long> LIZLLL = new LinkedHashMap();

    public final void LIZ(String process) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(process, "process");
        Map<String, Long> map = this.LIZLLL;
        Long l = (Long) ((LinkedHashMap) this.LIZJ).get(process);
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = -1;
        }
        map.put(process, Long.valueOf(jCurrentTimeMillis));
    }
}
