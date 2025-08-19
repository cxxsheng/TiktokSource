package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967290bAa {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final List<C1760210vnU> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967290bAa)) {
            return false;
        }
        C967290bAa c967290bAa = (C967290bAa) obj;
        return Intrinsics.areEqual(this.LIZ, c967290bAa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967290bAa.LIZIZ) && this.LIZJ == c967290bAa.LIZJ && Intrinsics.areEqual(this.LIZLLL, c967290bAa.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        List<C1760210vnU> list = this.LIZLLL;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelfPostUpdateStruct(selfPostItem=");
        sb.append(this.LIZ);
        sb.append(", selfPostList=");
        sb.append(this.LIZIZ);
        sb.append(", selfPostRecentTime=");
        sb.append(this.LIZJ);
        sb.append(", allItemListWithScope=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967290bAa(String selfPostItem, String selfPostList, long j, List<C1760210vnU> list) {
        Intrinsics.checkNotNullParameter(selfPostItem, "selfPostItem");
        Intrinsics.checkNotNullParameter(selfPostList, "selfPostList");
        this.LIZ = selfPostItem;
        this.LIZIZ = selfPostList;
        this.LIZJ = j;
        this.LIZLLL = list;
    }
}
