package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19340010eh {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19340010eh)) {
            return false;
        }
        C19340010eh c19340010eh = (C19340010eh) obj;
        return Intrinsics.areEqual(this.LIZ, c19340010eh.LIZ) && this.LIZIZ == c19340010eh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19340010eh.LIZJ) && this.LIZLLL == c19340010eh.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopFollowingModel(uid=");
        sb.append(this.LIZ);
        sb.append(", isTop=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", fromAction=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19340010eh(int i, String str, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = enterFrom;
        this.LIZLLL = i;
    }
}
