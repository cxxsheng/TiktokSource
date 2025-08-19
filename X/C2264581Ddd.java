package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.model.FilterList;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ddd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264581Ddd {
    public final List<Aweme> LIZ;
    public final List<FilterList> LIZIZ;
    public final List<VerificationFilter> LIZJ;
    public final C2264421DdN LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2264581Ddd)) {
            return false;
        }
        C2264581Ddd c2264581Ddd = (C2264581Ddd) obj;
        return Intrinsics.areEqual(this.LIZ, c2264581Ddd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2264581Ddd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2264581Ddd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2264581Ddd.LIZLLL);
    }

    public final int hashCode() {
        List<Aweme> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<FilterList> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<VerificationFilter> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C2264421DdN c2264421DdN = this.LIZLLL;
        return iHashCode3 + (c2264421DdN != null ? c2264421DdN.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchResult(list=");
        sb.append(this.LIZ);
        sb.append(", filterList=");
        sb.append(this.LIZIZ);
        sb.append(", verificationFilterList=");
        sb.append(this.LIZJ);
        sb.append(", imResponse=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2264581Ddd(List<Aweme> list, List<FilterList> list2, List<VerificationFilter> list3, C2264421DdN c2264421DdN) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = c2264421DdN;
    }
}
