package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614010Nvw {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C614010Nvw)) {
            return false;
        }
        C614010Nvw c614010Nvw = (C614010Nvw) obj;
        return Intrinsics.areEqual(this.LIZ, c614010Nvw.LIZ) && this.LIZIZ == c614010Nvw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c614010Nvw.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativePrefetchResult(data=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C614010Nvw(String data, int i, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
