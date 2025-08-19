package X;

import com.bytedance.android.ec.sdk.helper.SearchVideoMemorySharer;
import com.bytedance.android.ec.sdk.helper.SearchVideoMemorySharer$store$1;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338280D7v {
    public final String LIZ(String str) {
        String strLIZ;
        SearchVideoMemorySharer.INSTANCE.getClass();
        if (str != null) {
            SearchVideoMemorySharer$store$1 searchVideoMemorySharer$store$1 = SearchVideoMemorySharer.LIZ;
            if (searchVideoMemorySharer$store$1.containsKey((Object) str) && (strLIZ = SearchVideoMemorySharer.LIZ(str)) != null) {
                searchVideoMemorySharer$store$1.remove((Object) str);
                return strLIZ;
            }
            Iterator<String> it = searchVideoMemorySharer$store$1.keySet().iterator();
            while (it.hasNext()) {
                Intrinsics.checkNotNullExpressionValue(it.next(), "next(...)");
                String strLIZ2 = SearchVideoMemorySharer.LIZ(str);
                if (strLIZ2 != null) {
                    return strLIZ2;
                }
            }
            return null;
        }
        return null;
    }
}
