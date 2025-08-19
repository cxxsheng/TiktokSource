package X;

import android.util.SparseArray;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETV, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETV extends MutableLiveData<C1ETS> {
    public static final /* synthetic */ int c = 0;
    public final SparseArray<AbstractC2285991ETa> a = new SparseArray<>();
    public final List<AbstractC2285991ETa> b = new ArrayList();

    public final void LIZ(List list, C2286011ETc msgToken) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(msgToken, "msgToken");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2285991ETa abstractC2285991ETa = (AbstractC2285991ETa) it.next();
            this.a.put(abstractC2285991ETa.a, abstractC2285991ETa);
        }
        ((ArrayList) this.b).addAll(list);
        postValue(new C1ETS(CollectionsKt___CollectionsKt.toList(this.b), msgToken));
    }

    public static void LJ(C1ETV c1etv, AbstractC2286021ETd oldMsg, AbstractC2285991ETa newMsg) {
        C2286011ETc msgToken = C1ETY.LIZ(false);
        c1etv.getClass();
        Intrinsics.checkNotNullParameter(oldMsg, "oldMsg");
        Intrinsics.checkNotNullParameter(newMsg, "newMsg");
        Intrinsics.checkNotNullParameter(msgToken, "msgToken");
        c1etv.LIZIZ(oldMsg, newMsg, msgToken, false);
    }

    public final void LIZLLL(C2286031ETe oldMsg, List msgLists, C2286011ETc msgToken) {
        Intrinsics.checkNotNullParameter(oldMsg, "oldMsg");
        Intrinsics.checkNotNullParameter(msgLists, "msgLists");
        Intrinsics.checkNotNullParameter(msgToken, "msgToken");
        Iterator it = ((ArrayList) this.b).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (oldMsg.a == ((AbstractC2285991ETa) it.next()).a) {
                if (i != -1) {
                    Iterator it2 = msgLists.iterator();
                    while (it2.hasNext()) {
                        AbstractC2285991ETa abstractC2285991ETa = (AbstractC2285991ETa) it2.next();
                        this.a.put(abstractC2285991ETa.a, abstractC2285991ETa);
                    }
                    ((ArrayList) this.b).remove(i);
                    ArrayList arrayList = (ArrayList) this.b;
                    if (arrayList.size() == 0) {
                        arrayList.addAll(msgLists);
                    } else {
                        arrayList.addAll(i, msgLists);
                    }
                    postValue(new C1ETS(CollectionsKt___CollectionsKt.toList(this.b), msgToken));
                    return;
                }
                return;
            }
            i++;
        }
    }

    public final void LIZIZ(AbstractC2285991ETa oldMsg, AbstractC2285991ETa newMsg, C2286011ETc msgToken, boolean z) {
        Intrinsics.checkNotNullParameter(oldMsg, "oldMsg");
        Intrinsics.checkNotNullParameter(newMsg, "newMsg");
        Intrinsics.checkNotNullParameter(msgToken, "msgToken");
        if (z) {
            newMsg.a = oldMsg.a;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (oldMsg.a == ((AbstractC2285991ETa) it.next()).a) {
                if (i != -1) {
                    this.a.put(oldMsg.a, newMsg);
                    ((ArrayList) this.b).set(i, newMsg);
                    postValue(new C1ETS(CollectionsKt___CollectionsKt.toList(this.b), msgToken));
                    return;
                }
                return;
            }
            i++;
        }
    }
}
