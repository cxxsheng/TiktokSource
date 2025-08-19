package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2133008Hd {
    public final String LIZ;
    public final float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2133008Hd)) {
            return false;
        }
        C2133008Hd c2133008Hd = (C2133008Hd) obj;
        return Intrinsics.areEqual(this.LIZ, c2133008Hd.LIZ) && Float.compare(this.LIZIZ, c2133008Hd.LIZIZ) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdPlayerSpeed(aid=");
        sb.append(this.LIZ);
        sb.append(", speed=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2133008Hd(String str, float f) {
        this.LIZ = str;
        this.LIZIZ = f;
    }
}
