package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318920CVj {
    public final String LIZ;

    public C318920CVj() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C318920CVj) && Intrinsics.areEqual(this.LIZ, ((C318920CVj) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisionSearchPageReq(queryId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318920CVj(int i) {
        this.LIZ = null;
    }
}
