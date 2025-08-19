package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OG4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG4 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C0OG4() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OG4)) {
            return false;
        }
        C0OG4 c0og4 = (C0OG4) obj;
        return this.LIZ == c0og4.LIZ && Intrinsics.areEqual(this.LIZIZ, c0og4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0og4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0og4.LIZLLL) && Intrinsics.areEqual(this.LJ, c0og4.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderNavVO(type=");
        sb.append(this.LIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZIZ);
        sb.append(", browsingTitle=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", jumpUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0OG4(int i) {
        this(-1, null, null, null, null);
    }

    public C0OG4(int i, String str, String str2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
