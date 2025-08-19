package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319790CYs {
    public final String LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319790CYs)) {
            return false;
        }
        C319790CYs c319790CYs = (C319790CYs) obj;
        return Intrinsics.areEqual(this.LIZ, c319790CYs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319790CYs.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KevaRemoteConfig(key=");
        sb.append(this.LIZ);
        sb.append(", largeKey=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319790CYs(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
