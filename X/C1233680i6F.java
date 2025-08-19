package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.sfw.SFWManager;
import java.util.Set;

/* renamed from: X.0i6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233680i6F {
    public static boolean LIZ(String str, String str2) {
        Set<String> set;
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        C1235080i8V c1235080i8VLIZLLL = SFWManager.LIZLLL();
        if (c1235080i8VLIZLLL != null) {
            set = c1235080i8VLIZLLL.LIZ;
        } else {
            set = null;
        }
        if (set == null || set.isEmpty()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('#');
        sb.append(str2);
        return !set.contains(StringBuilderCache.release(sb));
    }
}
