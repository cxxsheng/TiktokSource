package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19499611Ap {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public C19499611Ap() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19499611Ap)) {
            return false;
        }
        C19499611Ap c19499611Ap = (C19499611Ap) obj;
        return this.LIZ == c19499611Ap.LIZ && this.LIZIZ == c19499611Ap.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19499611Ap.LIZJ) && this.LIZLLL == c19499611Ap.LIZLLL && Intrinsics.areEqual(this.LJ, c19499611Ap.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultUIConfig(widthDp=");
        sb.append(this.LIZ);
        sb.append(", heightDp=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", textSizeDp=");
        sb.append(this.LIZLLL);
        sb.append(", textColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19499611Ap(int i) {
        this.LIZ = -2;
        this.LIZIZ = -2;
        this.LIZJ = "直播中";
        this.LIZLLL = 8;
        this.LJ = "#FFFFFFFF";
    }
}
