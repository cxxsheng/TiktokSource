package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840670xtG {
    public final String LIZ;
    public final C1840600xt9 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840670xtG)) {
            return false;
        }
        C1840670xtG c1840670xtG = (C1840670xtG) obj;
        return Intrinsics.areEqual(this.LIZ, c1840670xtG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1840670xtG.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1840600xt9 c1840600xt9 = this.LIZIZ;
        return iHashCode + (c1840600xt9 == null ? 0 : c1840600xt9.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactSectionInfoParam(title=");
        sb.append(this.LIZ);
        sb.append(", clickTitleInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840670xtG(String title, C1840600xt9 c1840600xt9) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = c1840600xt9;
    }
}
