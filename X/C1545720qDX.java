package X;

import com.bytedance.ies.android.base.runtime.depend.IALogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0qDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545720qDX {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static void LIZ(String str) {
        long jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" time consumed:");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((LinkedHashMap) LIZ).get(str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append(jCurrentTimeMillis - jLongValue);
        String strRelease = StringBuilderCache.release(sb);
        IALogDepend iALogDepend = C1544500qBZ.LJIIJJI;
        if (iALogDepend != null) {
            iALogDepend.d("Monitor", strRelease);
        }
    }
}
