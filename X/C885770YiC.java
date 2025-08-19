package X;

import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0YiC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885770YiC {
    public final InterfaceC887880Ylb<Object, C898510Z6o> LIZ;
    public final InterfaceC891850Ys0<C898510Z6o> LIZIZ;

    public final FeedStructModel LIZ() {
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.LIZ;
        Object obj = null;
        if (interfaceC887880Ylb == null || (c898510Z6oH = interfaceC887880Ylb.h()) == null || (flatList = c898510Z6oH.getFlatList()) == null) {
            return null;
        }
        Iterator<T> it = flatList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C885760YiB.LIZIZ((FeedStructModel) next)) {
                obj = next;
                break;
            }
        }
        return (FeedStructModel) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    public C885770YiC(C0ZHL c0zhl) {
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb;
        C874120YAt c874120YAt;
        ?? next;
        C874120YAt c874120YAt2;
        Object next2;
        if (c0zhl != null && (c874120YAt2 = c0zhl.LIZLLL) != null) {
            Iterator it = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 == null || (next2 instanceof InterfaceC887880Ylb)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            interfaceC887880Ylb = (InterfaceC887880Ylb) (next2 instanceof InterfaceC887880Ylb ? next2 : null);
        } else {
            interfaceC887880Ylb = null;
        }
        this.LIZ = interfaceC887880Ylb;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next == 0 || (next instanceof InterfaceC891850Ys0)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            interfaceC891850Ys0 = next instanceof InterfaceC891850Ys0 ? next : null;
        }
        this.LIZIZ = interfaceC891850Ys0;
    }
}
