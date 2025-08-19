package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961010b0S {
    public final C961000b0R LIZ;
    public final C961020b0T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961010b0S)) {
            return false;
        }
        C961010b0S c961010b0S = (C961010b0S) obj;
        return Intrinsics.areEqual(this.LIZ, c961010b0S.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961010b0S.LIZIZ);
    }

    public final int hashCode() {
        C961000b0R c961000b0R = this.LIZ;
        int iHashCode = (c961000b0R == null ? 0 : c961000b0R.hashCode()) * 31;
        C961020b0T c961020b0T = this.LIZIZ;
        return iHashCode + (c961020b0T != null ? c961020b0T.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchTabConfig(holderConfig=");
        sb.append(this.LIZ);
        sb.append(", tabConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961010b0S(C961000b0R c961000b0R, C961020b0T c961020b0T) {
        this.LIZ = c961000b0R;
        this.LIZIZ = c961020b0T;
    }
}
