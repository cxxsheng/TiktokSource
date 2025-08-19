package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334550kiw {
    public final long LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1334550kiw)) {
            return false;
        }
        C1334550kiw c1334550kiw = (C1334550kiw) obj;
        return this.LIZ == c1334550kiw.LIZ && Intrinsics.areEqual(this.LIZIZ, c1334550kiw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1334550kiw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1334550kiw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1334550kiw.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisionSearchStartParam(currentPos=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", aid=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1334550kiw(long j, String aweme, String str, String enterFrom, String str2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = j;
        this.LIZIZ = aweme;
        this.LIZJ = str;
        this.LIZLLL = enterFrom;
        this.LJ = str2;
    }
}
