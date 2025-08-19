package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679550QeM {
    public final Boolean LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C679550QeM)) {
            return false;
        }
        C679550QeM c679550QeM = (C679550QeM) obj;
        return Intrinsics.areEqual(this.LIZ, c679550QeM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c679550QeM.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowSlidesPromptEvent(show=");
        sb.append(this.LIZ);
        sb.append(", isSlides=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C679550QeM(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
