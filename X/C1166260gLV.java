package X;

import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166260gLV {
    public static C1166290gLY LIZ;

    public static String LIZ() {
        String strLIZ;
        C1166290gLY c1166290gLY = LIZ;
        if (c1166290gLY == null || (strLIZ = c1166290gLY.LIZ()) == null) {
            return "0";
        }
        return strLIZ;
    }

    public static void LIZIZ(SearchEnterParam enterParam, boolean z) {
        ArrayList arrayList;
        int i;
        List<Object> listLJJI;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        List mutableList = null;
        if (iCommodityBusinessServiceLIZ != null && (listLJJI = iCommodityBusinessServiceLIZ.LJJI(enterParam)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLJJI) {
                if (obj instanceof SearchHistory) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.SearchHistory");
                SearchHistory searchHistory = (SearchHistory) next;
                arrayList.add(new C1166310gLa(searchHistory.LIZLLL(), String.valueOf(searchHistory.LJIIJ())));
            }
        } else {
            arrayList = null;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        if (arrayList != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        LIZ = new C1166290gLY(strValueOf, i, false, mutableList);
    }
}
