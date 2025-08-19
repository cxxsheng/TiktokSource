package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02HC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HC {
    public static final HashSet<String> LIZ = new HashSet<>();

    public static void LIZIZ(List list) {
        if (list == null) {
            return;
        }
        for (Object obj : list) {
            HashSet<String> hashSet = LIZ;
            if (hashSet.contains(obj)) {
                hashSet.remove(obj);
            }
        }
    }

    public static void LIZ(List filteredList) {
        Intrinsics.checkNotNullParameter(filteredList, "filteredList");
        if (filteredList.isEmpty()) {
            return;
        }
        for (int size = filteredList.size() - 1; -1 < size; size--) {
            HashSet<String> hashSet = LIZ;
            if (CollectionsKt___CollectionsKt.contains(hashSet, ((Aweme) filteredList.get(size)).getAid())) {
                filteredList.remove(size);
            } else {
                String aid = ((Aweme) filteredList.get(size)).getAid();
                if (aid == null) {
                    aid = "";
                }
                hashSet.add(aid);
            }
        }
    }
}
