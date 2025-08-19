package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.01NS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NS {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(List list) {
        boolean z;
        String strRelease;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String strRelease2 = "";
        if (z) {
            return "";
        }
        for (Object obj : list) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease2);
            if (strRelease2.length() == 0) {
                strRelease = obj.toString();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(',');
                sb2.append(obj);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            strRelease2 = StringBuilderCache.release(sb);
        }
        return strRelease2;
    }
}
