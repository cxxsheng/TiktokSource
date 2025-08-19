package X;

import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.vision.model.data.CardItemList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197810hAO {
    public static final SearchAggregateCommodity LIZ(C1197550h9y c1197550h9y) {
        List<SearchAggregateCommodity> cardItems;
        Intrinsics.checkNotNullParameter(c1197550h9y, "<this>");
        CardItemList cardItemListLJIJI = c1197550h9y.LJIJI();
        Object obj = null;
        if (cardItemListLJIJI == null || (cardItems = cardItemListLJIJI.getCardItems()) == null) {
            return null;
        }
        Iterator<T> it = cardItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Integer resultType = ((SearchAggregateCommodity) next).getResultType();
            if (resultType != null && resultType.intValue() == 22) {
                obj = next;
                break;
            }
        }
        return (SearchAggregateCommodity) obj;
    }
}
