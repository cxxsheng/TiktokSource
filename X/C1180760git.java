package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0git, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180760git {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1180760git)) {
            return false;
        }
        C1180760git c1180760git = (C1180760git) obj;
        return Intrinsics.areEqual(this.LIZ, c1180760git.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1180760git.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1180760git.LIZJ);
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
        sb.append("GeneralSearchMobData(searchId=");
        sb.append(this.LIZ);
        sb.append(", imprId=");
        sb.append(this.LIZIZ);
        sb.append(", logPb=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1180760git() {
        this(null, null, null);
    }

    public C1180760git(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
