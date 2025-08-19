package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664440Pv5 {
    public final int LIZ;
    public final int LIZIZ;
    public final List<Integer> LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final List<Integer> LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C664440Pv5() {
        int i = 0;
        this(i, i, null, 63);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C664440Pv5)) {
            return false;
        }
        C664440Pv5 c664440Pv5 = (C664440Pv5) obj;
        if (c664440Pv5.LIZ != this.LIZ || !Intrinsics.areEqual(c664440Pv5.LIZJ, this.LIZJ) || c664440Pv5.LIZIZ != this.LIZIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C664440Pv5(int i, int i2, List list, int i3) {
        int i4;
        int i5;
        List listEmptyList;
        List listEmptyList2 = list;
        int i6 = i2;
        int i7 = (i3 & 1) != 0 ? 0 : i;
        i6 = (i3 & 2) != 0 ? 0 : i6;
        listEmptyList2 = (i3 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList2;
        if ((i3 & 8) != 0) {
            i4 = -1;
        } else {
            i4 = 0;
        }
        if ((i3 & 16) != 0) {
            i5 = -1;
        } else {
            i5 = 0;
        }
        if ((i3 & 32) != 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = null;
        }
        this(i7, i6, i4, i5, listEmptyList2, listEmptyList);
    }

    public C664440Pv5(int i, int i2, int i3, int i4, List playmode, List list) {
        Intrinsics.checkNotNullParameter(playmode, "playmode");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = playmode;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = list;
    }
}
