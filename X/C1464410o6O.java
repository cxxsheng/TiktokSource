package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464410o6O {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1464410o6O)) {
            return false;
        }
        C1464410o6O c1464410o6O = (C1464410o6O) obj;
        return Intrinsics.areEqual(this.LIZ, c1464410o6O.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1464410o6O.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1464410o6O.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchAppParam(appId=");
        sb.append(this.LIZ);
        sb.append(", appName=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1464410o6O(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
