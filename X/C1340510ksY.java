package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ksY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340510ksY {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C1340510ksY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1340510ksY)) {
            return false;
        }
        C1340510ksY c1340510ksY = (C1340510ksY) obj;
        return Intrinsics.areEqual(this.LIZ, c1340510ksY.LIZ) && this.LIZIZ == c1340510ksY.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1340510ksY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1340510ksY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1340510ksY.LJ) && Intrinsics.areEqual(this.LJFF, c1340510ksY.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(mvId=");
        sb.append(this.LIZ);
        sb.append(", mvType=");
        sb.append(this.LIZIZ);
        sb.append(", mobMvType=");
        sb.append(this.LIZJ);
        sb.append(", tempExtra=");
        sb.append(this.LIZLLL);
        sb.append(", mvLokiId=");
        sb.append(this.LJ);
        sb.append(", generalPostThemeId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1340510ksY(int i) {
        this("", -1, null, null, "", null);
    }

    public C1340510ksY(String mvId, int i, String str, String str2, String mvLokiId, String str3) {
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(mvLokiId, "mvLokiId");
        this.LIZ = mvId;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = mvLokiId;
        this.LJFF = str3;
    }
}
