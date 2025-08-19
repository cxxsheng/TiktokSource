package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sKS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626890sKS {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1626890sKS)) {
            return false;
        }
        C1626890sKS c1626890sKS = (C1626890sKS) obj;
        return Intrinsics.areEqual(this.LIZ, c1626890sKS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1626890sKS.LIZIZ) && this.LIZJ == c1626890sKS.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortTouchRequestInfo(enterSource=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(", actionSource=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1626890sKS(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
