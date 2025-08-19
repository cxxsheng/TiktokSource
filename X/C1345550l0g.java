package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345550l0g {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C1345560l0h LIZLLL;
    public final String LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1345550l0g() {
        this(0, null, 0 == true ? 1 : 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1345550l0g)) {
            return false;
        }
        C1345550l0g c1345550l0g = (C1345550l0g) obj;
        return this.LIZ == c1345550l0g.LIZ && this.LIZIZ == c1345550l0g.LIZIZ && this.LIZJ == c1345550l0g.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1345550l0g.LIZLLL) && Intrinsics.areEqual(this.LJ, c1345550l0g.LJ);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        C1345560l0h c1345560l0h = this.LIZLLL;
        int iHashCode = (i + (c1345560l0h == null ? 0 : c1345560l0h.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDownloadStatus(status=");
        sb.append(this.LIZ);
        sb.append(", percent=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", toVideoProgress=");
        sb.append(this.LIZLLL);
        sb.append(", searchParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1345550l0g(int i, C1345560l0h c1345560l0h, String str, int i2) {
        this((i2 & 1) != 0 ? 0 : i, 0, 0, (i2 & 8) != 0 ? null : c1345560l0h, (i2 & 16) == 0 ? str : null);
    }

    public C1345550l0g(int i, int i2, int i3, C1345560l0h c1345560l0h, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = c1345560l0h;
        this.LJ = str;
    }
}
