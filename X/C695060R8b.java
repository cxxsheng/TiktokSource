package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695060R8b {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C695060R8b)) {
            return false;
        }
        C695060R8b c695060R8b = (C695060R8b) obj;
        return this.LIZ == c695060R8b.LIZ && Intrinsics.areEqual(this.LIZIZ, c695060R8b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c695060R8b.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConcatInfo(statusCode=");
        sb.append(this.LIZ);
        sb.append(", videoPath=");
        sb.append(this.LIZIZ);
        sb.append(", audioPath=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C695060R8b(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
