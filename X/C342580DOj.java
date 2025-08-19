package X;

import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowListItem;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342580DOj {
    public final Deque<String> LIZ = new LinkedList();

    public final void LIZ(List<InflowListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        for (InflowListItem inflowListItem : items) {
            Deque<String> deque = this.LIZ;
            String strLIZLLL = inflowListItem.LIZLLL();
            LinkedList linkedList = (LinkedList) deque;
            int size = linkedList.size() - 100;
            for (int i = 0; i < size; i++) {
                linkedList.pollFirst();
            }
            linkedList.addLast(strLIZLLL);
        }
    }
}
