package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734690Sl6 {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C734690Sl6)) {
            return false;
        }
        C734690Sl6 c734690Sl6 = (C734690Sl6) obj;
        return Intrinsics.areEqual(this.LIZ, c734690Sl6.LIZ) && this.LIZIZ == c734690Sl6.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontStyle(fontType=");
        sb.append(this.LIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C734690Sl6(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
