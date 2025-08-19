package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960750b02 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public C960750b02() {
        this(false, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960750b02)) {
            return false;
        }
        C960750b02 c960750b02 = (C960750b02) obj;
        return Intrinsics.areEqual(this.LIZ, c960750b02.LIZ) && this.LIZIZ == c960750b02.LIZIZ && Intrinsics.areEqual(this.LIZJ, c960750b02.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c960750b02.LIZLLL) && this.LJ == c960750b02.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiversionDialogInteractData(coverTips=");
        sb.append(this.LIZ);
        sb.append(", recSongType=");
        sb.append(this.LIZIZ);
        sb.append(", recSongTitleRecommend=");
        sb.append(this.LIZJ);
        sb.append(", recSongTitleCollect=");
        sb.append(this.LIZLLL);
        sb.append(", closeAfterClickBtn=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C960750b02(boolean z, int i) {
        z = (i & 16) != 0 ? false : z;
        this.LIZ = null;
        this.LIZIZ = 0;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = z;
    }
}
