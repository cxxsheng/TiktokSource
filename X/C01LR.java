package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LR {
    public Integer LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C01LR() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01LR)) {
            return false;
        }
        C01LR c01lr = (C01LR) obj;
        return Intrinsics.areEqual(this.LIZ, c01lr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01lr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01lr.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlsFeedVersionParams(curFeedVersion=");
        sb.append(this.LIZ);
        sb.append(", curFeedHostUid=");
        sb.append(this.LIZIZ);
        sb.append(", curFeedOperateUid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LR(int i) {
        this.LIZ = 0;
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
