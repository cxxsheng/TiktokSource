package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.pocket.lynx.RequestType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698240uBX {
    public final List<? extends Aweme> LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ;
    public final RequestType LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1698240uBX)) {
            return false;
        }
        C1698240uBX c1698240uBX = (C1698240uBX) obj;
        return Intrinsics.areEqual(this.LIZ, c1698240uBX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1698240uBX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1698240uBX.LIZJ) && this.LIZLLL == c1698240uBX.LIZLLL;
    }

    public final int hashCode() {
        List<? extends Aweme> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return ((iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMoreData(awemelist=");
        sb.append(this.LIZ);
        sb.append(", cacheHasMoreUpwards=");
        sb.append(this.LIZIZ);
        sb.append(", cacheHasMoreDownwards=");
        sb.append(this.LIZJ);
        sb.append(", refreshType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1698240uBX(List<? extends Aweme> list, Boolean bool, Boolean bool2, RequestType refreshType) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        this.LIZ = list;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = refreshType;
    }
}
