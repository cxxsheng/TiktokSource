package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xmm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863130Xmm {
    public final CharSequence LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C863130Xmm)) {
            return false;
        }
        C863130Xmm c863130Xmm = (C863130Xmm) obj;
        return Intrinsics.areEqual(this.LIZ, c863130Xmm.LIZ) && this.LIZIZ == c863130Xmm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c863130Xmm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c863130Xmm.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderContentData(userName=");
        sb.append((Object) this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(", userTagName=");
        sb.append(this.LIZJ);
        sb.append(", subTagName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C863130Xmm(CharSequence userName, long j, String str, String str2) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        this.LIZ = userName;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
