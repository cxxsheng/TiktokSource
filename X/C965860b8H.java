package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965860b8H {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965860b8H)) {
            return false;
        }
        C965860b8H c965860b8H = (C965860b8H) obj;
        return Intrinsics.areEqual(this.LIZ, c965860b8H.LIZ) && this.LIZIZ == c965860b8H.LIZIZ && Intrinsics.areEqual(this.LIZJ, c965860b8H.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfCloseContainerEvent(openSessionId=");
        sb.append(this.LIZ);
        sb.append(", showEntranceAnim=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965860b8H(String openSessionId, boolean z, String str) {
        Intrinsics.checkNotNullParameter(openSessionId, "openSessionId");
        this.LIZ = openSessionId;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
