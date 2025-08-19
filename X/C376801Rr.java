package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.01Rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C376801Rr {
    public static final String LIZ(Set<String> set) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('\"');
            sb.append(str);
            sb.append('\"');
            arrayList.add(StringBuilderCache.release(sb));
        }
        return arrayList.toString();
    }
}
