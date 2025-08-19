package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GID, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GID {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GID)) {
            return false;
        }
        C0GID c0gid = (C0GID) obj;
        return Intrinsics.areEqual(this.LIZ, c0gid.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gid.LIZIZ) && this.LIZJ == c0gid.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0gid.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryDetailVO(errorTitle=");
        sb.append(this.LIZ);
        sb.append(", buttonText=");
        sb.append(this.LIZIZ);
        sb.append(", retryPolicy=");
        sb.append(this.LIZJ);
        sb.append(", retryScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GID() {
        this(null, null, 1, "");
    }

    public C0GID(String str, String str2, int i, String retryScene) {
        Intrinsics.checkNotNullParameter(retryScene, "retryScene");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = retryScene;
    }
}
