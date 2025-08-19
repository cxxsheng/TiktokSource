package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580300r7J {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1580300r7J)) {
            return false;
        }
        C1580300r7J c1580300r7J = (C1580300r7J) obj;
        return Intrinsics.areEqual(this.LIZ, c1580300r7J.LIZ) && this.LIZIZ == c1580300r7J.LIZIZ && this.LIZJ == c1580300r7J.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1580300r7J.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimParams(path=");
        sb.append(this.LIZ);
        sb.append(", priority=");
        sb.append(this.LIZIZ);
        sb.append(", forceUsePortrait=");
        sb.append(this.LIZJ);
        sb.append(", landscapeScaleType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1580300r7J(String path, Integer num) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = 0;
        this.LIZJ = true;
        this.LIZLLL = num;
    }
}
