package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912200Zjj {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C912200Zjj)) {
            return false;
        }
        C912200Zjj c912200Zjj = (C912200Zjj) obj;
        return Intrinsics.areEqual(this.LIZ, c912200Zjj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c912200Zjj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c912200Zjj.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InferError(code=");
        sb.append(this.LIZ);
        sb.append(", subCode=");
        sb.append(this.LIZIZ);
        sb.append(", summaryMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C912200Zjj(Integer num, Integer num2, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
    }
}
