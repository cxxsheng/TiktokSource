package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ejz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377280Ejz<V> {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final Class<V> LJFF;
    public final List<C377300Ek1> LJI;
    public final Map<String, Object> LJII;

    public C377280Ejz(List<String> tables, List<String> ids, boolean z, boolean z2, boolean z3, Class<V> cls, List<C377300Ek1> checkDiffUnionRowList, Map<String, ? extends Object> extraQuery) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(checkDiffUnionRowList, "checkDiffUnionRowList");
        Intrinsics.checkNotNullParameter(extraQuery, "extraQuery");
        this.LIZ = tables;
        this.LIZIZ = ids;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = cls;
        this.LJI = checkDiffUnionRowList;
        this.LJII = extraQuery;
    }
}
