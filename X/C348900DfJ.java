package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348900DfJ {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C348900DfJ)) {
            return false;
        }
        C348900DfJ c348900DfJ = (C348900DfJ) obj;
        return Intrinsics.areEqual(this.LIZ, c348900DfJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c348900DfJ.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecTitleOptimizeVO(specTitle=");
        sb.append(this.LIZ);
        sb.append(", specTitleExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C348900DfJ(String specTitle, String str) {
        Intrinsics.checkNotNullParameter(specTitle, "specTitle");
        this.LIZ = specTitle;
        this.LIZIZ = str;
    }
}
