package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20320114We {
    public final String LIZ;
    public final boolean LIZIZ = true;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20320114We)) {
            return false;
        }
        C20320114We c20320114We = (C20320114We) obj;
        return Intrinsics.areEqual(this.LIZ, c20320114We.LIZ) && this.LIZIZ == c20320114We.LIZIZ && this.LIZJ == c20320114We.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityBtnDataForJsb(updateBtnText=");
        sb.append(this.LIZ);
        sb.append(", hasUpdate=");
        sb.append(this.LIZIZ);
        sb.append(", timestampForJSB=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20320114We(String str, long j) {
        this.LIZ = str;
        this.LIZJ = j;
    }
}
