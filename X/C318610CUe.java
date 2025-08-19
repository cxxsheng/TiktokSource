package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318610CUe extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318610CUe() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318610CUe)) {
            return false;
        }
        C318610CUe c318610CUe = (C318610CUe) obj;
        return this.LIZ == c318610CUe.LIZ && Intrinsics.areEqual(this.LIZIZ, c318610CUe.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchRecommendListEmptyError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318610CUe(int i) {
        this.LIZ = -5;
        this.LIZIZ = "recommend list fetch data is empty";
    }
}
