package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E4B, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4B {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1E4B)) {
            return false;
        }
        C1E4B c1e4b = (C1E4B) obj;
        return this.LIZ == c1e4b.LIZ && Intrinsics.areEqual(this.LIZIZ, c1e4b.LIZIZ) && this.LIZJ == c1e4b.LIZJ && this.LIZLLL == c1e4b.LIZLLL && Intrinsics.areEqual(this.LJ, c1e4b.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognitionParams(source=");
        sb.append(this.LIZ);
        sb.append(", appId=");
        sb.append(this.LIZIZ);
        sb.append(", isRetry=");
        sb.append(this.LIZJ);
        sb.append(", anchorIsSinger=");
        sb.append(this.LIZLLL);
        sb.append(", userId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1E4B(long j, String str, boolean z, boolean z2, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = userId;
    }

    public /* synthetic */ C1E4B(String str, boolean z, long j, String str2, boolean z2, int i) {
        this(j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? "" : str2);
    }
}
