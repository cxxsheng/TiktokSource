package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0oFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469960oFL {
    public static final boolean LIZJ(ShelfInfo shelfInfo) {
        if (shelfInfo == null || shelfInfo.l == 0) {
            return false;
        }
        return true;
    }

    public static final ShelfCardInfo LIZ(ShelfInfo shelfInfo) {
        List<ShelfCardInfo> list;
        Object obj = null;
        if (shelfInfo == null || (list = shelfInfo.b) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ShelfCardInfo) next).getStatus() == 1) {
                obj = next;
                break;
            }
        }
        return (ShelfCardInfo) obj;
    }

    public static final int LIZIZ(ShelfInfo shelfInfo) {
        List<ShelfCardInfo> list;
        int i = 0;
        if (shelfInfo != null && (list = shelfInfo.b) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(((ShelfCardInfo) it.next()).LIZIZ()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public static final boolean LIZLLL(ShelfInfo shelfInfo) {
        List<ShelfCardInfo> list;
        if (shelfInfo != null && (list = shelfInfo.b) != null) {
            for (Object obj : list) {
                if (((ShelfCardInfo) obj).LJJIJLIJ()) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
