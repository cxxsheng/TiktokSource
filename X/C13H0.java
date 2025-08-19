package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13H0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13H0 {
    public final int LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final C13FO LIZLLL;
    public List<C890590Ypy> LJ;
    public List<C890590Ypy> LJFF;
    public List<C890590Ypy> LJI;
    public List<C890590Ypy> LJII;
    public List<C890590Ypy> LJIIIIZZ;
    public C780680Ud5 LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;

    public static List LIZ(List list) {
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        if (listFilterNotNull.size() != list.size()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listFilterNotNull;
    }

    public C13H0(int i, boolean z, long j, C13FO searchAsyncRequestAdParams) {
        Intrinsics.checkNotNullParameter(searchAsyncRequestAdParams, "searchAsyncRequestAdParams");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = searchAsyncRequestAdParams;
        this.LJIIL = -1L;
    }
}
