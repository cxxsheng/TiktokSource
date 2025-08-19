package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967300bAb {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final List<C1760210vnU> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967300bAb)) {
            return false;
        }
        C967300bAb c967300bAb = (C967300bAb) obj;
        return Intrinsics.areEqual(this.LIZ, c967300bAb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967300bAb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967300bAb.LIZJ) && this.LIZLLL == c967300bAb.LIZLLL && Intrinsics.areEqual(this.LJ, c967300bAb.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<C1760210vnU> list = this.LJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorRingUpdateStruct(uid=");
        sb.append(this.LIZ);
        sb.append(", unreadItemList=");
        sb.append(this.LIZIZ);
        sb.append(", readItem=");
        sb.append(this.LIZJ);
        sb.append(", showStatus=");
        sb.append(this.LIZLLL);
        sb.append(", allItemListWithScope=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967300bAb(String uid, String readItem, List unreadItemList, List list, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(unreadItemList, "unreadItemList");
        Intrinsics.checkNotNullParameter(readItem, "readItem");
        this.LIZ = uid;
        this.LIZIZ = unreadItemList;
        this.LIZJ = readItem;
        this.LIZLLL = z;
        this.LJ = list;
    }
}
