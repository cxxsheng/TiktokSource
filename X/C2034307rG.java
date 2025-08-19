package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07rG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2034307rG {
    public final List<User> LIZ;
    public final boolean LIZIZ = true;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2034307rG)) {
            return false;
        }
        C2034307rG c2034307rG = (C2034307rG) obj;
        return Intrinsics.areEqual(this.LIZ, c2034307rG.LIZ) && this.LIZIZ == c2034307rG.LIZIZ && this.LIZJ == c2034307rG.LIZJ;
    }

    public final int hashCode() {
        List<User> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadRecommendUserResult(list=");
        sb.append(this.LIZ);
        sb.append(", loadingFinish=");
        sb.append(this.LIZIZ);
        sb.append(", offset=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2034307rG(List list, long j) {
        this.LIZ = list;
        this.LIZJ = j;
    }
}
