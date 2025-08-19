package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0bAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967340bAf {
    public static boolean LIZ(String id, List filter) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (Intrinsics.areEqual(filter, C967350bAg.LIZJ)) {
            return true;
        }
        Iterator it = filter.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(iIntValue);
            if (StringsKt__StringsJVMKt.endsWith$default(id, StringBuilderCache.release(sb), false, 2, null)) {
                return true;
            }
        }
        return false;
    }
}
