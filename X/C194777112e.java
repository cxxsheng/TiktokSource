package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194777112e {
    public final String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final List<IMUser> LJIIJ;

    public C194777112e() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194777112e) {
            return CheckNpe.checkEqual(((C194777112e) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarFriendSearchState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C194777112e(int i) {
        this("", 0L, true, false, false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C194777112e(String keyWord, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, List<String> familiarUidList, List<? extends IMUser> searchResult) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(familiarUidList, "familiarUidList");
        Intrinsics.checkNotNullParameter(searchResult, "searchResult");
        this.LIZ = keyWord;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = z5;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
        this.LJIIIZ = familiarUidList;
        this.LJIIJ = searchResult;
    }

    public static C194777112e LIZ(C194777112e c194777112e, String str, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, List list, List list2, int i) {
        List familiarUidList = list;
        boolean z8 = z7;
        boolean z9 = z6;
        boolean z10 = z5;
        boolean z11 = z4;
        boolean z12 = z2;
        boolean z13 = z;
        long j2 = j;
        boolean z14 = z3;
        List searchResult = list2;
        String keyWord = str;
        if ((i & 1) != 0) {
            keyWord = c194777112e.LIZ;
        }
        if ((i & 2) != 0) {
            j2 = c194777112e.LIZIZ;
        }
        if ((i & 4) != 0) {
            z13 = c194777112e.LIZJ;
        }
        if ((i & 8) != 0) {
            z12 = c194777112e.LIZLLL;
        }
        if ((i & 16) != 0) {
            z14 = c194777112e.LJ;
        }
        if ((i & 32) != 0) {
            z11 = c194777112e.LJFF;
        }
        if ((i & 64) != 0) {
            z10 = c194777112e.LJI;
        }
        if ((i & 128) != 0) {
            z9 = c194777112e.LJII;
        }
        if ((i & 256) != 0) {
            z8 = c194777112e.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            familiarUidList = c194777112e.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            searchResult = c194777112e.LJIIJ;
        }
        c194777112e.getClass();
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(familiarUidList, "familiarUidList");
        Intrinsics.checkNotNullParameter(searchResult, "searchResult");
        return new C194777112e(keyWord, j2, z13, z12, z14, z11, z10, z9, z8, familiarUidList, searchResult);
    }
}
