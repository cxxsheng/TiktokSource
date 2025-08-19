package X;

import com.bytedance.timon.log.model.TimonLog;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249540iVp {
    public final List<TimonLog> LIZ;
    public final List<C01F4> LIZIZ;
    public final List<Integer> LIZJ;
    public final List<Object> LIZLLL;
    public final int LJ;

    public C1249540iVp() {
        this(null, null, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249540iVp) {
            return CheckNpe.checkEqual(((C1249540iVp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LogPackage:%s,%s,%s,%s,%s", LIZ());
    }

    public C1249540iVp(List list, List list2, List list3, int i) {
        List<C01F4> listEmptyList;
        list = (i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        if ((i & 2) != 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = null;
        }
        list2 = (i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2;
        list3 = (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list3;
        this.LIZ = list;
        this.LIZIZ = listEmptyList;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = 0;
    }
}
