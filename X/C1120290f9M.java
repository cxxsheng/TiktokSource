package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f9M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120290f9M {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public C1120290f9M() {
        this(null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1120290f9M)) {
            return false;
        }
        C1120290f9M c1120290f9M = (C1120290f9M) obj;
        return Intrinsics.areEqual(this.LIZ, c1120290f9M.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1120290f9M.LIZIZ) && this.LIZJ == c1120290f9M.LIZJ && this.LIZLLL == c1120290f9M.LIZLLL && this.LJ == c1120290f9M.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatGuideVideoModel(videoPath=");
        sb.append(this.LIZ);
        sb.append(", fileName=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1120290f9M(String str, int i) {
        int i2;
        int i3;
        long j;
        String str2 = (i & 1) != 0 ? null : str;
        if ((i & 4) != 0) {
            i2 = 582;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            i3 = 1296;
        } else {
            i3 = 0;
        }
        if ((i & 16) != 0) {
            j = 11000;
        } else {
            j = 0;
        }
        this(i2, i3, j, str2, null);
    }

    public C1120290f9M(int i, int i2, long j, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = j;
    }
}
