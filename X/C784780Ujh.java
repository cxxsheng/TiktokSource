package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ujh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784780Ujh {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784780Ujh)) {
            return false;
        }
        C784780Ujh c784780Ujh = (C784780Ujh) obj;
        return Intrinsics.areEqual(this.LIZ, c784780Ujh.LIZ) && this.LIZIZ == c784780Ujh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c784780Ujh.LIZJ) && this.LIZLLL == c784780Ujh.LIZLLL && this.LJ == c784780Ujh.LJ && this.LJFF == c784780Ujh.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnSendRequestParams(uniqueKey=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", isLoadMore=");
        sb.append(this.LJ);
        sb.append(", idlMinimize=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C784780Ujh(int i, int i2, int i3, String str, String str2) {
        this(i, i2, i3, 0, str, str2);
    }

    public C784780Ujh(int i, int i2, int i3, int i4, String uniqueKey, String str) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
