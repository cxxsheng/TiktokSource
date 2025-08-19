package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024007pb {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2024007pb)) {
            return false;
        }
        C2024007pb c2024007pb = (C2024007pb) obj;
        return Intrinsics.areEqual(this.LIZ, c2024007pb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2024007pb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2024007pb.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIUgcFusionBannerTipInfo(tipText=");
        sb.append(this.LIZ);
        sb.append(", unreadTaskIdList=");
        sb.append(this.LIZIZ);
        sb.append(", processingCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2024007pb() {
        this(null, CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    public C2024007pb(String str, List<String> list, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = num;
    }
}
