package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389930FAm {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389930FAm)) {
            return false;
        }
        C389930FAm c389930FAm = (C389930FAm) obj;
        return Intrinsics.areEqual(this.LIZ, c389930FAm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c389930FAm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c389930FAm.LIZJ) && this.LIZLLL == c389930FAm.LIZLLL;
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

    public C389930FAm(String str, String str2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
    }
}
