package X;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292540jdB {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final List<C1291960jcF> LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final List<Pair<String, String>> LJI;

    public C1292540jdB() {
        this(0, false, 3, CollectionsKt__CollectionsKt.emptyList(), 5, false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1292540jdB(int i, boolean z, int i2, List<C1291960jcF> timeoutList, int i3, boolean z2, List<Pair<String, String>> queryParams) {
        Intrinsics.checkNotNullParameter(timeoutList, "timeoutList");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = timeoutList;
        this.LJ = i3;
        this.LJFF = z2;
        this.LJI = queryParams;
    }
}
