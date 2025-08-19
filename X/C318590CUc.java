package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318590CUc extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318590CUc() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318590CUc)) {
            return false;
        }
        C318590CUc c318590CUc = (C318590CUc) obj;
        return this.LIZ == c318590CUc.LIZ && Intrinsics.areEqual(this.LIZIZ, c318590CUc.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetsEmptyError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318590CUc(int i) {
        this.LIZ = -29;
        this.LIZIZ = "assets is empty";
    }
}
