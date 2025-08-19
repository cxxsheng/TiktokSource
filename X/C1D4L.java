package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.1D4L, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4L {
    public static final /* synthetic */ int LIZLLL = 0;
    public final InterfaceC2254111D4k LIZ;
    public final List<InterfaceC2254121D4l> LIZIZ;
    public final C2254091D4i LIZJ;

    public final String toString() {
        ArrayList arrayList;
        StringBuilder sb = new StringBuilder("FTDResult(baseData=");
        sb.append(this.LIZ.LIZIZ());
        sb.append(", specialDataList=");
        List<InterfaceC2254121D4l> list = this.LIZIZ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1D4Z) it.next()).LIZIZ());
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        sb.append(')');
        return sb.toString();
    }

    public C1D4L(C1D4N c1d4n) {
        this.LIZ = c1d4n.LIZ;
        this.LIZIZ = c1d4n.LIZIZ;
        this.LIZJ = c1d4n.LIZJ;
    }
}
