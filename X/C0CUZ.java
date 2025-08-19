package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CUZ extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C0CUZ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CUZ)) {
            return false;
        }
        C0CUZ c0cuz = (C0CUZ) obj;
        return this.LIZ == c0cuz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cuz.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBeatFailError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CUZ(int i) {
        this.LIZ = -39;
        this.LIZIZ = "music beat fail";
    }
}
