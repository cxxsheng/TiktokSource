package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856410yIe {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856410yIe)) {
            return false;
        }
        C1856410yIe c1856410yIe = (C1856410yIe) obj;
        return Intrinsics.areEqual(this.LIZ, c1856410yIe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1856410yIe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1856410yIe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1856410yIe.LIZLLL) && Intrinsics.areEqual(this.LJ, c1856410yIe.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobFeedImShareGuideData(chatType=");
        sb.append(this.LIZ);
        sb.append(", toConversationId=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", isIncentiveChat=");
        sb.append(this.LIZLLL);
        sb.append(", isIncentiveInviter=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1856410yIe() {
        this(null, null, null, null, null);
    }

    public C1856410yIe(String str, String str2, String str3, Boolean bool, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
        this.LJ = bool2;
    }
}
