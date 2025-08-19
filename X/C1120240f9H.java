package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120240f9H implements InterfaceC20093313cu {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1120240f9H)) {
            return false;
        }
        C1120240f9H c1120240f9H = (C1120240f9H) obj;
        return Intrinsics.areEqual(this.LIZ, c1120240f9H.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1120240f9H.LIZIZ) && this.LIZJ == c1120240f9H.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimPlayable(sourceId=");
        sb.append(this.LIZ);
        sb.append(", videoUri=");
        sb.append(this.LIZIZ);
        sb.append(", isRequireSurface=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20093313cu
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20093313cu
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20093313cu
    public final String getSourceId() {
        return this.LIZ;
    }

    public C1120240f9H(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
