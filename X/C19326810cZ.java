package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19326810cZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19326810cZ)) {
            return false;
        }
        C19326810cZ c19326810cZ = (C19326810cZ) obj;
        return Intrinsics.areEqual(this.LIZ, c19326810cZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19326810cZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19326810cZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19326810cZ.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeRecommendParams(uid=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", channelId=");
        sb.append(this.LIZJ);
        sb.append(", recallType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19326810cZ(String uid, String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
