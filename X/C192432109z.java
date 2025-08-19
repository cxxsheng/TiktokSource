package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192432109z {
    public static final C192432109z LIZJ = new C192432109z("big_card", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(12, 12), new Pair(12, 12), new Pair(12, 12), new Pair(12, 12), new Pair(15, 15), new Pair(18, 18)}));
    public static final C192432109z LIZLLL = new C192432109z("middle_card", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(12, 12), new Pair(12, 12), new Pair(8, 8), new Pair(8, 8), new Pair(10, 10), new Pair(12, 12)}));
    public static final C192432109z LJ = new C192432109z("small_card", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(6, 14), new Pair(6, 13), new Pair(4, 8), new Pair(4, 8), new Pair(5, 10), new Pair(6, 12)}));
    public static final C192432109z LJFF = new C192432109z("recommend_user_card", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(12, 10), new Pair(12, 8), new Pair(6, 6), new Pair(6, 4), new Pair(5, 10), new Pair(6, 12)}));
    public static final C192432109z LJI = new C192432109z("recommend_user_card", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(12, 10), new Pair(12, 8), new Pair(12, 6), new Pair(12, 4), new Pair(5, 15), new Pair(6, 18)}));
    public static final C192432109z LJII = new C192432109z("watch_history_card", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(12, 10), new Pair(12, 8), new Pair(6, 6), new Pair(6, 4), new Pair(5, 5), new Pair(6, 6)}));
    public final String LIZ;
    public final List<Pair<Integer, Integer>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192432109z) {
            return CheckNpe.checkEqual(((C192432109z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardGridInfo:%s,%s", LIZ());
    }

    public C192432109z(String type, List<Pair<Integer, Integer>> columnRowInfoList) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(columnRowInfoList, "columnRowInfoList");
        this.LIZ = type;
        this.LIZIZ = columnRowInfoList;
    }
}
