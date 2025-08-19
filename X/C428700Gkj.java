package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428700Gkj {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C428700Gkj)) {
            return false;
        }
        C428700Gkj c428700Gkj = (C428700Gkj) obj;
        return Intrinsics.areEqual(this.LIZ, c428700Gkj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c428700Gkj.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentUnderstandingData(cloudfeture=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C428700Gkj() {
        this("", "");
    }

    public C428700Gkj(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
