package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1038703v4 {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1038703v4)) {
            return false;
        }
        C1038703v4 c1038703v4 = (C1038703v4) obj;
        return this.LIZ == c1038703v4.LIZ && Intrinsics.areEqual(this.LIZIZ, c1038703v4.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VQEvaluationErrorModel(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1038703v4() {
        this(0, null);
    }

    public C1038703v4(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
