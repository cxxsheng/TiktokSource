package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Urt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789860Urt {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C789860Urt)) {
            return false;
        }
        C789860Urt c789860Urt = (C789860Urt) obj;
        return Intrinsics.areEqual(this.LIZ, c789860Urt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c789860Urt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c789860Urt.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkExtraInfo(requestLog=");
        sb.append(this.LIZ);
        sb.append(", retryTimes=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C789860Urt(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
