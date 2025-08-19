package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20931516oo {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20931516oo)) {
            return false;
        }
        C20931516oo c20931516oo = (C20931516oo) obj;
        return this.LIZ == c20931516oo.LIZ && this.LIZIZ == c20931516oo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20931516oo.LIZJ) && this.LIZLLL == c20931516oo.LIZLLL && Intrinsics.areEqual(this.LJ, c20931516oo.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FinishParams(channelId=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", reqSrc=");
        sb.append(this.LIZJ);
        sb.append(", fromAudience=");
        sb.append(this.LIZLLL);
        sb.append(", subReqSrc=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20931516oo(int i, String str, long j, int i2) {
        this(i, i2, j, str, null);
    }

    public C20931516oo(int i, int i2, long j, String reqSrc, String str) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = reqSrc;
        this.LIZLLL = i2;
        this.LJ = str;
    }
}
