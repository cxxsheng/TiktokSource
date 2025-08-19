package X;

import X.C14G8;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1Cgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241101Cgr<T extends C14G8> implements InterfaceC2241151Cgw<T> {
    public T LIZ;
    public List<BaseNotice> LIZIZ;

    @Override // X.InterfaceC2241151Cgw
    public final T LJ() {
        throw null;
    }

    @Override // X.InterfaceC2241151Cgw
    public final List<BaseNotice> LIZJ() {
        List<BaseNotice> list = this.LIZIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC2241151Cgw
    public final void clear() {
        List<BaseNotice> list = this.LIZIZ;
        if (list != null) {
            list.clear();
        }
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZLLL() {
        List<BaseNotice> list = this.LIZIZ;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((BaseNotice) it.next()).loadMethod, "cache")) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2241151Cgw
    public final void LJFF(C2240691CgC notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (this.LIZIZ == null) {
            this.LIZIZ = new ArrayList();
        }
        List<BaseNotice> list = this.LIZIZ;
        if (list != null) {
            ((ArrayList) list).add(notice);
        }
    }

    public final void LJI(List<? extends BaseNotice> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.LIZIZ == null) {
            this.LIZIZ = new ArrayList();
        }
        List<BaseNotice> list2 = this.LIZIZ;
        if (list2 != null) {
            ((ArrayList) list2).addAll(list);
        }
    }

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZIZ(String str) {
        List<BaseNotice> list = this.LIZIZ;
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((BaseNotice) next).getNid(), str)) {
                    obj = next;
                    break;
                }
            }
        }
        List<BaseNotice> list2 = this.LIZIZ;
        if (list2 != null) {
            return TypeIntrinsics.asMutableCollection(list2).remove(obj);
        }
        return false;
    }

    public final void LJII(List<? extends BaseNotice> list, T t2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = t2;
        if (this.LIZIZ == null) {
            this.LIZIZ = new ArrayList();
        }
        List<BaseNotice> list2 = this.LIZIZ;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        List<BaseNotice> list3 = this.LIZIZ;
        if (list3 != null) {
            ((ArrayList) list3).addAll(list);
        }
    }
}
