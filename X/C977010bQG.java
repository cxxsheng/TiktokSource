package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977010bQG {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C977010bQG)) {
            return false;
        }
        C977010bQG c977010bQG = (C977010bQG) obj;
        return this.LIZ == c977010bQG.LIZ && this.LIZIZ == c977010bQG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c977010bQG.LIZJ) && this.LIZLLL == c977010bQG.LIZLLL && this.LJ == c977010bQG.LJ;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadMobData(result=");
        sb.append(this.LIZ);
        sb.append(", msgType=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", coldStart=");
        sb.append(this.LIZLLL);
        sb.append(", uploadTimes=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C977010bQG(int i, int i2, String str, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = z2;
        this.LJ = i2;
    }
}
