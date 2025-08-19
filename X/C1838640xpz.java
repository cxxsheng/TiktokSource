package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838640xpz {
    public final Float LIZ;
    public final Boolean LIZIZ;

    public C1838640xpz() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1838640xpz)) {
            return false;
        }
        C1838640xpz c1838640xpz = (C1838640xpz) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1838640xpz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1838640xpz.LIZIZ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarRoundParams(radius=");
        sb.append(this.LIZ);
        sb.append(", isCircle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1838640xpz(Float f, Boolean bool, int i) {
        f = (i & 1) != 0 ? null : f;
        bool = (i & 2) != 0 ? null : bool;
        this.LIZ = f;
        this.LIZIZ = bool;
    }
}
