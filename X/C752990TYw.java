package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752990TYw {
    public final int LIZ;
    public final Long LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C752990TYw)) {
            return false;
        }
        C752990TYw c752990TYw = (C752990TYw) obj;
        return this.LIZ == c752990TYw.LIZ && Intrinsics.areEqual(this.LIZIZ, c752990TYw.LIZIZ) && this.LIZJ == c752990TYw.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        return ((i + (l == null ? 0 : l.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compile_level:");
        sb.append(this.LIZ);
        sb.append(",estimated file size:");
        sb.append(this.LIZIZ);
        sb.append(",video duration:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C752990TYw(Long l, int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = i2;
    }
}
