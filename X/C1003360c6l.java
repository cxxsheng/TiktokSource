package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0c6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003360c6l {
    public int LIZ = 1;
    public final /* synthetic */ C1003350c6k LIZIZ;

    public final List<Integer> LIZ() {
        Object objLJ = this.LIZIZ.LJ("grid-template-columns");
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (objLJ == null) {
            objLJ = listEmptyList;
        }
        return (List) objLJ;
    }

    public final List<Integer> LIZIZ() {
        Object objLJ = this.LIZIZ.LJ("grid-template-rows");
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (objLJ == null) {
            objLJ = listEmptyList;
        }
        return (List) objLJ;
    }

    public C1003360c6l(C1003350c6k c1003350c6k) {
        this.LIZIZ = c1003350c6k;
    }
}
