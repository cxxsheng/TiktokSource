package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19377810kn {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19377810kn)) {
            return false;
        }
        C19377810kn c19377810kn = (C19377810kn) obj;
        return this.LIZ == c19377810kn.LIZ && Intrinsics.areEqual(this.LIZIZ, c19377810kn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19377810kn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19377810kn.LIZLLL) && Intrinsics.areEqual(this.LJ, c19377810kn.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteRecUserFeedAndScrollNextFeedEvent(type=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", toastText=");
        sb.append(this.LIZJ);
        sb.append(", eventType=");
        sb.append(this.LIZLLL);
        sb.append(", awemeUniqueKey=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19377810kn(int i, String str, String str2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
