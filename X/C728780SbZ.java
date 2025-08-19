package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728780SbZ {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C728780SbZ)) {
            return false;
        }
        C728780SbZ c728780SbZ = (C728780SbZ) obj;
        return this.LIZ == c728780SbZ.LIZ && this.LIZIZ == c728780SbZ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c728780SbZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c728780SbZ.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewFeedStates(show=");
        sb.append(this.LIZ);
        sb.append(", isTranslucentShow=");
        sb.append(this.LIZIZ);
        sb.append(", publishTitle=");
        sb.append(this.LIZJ);
        sb.append(", publishContent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C728780SbZ(boolean z, boolean z2, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
