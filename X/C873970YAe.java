package X;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873970YAe {
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public String LIZIZ;
    public Integer LIZJ;

    public final void LIZ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (this.LIZ.containsKey(label)) {
            return;
        }
        this.LIZ.put(label, Long.valueOf(SystemClock.uptimeMillis()));
    }

    public final Long LIZIZ(String startLabel, String endLabel) {
        Intrinsics.checkNotNullParameter(startLabel, "startLabel");
        Intrinsics.checkNotNullParameter(endLabel, "endLabel");
        Long l = (Long) ((LinkedHashMap) this.LIZ).get(startLabel);
        if (l != null) {
            long jLongValue = l.longValue();
            Long l2 = (Long) ((LinkedHashMap) this.LIZ).get(endLabel);
            if (l2 != null) {
                long jLongValue2 = l2.longValue() - jLongValue;
                if (jLongValue2 >= 0) {
                    return Long.valueOf(jLongValue2);
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
