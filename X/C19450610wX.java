package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19450610wX {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19450610wX)) {
            return false;
        }
        C19450610wX c19450610wX = (C19450610wX) obj;
        return Intrinsics.areEqual(this.LIZ, c19450610wX.LIZ) && this.LIZIZ == c19450610wX.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19450610wX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19450610wX.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarRecommendSelfStatusChangeEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", recommend=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19450610wX(String aid, boolean z, String source, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = aid;
        this.LIZIZ = z;
        this.LIZJ = source;
        this.LIZLLL = str;
    }
}
