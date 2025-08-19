package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854520XXj {
    public final Boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C854520XXj)) {
            return false;
        }
        C854520XXj c854520XXj = (C854520XXj) obj;
        return Intrinsics.areEqual(this.LIZ, c854520XXj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c854520XXj.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DismissWindowEvent(dismissWithSurface=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C854520XXj(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
