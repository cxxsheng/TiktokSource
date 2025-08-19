package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383860Eub {
    public static Pair LIZ(C1023860cdp param, List recentAidList) {
        Set mutableSet;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(recentAidList, "recentAidList");
        int iMax = param.LJIIJ;
        Set<String> set = param.LJIIIZ;
        if (set != null) {
            mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
        } else {
            mutableSet = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarFeed Yellow Point: originCount=");
        sb.append(iMax);
        sb.append(", originIds=");
        sb.append(mutableSet);
        C986103ma.LIZ("FamiliarFeedApiUtils", StringBuilderCache.release(sb));
        if (mutableSet != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : mutableSet) {
                if (recentAidList.contains(obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                mutableSet.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
                iMax = Math.max(0, iMax - arrayList.size());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FamiliarFeed Yellow Point:newCount=");
                sb2.append(iMax);
                sb2.append(", newIds=");
                sb2.append(mutableSet);
                sb2.append(", duplicatedIds=");
                sb2.append(arrayList);
                C986103ma.LIZ("FamiliarFeedApiUtils", StringBuilderCache.release(sb2));
            }
        }
        return new Pair(mutableSet, Integer.valueOf(iMax));
    }
}
