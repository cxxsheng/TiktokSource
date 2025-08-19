package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318690CUm extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318690CUm() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318690CUm)) {
            return false;
        }
        C318690CUm c318690CUm = (C318690CUm) obj;
        return this.LIZ == c318690CUm.LIZ && Intrinsics.areEqual(this.LIZIZ, c318690CUm.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicIsNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318690CUm(int i) {
        this.LIZ = -38;
        this.LIZIZ = "music is null";
    }
}
