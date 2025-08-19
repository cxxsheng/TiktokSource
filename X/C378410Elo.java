package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Elo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378410Elo {
    public static final void LIZIZ(List<? extends User> list) {
        List<String> notSeenItemIdListV2;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                User user = (User) obj;
                String uid = user.getUid();
                if (uid != null && uid.length() != 0 && (notSeenItemIdListV2 = user.getNotSeenItemIdListV2()) != null && !notSeenItemIdListV2.isEmpty()) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                User user2 = (User) it.next();
                String uid2 = user2.getUid();
                Intrinsics.checkNotNull(uid2);
                String uid3 = user2.getUid();
                Intrinsics.checkNotNull(uid3);
                Set<C19470910zo<String>> setLIZ = LIZ(uid3, user2.getNotSeenItemIdListV2());
                C140R.b.a.LJ(user2.getUid());
                linkedHashMap.put(uid2, setLIZ);
            }
            C140R c140r = C140R.b;
            c140r.getClass();
            c140r.a.LIZLLL(linkedHashMap);
        }
    }

    public static final void LIZJ(Map<String, ? extends List<String>> data) {
        List<String> value;
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, ? extends List<String>> entry : data.entrySet()) {
            if (entry.getKey().length() > 0 && (value = entry.getValue()) != null && !value.isEmpty()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            linkedHashMap.put(entry2.getKey(), LIZ((String) entry2.getKey(), (List) entry2.getValue()));
            C140R.b.a.LJ((String) entry2.getKey());
        }
        if (!linkedHashMap.isEmpty()) {
            C140R c140r = C140R.b;
            c140r.getClass();
            c140r.a.LIZLLL(linkedHashMap);
        }
    }

    public static final Set<C19470910zo<String>> LIZ(String str, List<String> list) {
        boolean z;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                C19470910zo c19470910zoLJIIIZ = C140R.b.a.LJIIIZ(obj, str);
                if (c19470910zoLJIIIZ != null) {
                    z = c19470910zoLJIIIZ.LIZJ;
                } else {
                    z = true;
                }
                arrayList.add(new C19470910zo(obj, str, z, 8));
            }
            Set<C19470910zo<String>> set = CollectionsKt___CollectionsKt.toSet(arrayList);
            if (set != null) {
                return set;
            }
        }
        return SetsKt__SetsKt.emptySet();
    }
}
