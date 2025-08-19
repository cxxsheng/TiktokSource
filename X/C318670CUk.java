package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318670CUk extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318670CUk() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318670CUk)) {
            return false;
        }
        C318670CUk c318670CUk = (C318670CUk) obj;
        return this.LIZ == c318670CUk.LIZ && Intrinsics.areEqual(this.LIZIZ, c318670CUk.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSceneNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318670CUk(int i) {
        this.LIZ = -21;
        this.LIZIZ = "video scene is null";
    }
}
