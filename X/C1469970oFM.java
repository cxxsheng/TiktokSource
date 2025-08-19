package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0oFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469970oFM {
    public static final AtomicLong LIZ = new AtomicLong(1);

    public static final int LIZ(long j) {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        AbstractC1461890o2K.d.getClass();
        AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
        if (abstractC1461890o2KLIZ != null && (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
            ListIterator<ShelfCardInfo> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                ShelfCardInfo shelfCardInfoPrevious = listIterator.previous();
                if (shelfCardInfoPrevious.getCardId() == j) {
                    if (shelfCardInfoPrevious != null) {
                        return list.indexOf(shelfCardInfoPrevious) + 1;
                    }
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }
}
