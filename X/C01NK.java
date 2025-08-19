package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.01NK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NK {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public static final String LIZ(int i) {
        if (i <= 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }
}
