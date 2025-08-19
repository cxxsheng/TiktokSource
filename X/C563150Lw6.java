package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563150Lw6 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final C563140Lw5 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C563150Lw6)) {
            return false;
        }
        C563150Lw6 c563150Lw6 = (C563150Lw6) obj;
        return Intrinsics.areEqual(this.LIZ, c563150Lw6.LIZ) && this.LIZIZ == c563150Lw6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c563150Lw6.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C563140Lw5 c563140Lw5 = this.LIZJ;
        return iHashCode + (c563140Lw5 == null ? 0 : c563140Lw5.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelDsl(label='");
        sb.append(this.LIZ);
        sb.append("', direct=");
        sb.append(this.LIZIZ);
        sb.append(", viewIdentifyDsl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C563150Lw6(String label, boolean z, C563140Lw5 c563140Lw5) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = label;
        this.LIZIZ = z;
        this.LIZJ = c563140Lw5;
    }
}
