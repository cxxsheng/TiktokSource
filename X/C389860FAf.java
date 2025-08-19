package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389860FAf {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389860FAf)) {
            return false;
        }
        C389860FAf c389860FAf = (C389860FAf) obj;
        return Intrinsics.areEqual(this.LIZ, c389860FAf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c389860FAf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c389860FAf.LIZJ) && this.LIZLLL == c389860FAf.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubcategoryChangeInfo(subcategoryId=");
        sb.append(this.LIZ);
        sb.append(", subcategoryName=");
        sb.append(this.LIZIZ);
        sb.append(", channelId=");
        sb.append(this.LIZJ);
        sb.append(", isChannelSubscribe=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C389860FAf() {
        this(null, null, null, false);
    }

    public C389860FAf(String str, String str2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
    }
}
