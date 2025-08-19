package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.029L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029L {
    public static final Map<String, C029J> LIZ = new HashMap();

    public static C029J LIZ(int i, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = (HashMap) LIZ;
        if (!map.containsKey(strRelease)) {
            if (i != 1) {
                map.put(strRelease, new C029J(str, str2, false));
            } else {
                map.put(strRelease, new C029J(str, str2, true));
            }
        }
        return (C029J) map.get(strRelease);
    }
}
