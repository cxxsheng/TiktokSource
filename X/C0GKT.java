package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.AIGCErrorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GKT extends C0GKX {
    public final String LIZ;
    public final Integer LIZIZ;
    public final AIGCErrorType LIZJ;
    public final C416920GGh LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GKT)) {
            return false;
        }
        C0GKT c0gkt = (C0GKT) obj;
        return Intrinsics.areEqual(this.LIZ, c0gkt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gkt.LIZIZ) && this.LIZJ == c0gkt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0gkt.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        C416920GGh c416920GGh = this.LIZLLL;
        return iHashCode2 + (c416920GGh != null ? c416920GGh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FAILURE(errorMsg=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorType=");
        sb.append(this.LIZJ);
        sb.append(", retryData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GKT(String str, Integer num, AIGCErrorType errorType, C416920GGh c416920GGh) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = errorType;
        this.LIZLLL = c416920GGh;
    }

    public /* synthetic */ C0GKT(String str, Integer num, AIGCErrorType aIGCErrorType, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? -1 : num, aIGCErrorType, (C416920GGh) null);
    }
}
