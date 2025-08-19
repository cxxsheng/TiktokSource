package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ru0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714730Ru0 {
    public final int LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714730Ru0)) {
            return false;
        }
        C714730Ru0 c714730Ru0 = (C714730Ru0) obj;
        return this.LIZ == c714730Ru0.LIZ && Intrinsics.areEqual(this.LIZIZ, c714730Ru0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c714730Ru0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c714730Ru0.LIZLLL) && Intrinsics.areEqual(this.LJ, c714730Ru0.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Message(msgId=");
        sb.append(this.LIZ);
        sb.append(", arg1=");
        sb.append(this.LIZIZ);
        sb.append(", arg2=");
        sb.append(this.LIZJ);
        sb.append(", arg3=");
        sb.append(this.LIZLLL);
        sb.append(", isGlobal=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C714730Ru0(int i, Integer num, Integer num2, String str) {
        this(i, num, num2, str, null);
    }

    public C714730Ru0(int i, Integer num, Integer num2, String str, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str;
        this.LJ = bool;
    }
}
