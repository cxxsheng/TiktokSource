package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754290vdw {
    public final String LIZ;
    public boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1754290vdw)) {
            return false;
        }
        C1754290vdw c1754290vdw = (C1754290vdw) obj;
        return Intrinsics.areEqual(this.LIZ, c1754290vdw.LIZ) && this.LIZIZ == c1754290vdw.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionItem(id=");
        sb.append(this.LIZ);
        sb.append(", show=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1754290vdw() {
        this(null, false);
    }

    public C1754290vdw(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
