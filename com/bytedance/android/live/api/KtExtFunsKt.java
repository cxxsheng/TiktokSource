package com.bytedance.android.live.api;

import X.C918490Zts;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtExtFunsKt {
    public static final boolean isValidUserId(String str) {
        return UserIdCompat.Companion.isValidUid(str);
    }

    public static final long parseLong(String str) {
        return C918490Zts.LJFF(str);
    }

    public static final List<String> transformToString(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        return arrayList;
    }
}
