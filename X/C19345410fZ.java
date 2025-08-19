package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19345410fZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19345410fZ)) {
            return false;
        }
        C19345410fZ c19345410fZ = (C19345410fZ) obj;
        return Intrinsics.areEqual(this.LIZ, c19345410fZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19345410fZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19345410fZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19345410fZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c19345410fZ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeRecommendUserParam(uid=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", channelId=");
        sb.append(this.LIZLLL);
        sb.append(", recallType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19345410fZ(String str, String str2, String str3, String str4, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19345410fZ(String str, String str2, String str3, String str4, int i) {
        Integer num;
        String str5 = (i & 4) != 0 ? "" : str3;
        String str6 = (i & 8) == 0 ? str4 : "";
        if ((i & 16) != 0) {
            num = -1;
        } else {
            num = null;
        }
        this(str, str2, str5, str6, num);
    }
}
