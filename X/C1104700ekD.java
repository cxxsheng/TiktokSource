package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0ekD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104700ekD {
    public static boolean LIZLLL;
    public final String LIZ;
    public final int LIZIZ;
    public final Map<String, Object> LIZJ;

    public final String toString() {
        if (LIZLLL) {
            StringBuilder sb = new StringBuilder("event: ");
            sb.append(this.LIZ);
            sb.append(" send channels: ");
            sb.append(this.LIZIZ);
            sb.append(" info: ");
            Map<String, Object> map = this.LIZJ;
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    sb.append("[key:");
                    sb.append((Object) entry.getKey());
                    sb.append(" value: ");
                    sb.append(entry.getValue());
                    sb.append("]");
                }
            }
            return sb.toString();
        }
        Map<String, Object> map2 = this.LIZJ;
        String strRelease = "";
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("[key:");
                sb2.append((Object) entry2.getKey());
                sb2.append(" value: ");
                sb2.append(entry2.getValue());
                sb2.append("]");
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("event: ");
        sb3.append(this.LIZ);
        sb3.append(" send channels: ");
        sb3.append(this.LIZIZ);
        sb3.append(" info: ");
        sb3.append(strRelease);
        return StringBuilderCache.release(sb3);
    }

    public C1104700ekD(String str, Map<String, Object> map, int i) {
        this.LIZ = str;
        this.LIZJ = map;
        this.LIZIZ = i;
    }
}
