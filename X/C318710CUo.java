package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318710CUo extends AbstractC318580CUb {
    public final int LIZ = -33;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318710CUo)) {
            return false;
        }
        C318710CUo c318710CUo = (C318710CUo) obj;
        return this.LIZ == c318710CUo.LIZ && Intrinsics.areEqual(this.LIZIZ, c318710CUo.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtractFeatureError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318710CUo(String str) {
        this.LIZIZ = str;
    }
}
