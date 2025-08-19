package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZG {
    public final String LIZ;
    public final int LIZIZ = 0;
    public final String LIZJ = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZG)) {
            return false;
        }
        C0CZG c0czg = (C0CZG) obj;
        return Intrinsics.areEqual(this.LIZ, c0czg.LIZ) && this.LIZIZ == c0czg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0czg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InAppPermissionEvent(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZG(String str) {
        this.LIZ = str;
    }
}
