package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.visionsearch.model.data.Extra;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1032, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1032 {
    public final List<? extends AbstractC2271651Dp2> LIZ;
    public final List<String> LIZIZ;
    public final Extra LIZJ;
    public final String LIZLLL;
    public Boolean LJ;

    public AnonymousClass1032() {
        this(null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1032)) {
            return false;
        }
        AnonymousClass1032 anonymousClass1032 = (AnonymousClass1032) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1032.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1032.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1032.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1032.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1032.LJ);
    }

    public final int hashCode() {
        List<? extends AbstractC2271651Dp2> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Extra extra = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (extra == null ? 0 : extra.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageListUiModel(searchData=");
        sb.append(this.LIZ);
        sb.append(", rawData=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", searchId=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ AnonymousClass1032(List list, int i) {
        this((i & 1) != 0 ? null : list, null, null, null, (i & 16) != 0 ? Boolean.FALSE : null);
    }

    public AnonymousClass1032(List<? extends AbstractC2271651Dp2> list, List<String> list2, Extra extra, String str, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = extra;
        this.LIZLLL = str;
        this.LJ = bool;
    }
}
