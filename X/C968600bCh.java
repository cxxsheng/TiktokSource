package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968600bCh {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968600bCh)) {
            return false;
        }
        C968600bCh c968600bCh = (C968600bCh) obj;
        return this.LIZ == c968600bCh.LIZ && Intrinsics.areEqual(this.LIZIZ, c968600bCh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968600bCh.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppLinkCallbackModel(appLinkScene=");
        sb.append(this.LIZ);
        sb.append(", deeplinkScheme=");
        sb.append(this.LIZIZ);
        sb.append(", packageName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968600bCh(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
