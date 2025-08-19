package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.share.DisLikeIconType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093000eRL {
    public final List<String> LIZ;
    public final Integer LIZIZ;
    public final int LIZJ;
    public final DisLikeIconType LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1093000eRL)) {
            return false;
        }
        C1093000eRL c1093000eRL = (C1093000eRL) obj;
        return Intrinsics.areEqual(this.LIZ, c1093000eRL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1093000eRL.LIZIZ) && this.LIZJ == c1093000eRL.LIZJ && this.LIZLLL == c1093000eRL.LIZLLL;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareDislikeInfo(artistIdList=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(", disLikeType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1093000eRL(List<String> list, Integer num, int i, DisLikeIconType disLikeType) {
        Intrinsics.checkNotNullParameter(disLikeType, "disLikeType");
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = i;
        this.LIZLLL = disLikeType;
    }
}
