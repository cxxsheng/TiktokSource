package X;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950180aiz {
    public final String LIZ;
    public ArrayList<C950170aiy> LIZIZ;
    public ArrayList<C950190aj0> LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;

    public C950180aiz(Map<String, Object> item, ArrayList<C950170aiy> fa_list, ArrayList<C950190aj0> ch_list) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fa_list, "fa_list");
        Intrinsics.checkNotNullParameter(ch_list, "ch_list");
        this.LIZ = "";
        this.LIZLLL = "";
        Object objLIZ = C950140aiv.LIZ(item, "id");
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
        this.LIZ = (String) objLIZ;
        this.LIZIZ = fa_list;
        this.LIZJ = ch_list;
        Object objLIZ2 = C950140aiv.LIZ(item, "combine_op");
        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
        this.LIZLLL = (String) objLIZ2;
        Object objLIZ3 = C950140aiv.LIZ(item, "priority");
        Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.Double");
        this.LJ = (int) ((Double) objLIZ3).doubleValue();
        Object objLIZ4 = C950140aiv.LIZ(item, "total_duration");
        Intrinsics.checkNotNull(objLIZ4, "null cannot be cast to non-null type kotlin.Double");
        this.LJFF = (int) ((Double) objLIZ4).doubleValue();
        if (C950140aiv.LIZIZ("ab_key", item)) {
            Object objLIZ5 = C950140aiv.LIZ(item, "ab_key");
            Intrinsics.checkNotNull(objLIZ5, "null cannot be cast to non-null type kotlin.String");
            str = (String) objLIZ5;
        } else {
            str = null;
        }
        this.LJI = str;
    }
}
