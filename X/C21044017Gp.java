package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21044017Gp implements InterfaceC21044117Gq {
    public final C21043917Go LIZ;
    public final C20906616kn LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21044017Gp)) {
            return false;
        }
        C21044017Gp c21044017Gp = (C21044017Gp) obj;
        return Intrinsics.areEqual(this.LIZ, c21044017Gp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21044017Gp.LIZIZ);
    }

    public final int hashCode() {
        C21043917Go c21043917Go = this.LIZ;
        int iHashCode = (c21043917Go == null ? 0 : c21043917Go.hashCode()) * 31;
        C20906616kn c20906616kn = this.LIZIZ;
        return iHashCode + (c20906616kn != null ? c20906616kn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaMultiLinkAnchorLaunchContext(launchParameters=");
        sb.append(this.LIZ);
        sb.append(", connectionContext=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21044017Gp(C21043917Go c21043917Go, C20906616kn c20906616kn) {
        this.LIZ = c21043917Go;
        this.LIZIZ = c20906616kn;
    }
}
