package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101L, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101L {
    public final Float LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C101L)) {
            return false;
        }
        C101L c101l = (C101L) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c101l.LIZ) && this.LIZIZ == c101l.LIZIZ;
    }

    public final int hashCode() {
        Float f = this.LIZ;
        return ((f == null ? 0 : f.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalSettings(targetLoudness=");
        sb.append(this.LIZ);
        sb.append(", asyncPlayer=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C101L() {
        this(null, false);
    }

    public C101L(Float f, boolean z) {
        this.LIZ = f;
        this.LIZIZ = z;
    }
}
