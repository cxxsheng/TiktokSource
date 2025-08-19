package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318980CVp {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318980CVp)) {
            return false;
        }
        C318980CVp c318980CVp = (C318980CVp) obj;
        return Intrinsics.areEqual(this.LIZ, c318980CVp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318980CVp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemMissEvent(missItemId=");
        sb.append(this.LIZ);
        sb.append(", missToast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318980CVp(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
