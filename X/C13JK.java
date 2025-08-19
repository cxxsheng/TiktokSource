package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JK {
    public final C13JP LIZ;

    static {
        new Object() { // from class: X.13Jb
        };
    }

    public C13JK(String str) {
        this.LIZ = new C13JP(str == null ? "" : str);
    }

    public final C13JU LIZ(List<? extends Object> variables) {
        Intrinsics.checkNotNullParameter(variables, "variables");
        String strLIZ = this.LIZ.LIZ;
        int i = 0;
        for (Object obj : variables) {
            Pattern pattern = C13JP.LIZJ;
            strLIZ = C13JW.LIZ(obj, strLIZ, String.valueOf(i));
            i++;
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        return new C13JU(strLIZ);
    }

    public final C13JU LIZIZ(Map<String, ? extends Object> variables) {
        Intrinsics.checkNotNullParameter(variables, "variables");
        C13JP c13jp = this.LIZ;
        Iterator it = ((HashSet) c13jp.LIZIZ).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!variables.containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Value for the variable ");
                sb.append(str);
                sb.append(" is missing");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        String strLIZ = c13jp.LIZ;
        for (Map.Entry<String, ? extends Object> entry : variables.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Pattern pattern = C13JP.LIZJ;
            strLIZ = C13JW.LIZ(value, strLIZ, key);
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        return new C13JU(strLIZ);
    }
}
