package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1996407l9 {
    @JvmStatic
    public static String LIZ(List list) {
        String strRelease = "";
        if (list != null) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (i == 0) {
                    strRelease = str;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(',');
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                }
                i++;
            }
        }
        return strRelease;
    }
}
