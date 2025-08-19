package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185490gqW {
    public final String LIZ;
    public boolean LIZIZ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1185490gqW)) {
            return false;
        }
        C1185490gqW c1185490gqW = (C1185490gqW) obj;
        return Intrinsics.areEqual(this.LIZ, c1185490gqW.LIZ) && this.LIZIZ == c1185490gqW.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadImageInfo(imageUrl=");
        sb.append(this.LIZ);
        sb.append(", isPreload=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1185490gqW(String str) {
        this.LIZ = str;
    }
}
