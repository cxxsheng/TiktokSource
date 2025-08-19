package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778630UZm {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778630UZm)) {
            return false;
        }
        C778630UZm c778630UZm = (C778630UZm) obj;
        return Intrinsics.areEqual(this.LIZ, c778630UZm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778630UZm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailFeedRequestParams(aid=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778630UZm() {
        this(null, null);
    }

    public C778630UZm(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
