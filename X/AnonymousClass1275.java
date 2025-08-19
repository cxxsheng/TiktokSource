package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1275, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1275 {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1275)) {
            return false;
        }
        AnonymousClass1275 anonymousClass1275 = (AnonymousClass1275) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1275.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1275.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1275.LIZJ);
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
        sb.append("StreamInfo(bitrate=");
        sb.append(this.LIZ);
        sb.append(", fps=");
        sb.append(this.LIZIZ);
        sb.append(", resolution=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1275(Integer num, Integer num2, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
    }
}
