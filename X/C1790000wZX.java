package X;

import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790000wZX {
    public static boolean LIZ(C1789860wZJ pzJournalWithTags, List scopes) {
        Intrinsics.checkNotNullParameter(pzJournalWithTags, "pzJournalWithTags");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        C1790010wZY c1790010wZY = pzJournalWithTags.LIZ;
        Set<C1789140wY9> set = pzJournalWithTags.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1789140wY9) it.next()).LIZJ);
        }
        Set<C1789090wY4> set2 = pzJournalWithTags.LIZIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C1789090wY4) it2.next()).LIZJ);
        }
        if (!(scopes instanceof Collection) || !scopes.isEmpty()) {
            Iterator it3 = scopes.iterator();
            while (it3.hasNext()) {
                C1790020wZZ c1790020wZZ = (C1790020wZZ) it3.next();
                if (!StringExtKt.isNotNullOrEmpty(c1790020wZZ.LIZJ()) || Intrinsics.areEqual(c1790010wZY.LJ, c1790020wZZ.LIZJ())) {
                    if (!StringExtKt.isNotNullOrEmpty(c1790020wZZ.LIZIZ()) || Intrinsics.areEqual(c1790010wZY.LIZJ, c1790020wZZ.LIZIZ())) {
                        List<String> listLJ = c1790020wZZ.LJ();
                        if (listLJ != null && !listLJ.isEmpty()) {
                            List<String> listLJ2 = c1790020wZZ.LJ();
                            if (listLJ2 == null) {
                                listLJ2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            if (!arrayList.containsAll(listLJ2)) {
                                continue;
                            }
                        }
                        List<String> listLIZLLL = c1790020wZZ.LIZLLL();
                        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
                            List<String> listLIZLLL2 = c1790020wZZ.LIZLLL();
                            if (listLIZLLL2 == null) {
                                listLIZLLL2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            if (!arrayList2.containsAll(listLIZLLL2)) {
                                continue;
                            }
                        }
                        if (!StringExtKt.isNotNullOrEmpty(c1790020wZZ.LIZ()) || Intrinsics.areEqual(c1790010wZY.LIZIZ, c1790020wZZ.LIZ())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
