package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0UPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776140UPx {
    public final List<String> LIZ;
    public final List<Integer> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C776140UPx() {
        boolean z = false;
        this(z, z, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776140UPx) {
            return CheckNpe.checkEqual(((C776140UPx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderConfigManager$BinderMethod:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C776140UPx(boolean z, boolean z2, int i) {
        List listEmptyList;
        if ((i & 1) != 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = null;
        }
        this((i & 4) != 0 ? false : z, listEmptyList, (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : null, (i & 8) != 0 ? false : z2);
    }

    public C776140UPx(boolean z, List list, List list2, boolean z2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
