package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2031207ql {
    public final Function1<List<Long>, Unit> LIZ;
    public final List<C2031107qk> LIZIZ;

    public C2031207ql(Function1 eventsCompleteHandler) {
        Intrinsics.checkNotNullParameter(eventsCompleteHandler, "eventsCompleteHandler");
        this.LIZ = eventsCompleteHandler;
        ArrayList arrayList = new ArrayList(4);
        int i = 0;
        do {
            arrayList.add(new C2031107qk());
            i++;
        } while (i < 4);
        this.LIZIZ = arrayList;
    }

    public final void LIZ(int i) {
        if (i >= 0 && i < ((ArrayList) this.LIZIZ).size()) {
            if (i > 0) {
                if (!((C2031107qk) ((ArrayList) this.LIZIZ).get(i - 1)).LIZIZ) {
                    return;
                }
            }
            ((C2031107qk) ((ArrayList) this.LIZIZ).get(i)).LIZ = System.currentTimeMillis();
            ((C2031107qk) ((ArrayList) this.LIZIZ).get(i)).LIZIZ = true;
            if (i == ((ArrayList) this.LIZIZ).size() - 1) {
                Iterator<C2031107qk> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ = false;
                }
                Function1<List<Long>, Unit> function1 = this.LIZ;
                List<C2031107qk> list = this.LIZIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<C2031107qk> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Long.valueOf(it2.next().LIZ));
                }
                function1.invoke(arrayList);
            }
            int size = ((ArrayList) this.LIZIZ).size();
            for (int i2 = i + 1; i2 < size; i2++) {
                ((C2031107qk) ((ArrayList) this.LIZIZ).get(i2)).LIZIZ = false;
            }
        }
    }
}
